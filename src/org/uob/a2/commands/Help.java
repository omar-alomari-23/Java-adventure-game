package org.uob.a2.commands;

import org.uob.a2.gameobjects.*;

/**
 * Represents the help command, providing the player with instructions or information
 * about various topics related to the game.
 * 
 * <p>
 * The help command displays information on how to play the game, including details about 
 * available commands, their syntax, and their purpose.
 * </p>
 */
public class Help extends Command {

    public Help(String topic)
    {
        this.commandType = CommandType.HELP;
        this.value = topic;

    }
    public String toString()
    {
        return commandType + " " + value;
    }

    @Override

    public String execute(GameState gameState){
        if (value != null)
        {
            if (value.equals("move"))
            {
                return "MOVE Command:" + '\n' + "Use the 'move' command to move the player in a specified direction. \n" +
                        "Examples: move north , move south, move east, move west";
            }

            else if (value.equals("look"))
            {
                return "LOOK Command:" + '\n' + "Use the 'look' command to display information about the current room.";
            }
            else if (value.equals("quit")) {
                return "QUIT Command:" + '\n' + "Use the 'quit' command to exit the game.";
            }
            else if (value.equals("get"))
            {
                return "GET Command:" + '\n' + "Use the 'get' command to pick up an item or equipment from the current room.";
            }
            else if (value.equals("drop"))
            {
                return "DROP Command:" + '\n' + "Use the 'drop' command to drop an item or equipment from your inventory.";
            }
            else if (value.equals("use"))
            {
                return "USE Command:" + '\n' + "Use the 'use' command to use an item in your inventory on its own, or on a feature or item.";
            }
            else if (value.equals("status"))
            {
                return "STATUS Command:" + '\n' + "Use the 'status' command to check your current status, or inventory; or get more information about a specific item or equipment in your inventory.";
            }
            else if (value.equals("combine"))
            {
                return "COMBINE  Command:" + '\n' + "Use the 'combine' command to combine two items into a new item or equipment.";
            }
            else if (value.equals("equip"))
            {
                return "EQUIP Command:" + '\n' + "Use the 'equip' command to equip an item from your inventory to use it.";
            }

            else
            {

                return "No help available for the topic: " + value;
            }
        }

        return "Welcome to the game!\n" +
                "- MOVE : move <exit name>: Move to a different location as defined by an exit’s name (e.g., ’move north’).\n" +
                "- LOOK: look <room|exit|features>|<item name>|<equipment name>|<feature name>: Look around the current room, at an exit, at a feature, or, at a specific item, equipment, or feature.\n" +
                "- GET : get <item name|equipment name>: Pick up an item or equipment from the current room (e.g., ’get key’).\n" +
                "- DROP: drop <item name|equipment name>: Drop an item or equipment from your inventory (e.g., ’drop key’).\n" +
                "- USE : use <equipment name> on <feature>: Use an item in your inventory on its own, or on a feature or item (e.g., ’use lamp’ or ’use key on chest’).\n" +
                "- STATUS : status <inventory|player|item name|equipment name|map|score>: Check your current status, or inventory; or get more information about a specific item or equipment in your inventory (e.g., ’status player’, ’status inventory’, ’status key’). Also able to display the map and your score.\n" +
                "- HELP : help <topic>: Display this help information or get help on a specific topic (e.g., ’help move’ or ’help’).\n" +
                "- COMBINE : combine <item1> and <item2>: Combine two items into a new item or equipment (e.g., ’combine stick and rock’ or ’combine egg and flour’).\n" +
                "- EQUIP : equip <equipment name>: Equip an item from your inventory to use it (e.g., 'equip sword').\n" +
                "- QUIT : quit: Exit the game.";
    }



}
