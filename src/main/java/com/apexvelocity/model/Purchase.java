package com.apexvelocity.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "purchases")
public class Purchase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "item_type", nullable = false, length = 40)
    private String itemType;

    @Column(name = "item_code", nullable = false, length = 64)
    private String itemCode;

    @Column(name = "amount_coins", nullable = false)
    private long amountCoins;

    @Column(name = "purchased_at", nullable = false, updatable = false)
    private Instant purchasedAt = Instant.now();

    public Long getId() { return id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public String getItemType() { return itemType; }
    public void setItemType(String itemType) { this.itemType = itemType; }
    public String getItemCode() { return itemCode; }
    public void setItemCode(String itemCode) { this.itemCode = itemCode; }
    public long getAmountCoins() { return amountCoins; }
    public void setAmountCoins(long amountCoins) { this.amountCoins = amountCoins; }
    public Instant getPurchasedAt() { return purchasedAt; }
}
