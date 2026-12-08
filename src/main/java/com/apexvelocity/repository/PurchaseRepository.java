package com.apexvelocity.repository;

import com.apexvelocity.model.Purchase;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PurchaseRepository extends JpaRepository<Purchase, Long> {
    List<Purchase> findByUserIdOrderByPurchasedAtDesc(Long userId);
}
