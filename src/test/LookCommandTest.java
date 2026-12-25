package test;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

import mazegame.HardCodedData;
import mazegame.LocalLanguage;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.control.commandcollection.LookCommand;
import mazegame.entity.Exit;
import mazegame.entity.Location;
import mazegame.entity.NonPlayer;
import mazegame.entity.Player;
import mazegame.entity.itemcollection.Armor;
import mazegame.entity.itemcollection.Item;
import mazegame.entity.itemcollection.Shield;
import mazegame.entity.itemcollection.UsefulItem;
import mazegame.entity.itemcollection.Weapon;

public class LookCommandTest {

    private LookCommand lookCommand;
    private Player player;

    @Before
    public void setUp() {
        lookCommand = new LookCommand();
        
        HardCodedData gameData = new HardCodedData();
        gameData.populateStrengthTable();
        gameData.populateAgilityTable();
        gameData.populateWeightLimitTable();
        
        Location battleLocation = new Location();
        
        player = new Player();
        
        player.setCurrentLocation(battleLocation);
    }

    @Test
    public void testLookWithNoArguments() {

        ParsedInput input = new ParsedInput();

        CommandResponse response =
                lookCommand.execute(input, player);

        assertEquals(
                player.getCurrentLocation().toString(),
                response.getMessage()
        );
    }

    @Test
    public void testLookAtUnknownObject() {

        ParsedInput input = new ParsedInput();
        input.getArguments().add("SomethingThatDoesNotExist");

        CommandResponse response =
                lookCommand.execute(input, player);

        assertEquals(
        		LocalLanguage.instance.call("failedLook"),
                response.getMessage()
        );
    }

    @Test
    public void testLookAtItemInPlayerInventory() {

        Item item = new Weapon("Sword", 0, 0, null, 0);

        player.getInventory().addItem(item);

        ParsedInput input = new ParsedInput();
        input.getArguments().add("Sword");

        CommandResponse response =
                lookCommand.execute(input, player);

        assertEquals(
                item.getDescription(),
                response.getMessage()
        );
    }

    @Test
    public void testLookAtItemInScene() {

        Item item = new UsefulItem("Potion", 10, 1.0, null);

        player.getCurrentLocation()
              .getInventory()
              .addItem(item);

        ParsedInput input = new ParsedInput();
        input.getArguments().add("Potion");

        CommandResponse response =
                lookCommand.execute(input, player);

        assertEquals(
                item.getDescription(),
                response.getMessage()
        );
    }

    @Test
    public void testLookAtEquippedShield() {

        Shield shield = new Shield("Wooden Shield", 10, 0, null, 0);

        player.setM_Shield(shield);

        ParsedInput input = new ParsedInput();
        input.getArguments().add("wooden shield");

        CommandResponse response =
                lookCommand.execute(input, player);

        assertEquals(
                shield.getDescription(),
                response.getMessage()
        );
    }

    @Test
    public void testLookAtEquippedArmor() {

        Armor armor = new Armor("Leather Armor", 20, 0, null, 0, 0);

        player.setM_Armor(armor);

        ParsedInput input = new ParsedInput();
        input.getArguments().add("leather armor");

        CommandResponse response =
                lookCommand.execute(input, player);

        assertEquals(
                armor.getDescription(),
                response.getMessage()
        );
    }

    @Test
    public void testLookAtEquippedWeapon() {

        Weapon weapon = new Weapon("Sword", 30, 0, null, 0);

        player.setM_Weapon(weapon);

        ParsedInput input = new ParsedInput();
        input.getArguments().add("sword");

        CommandResponse response =
                lookCommand.execute(input, player);

        assertEquals(
                weapon.getDescription(),
                response.getMessage()
        );
    }

    @Test
    public void testLookAtNPC() {

        NonPlayer npc = new NonPlayer("Goblin");

        player.getCurrentLocation()
              .getNonPlayerCollection()
              .addNPC("Goblin", npc);

        ParsedInput input = new ParsedInput();
        input.getArguments().add("Goblin");

        CommandResponse response =
                lookCommand.execute(input, player);

        assertEquals(
                npc.getDescription(),
                response.getMessage()
        );
    }

    @Test
    public void testLookAtExit() {

        // Create two locations
        Location A1 = new Location("A1", "First Location", "A1");
        Location A2 = new Location("A2", "Second Location", "A2");

        // Create the exit just like the connect() method does
        Exit exit = new Exit(
                "You see " + A2.getLiteDescription() + " to the down",
                A2
        );

        // Add the exit to A1
        A1.getExitCollection().addExit("down", exit);

        // Put player in A1
        player.setCurrentLocation(A1);

        // Look down
        ParsedInput input = new ParsedInput();
        input.getArguments().add("down");

        CommandResponse response =
                lookCommand.execute(input, player);

        assertEquals(
                "You see " + A2.getLiteDescription() + " to the down",
                response.getMessage()
        );
    }



    @Test
    public void testLookAtUnknownObjectAfterSeveralArguments() {

        ParsedInput input = new ParsedInput();

        input.getArguments().add("Unknown");
        input.getArguments().add("StillUnknown");

        CommandResponse response =
                lookCommand.execute(input, player);

        assertEquals(
        		LocalLanguage.instance.call("failedLook"),
                response.getMessage()
        );
    }
}
