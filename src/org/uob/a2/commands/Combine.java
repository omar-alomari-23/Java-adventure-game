package org.uob.a2.commands;

import org.uob.a2.gameobjects.Equipment;
import org.uob.a2.gameobjects.GameState;
import org.uob.a2.gameobjects.Item;

public class Combine extends Command {
    String item1;
    String item2;

    public Combine(String item1, String item2) {
        this.commandType = CommandType.COMBINE;
        this.item1 = item1;
        this.item2 = item2;
    }

    public String toString() {
        return commandType + " " + item1 + " " + item2;
    }

    public String execute(GameState gameState) {
        Item item1 = gameState.getPlayer().getItem(this.item1);
        Item item2 = gameState.getPlayer().getItem(this.item2);
        if (item1 == null)
            return "You do not have " + this.item1 + " in your inventory.";
        else if (item2 == null)
            return "You do not have " + this.item2 + " in your inventory.";
        else {
            // Normalize the order of items
            String item1Name = item1.getName();
            String item2Name = item2.getName();

            if (item1Name.compareTo(item2Name) > 0) {
                // Swap to ensure alphabetical order
                String temp = item1Name;
                item1Name = item2Name;
                item2Name = temp;
            }

            String resultName = "";
            String resultDescription = "";

            if(item1Name.equals("rock") && item2Name.equals("stick")) {
                resultName = "axe";
                resultDescription = "An Axe";
            } else if(item1Name.equals("stick") && item2Name.equals("rope")) {
                resultName = "ladder";
                resultDescription = "A Ladder";
            } else if(item1Name.equals("coin") && item2Name.equals("stick")) {
                resultName = "sword";
                resultDescription = "A Sword";
            } else if(item1Name.equals("book") && item2Name.equals("stick")) {
                resultName = "wand";
                resultDescription = "A Wand";
            } else if(item1Name.equals("rock") && item2Name.equals("rope")) {
                resultName = "net";
                resultDescription = "A Net";
            } else if(item1Name.equals("coin") && item2Name.equals("rock")) {
                resultName = "hammer";
                resultDescription = "A Hammer";
            } else if(item1Name.equals("book") && item2Name.equals("rock")) {
                resultName = "shield";
                resultDescription = "A Shield";
            } else if(item1Name.equals("coin") && item2Name.equals("rope")) {
                resultName = "bag";
                resultDescription = "A Bag";
            } else if(item1Name.equals("book") && item2Name.equals("rope")) {
                resultName = "map";
                resultDescription = "A Map";
            } else if(item1Name.equals("book") && item2Name.equals("coin")) {
                resultName = "key";
                resultDescription = "A Key";
            } else {
                return "You cannot combine " + this.item1 + " and " + this.item2;
            }

            Equipment result = new Equipment(resultName, resultName, resultDescription, false, null);
            gameState.getPlayer().addEquipment(result);
            gameState.getPlayer().removeItem(this.item1);
            gameState.getPlayer().removeItem(this.item2);
            gameState.getPlayer().setScore(gameState.getPlayer().getScore() + 10);

            return "You combined " + this.item1 + " and " + this.item2 +
                    " so your score increased by 10 and you got a new equipment: " + resultName;
        }
    }
}