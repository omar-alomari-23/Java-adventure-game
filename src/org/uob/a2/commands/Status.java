package org.uob.a2.commands;

import org.uob.a2.gameobjects.*;

/**
 * Represents the status command, allowing the player to retrieve information
 * about their inventory, specific items, or their overall status.
 *
 * <p>
 * The status command can display a list of items in the player's inventory,
 * provide details about a specific item, or show the player's general status.
 * </p>
 */
public class Status extends Command {
    public Status(String topic) {
        this.commandType = CommandType.STATUS;
        this.value = topic;
    }

    public String toString() {
        return commandType + " " + value;
    }

    public String execute(GameState gameState) {
        if (value == null)
            return "You must specify what you want to check." + "\n" + "You can check your inventory, equipment, map or score.";
        if (value.equals("inventory")) {
            String ans = "Your inventory items contains:\n";
            for (Item item : gameState.getPlayer().getInventory()) {
                ans += item.getName() + "\n";
            }
            ans += "Your equipment contains:\n";
            for (Equipment equipment : gameState.getPlayer().getEquipment()) {
                ans += equipment.getName() + "\n";
            }
            return ans;
        } else if (value.equals("map")) {
            return gameState.getMap().displayMap();
        } else if (value.equals("score")) {
            return "Your score is: " + gameState.getPlayer().getScore();

        } else if (value.equals("player")) {
            return gameState.getPlayer().toString();
        }
        else {
            Item item = gameState.getPlayer().getItem(value);
            Equipment equipment = gameState.getPlayer().getEquipment(value);
            if (item != null) {
                return "Item " +item.getName()+" is in your inventory "+ "\n"+item.getDescription();
            } else if (equipment != null) {
                return "Equipment " +equipment.getName()+" is in your inventory "+ "\n"+equipment.getDescription();
            } else {
                System.out.println("this is not in your inventory");
                return "";
            }
        }

    }
}
