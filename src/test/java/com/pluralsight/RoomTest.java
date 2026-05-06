package com.pluralsight;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RoomTest{

    @Test
    public void checkin_shouldMarkRoom_asDirtyAndOccupied(){


        //arrange
        //set uo objects to be tested
        Room room = new Room("King", 1,139.00);


        //act
        //do the thing we are testing
        room.checkIn();

        //assert
        assertEquals(true, room.isDirty(), "because the room is occupied");
        assertEquals(true, room.isOccupied(), "because someone checked in already");

    }

}