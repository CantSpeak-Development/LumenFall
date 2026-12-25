package test;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

import mazegame.HardCodedData;
import mazegame.LocalLanguage;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.control.commandcollection.BuyCommand;
import mazegame.entity.FiniteInventory;
import mazegame.entity.Location;
import mazegame.entity.Player;
import mazegame.entity.itemcollection.Item;
import mazegame.entity.itemcollection.Weapon;

public class BuyCommandTest {

    private BuyCommand buyCommand;
    
    private HardCodedData gameData;
    private Player player;

    @Before
    public void setUp() {
    	gameData = new HardCodedData();
        gameData.populateStrengthTable();
        gameData.populateAgilityTable();
        gameData.populateWeightLimitTable();
    	
        buyCommand = new BuyCommand();
        
        Location battleLocation = new Location();
        

        // Create your actual Player object here.
        player = new Player();
        
        player.setCurrentLocation(battleLocation);
    }

    @Test
    public void testBuyWithNoArguments() {

        ParsedInput input = new ParsedInput();

        CommandResponse response =
                buyCommand.execute(input, player);

        assertEquals(
                player.getCurrentLocation().getInventory().toString(),
                response.getMessage()
        );
    }

    @Test
    public void testBuyItemThatDoesNotExist() {

        ParsedInput input = new ParsedInput();
        input.getArguments().add("Sword");

        CommandResponse response =
                buyCommand.execute(input, player);

        assertEquals(
                String.format(LocalLanguage.instance.call("notSale"), "Sword"),
                response.getMessage()
        );
    }

    @Test
    public void testBuyItemCannotAfford() {

        // Add an item to the merchant
        Item item = new Weapon("Sword", 100, 0, null, 0);

        player.getCurrentLocation()
              .getInventory()
              .addItem(item);

        // Give player no money
        FiniteInventory inventory =
                (FiniteInventory) player.getInventory();

        inventory.addMoney(0);

        ParsedInput input = new ParsedInput();
        input.getArguments().add("Sword");

        CommandResponse response =
                buyCommand.execute(input, player);

        assertEquals(
        		String.format(LocalLanguage.instance.call("tooBroke"),
        				item.getLabel()
        				),
                response.getMessage()
        );
    }

    @Test
    public void testBuyItemSuccessfully() {

        // Create item
        Item item = new Weapon("Sword", 10, 0, null, 0);

        // Put item in merchant inventory
        player.getCurrentLocation()
              .getInventory()
              .addItem(item);

        // Give player enough money
        FiniteInventory inventory =
                (FiniteInventory) player.getInventory();

        inventory.addMoney(10);

        ParsedInput input = new ParsedInput();
        input.getArguments().add("Sword");

        CommandResponse response =
                buyCommand.execute(input, player);

        assertEquals(
        		String.format(LocalLanguage.instance.call("buyItem"),
        				item.getLabel(),
        				item.getValue()),
                response.getMessage()
        );

        // Item should no longer be in merchant inventory
        assertEquals(
                null,
                player.getCurrentLocation()
                       .getInventory()
                       .findItem("Sword")
        );
    }

    @Test
    public void testBuyItemWhenOverencumbered() {

        // Create item
        Item item = new Weapon("Sword", 10, 999999999, null, 0);

        // Put item in merchant inventory
        player.getCurrentLocation()
              .getInventory()
              .addItem(item);

        // Give player enough money
        FiniteInventory inventory =
                (FiniteInventory) player.getInventory();

        inventory.addMoney(10);


        ParsedInput input = new ParsedInput();
        input.getArguments().add("Sword");

        CommandResponse response =
                buyCommand.execute(input, player);

        assertEquals(
        		LocalLanguage.instance.call("overWeight"),
                response.getMessage()
        );
    }
}
