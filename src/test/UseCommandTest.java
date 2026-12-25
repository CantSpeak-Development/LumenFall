package test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Before;
import org.junit.Test;

import mazegame.HardCodedData;
import mazegame.LocalLanguage;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.control.commandcollection.UseCommand;
import mazegame.entity.FiniteInventory;
import mazegame.entity.Location;
import mazegame.entity.Player;
import mazegame.entity.itemcollection.Item;
import mazegame.entity.itemcollection.UsefulItem;
import mazegame.entity.itemcollection.Weapon;

public class UseCommandTest {

    private UseCommand useCommand;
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
    	
        useCommand = new UseCommand();
        inventory = (FiniteInventory) player.getInventory();
    }

    @Test
    public void testUseWithNoItem() {

        ParsedInput input = new ParsedInput();

        CommandResponse response =
                useCommand.execute(input, player);

        assertEquals(
        		LocalLanguage.instance.call("noTarget"),
                response.getMessage()
        );
    }

    @Test
    public void testUseItemNotInInventory() {

        ParsedInput input = new ParsedInput();
        input.getArguments().add("Potion");

        CommandResponse response =
                useCommand.execute(input, player);

        assertEquals(
                "Can't use that here",
                response.getMessage()
        );
    }

    @Test
    public void testUseNonUsableItem() {

        // A normal Item cannot be used
        Item item = new Weapon("Sword", 10, 0, null, 0);

        inventory.addItem(item);

        ParsedInput input = new ParsedInput();
        input.getArguments().add("Sword");

        CommandResponse response =
                useCommand.execute(input, player);

        assertEquals(
                "Can't use that here",
                response.getMessage()
        );

        // Item should still be in inventory
        assertEquals(
                item,
                inventory.findItem("Sword")
        );
    }

    @Test
    public void testUseUsefulItem() {

        UsefulItem item = new UsefulItem("Torch", 10, 0, null);

        inventory.addItem(item);

        ParsedInput input = new ParsedInput();
        input.getArguments().add("Torch");

        CommandResponse response =
                useCommand.execute(input, player);

        // UseItem() determines the actual response.
        assertEquals(
                item.UseItem(player),
                response.getMessage()
        );

        // Item should have been removed from inventory
        assertNull(
                inventory.findItem("Torch")
        );
    }
}
