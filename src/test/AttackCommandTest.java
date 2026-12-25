package test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

import mazegame.HardCodedData;
import mazegame.LocalLanguage;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.control.commandcollection.AttackCommand;
import mazegame.entity.Location;
import mazegame.entity.NonPlayer;
import mazegame.entity.Player;
import mazegame.entity.utility.Combat;

public class AttackCommandTest {

    private AttackCommand attackCommand;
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
        

        player = new Player();
        
        player.setName("Test");
        
        player.setCurrentLocation(battleLocation);
    	
        attackCommand = new AttackCommand();

    }

    @Test
    public void testAttackWithNoTarget() {

        // Create input with no arguments
        ParsedInput input = new ParsedInput();

        CommandResponse response =
                attackCommand.execute(input, player);

        assertEquals(
        		LocalLanguage.instance.call("noTarget"),
                response.getMessage()
        );
    }


    @Test
    public void testAttackNonHostileNPC() {

        // Get the player's current scene
        NonPlayer npc = new NonPlayer("Merchant");

        // Make NPC non-hostile
        npc.setHostile(false);

        // Add NPC to the player's current location
        player.getCurrentLocation()
              .getNonPlayerCollection()
              .addNPC("Merchant", npc);

        // Create attack input
        ParsedInput input = new ParsedInput();
        input.getArguments().add("Merchant");

        CommandResponse response =
                attackCommand.execute(input, player);

        assertEquals(
        		LocalLanguage.instance.call("nonHostile"),
                response.getMessage()
        );
    }

    @Test public void testAttackHostileNPC() {

        NonPlayer npc = new NonPlayer("Goblin");
        npc.setHostile(true);

        player.getCurrentLocation().getNonPlayerCollection().addNPC("Goblin", npc);

        ParsedInput input = new ParsedInput();
        input.getArguments().add("Goblin");

        int expectedDmg = Combat.instance.calculateExpectedDamage(player, npc);

        CommandResponse response = attackCommand.execute(input, player);

        String message = String.format(LocalLanguage.instance.call("attack"), player.getName(), npc.getName(), expectedDmg);

        String template = LocalLanguage.instance.call("attack");

        String[] parts = template.split("%d", 2);
        
        assertTrue(message.contains(String.format(parts[1], "You", npc.getName())));
        assertTrue(message.contains(parts[1]));
    }
}
