package org.uob.a2;

import java.util.Scanner;

import org.uob.a2.commands.*;
import org.uob.a2.gameobjects.*;
import org.uob.a2.parser.*;
import org.uob.a2.utils.*;

/**
 * Main class for the game application.
 * 
 * <p>
 * This class initializes the game state, sets up input handling,
 * processes user commands, and maintains the main game loop.
 * </p>
 */
public class Game {
    public static void main(String[] args) {
        GameState gameState = null;

        try {
            // Load the initial game state from the provided game file
            gameState = GameStateFileParser.parse("src/org/uob/a2/game.txt");

            System.out.println("Loading game...\n");
            System.out.println("Game loaded successfully.\n");
        } catch (Exception e) {
            // Handle errors during game state initialization
            System.out.println("Error while reading game state file: ");
            e.printStackTrace();
        }

        // Initialize input handling and parsing tools
        Scanner scanner = new Scanner(System.in);
        Tokeniser tokeniser = new Tokeniser();
        Parser parser = new Parser();

        // Display welcome message and instructions
        System.out.println("Welcome to the game!");
        System.out.println("Type 'help' for a list of commands.");

        // Main game loop: runs until the player chooses to quit
        while (true) {
            System.out.println("Please enter a command:");
            String input = scanner.nextLine();
            // Trim, split and lowercase
            // Tokenize the input into smaller meaningful parts for parsing
            tokeniser.tokenise(input);

            try {
                // Parse the tokens into a Command object
                Command command = parser.parse(tokeniser.getTokens());

                // Handling for the look room command
                if (command.getCommandType() == CommandType.LOOK) {
                    // Fetch and display the current room content
                    Room currentRoom = gameState.getMap().getCurrentRoom();
                    printRoomContents(currentRoom);
                } else {
                    // Execute other commands and display the result
                    System.out.println(command.execute(gameState));
                }

                // Exit the game loop if the command is 'QUIT'
                if (command.getCommandType() == CommandType.QUIT) {
                    break;
                }
            } catch (CommandErrorException e) {
                // Display an error message for invalid commands
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

     // Prints the contents of the current room in a formatted way.
     
    public static void printRoomContents(Room room) {
        System.out.println(room.getFormattedContents());
    }
}

