# Java Text Adventure Game

A console-based text adventure game written in Java. The player explores rooms, collects items, uses equipment, opens containers, checks status, and navigates through a map loaded from a game data file.

This project was originally created as an object-oriented programming assignment and includes the game engine, parser, command system, game objects, unit tests, and generated Java documentation.

## Features

- Text-based command parser
- Room-based map navigation
- Items, equipment, containers, exits, and features
- Inventory and player status commands
- Item interaction through `use`, `equip`, `drop`, `get`, and `combine`
- Game world loaded from `src/org/uob/a2/game.txt`
- JUnit test suite included
- Generated JavaDoc documentation in `docs/`

## Requirements

- Java JDK 17 or newer recommended
- A terminal or command prompt

## How to Run

From the project root, run:

```sh
sh run.sh
```

This compiles the source files into the `out/` directory and starts the game with:

```sh
java -cp out org.uob.a2.Game
```

When the game starts, type commands into the terminal. Use:

```text
help
```

to see the available commands.

## Game Commands

| Command | Example | Description |
| --- | --- | --- |
| `help` | `help` | Show the full command list. |
| `help <topic>` | `help move` | Show help for a specific command. |
| `look <target>` | `look room` | Inspect the room, exits, features, items, or equipment. |
| `move <direction>` | `move north` | Move through an available exit. |
| `get <item>` | `get key` | Pick up an item or equipment from the current room. |
| `drop <item>` | `drop key` | Drop an item or equipment from your inventory. |
| `use <item> on <target>` | `use key on chest` | Use equipment on a feature, item, or container. |
| `equip <item>` | `equip sword` | Equip an item from your inventory. |
| `combine <item1> and <item2>` | `combine stick and rock` | Combine two items. |
| `status <target>` | `status inventory` | Check player status, inventory, map, score, or item information. |
| `quit` | `quit` | Exit the game. |

## Running Tests

The project includes JUnit tests under `test/`.

Run:

```sh
sh test.sh
```

The test script compiles the source and test files, then runs the JUnit console launcher from the `lib/` directory.

## Project Structure

```text
.
├── src/org/uob/a2/          # Main game source code
├── src/org/uob/a2/commands/ # Command classes such as Move, Look, Get, Use, and Quit
├── src/org/uob/a2/gameobjects/ # Room, Item, Player, Map, Equipment, and related classes
├── src/org/uob/a2/parser/   # Tokeniser and parser
├── src/org/uob/a2/utils/    # Game state file parser
├── test/                    # Unit tests
├── lib/                     # JUnit and Hamcrest libraries
├── docs/                    # Generated JavaDoc documentation
├── run.sh                   # Compile and run the game
└── test.sh                  # Compile and run the tests
```

## Game Data

The game world is currently loaded from:

```text
src/org/uob/a2/game.txt
```

This file defines the player, map, rooms, exits, items, equipment, and containers used by the game.

## Author

**Omar Alomari** — MEng Computer Software Engineering, University of Birmingham Dubai  
[LinkedIn](https://www.linkedin.com/in/omar-alomari-2b76a5414/)
