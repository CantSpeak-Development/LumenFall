package test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Before;
import org.junit.Test;

import mazegame.HardCodedData;
import mazegame.LocalLanguage;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.control.commandcollection.EquipCommand;
import mazegame.entity.FiniteInventory;
import mazegame.entity.Location;
import mazegame.entity.Player;
import mazegame.entity.itemcollection.Armor;
import mazegame.entity.itemcollection.Item;
import mazegame.entity.itemcollection.Shield;
import mazegame.entity.itemcollection.UsefulItem;
import mazegame.entity.itemcollection.Weapon;

public class EquipCommandTest {

    private EquipCommand equipCommand;
    private Player player;
    private Location battleLocation;
    private HardCodedData gameData;
    private FiniteInventory inventory;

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
    	
        equipCommand = new EquipCommand();
        inventory = (FiniteInventory) player.getInventory();
    }

    @Test
    public void testEquipWithNoItem() {

        ParsedInput input = new ParsedInput();

        CommandResponse response =
                equipCommand.execute(input, player);

        assertEquals(
        		LocalLanguage.instance.call("noTarget"),
                response.getMessage()
        );
    }

    @Test
    public void testEquipItemNotInInventory() {

        ParsedInput input = new ParsedInput();
        input.getArguments().add("Sword");

        CommandResponse response =
                equipCommand.execute(input, player);

        assertEquals(
        		LocalLanguage.instance.call("lackItem"),
                response.getMessage()
        );
    }

    @Test
    public void testEquipShield() {

        Shield shield = new Shield("Wooden Shield", 10, 0, null, 0);

        inventory.addItem(shield);

        ParsedInput input = new ParsedInput();
        input.getArguments().add("Wooden Shield");

        CommandResponse response =
                equipCommand.execute(input, player);

        assertEquals(
        		String.format(LocalLanguage.instance.call("equipItem"), shield.getLabel()),
                response.getMessage()
        );

        assertEquals(
                shield,
                player.getM_Shield()
        );

        assertNull(
                inventory.findItem("Wooden Shield")
        );
    }

    @Test
    public void testEquipArmor() {

        Armor armor = new Armor("Leather Armor", 20, 0, null, 0, 0);

        inventory.addItem(armor);

        ParsedInput input = new ParsedInput();
        input.getArguments().add("Leather Armor");

        CommandResponse response =
                equipCommand.execute(input, player);

        assertEquals(
        		String.format(LocalLanguage.instance.call("equipItem"),armor.getLabel()),
                response.getMessage()
        );

        assertEquals(
                armor,
                player.getM_Armor()
        );

        assertNull(
                inventory.findItem("Leather Armor")
        );
    }

    @Test
    public void testEquipWeapon() {

        Weapon weapon = new Weapon("Sword", 30, 0, null, 0);

        inventory.addItem(weapon);

        ParsedInput input = new ParsedInput();
        input.getArguments().add("Sword");

        CommandResponse response =
                equipCommand.execute(input, player);

        assertEquals(
        		String.format(LocalLanguage.instance.call("equipItem"),weapon.getLabel()),
                response.getMessage()
        );

        assertEquals(
                weapon,
                player.getM_Weapon()
        );

        assertNull(
                inventory.findItem("Sword")
        );
    }

    @Test
    public void testEquipNonEquippableItem() {

        Item item = new UsefulItem("Apple", 5, 0, null);

        inventory.addItem(item);

        ParsedInput input = new ParsedInput();
        input.getArguments().add("Apple");

        CommandResponse response =
                equipCommand.execute(input, player);

        assertEquals(
        		LocalLanguage.instance.call("equipFail"),
                response.getMessage()
        );

        // Item should remain in inventory
        assertEquals(
                item,
                inventory.findItem("Apple")
        );
    }

    @Test
    public void testEquipNewWeaponReturnsOldWeaponToInventory() {

        Weapon oldWeapon = new Weapon("Old Sword", 20, 0, null, 0);
        Weapon newWeapon = new Weapon("New Sword", 40, 0, null, 0);

        // Equip the old weapon first
        player.setM_Weapon(oldWeapon);

        // Put new weapon in inventory
        inventory.addItem(newWeapon);

        ParsedInput input = new ParsedInput();
        input.getArguments().add("New Sword");

        CommandResponse response =
                equipCommand.execute(input, player);

        assertEquals(
        		String.format(LocalLanguage.instance.call("equipItem"),newWeapon.getLabel()),
                response.getMessage()
        );

        // New weapon should be equipped
        assertEquals(
                newWeapon,
                player.getM_Weapon()
        );

        // Old weapon should be returned to inventory
        assertEquals(
                oldWeapon,
                inventory.findItem("Old Sword")
        );

        // New weapon should no longer be in inventory
        assertNull(
                inventory.findItem("New Sword")
        );
    }

    @Test
    public void testEquipNewShieldReturnsOldShieldToInventory() {

        Shield oldShield = new Shield("Old Shield", 10, 0, null, 0);
        Shield newShield = new Shield("New Shield", 20, 0, null, 0);

        player.setM_Shield(oldShield);
        inventory.addItem(newShield);

        ParsedInput input = new ParsedInput();
        input.getArguments().add("New Shield");

        CommandResponse response =
                equipCommand.execute(input, player);

        assertEquals(
        		String.format(LocalLanguage.instance.call("equipItem"),newShield.getLabel()),
                response.getMessage()
        );

        assertEquals(
                newShield,
                player.getM_Shield()
        );

        assertEquals(
                oldShield,
                inventory.findItem("Old Shield")
        );

        assertNull(
                inventory.findItem("New Shield")
        );
    }

    @Test
    public void testEquipNewArmorReturnsOldArmorToInventory() {

        Armor oldArmor = new Armor("Old Armor", 20, 0, null, 0, 0);
        Armor newArmor = new Armor("New Armor", 30, 0, null, 0, 0);

        player.setM_Armor(oldArmor);
        inventory.addItem(newArmor);

        ParsedInput input = new ParsedInput();
        input.getArguments().add("New Armor");

        CommandResponse response =
                equipCommand.execute(input, player);

        assertEquals(
        		String.format(LocalLanguage.instance.call("equipItem"),newArmor.getLabel()),
                response.getMessage()
        );

        assertEquals(
                newArmor,
                player.getM_Armor()
        );

        assertEquals(
                oldArmor,
                inventory.findItem("Old Armor")
        );

        assertNull(
                inventory.findItem("New Armor")
        );
    }
}
