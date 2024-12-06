package org.uob.a2.commands;

import org.uob.a2.gameobjects.*;

/**
 * Represents the use command, allowing the player to use equipment on a specific target in the game.
 * 
 * <p>
 * The use command checks if the player has the specified equipment and whether it can interact with
 * the target. The target can be a feature, item, or the current room, depending on the game context.
 * </p>
 */
public class Use extends Command {
    String target;
    String preposition;
    public Use(String equipmentName, String target)
    {
        this.commandType = CommandType.USE;
        this.value = equipmentName;
        this.target = target;
    }
    public void setPreposition(String preposition) {
        this.preposition = preposition;
    }
    public String toString()
    {
        return commandType + " " + value + " "+preposition+" " + target;
    }

    public String execute(GameState gameState) {
        Equipment equipment = gameState.getPlayer().getEquipment(value);
        Feature feature = gameState.getMap().getCurrentRoom().getFeatureByName(target);
//        System.out.println("feature is " + feature);
//        System.out.println("equipment is " + equipment);
        if (equipment != null) {
            if (equipment.getUseInformation().isUsed()) {
                return "You have already used " + equipment.getName();
            }
            if (feature != null) {
                equipment.getUseInformation().setUsed(true);
                System.out.println("Your score will be increased by 5");
                gameState.getPlayer().setScore(gameState.getPlayer().getScore() + 5);
                return equipment.getUseInformation().getMessage();

            }
            if (feature == null) {
                return "Invalid use target";
            }


        }
        return "You do not have " + value;
    }


}
