package codilityUtils.oops;

import java.util.ArrayList;
import java.util.List;

public class House {

    List<Room> rooms;

    House () {
        rooms = new ArrayList<Room>();
        rooms.add(new Room("Living Room", 1));
        rooms.add(new Room("Bedroom", 2));
    }

    public static void main(String[] args) {
        House h = new House();
        for (Room r : h.rooms) {
            System.out.println("Room Name: " + r.roomName + ", Room Number: " + r.roomNumber);
        }

    }

}
