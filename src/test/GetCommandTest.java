package test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Before;
import org.junit.Test;

import mazegame.HardCodedData;
import mazegame.LocalLanguage;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.control.commandcollection.GetCommand;
import mazegame.entity.FiniteInventory;
import mazegame.entity.Location;
import mazegame.entity.Player;
import mazegame.entity.itemcollection.Item;
import mazegame.entity.itemcollection.Weapon;

public class GetCommandTest {

    private GetCommand getCommand;
    private Player player;
    private FiniteInventory inventory;
    private HardCodedData gameData;

    @Before
    public void setUp() {
    	gameData = new HardCodedData();
        gameData.populateStrengthTable();
        gameData.populateAgilityTable();
        gameData.populateWeightLimitTable();
        
        Location battleLocation = new Location();
        

        // Create your actual Player object here.
        player = new Player();
        
        player.setCurrentLocation(battleLocation);
    	
        getCommand = new GetCommand();
        inventory = (FiniteInventory) player.getInventory();
    }

    @Test
    public void testGetWithNoItem() {

        ParsedInput input = new ParsedInput();

        CommandResponse response =
                getCommand.execute(input, player);

        assertEquals(
        		LocalLanguage.instance.call("noTarget"),
                response.getMessage()
        );
    }

    @Test
    public void testGetItemNotInScene() {

        ParsedInput input = new ParsedInput();
        input.getArguments().add("Sword");

        CommandResponse response =
                getCommand.execute(input, player);

        assertEquals(
        		LocalLanguage.instance.call("getFail"),
                response.getMessage()
        );
    }

    @Test
    public void testGetItemSuccessfully() {

        Item item = new Weapon("Sword", 0, 10, null, 0);

        // Put item in the scene
        player.getCurrentLocation()
              .getInventory()
              .addItem(item);

        ParsedInput input = new ParsedInput();
        input.getArguments().add("Sword");

        CommandResponse response =
                getCommand.execute(input, player);

        assertEquals(
        		String.format(LocalLanguage.instance.call("get"),
        				item.getLabel()
        				),
                response.getMessage()
        );

        // Item should be in player's inventory
        assertEquals(
                item,
                inventory.findItem("Sword")
        );

        // Item should no longer be in the scene
        assertNull(
                player.getCurrentLocation()
                       .getInventory()
                       .findItem("Sword")
        );
    }

    @Test
    public void testGetItemWhenOverencumbered() {

        // Create an item that is too heavy for the player
        Item item = new Weapon("Heavy Sword", 0, 10000, null, 0);

        // Put item in the scene
        player.getCurrentLocation()
              .getInventory()
              .addItem(item);

        ParsedInput input = new ParsedInput();
        input.getArguments().add("Heavy Sword");

        CommandResponse response =
                getCommand.execute(input, player);

        assertEquals(
        		LocalLanguage.instance.call("overWeight"),
                response.getMessage()
        );

        // Item should remain in the scene
        assertEquals(
                item,
                player.getCurrentLocation()
                       .getInventory()
                       .findItem("Heavy Sword")
        );

        // Item should NOT be in player's inventory
        assertNull(
                inventory.findItem("Heavy Sword")
        );
    }
}