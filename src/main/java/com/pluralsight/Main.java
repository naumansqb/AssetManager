package com.pluralsight;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Asset> list= new ArrayList<>();
        list.add(new House("My house", "2015-06-15", 350000.00, "123 Main Street, Springfield", 2, 1000, 100000));

        list.add(new House("Vacation home", "2018-03-20", 275000.00, "456 Beach Road, Seaside", 1,1800,10000));
        list.add(new Vehicle(
                "My car", "2020-01-10", 32000.00, "Honda Accord", 2020, 65000
        ));

        list.add(new Vehicle("Tom's truck", "2010-08-05", 28000.00, "Ford F-150", 2010, 125000 ));
        for (Asset asset : list) {
            if(asset instanceof House house) {
                System.out.println("House Details:");
                System.out.println("Address: " + house.getAddress());
                System.out.println("Condition: " + house.getCondition());
            }else if(asset instanceof Vehicle vehicle){
                System.out.println("Car Details:");
                System.out.println("Make/Model: " + vehicle.getMakeModel());
                System.out.println("Description: " + vehicle.getDescription());
            }
        }

    }
}
