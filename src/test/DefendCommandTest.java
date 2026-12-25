package test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

import mazegame.HardCodedData;
import mazegame.LocalLanguage;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.control.commandcollection.DefendCommand;
import mazegame.entity.Location;
import mazegame.entity.NonPlayer;
import mazegame.entity.Player;
import mazegame.entity.utility.Combat;

public class DefendCommandTest {

    private DefendCommand defendCommand;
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
        player.setName("test");
        player.setCurrentLocation(battleLocation);

        defendCommand = new DefendCommand();
    }

    @Test
    public void testDefendWithNoTarget() {

        // No arguments means the player defends themselves.
        ParsedInput input = new ParsedInput();

        CommandResponse response =
                defendCommand.execute(input, player);

        String message = response.getMessage();

        assertEquals(message, String.format(LocalLanguage.instance.call("defend"),
        		player.getName()));
    }

    @Test
    public void testDefendNonExistentTarget() {

        // The target does not exist in the current location.
        ParsedInput input = new ParsedInput();
        input.getArguments().add("Goblin");

        CommandResponse response =
                defendCommand.execute(input, player);

        assertEquals(
                LocalLanguage.instance.call("noTarget"),
                response.getMessage()
        );
    }

    @Test
    public void testDefendNonHostileNPC() {

        // Create a non-hostile NPC.
        NonPlayer npc = new NonPlayer("Merchant");
        npc.setHostile(false);

        // Add the NPC to the current location.
        player.getCurrentLocation()
                .getNonPlayerCollection()
                .addNPC("Merchant", npc);

        ParsedInput input = new ParsedInput();
        input.getArguments().add("Merchant");

        CommandResponse response =
                defendCommand.execute(input, player);

        String message = response.getMessage();

        assertTrue(
                message.startsWith(
                        String.format(
                                LocalLanguage.instance.call("defendOther"),
                                player.getName(),
                                npc.getName()
                        )
                )
        );
    }

    @Test
    public void testDefendHostileNPC() {

        // Create a hostile NPC.
        NonPlayer npc = new NonPlayer("Goblin");
        npc.setHostile(true);

        // Add the NPC to the current location.
        player.getCurrentLocation()
                .getNonPlayerCollection()
                .addNPC("Goblin", npc);

        ParsedInput input = new ParsedInput();
        input.getArguments().add("Goblin");

        CommandResponse response =
                defendCommand.execute(input, player);

        assertEquals(
                LocalLanguage.instance.call("defendHostile"),
                response.getMessage()
        );
    }
}