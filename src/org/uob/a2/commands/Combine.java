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
//            item:d1,stick,A Stick,false
//            item:d2,rock,A Rock,false
//            item:d3,rope,A Rope,false
//            item:d4,coin,A Coin,false
//            item:d5,book,A Book,false


            gameState.getPlayer().removeItem(this.item1);
            gameState.getPlayer().removeItem(this.item2);
            String item1Name = item1.getName();
            String item2Name = item2.getName();
            String resultName = "";
            String resultDescription = "";

            if(item1Name.equals("stick") && item2Name.equals("rock")) {
                resultName = "axe";
                resultDescription = "An Axe";
            } else if(item1Name.equals("stick") && item2Name.equals("rope")) {
                resultName = "ladder";
                resultDescription = "A Ladder";
            } else if(item1Name.equals("stick") && item2Name.equals("coin")) {
                resultName = "sword";
                resultDescription = "A Sword";
            } else if(item1Name.equals("stick") && item2Name.equals("book")) {
                resultName = "wand";
                resultDescription = "A Wand";
            } else if(item1Name.equals("rock") && item2Name.equals("rope")) {
                resultName = "net";
                resultDescription = "A Net";
            } else if(item1Name.equals("rock") && item2Name.equals("coin")) {
                resultName = "hammer";
                resultDescription = "A Hammer";
            } else if(item1Name.equals("rock") && item2Name.equals("book")) {
                resultName = "shield";
                resultDescription = "A Shield";
            } else if(item1Name.equals("rope") && item2Name.equals("coin")) {
                resultName = "bag";
                resultDescription = "A Bag";
            } else if(item1Name.equals("rope") && item2Name.equals("book")) {
                resultName = "map";
                resultDescription = "A Map";
            } else if(item1Name.equals("coin") && item2Name.equals("book")) {
                resultName = "key";
                resultDescription = "A Key";
            } else {
                return "You cannot combine " + this.item1 + " and " + this.item2;
            }

            Equipment result = new Equipment(resultName, resultName, resultDescription, false, null);

//            Item result = new Item(item1.getId() + item2.getId(), item1.getName() + " and " + item2.getName(),
//                    "A new item created by combining " + item1.getName() + " and " + item2.getName(), false);

//            gameState.getPlayer().addItem(result);
            gameState.getMap().getCurrentRoom().addEquipment(result);
            gameState.getPlayer().setScore(gameState.getPlayer().getScore() + 10);
            return "You combined " + this.item1 + " and " + this.item2 + " so your score increased by 10 and you got a new equipment: " + resultName;
        }
    }
}
