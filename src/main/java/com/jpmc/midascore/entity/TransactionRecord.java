package com.jpmc.midascore.entity;

import javax.persistence.*;

@Entity
public class TransactionRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private UserRecord sender;

    @ManyToOne
    private UserRecord recipient;

    private double amount;

    private double incentive; // for Task Four

    // Getters
    public UserRecord getSender() { return sender; }
    public UserRecord getRecipient() { return recipient; }
    public double getAmount() { return amount; }
    public double getIncentive() { return incentive; }

    // Setters
    public void setIncentive(double incentive) { this.incentive = incentive; }
}
