package com.pluralsight;

public class Hotel {
    private String name;
    private int numberOfSuites;
    private int numberOfBasisRooms;
    private int bookedSuites;
    private int bookedBasicRooms;

    public String getName() {
        return name;
    }

    public int getNumberOfSuites() {
        return numberOfSuites;
    }

    public int getNumberOfBasisRooms() {
        return numberOfBasisRooms;
    }

    public int getBookedSuites() {
        return bookedSuites;
    }

    public int getBookedBasicRooms() {
        return bookedBasicRooms;
    }

    public Hotel(String name, int numberOfSuites, int numberOfBasisRooms) {
        this.name = name;
        this.numberOfSuites = numberOfSuites;
        this.numberOfBasisRooms = numberOfBasisRooms;
    }

    public Hotel(String name, int numberOfSuites, int numberOfBasisRooms, int bookedSuites, int bookedBasicRooms) {
        this.name = name;
        this.numberOfSuites = numberOfSuites;
        this.numberOfBasisRooms = numberOfBasisRooms;
        this.bookedSuites = bookedSuites;
        this.bookedBasicRooms = bookedBasicRooms;
    }
    //methods
    public int getAvailableSuites(){

        return numberOfSuites - bookedSuites;

    }
    public int getAvailableBasicRooms(){
        return numberOfBasisRooms - bookedBasicRooms;

    }

}


