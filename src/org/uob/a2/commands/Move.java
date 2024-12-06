package org.uob.a2.commands;

import org.uob.a2.gameobjects.*;

/**
 * Represents the move command, allowing the player to navigate to a different room in the game world.
 * 
 * <p>
 * The move command checks if the specified direction corresponds to an available exit in the current room.
 * If a matching exit is found, the player's location is updated to the connected room.
 * </p>
 */
public class Move extends Command {
    public Move(String direction)
    {
        this.commandType = CommandType.MOVE;
        this.value = direction;
    }
    public String toString()
    {
        return commandType + " " + value;
    }
    public String execute(GameState gameState)
    {
        Room currentRoom = gameState.getMap().getCurrentRoom();
        Exit exit = currentRoom.getExitByName(value);
        if (exit == null) {
            return "No exit found in that direction.";
        }

        System.out.println("Your score will be decreased by 1");
        gameState.getPlayer().setScore(gameState.getPlayer().getScore() - 1);
        gameState.getMap().setCurrentRoom(exit.getNextRoom());
        System.out.println("Your New Current Room is: "+gameState.getMap().getCurrentRoom().getName());
        return "Moving towards " + value+"\n";
    }


}
