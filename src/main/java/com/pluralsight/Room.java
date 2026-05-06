package com.pluralsight;

public class Room {
    private String roomType;
    private int numberOdBeds;
    private double price;
    private boolean isOccupied;
    private boolean isDirty;

// Creating the Constructors

    public Room(String roomType, int numberOdBeds, double price) {
        this.roomType = roomType;
        this.numberOdBeds = numberOdBeds;
        this.price = price;
        this.isOccupied = false;
        this.isDirty = false;

    }


// Creating setters and Getters


    public String getRoomType() {

        return roomType;
    }

    public void setRoomType(String roomType) {

        this.roomType = roomType;
    }

    public int getNumberOdBeds() {

        return numberOdBeds;
    }

    public void setNumberOdBeds(int numberOdBeds) {

        this.numberOdBeds = numberOdBeds;
    }

    public double getPrice() {

        return price;

        }


    public void setPrice(double price) {

        this.price = price;
    }

    public boolean isOccupied() {

        return isOccupied;
    }

    public void setOccupied(boolean occupied) {

        isOccupied = occupied;
    }

    public boolean isDirty() {

        return isDirty;
    }

    public void setDirty(boolean dirty) {

        isDirty = dirty;
    }

    public boolean isAvailable() {

        return !isOccupied && !isDirty;
    }


    public void checkIn(){

        isOccupied = true;

        isDirty = true;
    }

}
