package com.apexvelocity.service;

import com.apexvelocity.dto.GarageDtos.*;
import com.apexvelocity.exception.BadRequestException;
import com.apexvelocity.exception.ResourceNotFoundException;
import com.apexvelocity.model.*;
import com.apexvelocity.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
public class GarageService {
    private static final int MAX_UPGRADE_LEVEL = 5;

    private final UserRepository userRepository;
    private final VehicleRepository vehicleRepository;
    private final UserVehicleRepository userVehicleRepository;
    private final PurchaseRepository purchaseRepository;
    private final AchievementService achievementService;

    public GarageService(
            UserRepository userRepository,
            VehicleRepository vehicleRepository,
            UserVehicleRepository userVehicleRepository,
            PurchaseRepository purchaseRepository,
            AchievementService achievementService) {
        this.userRepository = userRepository;
        this.vehicleRepository = vehicleRepository;
        this.userVehicleRepository = userVehicleRepository;
        this.purchaseRepository = purchaseRepository;
        this.achievementService = achievementService;
    }

    public List<UserVehicle> getUserGarage(User user) {
        return userVehicleRepository.findByUserId(user.getId());
    }

    @Transactional
    public UserVehicle buyVehicle(User user, String vehicleCode) {
        Vehicle vehicle = vehicleRepository.findByCode(vehicleCode)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found: " + vehicleCode));

        if (userVehicleRepository.findByUserIdAndVehicleId(user.getId(), vehicle.getId()).isPresent()) {
            throw new BadRequestException("Vehicle already owned");
        }
        if (user.getCoins() < vehicle.getPrice()) {
            throw new BadRequestException("Insufficient coins");
        }

        user.setCoins(user.getCoins() - vehicle.getPrice());
        userRepository.save(user);

        UserVehicle uv = new UserVehicle();
        uv.setUser(user);
        uv.setVehicle(vehicle);

        VehicleUpgrade upgrades = new VehicleUpgrade();
        upgrades.setUserVehicle(uv);
        uv.setUpgrades(upgrades);

        Customization cust = new Customization();
        cust.setUserVehicle(uv);
        cust.setPaintColor(vehicle.getPrimaryColor());
        uv.setCustomization(cust);

        UserVehicle saved = userVehicleRepository.save(uv);

        Purchase purchase = new Purchase();
        purchase.setUser(user);
        purchase.setItemType("VEHICLE");
        purchase.setItemCode(vehicle.getCode());
        purchase.setAmountCoins(vehicle.getPrice());
        purchaseRepository.save(purchase);

        long ownedCount = userVehicleRepository.countByUserId(user.getId());
        achievementService.updateProgress(user, "collector", (int) ownedCount);

        return saved;
    }

    @Transactional
    public long sellVehicle(User user, String vehicleCode) {
        List<UserVehicle> owned = userVehicleRepository.findByUserId(user.getId());
        if (owned.size() <= 1) {
            throw new BadRequestException("Cannot sell your only vehicle");
        }

        UserVehicle target = userVehicleRepository.findByUserIdAndVehicleCode(user.getId(), vehicleCode)
                .orElseThrow(() -> new ResourceNotFoundException("Owned vehicle not found: " + vehicleCode));

        long refund = Math.max(500L, Math.round(target.getVehicle().getPrice() * 0.6));
        boolean wasSelected = target.isSelected();
        userVehicleRepository.delete(target);

        if (wasSelected) {
            userVehicleRepository.findByUserId(user.getId()).stream().findFirst().ifPresent(v -> {
                v.setSelected(true);
                userVehicleRepository.save(v);
            });
        }

        user.setCoins(user.getCoins() + refund);
        userRepository.save(user);
        return refund;
    }

    @Transactional
    public UserVehicle selectVehicle(User user, String vehicleCode) {
        List<UserVehicle> garage = Objects.requireNonNull(userVehicleRepository.findByUserId(user.getId()));
        UserVehicle selected = null;
        for (UserVehicle uv : garage) {
            boolean match = uv.getVehicle().getCode().equals(vehicleCode);
            uv.setSelected(match);
            if (match) selected = uv;
        }
        if (selected == null) {
            throw new ResourceNotFoundException("Vehicle not owned: " + vehicleCode);
        }
        userVehicleRepository.saveAll(garage);
        return selected;
    }

    @Transactional
    public UserVehicle upgradePart(User user, UpgradeRequest req) {
        UserVehicle uv = userVehicleRepository.findByUserIdAndVehicleCode(user.getId(), req.vehicleCode())
                .orElseThrow(() -> new ResourceNotFoundException("Owned vehicle not found"));
        VehicleUpgrade up = uv.getUpgrades();

        int currentLevel = switch (req.part()) {
            case "engine" -> up.getEngineLevel();
            case "suspension" -> up.getSuspensionLevel();
            case "brake" -> up.getBrakeLevel();
            case "turbo" -> up.getTurboLevel();
            case "nitro" -> up.getNitroLevel();
            default -> throw new BadRequestException("Unknown upgrade part: " + req.part());
        };

        if (currentLevel >= MAX_UPGRADE_LEVEL) {
            throw new BadRequestException("Part already at maximum level");
        }

        long cost = currentLevel * 2000L;
        if (user.getCoins() < cost) {
            throw new BadRequestException("Insufficient coins for upgrade (" + cost + " required)");
        }

        user.setCoins(user.getCoins() - cost);
        userRepository.save(user);

        switch (req.part()) {
            case "engine" -> up.setEngineLevel(currentLevel + 1);
            case "suspension" -> up.setSuspensionLevel(currentLevel + 1);
            case "brake" -> up.setBrakeLevel(currentLevel + 1);
            case "turbo" -> up.setTurboLevel(currentLevel + 1);
            case "nitro" -> up.setNitroLevel(currentLevel + 1);
        }

        Purchase purchase = new Purchase();
        purchase.setUser(user);
        purchase.setItemType("UPGRADE");
        purchase.setItemCode(req.vehicleCode() + ":" + req.part() + ":L" + (currentLevel + 1));
        purchase.setAmountCoins(cost);
        purchaseRepository.save(purchase);

        return userVehicleRepository.save(uv);
    }

    @Transactional
    public UserVehicle customizeVehicle(User user, CustomizationRequest req) {
        UserVehicle uv = userVehicleRepository.findByUserIdAndVehicleCode(user.getId(), req.vehicleCode())
                .orElseThrow(() -> new ResourceNotFoundException("Owned vehicle not found"));
        Customization c = uv.getCustomization();

        if (req.paintColor() != null) c.setPaintColor(req.paintColor());
        if (req.paintFinish() != null) c.setPaintFinish(req.paintFinish());
        if (req.vinylWrap() != null) c.setVinylWrap(req.vinylWrap());
        if (req.wheelStyle() != null) c.setWheelStyle(req.wheelStyle());
        if (req.rimColor() != null) c.setRimColor(req.rimColor());
        if (req.tireType() != null) c.setTireType(req.tireType());
        if (req.spoilerStyle() != null) c.setSpoilerStyle(req.spoilerStyle());
        if (req.bodyKit() != null) c.setBodyKit(req.bodyKit());
        if (req.neonColor() != null) c.setNeonColor(req.neonColor());
        if (req.neonEnabled() != null) c.setNeonEnabled(req.neonEnabled());
        if (req.windowTint() != null) c.setWindowTint(req.windowTint());
        if (req.licensePlate() != null) c.setLicensePlate(req.licensePlate());

        return userVehicleRepository.save(uv);
    }
}
