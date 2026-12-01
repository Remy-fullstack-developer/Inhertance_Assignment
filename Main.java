/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Remyboi
 */
public class Main {

    public static void main(String[] args) {

        Room room = new Room("Radisson", "Remera-KIGALI", true);
        room.track();

        room.setAvailable(false);
        room.track();
    }
}
