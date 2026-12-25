package test;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

import mazegame.HardCodedData;
import mazegame.LocalLanguage;
import mazegame.boundary.IMazeData;
import mazegame.control.CombatState;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.control.commandcollection.FleeCommand;
import mazegame.entity.Location;
import mazegame.entity.Player;

public class FleeCommandTest {

    private FleeCommand fleeCommand;
    private Player player;
    private ParsedInput userInput;
    private HardCodedData gameData;
    private Location battleLocation;
    private Location spawnLocation;

    @Before
    public void setUp() {
    	
    	gameData = new HardCodedData();
        gameData.populateStrengthTable();
        gameData.populateAgilityTable();
        gameData.populateWeightLimitTable();
        
        battleLocation = new Location();
        spawnLocation = new Location();
        
        gameData.setStartingLocation(spawnLocation);

        // Create your actual Player object here.
        player = new Player();
        player.setSpawn(spawnLocation);
        player.setCurrentLocation(battleLocation);
        
        
      
        // Create your actual ParsedInput object here.
        userInput = new ParsedInput();
        
        fleeCommand = new FleeCommand();
    }

    @Test
    public void testFleeWhenNotInCombat() {

        // Player is not in combat
        player.setActiveState(null);

        CommandResponse response =
                fleeCommand.execute(userInput, player);

        assertEquals(
        		LocalLanguage.instance.call("notCombat"),
                response.getMessage()
        );
    }

    @Test
    public void testFleeWhenNotEnoughMoney() {

        // Put player into combat
        CombatState combatState = new CombatState();
        player.setActiveState(combatState);

        // Make sure player has less than $10
        player.getInventory().setMoney(0);

        CommandResponse response =
                fleeCommand.execute(userInput, player);

        assertEquals(
        		LocalLanguage.instance.call("cantFlee"),
                response.getMessage()
        );
    }

    @Test
    public void testFleeSuccessfully() {

        // Put player into combat
        CombatState combatState = new CombatState();
        player.setActiveState(combatState);

        // Give player enough money
        player.getInventory().setMoney(10);

        CommandResponse response =
                fleeCommand.execute(userInput, player);

        assertEquals(
        		LocalLanguage.instance.call("canFlee"),
                response.getMessage()
        );

        // Verify the player returned to their spawn
        assertEquals(
                player.getSpawn(),
                player.getCurrentLocation()
        );
    }
}
