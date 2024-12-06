package org.uob.a2;

import java.util.Scanner;

import org.uob.a2.commands.*;
import org.uob.a2.gameobjects.*;
import org.uob.a2.parser.*;
import org.uob.a2.utils.*;

/**
 * Main class for the game application. Handles game setup, input parsing, and game execution.
 * 
 * <p>
 * This class initializes the game state, reads user input, processes commands, and maintains the game loop.
 * </p>
 */
public class Game {
    public static void main(String[] args) {
        GameState gameState = null;
        try {
            gameState = GameStateFileParser.parse("src/org/uob/a2/game.txt");


            System.out.println("Loading game...\n");
            System.out.println("Game loaded successfully.\n");

        } catch (Exception e) {
            System.out.println("Error while reading game state file: " );
            e.printStackTrace();
        }

        Scanner scanner = new Scanner(System.in);
        Tokeniser tokeniser = new Tokeniser();
        Parser parser = new Parser();

        System.out.println("Welcome to the game!");
        System.out.println("Type 'help' for a list of commands.");

        while (true) {
            System.out.println("please enter a command:");

            String input = scanner.nextLine();
            tokeniser.tokenise(input);
            try {
                Command command = parser.parse(tokeniser.getTokens());
                System.out.println(command.execute(gameState));
                if (command.getCommandType() == CommandType.QUIT) {
                    break;
                }
            } catch (CommandErrorException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }


    }

}
