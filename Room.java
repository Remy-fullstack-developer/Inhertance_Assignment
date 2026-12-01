/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Remyboi
 */
public class Room extends Hotel {

    // extra attribute for the sub-class
    private boolean isAvailable;

    // default constructor
    public Room() {
        super();
    }

    // parameterized constructor
    public Room(String name, String location, boolean isAvailable) {
        super(name, location);
        this.isAvailable = isAvailable;
    }

    // getter and setter
    public boolean isAvailable() {
        return this.isAvailable;
    }

    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    // overrides Hotel.track()
 
    public void track() {
        if (this.isAvailable) {
            System.out.println(getName() + " in " + getLocation() + " is available here");
        } 
    }
}
