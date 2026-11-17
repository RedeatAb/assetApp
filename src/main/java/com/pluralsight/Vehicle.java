package com.pluralsight;



import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Year;

public class Vehicle extends Asset {
    private String makeModel;
    private int year;
    private int odometer;

    public Vehicle(String description, String dateAcquired, BigDecimal originalCost,
                   String makeModel, int year, int odometer) {
        super(description, dateAcquired, originalCost);
        this.makeModel = makeModel;
        this.year = year;
        this.odometer = odometer;
    }

    // Getters and setters
    public String getMakeModel() { return makeModel; }
    public void setMakeModel(String makeModel) { this.makeModel = makeModel; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public int getOdometer() { return odometer; }
    public void setOdometer(int odometer) { this.odometer = odometer; }

    // ---------- The value calculation ----------

    @Override
    public BigDecimal getValue() {
        BigDecimal value;
        int age = getAge();

        // Part 2: depreciation by age
        if (age > 10) {
            value = new BigDecimal("1000.00");
        } else {
            BigDecimal totalReduction = getYearlyRate().multiply(BigDecimal.valueOf(age)); // e.g. 0.06 × 4 = 0.24
            BigDecimal percentKept = BigDecimal.ONE.subtract(totalReduction);              // 1 − 0.24 = 0.76
            value = getOriginalCost().multiply(percentKept);
        }

        // Part 3: mileage penalty
        if (odometer > 100000 && !isHondaOrToyota()) {
            value = value.multiply(new BigDecimal("0.75")); // keep 75%
        }

        return value.setScale(2, RoundingMode.HALF_UP); // round to cents
    }

    // Part 1: how old is the car?
    private int getAge() {
        return Year.now().getValue() - year;
    }

    // Which yearly % applies?
    private BigDecimal getYearlyRate() {
        int age = getAge();
        if (age <= 3) return new BigDecimal("0.03");
        if (age <= 6) return new BigDecimal("0.06");
        return new BigDecimal("0.08"); // 7–10
    }

    // Is it a Honda or Toyota?
    private boolean isHondaOrToyota() {
        String name = makeModel.toLowerCase();
        return name.contains("honda") || name.contains("toyota");
    }
}
