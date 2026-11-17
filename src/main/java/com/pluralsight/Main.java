package com.pluralsight;
import java.util.ArrayList;
import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {

        // 1. Create a list that holds Asset objects
        ArrayList<Asset> myAssets = new ArrayList<>();

        // 2. Add two houses
        myAssets.add(new House("My house", "2015-06-01", new BigDecimal("150000.00"),
                "123 Main St, Dallas TX", 2, 1500, 8000));

        myAssets.add(new House("Vacation home", "2020-03-15", new BigDecimal("200000.00"),
                "45 Beach Rd, Galveston TX", 1, 1200, 5000));

        // 3. Add two vehicles
        myAssets.add(new Vehicle("Tom's truck", "2022-01-10", new BigDecimal("40000.00"),
                "Ford F-150", 2022, 120000));

        myAssets.add(new Vehicle("My old car", "2012-08-20", new BigDecimal("18000.00"),
                "Honda Civic", 2012, 150000));

        // 4. Loop through and display each asset
        for (Asset asset : myAssets) {
            System.out.println("Description:   " + asset.getDescription());
            System.out.println("Date acquired: " + asset.getDateAcquired());
            System.out.printf("Paid:          $%,.2f%n", asset.getOriginalCost());
            System.out.printf("Value:         $%,.2f%n", asset.getValue());
            System.out.println("-----------------------------");
        }
    }
}
