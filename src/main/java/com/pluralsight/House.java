package com.pluralsight;
import java.math.BigDecimal;
// extending parent class propeites

public class House extends Asset {

    // new data variables for house
    private String address;
    private int condition;
    private int squareFoot;
    private int lotSize;

    public House(String description, String dateAcquired, BigDecimal originalCost,
                 String address, int condition, int squareFoot, int lotSize) {
        //super extending from parent constructor
        super(description, dateAcquired, originalCost);
        this.address = address;
        this.condition = condition;
        this.squareFoot = squareFoot;
        this.lotSize = lotSize;
    }

    // 3. Getters and setters
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public int getCondition() { return condition; }
    public void setCondition(int condition) { this.condition = condition; }

    public int getSquareFoot() { return squareFoot; }
    public void setSquareFoot(int squareFoot) { this.squareFoot = squareFoot; }

    public int getLotSize() { return lotSize; }
    public void setLotSize(int lotSize) { this.lotSize = lotSize; }

    @Override
    public BigDecimal getValue() {
        BigDecimal pricePerSqFt;

        switch (condition) {
            case 1:
                pricePerSqFt = new BigDecimal("180.00");
                break;
            case 2:
                pricePerSqFt = new BigDecimal("130.00");
                break;
            case 3:
                pricePerSqFt = new BigDecimal("90.00");
                break;
            case 4:
                pricePerSqFt = new BigDecimal("80.00");
                break;
            default:
                pricePerSqFt = BigDecimal.ZERO;
        }

        // house part: price per sq ft × square feet
        BigDecimal houseValue = pricePerSqFt.multiply(BigDecimal.valueOf(squareFoot));

        // lot part: $0.25 × lot size
        BigDecimal lotValue = new BigDecimal("0.25").multiply(BigDecimal.valueOf(lotSize));

        return houseValue.add(lotValue);
    }
}


