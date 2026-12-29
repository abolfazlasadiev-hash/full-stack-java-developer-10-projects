package com.hotle.model;

public class Room {

    private int id;
    private String mehman;
    private RoomStatus vaziyat;
    private RoomType NoeeOtagh;
    private int ghaymat;


    public static Room SakteOtagh (int id,
                            RoomType noeeOtagh,
                            int ghaymat ){

        Room room = new Room();
        room.id = id;
        room.vaziyat = RoomStatus.KHALI;
        room.ghaymat = ghaymat;
        room.NoeeOtagh = noeeOtagh;
        room.mehman = null;

        return room;

    }

    public void SabteMehman (String nameMehman){
        this.mehman = nameMehman;
        this.vaziyat = RoomStatus.POR;
    }


    public int getId() {
        return id;
    }

    public String getMehman() {
        return mehman;
    }

    public RoomStatus getVaziyat() {
        return vaziyat;
    }

    public RoomType getNoeeOtagh() {
        return NoeeOtagh;
    }

    public int getGhaymat() {
        return ghaymat;
    }
}
