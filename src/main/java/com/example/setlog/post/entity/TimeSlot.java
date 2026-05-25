package com.example.setlog.post.entity;

public enum TimeSlot {
    T00("00:00"),
    T01("01:00"),
    T02("02:00"),
    T03("03:00"),
    T04("04:00"),
    T05("05:00"),
    T06("06:00"),
    T07("07:00"),
    T08("08:00"),
    T09("09:00"),
    T10("10:00"),
    T11("11:00"),
    T12("12:00"),
    T13("13:00"),
    T14("14:00"),
    T15("15:00"),
    T16("16:00"),
    T17("17:00"),
    T18("18:00"),
    T19("19:00"),
    T20("20:00"),
    T21("21:00"),
    T22("22:00"),
    T23("23:00");

    private final String time;

    TimeSlot(String time){
        this.time = time;
    }

    public String getTime(){
        return time;
    }
}
