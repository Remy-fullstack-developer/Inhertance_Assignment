/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */



public class Hotel {

    // attributes
    private String name;
    private String location;

    // default constructor
    public Hotel() {
    }

    // parameterized constructor
    public Hotel(String name, String location) {
        this.name = name;
        this.location = location;
    }

    // getters
    public String getName() {
        return this.name;
    }

    public String getLocation() {
        return this.location;
    }

    // setters
    public void setName(String name) {
        this.name = name;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    // method
    public void track() {
        System.out.println(this.name + " in " + this.location + " is available here");
    }
}