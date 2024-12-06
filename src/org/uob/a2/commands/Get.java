package org.uob.a2.commands;

import org.uob.a2.gameobjects.*;

/**
 * Represents the get command, allowing the player to pick up an item from the current room and add it to their inventory.
 * 
 * <p>
 * This command checks if the specified item is present in the current room. If the item exists and the player
 * does not already have it, the item is added to the player's inventory and removed from the room. Otherwise,
 * an appropriate message is returned.
 * </p>
 */
public class Get extends Command {
    public Get(String item)
    {
        this.commandType = CommandType.GET;
        this.value = item;
    }
    public String toString()
    {
        return commandType + " " + value;
    }
    public String execute(GameState gameState)
    {
        Room currentRoom = gameState.getMap().getCurrentRoom();
        Item item = currentRoom.getItemByName(value);
        Player player = gameState.getPlayer();
        if (item!= null && !player.hasItem(value))
        {
            player.addItem(item);
            currentRoom.removeItem(item);
            return "You pick up: " + item.getName();
        }
        else if (item != null && player.hasItem(value))
        {
            return "You already have " + item.getName();
        }
        else if (currentRoom.getEquipmentByName(value) != null && !player.hasEquipment(value))
        {
            Equipment equipment = currentRoom.getEquipmentByName(value);
            player.addEquipment(equipment);
            currentRoom.removeEquipment(equipment);
            return "You pick up: " + equipment.getName();
        }
        else
        {
            return "No " + value + " to get.";

        }


    }


}
