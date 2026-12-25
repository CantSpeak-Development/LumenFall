package test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Before;
import org.junit.Test;

import mazegame.HardCodedData;
import mazegame.LocalLanguage;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.control.commandcollection.SellCommand;
import mazegame.entity.FiniteInventory;
import mazegame.entity.Location;
import mazegame.entity.Player;
import mazegame.entity.itemcollection.Item;
import mazegame.entity.itemcollection.Weapon;

public class SellCommandTest {

    private SellCommand sellCommand;
    private Player player;
    private FiniteInventory inventory;

    @Before
    public void setUp() {
        sellCommand = new SellCommand();
        HardCodedData gameData = new HardCodedData();
		gameData.populateStrengthTable();
		gameData.populateAgilityTable();
		gameData.populateWeightLimitTable();

		Location battleLocation = new Location();
		// Create your actual Player object here.
		player = new Player();

		player.setCurrentLocation(battleLocation);
        inventory = (FiniteInventory) player.getInventory();
    }

    @Test
    public void testSellWithNoItem() {

        ParsedInput input = new ParsedInput();

        CommandResponse response =
                sellCommand.execute(input, player);

        assertEquals(
        		LocalLanguage.instance.call("noTarget"),
                response.getMessage()
        );
    }

    @Test
    public void testSellItemNotInInventory() {

        ParsedInput input = new ParsedInput();
        input.getArguments().add("Sword");

        CommandResponse response =
                sellCommand.execute(input, player);

        assertEquals(
        		LocalLanguage.instance.call("sellFail"),
                response.getMessage()
        );
    }

    @Test
    public void testSellItemSuccessfully() {

        Item item = new Weapon("Sword", 100, 0, null, 0);

        // Put item in player's inventory
        inventory.addItem(item);

        // Record money before selling
        int moneyBefore = inventory.getMoney();

        ParsedInput input = new ParsedInput();
        input.getArguments().add("Sword");

        CommandResponse response =
                sellCommand.execute(input, player);

        // Check response
        assertEquals(
        		String.format(LocalLanguage.instance.call("sellItem"),
        				item.getLabel(),
        				item.getValue()),
                response.getMessage()
        );

        // Item should be removed from player's inventory
        assertNull(
                inventory.findItem("Sword")
        );

        // Item should be added to merchant inventory
        assertEquals(
                item,
                player.getCurrentLocation()
                      .getInventory()
                      .findItem("Sword")
        );

        // Player should receive the item's value
        assertEquals(
                moneyBefore + item.getValue(),
                inventory.getMoney()
        );
    }

    @Test
    public void testSellUsesFirstMatchingItem() {

        Item sword = new Weapon("Sword", 100, 0, null, 0);
        Item potion = new Weapon("Potion", 25, 0, null, 0);

        inventory.addItem(sword);
        inventory.addItem(potion);

        ParsedInput input = new ParsedInput();

        input.getArguments().add("Sword");
        input.getArguments().add("Potion");

        CommandResponse response =
                sellCommand.execute(input, player);

        assertEquals(
        		String.format(LocalLanguage.instance.call("sellItem"),
        				sword.getLabel(),
        				sword.getValue()),
                response.getMessage()
        );

        // Sword was sold
        assertNull(inventory.findItem("Sword"));

        // Potion was not sold because of break
        assertEquals(
                potion,
                inventory.findItem("Potion")
        );
    }
}
