package org.uob.a2.gameobjects;

import java.util.ArrayList;
import java.util.HashMap;
import java.io.*;
import java.nio.file.*;

import org.uob.a2.utils.*;

/**
 * Represents the game map, which consists of a collection of rooms and the current room the player is in.
 * 
 * <p>
 * The map allows for navigation between rooms, adding new rooms, and managing the current room context.
 * </p>
 */
public class Map {
    ArrayList<Room> rooms;
    Room currentRoom;

    public Map() {
        this.rooms = new ArrayList<>();
        this.currentRoom = null;
    }
    public Room getCurrentRoom()
    {
        return currentRoom;
    }
    public void addRoom(Room room)
    {
        rooms.add(room);
    }
    public void setCurrentRoom(String roomId)
    {
        for (Room r : rooms) {
            if (r.getId().equals(roomId)) {
                currentRoom = r;
                return;
            }
        }
    }

    /**
     * Returns a string representation of the map, including all rooms.
     *
     * @return a string describing the map and its rooms
     */
    @Override
    public String toString() {
        StringBuilder out = new StringBuilder("Map:\n");
        for (Room r : this.rooms) {
            out.append(r.toString()).append("\n");
        }
        return out.toString();
    }
    public String displayMap()
    {
        StringBuilder out = new StringBuilder("Map:\n");
        out.append("Current Room: ").append(currentRoom.getName()).append("\n");
        for (Room r : this.rooms) {
            out.append(r.displayRoom()).append("\n");
        }
        return out.toString();
    }
}

