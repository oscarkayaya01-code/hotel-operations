package com.pluralsight;

public class Reservation {
    // constants
    private final double KING_PRICE = 139.0;
    private final double DOUBLE_PRICE = 124.0;
    private final double WEEKEND_MULTIPLIER = 1.1;


    // private variables
    private String roomType;
    private int numberOfNights;
    private boolean isWeekend;



    // Creating the Constructor
    public Reservation(String roomType, int NumberOfNights, boolean isWeekend){

        this.roomType = roomType;
        this.numberOfNights = numberOfNights;
        this.isWeekend = isWeekend;


    }

    // Creating Setters and Getters
    public String getRoomType() {

        return roomType;
    }

    public void setRoomType(String roomType) {

        this.roomType = roomType;
    }

    public int getNumberOfNights() {

        return numberOfNights;
    }

    public void setNumberOfNights(int numberOfNights) {

        this.numberOfNights = numberOfNights;
    }

    public boolean isWeekend() {

        return isWeekend;
    }

    public void setWeekend(boolean weekend) {

        isWeekend = weekend;
    }
    public double getPrice(){
        double price = 124.00;
        if(roomType.equalsIgnoreCase("king")){
            price = 139.00;
        }
        if(isWeekend){
            price = price * 1.1;
        }


        return price;
    }

    public double getReservationTotal(){
        return getPrice()* numberOfNights;



    }




}
