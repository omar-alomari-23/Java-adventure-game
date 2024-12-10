package org.uob.a2.commands;

import org.uob.a2.gameobjects.*;

/**
 * Represents the look command, allowing the player to examine various elements of the game world.
 *
 * <p>
 * The look command can provide details about the current room, its exits, features, or specific items and equipment.
 * Hidden objects are not included in the output unless explicitly revealed.
 * </p>
 */
public class Look extends Command {

    public Look(String target) {
        this.commandType = CommandType.LOOK;
        this.value = target;
    }

    public String toString() {
        return commandType + " " + value;
    }

    public String execute(GameState gameState) {
        if (value == null ){
            return "You must specify what you want to look at." + "\n" + "You can look at the room, features, exits, or specific items and equipment.";
        }
        else if (value.equals("item")){
            String ans = "Item you see: ";
            ans += "\n";
            for (Item i : gameState.getMap().getCurrentRoom().getItems()) {
//                if (!i.getHidden())
                    ans +="Name: " + i.getName() +"\n";
                    ans += "Description: " +i.getDescription() + ", \n\n";
            }
            if(gameState.getMap().getCurrentRoom().getItems().isEmpty())
                ans+="No items in the room \n";
            return ans;
        }
        else if (value.equals("equipment")) {
            String ans = "Equipment you see: ";
            ans += "\n";
            for (Equipment e : gameState.getMap().getCurrentRoom().getEquipments()) {
//                if (!e.getHidden()) {
                    ans += "Name: " + e.getName() + "\n";
                    ans += "Description: " + e.getDescription() + ", \n\n";
//                }
            }
            if(gameState.getMap().getCurrentRoom().getEquipments().isEmpty())
                ans+="No equipment in the room\n";
            return ans;
        }
       else if (value.equals("room")) {
            Room currentRoom = gameState.getMap().getCurrentRoom();
            String ans = "Room Name: " + currentRoom.getName() + "\n";
            ans += "Room Description: " +currentRoom.getDescription() + "\n";

            ans+="Items: \n";
            for (Item i : currentRoom.getItems()) {
//                if (!i.getHidden())
                    ans += i.getDescription()+"\n";
            }
            if(currentRoom.getItems().isEmpty())
                ans+="No items in the room \n";
            for (Equipment e : currentRoom.getEquipments()) {
//                if (!e.getHidden())
                    ans +=  e.getDescription()+"\n";
            }
            if(currentRoom.getEquipments().isEmpty())
                ans+="No equipment in the room \n";




            return ans;

        } else if (value.equals("features")) {
            String ans = "Features you also  see: ";
            ans += "\n";
            for (Feature f : gameState.getMap().getCurrentRoom().getFeatures()) {
//                if (!f.getHidden()) {
                    ans += "Name: " + f.getName() + "\n";
                    ans += "Description: " + f.getDescription() + " \n";
//                }
            }
            if(gameState.getMap().getCurrentRoom().getFeatures().isEmpty())
                ans+="No features in the romm";

            return ans;


        } else if (value.equals("exits")) {
            String ans = "The available exits  are:";
            ans += "\n";
            for (Exit e : gameState.getMap().getCurrentRoom().getExits()) {

                    ans += e.getDescription() + ", ";
            }
            return ans;
        } else if (gameState.getMap().getCurrentRoom().getItemByName(value) != null) {
            if (gameState.getMap().getCurrentRoom().getItemByName(value).getHidden())
                return "";
            else
                return gameState.getMap().getCurrentRoom().getItemByName(value).getDescription();


        }

        System.out.println(value + " is wrong value");
        return "";
    }
}
