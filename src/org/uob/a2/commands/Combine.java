package org.uob.a2.commands;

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
            gameState.getPlayer().removeItem(this.item1);
            gameState.getPlayer().removeItem(this.item2);
            Item result = new Item(item1.getId() + item2.getId(), item1.getName() + " and " + item2.getName(),
                    "A new item created by combining " + item1.getName() + " and " + item2.getName(), false);

            gameState.getPlayer().addItem(result);

            System.out.println("You combined " + this.item1 + " and " + this.item2 + " so your score increased by 10");
            gameState.getPlayer().setScore(gameState.getPlayer().getScore() + 10);
            return "You combined " + this.item1 + " and " + this.item2 + " to get a new item named " + result.getName();
        }
    }
}
