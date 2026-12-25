package test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Before;
import org.junit.Test;

import mazegame.HardCodedData;
import mazegame.LocalLanguage;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.control.commandcollection.UnequipCommand;
import mazegame.entity.FiniteInventory;
import mazegame.entity.Location;
import mazegame.entity.Player;
import mazegame.entity.itemcollection.Armor;
import mazegame.entity.itemcollection.Shield;
import mazegame.entity.itemcollection.Weapon;

public class UnequipCommandTest {

    private UnequipCommand unequipCommand;
    private Player player;
    private FiniteInventory inventory;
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
    	
        unequipCommand = new UnequipCommand();
        inventory = (FiniteInventory) player.getInventory();
    }

    @Test
    public void testUnequipWithNoItem() {

        ParsedInput input = new ParsedInput();

        CommandResponse response =
                unequipCommand.execute(input, player);

        assertEquals(
        		LocalLanguage.instance.call("noTarget"),
                response.getMessage()
        );
    }

    @Test
    public void testUnequipItemNotEquipped() {

        ParsedInput input = new ParsedInput();
        input.getArguments().add("Sword");

        CommandResponse response =
                unequipCommand.execute(input, player);

        assertEquals(
        		LocalLanguage.instance.call("lackunequip"),
                response.getMessage()
        );
    }

    @Test
    public void testUnequipShield() {

        Shield shield = new Shield("Wooden Shield", 10, 0, null, 0);

        player.setM_Shield(shield);

        ParsedInput input = new ParsedInput();
        input.getArguments().add("Wooden Shield");

        CommandResponse response =
                unequipCommand.execute(input, player);

        assertEquals(
        		LocalLanguage.instance.call("unequipItem"),
                response.getMessage()
        );

        // Shield should no longer be equipped
        assertNull(
                player.getM_Shield()
        );

        // Shield should be back in inventory
        assertEquals(
                shield,
                inventory.findItem("Wooden Shield")
        );
    }

    @Test
    public void testUnequipArmor() {

        Armor armor = new Armor("Leather Armor", 20, 0, null, 0, 0);

        player.setM_Armor(armor);

        ParsedInput input = new ParsedInput();
        input.getArguments().add("Leather Armor");

        CommandResponse response =
                unequipCommand.execute(input, player);

        assertEquals(
        		LocalLanguage.instance.call("unequipItem"),
                response.getMessage()
        );

        // Armor should no longer be equipped
        assertNull(
                player.getM_Armor()
        );

        // Armor should be back in inventory
        assertEquals(
                armor,
                inventory.findItem("Leather Armor")
        );
    }

    @Test
    public void testUnequipWeapon() {

        Weapon weapon = new Weapon("Sword", 30, 0, null, 0);

        player.setM_Weapon(weapon);

        ParsedInput input = new ParsedInput();
        input.getArguments().add("Sword");

        CommandResponse response =
                unequipCommand.execute(input, player);

        assertEquals(
        		LocalLanguage.instance.call("unequipItem"),
                response.getMessage()
        );

        // Weapon should no longer be equipped
        assertNull(
                player.getM_Weapon()
        );

        // Weapon should be back in inventory
        assertEquals(
                weapon,
                inventory.findItem("Sword")
        );
    }

    @Test
    public void testUnequipShieldIsCaseInsensitive() {

        Shield shield = new Shield("Wooden Shield", 10, 0, null, 0);

        player.setM_Shield(shield);

        ParsedInput input = new ParsedInput();

        // Different capitalization
        input.getArguments().add("wooden shield");

        CommandResponse response =
                unequipCommand.execute(input, player);

        assertEquals(
        		LocalLanguage.instance.call("unequipItem"),
                response.getMessage()
        );

        assertNull(
                player.getM_Shield()
        );

        assertEquals(
                shield,
                inventory.findItem("Wooden Shield")
        );
    }
}
