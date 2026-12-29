package com.hotle;

import com.hotle.model.Room;
import com.hotle.model.RoomType;

public class Main {
    public static void main(String[] args) {
        Room room = Room.SakteOtagh(1, RoomType.DOTA, 20);
        System.out.print("-------- Welcom to Amrecan Hotle ------");
        System.out.println("OTAG:" + room.getId() + " ");
        System.out.println("Vaziyat:" + room.getVaziyat() + " ");
        System.out.println("Ghaymat:" + room.getGhaymat() + " ");
        System.out.println("NoeeOtagh: " + room.getNoeeOtagh() + " ");
        System.out.println("jana :" + room.getMehman() + " ");


        room.SabteMehman("ALi");
        System.out.print("-------- Welcom to Amrecan Hotle ------");
        System.out.println("OTAG:" + room.getId() + " ");
        System.out.println("Vaziyat:" + room.getVaziyat() + " ");
        System.out.println("Ghaymat:" + room.getGhaymat() + " ");
        System.out.println("NoeeOtagh: " + room.getNoeeOtagh() + " ");
        System.out.println("jana :" + room.getMehman() + " ");

    }
}
