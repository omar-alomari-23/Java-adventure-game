package org.uob.a2.parser;

import java.util.ArrayList;

import org.uob.a2.commands.*;

/**
 * The {@code Parser} class processes a list of tokens and converts them into {@code Command} objects
 * that can be executed by the game.
 * 
 * <p>
 * The parser identifies the type of command from the tokens and creates the appropriate command object.
 * If the command is invalid or incomplete, a {@code CommandErrorException} is thrown.
 * </p>
 */
public class Parser {

    public Command parse(ArrayList<Token> tokens ) throws CommandErrorException{
        if (tokens.size() == 0) {
            throw new CommandErrorException("No tokens provided");
        }
        //check the first token and create the appropriate command object
        switch (tokens.get(0).getTokenType()) {
            case MOVE:
                if (tokens.size() < 2) {
                    throw new CommandErrorException("Incomplete MOVE command");
                }
                return new Move(tokens.get(1).getValue());
            case GET:
                if (tokens.size() < 2) {
                    throw new CommandErrorException("Incomplete GET command");
                }
                return new Get(tokens.get(1).getValue());
            case EQUIP:
                if (tokens.size() < 2) {
                    throw new CommandErrorException("Incomplete EQUIP command");
                }
                return new Equip(tokens.get(1).getValue());
            case USE:
                if (tokens.size() < 4) {
                    throw new CommandErrorException("Incomplete USE command");
                }

                Use command =  new Use(tokens.get(1).getValue() , tokens.get(3).getValue());
                command.setPreposition(tokens.get(2).getValue());
                return command;
            case DROP:
                if (tokens.size() < 2) {
                    throw new CommandErrorException("Incomplete DROP command");
                }
                return new Drop(tokens.get(1).getValue());
            case LOOK:
                if (tokens.size() < 2) {
                    throw new CommandErrorException("Incomplete LOOK command");
                }
                return new Look(tokens.get(1).getValue());
            case STATUS:
                if (tokens.size() < 2) {
                    throw new CommandErrorException("Incomplete STATUS command");
                }
                return new Status(tokens.get(1).getValue());
            case HELP:
                if (tokens.size() < 2) {
                    return new Help(null);
                }
                return new Help(tokens.get(1).getValue());
            case COMBINE:
                if (tokens.size() < 4) {
                    throw new CommandErrorException("Incomplete COMBINE command");
                }
                if (!tokens.get(2).getValue().equals("and"))
                {
                    throw new CommandErrorException("Invalid command : Items should be combined as follows: combine <item1> and <item2>");
                }
                Combine combine = new Combine(tokens.get(1).getValue(), tokens.get(3).getValue());
                return combine;
            case QUIT:
                if (tokens.size() < 1) {
                    throw new CommandErrorException("Incomplete QUIT command");
                }
                return new Quit();
            default:
                throw new CommandErrorException("Invalid command");
        }


    }



 
}