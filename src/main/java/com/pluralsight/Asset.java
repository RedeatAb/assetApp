package com.pluralsight;
import java.math.BigDecimal;


public class Asset {
    //private properties
    private String description;
    private String dateAcquired;
    private BigDecimal originalCost;

    //constructor

    public Asset(String description, String dateAcquired, BigDecimal originalCost) {
        this.description = description;
        this.dateAcquired = dateAcquired;
        this.originalCost = originalCost;

    }

    // 3. Getters and setters
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getDateAcquired() { return dateAcquired; }
    public void setDateAcquired(String dateAcquired) { this.dateAcquired = dateAcquired; }

    public BigDecimal getOriginalCost() { return originalCost; }
    public void setOriginalCost(BigDecimal originalCost) { this.originalCost = originalCost; }

    // the base version just returns what you paid
    public BigDecimal getValue() {
        return originalCost;
    }


}
