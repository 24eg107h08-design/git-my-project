package com.apexvelocity.service;

import com.apexvelocity.dto.AuthDtos.*;
import com.apexvelocity.exception.BadRequestException;
import com.apexvelocity.exception.ResourceNotFoundException;
import com.apexvelocity.model.*;
import com.apexvelocity.repository.*;
import com.apexvelocity.security.CustomUserDetailsService;
import com.apexvelocity.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final VehicleRepository vehicleRepository;
    private final UserVehicleRepository userVehicleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final CustomUserDetailsService userDetailsService;

    public AuthService(
            UserRepository userRepository,
            RoleRepository roleRepository,
            VehicleRepository vehicleRepository,
            UserVehicleRepository userVehicleRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService,
            AuthenticationManager authenticationManager,
            CustomUserDetailsService userDetailsService) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.vehicleRepository = vehicleRepository;
        this.userVehicleRepository = userVehicleRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
        this.userDetailsService = userDetailsService;
    }

    @Transactional
    public AuthResponse register(RegisterRequest req) {
        if (userRepository.existsByUsername(req.username())) {
            throw new BadRequestException("Username already taken");
        }
        if (userRepository.existsByEmail(req.email())) {
            throw new BadRequestException("Email already registered");
        }

        Role userRole = roleRepository.findByName("ROLE_USER")
                .orElseGet(() -> roleRepository.save(new Role("ROLE_USER", "Standard player role")));

        User user = new User();
        user.setUsername(req.username());
        user.setEmail(req.email());
        user.setPasswordHash(passwordEncoder.encode(req.password()));
        user.setAvatarId(req.avatarId() != null && !req.avatarId().isBlank() ? req.avatarId() : "driver-01");
        user.setCoins(15000L);
        user.getRoles().add(userRole);

        user = userRepository.save(user);
        grantStarterVehicle(user);
        return buildAuthResponse(user);
    }

    public AuthResponse login(LoginRequest req) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.username(), req.password()));
        User user = userRepository.findByUsername(req.username())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return buildAuthResponse(user);
    }

    @Transactional
    public AuthResponse guestLogin() {
        String suffix = UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        String guestUsername = "Guest_" + suffix;

        Role userRole = roleRepository.findByName("ROLE_USER")
                .orElseGet(() -> roleRepository.save(new Role("ROLE_USER", "Standard player role")));

        User guest = new User();
        guest.setUsername(guestUsername);
        guest.setEmail(guestUsername.toLowerCase() + "@guest.apexvelocity.local");
        guest.setPasswordHash(passwordEncoder.encode(UUID.randomUUID().toString()));
        guest.setGuest(true);
        guest.setCoins(10000L);
        guest.getRoles().add(userRole);
        guest = userRepository.save(guest);
        grantStarterVehicle(guest);

        return buildAuthResponse(guest);
    }

    @Transactional
    public String requestPasswordReset(PasswordResetRequest req) {
        User user = userRepository.findByEmail(req.email())
                .orElseThrow(() -> new ResourceNotFoundException("No account registered with that email"));
        String token = UUID.randomUUID().toString();
        user.setResetToken(token);
        user.setResetTokenExpiry(Instant.now().plusSeconds(1800));
        userRepository.save(user);
        return token;
    }

    @Transactional
    public void confirmPasswordReset(PasswordResetConfirmRequest req) {
        User user = userRepository.findByResetToken(req.token())
                .orElseThrow(() -> new BadRequestException("Invalid password reset token"));
        if (user.getResetTokenExpiry() == null || user.getResetTokenExpiry().isBefore(Instant.now())) {
            throw new BadRequestException("Reset token has expired");
        }
        user.setPasswordHash(passwordEncoder.encode(req.newPassword()));
        user.setResetToken(null);
        user.setResetTokenExpiry(null);
        userRepository.save(user);
    }

    public UserProfileDto toProfileDto(User u) {
        return new UserProfileDto(
                u.getId(), u.getUsername(), u.getEmail(), u.getAvatarId(),
                u.isGuest(), u.isTwoFactorEnabled(), u.getCoins(), u.getXp(), u.getLevel(),
                u.getTotalRaces(), u.getTotalWins(), u.getTotalDriftScore(),
                u.getTotalDistanceKm(), u.getCareerStage()
        );
    }

    private AuthResponse buildAuthResponse(User user) {
        UserDetails details = userDetailsService.loadUserByUsername(user.getUsername());
        String access = jwtService.generateToken(user.getId(), user.getUsername(), user.isGuest(), details);
        String refresh = jwtService.generateRefreshToken(user.getUsername());
        return new AuthResponse(access, refresh, toProfileDto(user));
    }

    private void grantStarterVehicle(User user) {
        vehicleRepository.findByCode("sports-falcon").ifPresent(starter -> {
            UserVehicle uv = new UserVehicle();
            uv.setUser(user);
            uv.setVehicle(starter);
            uv.setSelected(true);

            VehicleUpgrade up = new VehicleUpgrade();
            up.setUserVehicle(uv);
            uv.setUpgrades(up);

            Customization cust = new Customization();
            cust.setUserVehicle(uv);
            cust.setPaintColor(starter.getPrimaryColor());
            uv.setCustomization(cust);

            userVehicleRepository.save(uv);
        });
    }
}
