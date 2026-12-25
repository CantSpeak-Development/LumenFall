package test;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

import mazegame.HardCodedData;
import mazegame.LocalLanguage;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.control.commandcollection.DropCommand;
import mazegame.entity.FiniteInventory;
import mazegame.entity.Location;
import mazegame.entity.Player;
import mazegame.entity.itemcollection.Item;
import mazegame.entity.itemcollection.Weapon;

public class DropCommandTest {

    private DropCommand dropCommand;
    private Player player;
    private Location battleLocation;
    private HardCodedData gameData;

    @Before
    public void setUp() {
    	gameData = new HardCodedData();
        gameData.populateStrengthTable();
        gameData.populateAgilityTable();
        gameData.populateWeightLimitTable();
        
        battleLocation = new Location();
        

        // Create your actual Player object here.
        player = new Player();
        
        player.setCurrentLocation(battleLocation);
    	
        dropCommand = new DropCommand();
    }

    @Test
    public void testDropWithNoItem() {

        ParsedInput input = new ParsedInput();

        CommandResponse response =
                dropCommand.execute(input, player);

        assertEquals(
        		LocalLanguage.instance.call("noTarget"),
                response.getMessage()
        );
    }

    @Test
    public void testDropItemNotInInventory() {

        ParsedInput input = new ParsedInput();
        input.getArguments().add("Sword");

        CommandResponse response =
                dropCommand.execute(input, player);

        assertEquals(
        		LocalLanguage.instance.call("cantDrop"),
                response.getMessage()
        );
    }

    @Test
    public void testDropItemSuccessfully() {

        Item item = new Weapon("Sword", 10, 0, null, 0);

        // Add item to player's inventory
        FiniteInventory inventory =
                (FiniteInventory) player.getInventory();

        inventory.addItem(item);

        ParsedInput input = new ParsedInput();
        input.getArguments().add("Sword");

        CommandResponse response =
                dropCommand.execute(input, player);

        assertEquals(
        		String.format(LocalLanguage.instance.call("dropItem"),
        				item.getLabel()
        				),
                response.getMessage()
        );

        // Item should now be in the scene
        assertEquals(
                item,
                player.getCurrentLocation()
                       .getInventory()
                       .findItem("Sword")
        );

        // Item should no longer be in player's inventory
        assertEquals(
                null,
                player.getInventory().findItem("Sword")
        );
    }
}
