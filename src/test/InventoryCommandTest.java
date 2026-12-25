package test;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

import mazegame.HardCodedData;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.control.commandcollection.InventoryCommand;
import mazegame.entity.Location;
import mazegame.entity.Player;

public class InventoryCommandTest {

    private InventoryCommand inventoryCommand;
    private Player player;

    @Before
    public void setUp() {
        inventoryCommand = new InventoryCommand();
        HardCodedData gameData = new HardCodedData();
        gameData.populateStrengthTable();
        gameData.populateAgilityTable();
        gameData.populateWeightLimitTable();
        
        Location battleLocation = new Location();
        

        // Create your actual Player object here.
        player = new Player();
        
        player.setCurrentLocation(battleLocation);
    }

    @Test
    public void testInventoryCommand() {

        ParsedInput input = new ParsedInput();

        CommandResponse response =
                inventoryCommand.execute(input, player);

        String expected =
                player.getInventory().toString()
                + "\n "
                + player.getInventory().printGold()
                + "\nCapacity "
                + player.getInventory().getWeight()
                + "/"
                + player.getInventory().getWeightLimit();

        assertEquals(
                expected,
                response.getMessage()
        );
    }
}
