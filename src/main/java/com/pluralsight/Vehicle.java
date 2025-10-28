package com.pluralsight;

import java.time.LocalDate;

public class Vehicle extends Asset{
    private String makeModel;
    private int year;
    private int odometer;

    public Vehicle(String description, String dateAcquired, double originalCost, String makeModel, int year, int odometer) {
        super(description, dateAcquired, originalCost);
        this.makeModel = makeModel;
        this.year = year;
        this.odometer = odometer;
    }

    public String getMakeModel() {
        return makeModel;
    }

    public void setMakeModel(String makeModel) {
        this.makeModel = makeModel;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getOdometer() {
        return odometer;
    }

    public void setOdometer(int odometer) {
        this.odometer = odometer;
    }

    @Override
    public double getValue(){
        int currentYear= LocalDate.now().getYear();
        int age= currentYear-year;
        double price=0;
        if(age<=3){
            price*=Math.pow(.97,age);
        }else if(age <=6){
            price*=Math.pow(.97,3);
            price *= Math.pow(0.94, age - 3);
        } else if (age <= 10) {
            price *=Math.pow(0.97, 3);
            price *= Math.pow(0.94, 3);
            price *= Math.pow(0.92, age - 6);
        } else {
            price = 1000.00;
        }
        if(odometer>100000){
            if(!makeModel.equalsIgnoreCase("Honda") && !makeModel.equalsIgnoreCase("Toyota")){
                price*=.75;
            }
        }
        return price;
    }

}
