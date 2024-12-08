package org.uob.a2.utils;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;

import org.uob.a2.gameobjects.*;

/**
 * Utility class for parsing a game state from a file.
 *
 * <p>
 * This class reads a structured text file to create a {@code GameState} object,
 * including the player, map, rooms, items, equipment, features, and exits.
 * </p>
 */
public class  GameStateFileParser {

    public static GameState parse(String filePath) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(filePath));
        String line;
        Room lastRoom = null;

        GameState gameState = new GameState();
        while ((line = reader.readLine()) != null) {
            String[] types = line.split(":");
            String type = types[0].trim();
            if (types.length < 2) {
                continue;
            }
            String[] values = types[1].split(",");

            switch (type) {
                case "player":
                    gameState.setPlayer(new Player(values[0]));
                    break;
                case "map":
                    Map map = new Map();
                    gameState.setMap(map);
                    break;
                case "room":
                    boolean hidden = values[3].equals("true");
                    Room room = new Room(values[0], values[1], values[2], hidden);
                    gameState.getMap().addRoom(room);
                    lastRoom = room;
                    if (gameState.getMap().getCurrentRoom() == null) {
                        gameState.getMap().setCurrentRoom(values[0]);
                    }
                    break;
                case "item":
                    boolean hiddenItem = values[3].equals("true");
                    Item item = new Item(values[0], values[1], values[2], hiddenItem);
                    lastRoom.addItem(item);
                    break;
                case "equipment":
                    boolean hiddenEquipment = values[3].equals("true");
                    UseInformation useInformation = new UseInformation(false, values[4], values[5], values[6], values[7]);
                    Equipment equipment = new Equipment(values[0], values[1], values[2], hiddenEquipment, useInformation);
                    lastRoom.addEquipment(equipment);
                    break;
                case "container":
                    Container container = new Container(values[0], values[1], values[2], Boolean.parseBoolean(values[3]));
                    lastRoom.addFeature(container);
                    break;
                case "exit":
                    Exit exit = new Exit(values[0], values[1], values[2], values[3], Boolean.parseBoolean(values[4]));
                    lastRoom.addExit(exit);
                    break;
                case "feature":
                    boolean hiddenFeature = values[3].equals("true");
                    Feature feature = new Feature(values[0], values[1], values[2], hiddenFeature);
                    lastRoom.addFeature(feature);
                    break;
                default:
                    break;
            }
        }
        reader.close();
        return gameState;

    }


}
