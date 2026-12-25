# Lumenfall

A short command-line maze adventure with exploration, inventory management, merchants, turn-based combat, and party-based NPC interactions. Navigate a connected network of locations, discover items and shops, prepare for encounters, and make your way towards the boss encounter.

## Gameplay

The maze is made up of connected locations. The exits available in a location determine where the player can travel. The layout is not necessarily bidirectional: some routes may be one-way, so reaching a destination can require exploring alternate paths or looping through the maze.

The game is designed around progression through the maze, with the end serving as the final boss encounter location.

## Features

- **Explore the maze:** inspect the current location, check exits, and move between connected locations.
- **Manage inventory:** collect, inspect, drop, equip, unequip, buy, sell, and use items.
- **Trade with merchants:** purchase available stock and sell eligible inventory items.
- **Fight hostile NPCs:** attack, defend, or flee from combat.
- **Use equipment:** equipped weapons affect attack damage; equipped shields improve defence.
- **Use consumables:** healing items restore a random amount of health, while other usable items perform their own effects.
- **Build a party:** invite eligible non-hostile NPCs to join, dismiss party members, and talk to NPCs.

## Commands

The game accepts natural-language-style command input through its parser. The available actions include:

| Command / action | Description |
|---|---|
| `Look` | Describe the current location, or inspect a relevant exit or item. |
| `Move` | Travel through an available exit in the specified direction. |
| `Quit` | End the game cleanly. |
| `List Items` | List inventory items, or inspect a particular item. |
| `Get Item` | Pick up an item in the current location. |
| `Drop Item` | Drop an item from the inventory into the current location. |
| `Equip Item` | Equip an item from the inventory when it can be equipped. |
| `Unequip Item` | Remove an equipped item. |
| `Purchase Item` | Buy an item offered by the current merchant. |
| `Sell Item` | Sell an eligible item from the inventory to the current merchant. |
| `Get Maze Status` | Show explored-location and discovered-shop progress. |
| `Attack` | Attack a hostile target in the current combat. |
| `Defend` | Enter a defensive state until the next player turn. |
| `Flee` | Leave the current combat and return to the starting location. |
| `Use Item` | Use a consumable or another usable inventory item. |
| `Join Party` | Invite an eligible NPC in the current location to join the party. |
| `Leave Party` | Dismiss an NPC from the party to the current location. |
| `Talk to` | Request dialogue from an NPC in the current location or party. |
| `Help` | Display commands available in the current game state. |

Commands that act on a direction, item, or character require the relevant argument. Use `Help` in-game for the command options available in the current state. The exact input phrasing is handled by the game's parser.

## Gameplay mechanics

### Exploration

- Looking without an argument describes the current location.
- Looking in a direction can return the description of the connected location.
- Movement requires a valid exit from the current location.
- Locations and shops contribute to the exploration status.

### Inventory and trading

The player has a maximum carrying capacity. Picking up or purchasing an item is prevented if it would exceed that capacity.

Items can be moved between the location and the player's inventory. Equippable items can change character attributes while equipped. Merchants only trade items that they offer for sale or accept for purchase.

### Combat

The player can attack, defend, or flee while in combat.

- Attacks use the equipped weapon and relevant player attributes. If no weapon is equipped, the player's base attack value is used.
- Defending activates a defensive state until the player's next turn. An equipped shield adds its defensive modifier; without a shield, the player's base defensive state is used.
- Fleeing ends the current combat, returns the player to the starting location, and reduces their current currency by **10%**.

### Healing and usable items

Healing items restore health by rolling **2d6**. Health cannot exceed the player's maximum health, and a healing item is consumed when used successfully. Healing is unavailable when the player is already at full health. Other usable items execute their own item-specific effect.

### Party and NPCs

Eligible non-hostile NPCs in the current location can join the player's party. Party members can be dismissed back to the current location. NPCs can also provide dialogue from their saved speech collections. Hostile NPCs cannot be recruited.

### NPC combat decisions

NPCs use a probability-based algorithm to choose between attacking and defending. The starting probabilities are:

- **60%** chance to attack
- **40%** chance to defend

The probabilities are adjusted according to the combat situation:

- If the NPC has less than **30%** of its maximum health remaining, it becomes more likely to defend.
- If its opponent has less than **30%** of their maximum health remaining, it becomes more likely to attack.
- If expected incoming damage is greater than **25%** of the NPC's current health, it becomes more likely to defend.

The same decision algorithm is used by all NPCs.

## Project structure
| Component | Responsibility |
|---|---|
| `MazeGame` | Application entry point. |
| `DungeonMaster` | Coordinates game setup, player turns, and the main game loop. |
| `Player` / `Character` | Represent the player and character attributes. |
| `Location` / `Exit` | Represent maze locations and the connections between them. |
| `IMazeClient` | Interface for receiving player input and displaying messages. |
| `IMazeData` | Interface for supplying the starting location and welcome message. |
| `SimpleConsoleClient` | Console implementation of the client interface. |
| `HardCodedData` | Creates and supplies the predefined game world. |
| `Parser` / `ParsedInput` | Parse player input into a command and its arguments. |
| `CommandHandler` / `Command` | Set up, select, and execute game commands. |
| `CommandResponse` | Carries command output and indicates whether the game has finished. |

The client and world-data interfaces keep console interaction and game data separate from the central game controller.

## Running the game
The Game is Available in the Repository as `LumenFall.Exe`, and can be downloaded to play in the Console.

## Possible future improvements

- Give party members distinct roles instead of having every ally focus on dealing damage.
- Scale the number of hostile NPCs in an encounter according to the size of the player's party.
- Continue balancing NPC statistics and encounters to maintain challenge as the player progresses.
- Improve Storytelling, instead of having it be a blank canvas.
