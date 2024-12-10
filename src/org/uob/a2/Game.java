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
            //read all the game data from the file
            gameState = GameStateFileParser.parse("src/org/uob/a2/game.txt");

            System.out.println("Loading game...\n");
            System.out.println("Game loaded successfully.\n");

        } catch (Exception e) {
            System.out.println("Error while reading game state file: " );
            e.printStackTrace();
        }

        //initialize the scanner, tokeniser, and parser
        Scanner scanner = new Scanner(System.in);
        Tokeniser tokeniser = new Tokeniser();
        Parser parser = new Parser();

        System.out.println("Welcome to the game!");
        System.out.println("Type 'help' for a list of commands.");

        //loop to keep the game running till the user quits
        while (true) {
            System.out.println("please enter a command:");
            //take input from the user
            String input = scanner.nextLine();
            //split and trim and convert to lower case
            //convert all words in the command into Token objects and put them in array in tokeniser
            tokeniser.tokenise(input);
            try {
                //parse the tokens into a command object
                Command command = parser.parse(tokeniser.getTokens());
                System.out.println(command.execute(gameState));
                //if the command is QUIT, exit the game loop
                if (command.getCommandType() == CommandType.QUIT) {
                    break;
                }
            } catch (CommandErrorException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }


    }

}
