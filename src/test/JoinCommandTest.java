package test;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

import mazegame.HardCodedData;
import mazegame.LocalLanguage;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.control.commandcollection.JoinCommand;
import mazegame.entity.Location;
import mazegame.entity.NonPlayer;
import mazegame.entity.Player;

public class JoinCommandTest {

    private JoinCommand joinCommand;
    private Player player;

    @Before
    public void setUp() {
        joinCommand = new JoinCommand();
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
    public void testJoinWithNoPerson() {

        ParsedInput input = new ParsedInput();

        CommandResponse response =
                joinCommand.execute(input, player);

        assertEquals(
        		LocalLanguage.instance.call("noTarget"),
                response.getMessage()
        );
    }

    @Test
    public void testJoinPersonNotInLocation() {

        ParsedInput input = new ParsedInput();
        input.getArguments().add("Bob");

        CommandResponse response =
                joinCommand.execute(input, player);

        assertEquals(
        		LocalLanguage.instance.call("invalidCommand"),
                response.getMessage()
        );
    }

    @Test
    public void testHostileNPCCannotJoin() {

        NonPlayer npc = new NonPlayer("Goblin");

        npc.setHostile(true);
        npc.setJoinable(true);

        player.getCurrentLocation()
              .getNonPlayerCollection()
              .addNPC("Goblin", npc);

        ParsedInput input = new ParsedInput();
        input.getArguments().add("Goblin");

        CommandResponse response =
                joinCommand.execute(input, player);

        assertEquals(
        		LocalLanguage.instance.call("joinHostile"),
                response.getMessage()
        );
    }

    @Test
    public void testNonJoinableNPC() {

        NonPlayer npc = new NonPlayer("Merchant");

        npc.setHostile(false);
        npc.setJoinable(false);

        player.getCurrentLocation()
              .getNonPlayerCollection()
              .addNPC("Merchant", npc);

        ParsedInput input = new ParsedInput();
        input.getArguments().add("Merchant");

        CommandResponse response =
                joinCommand.execute(input, player);

        assertEquals(
        		LocalLanguage.instance.call("joinFail"),
                response.getMessage()
        );
    }

    @Test
    public void testJoinNPCSuccessfully() {

        NonPlayer npc = new NonPlayer("Warrior");

        npc.setHostile(false);
        npc.setJoinable(true);

        player.getCurrentLocation()
              .getNonPlayerCollection()
              .addNPC("Warrior", npc);

        ParsedInput input = new ParsedInput();
        input.getArguments().add("Warrior");

        CommandResponse response =
                joinCommand.execute(input, player);

        String expected =
        		String.format(LocalLanguage.instance.call("characterLine"), npc.getName(), npc.getSpeech().get("onJoin"))
                + String.format(LocalLanguage.instance.call("joinSuccess"), npc.getName());

        assertEquals(
                expected,
                response.getMessage()
        );
    }

    @Test
    public void testNPCRemovedFromLocationAfterJoining() {

        NonPlayer npc = new NonPlayer("Warrior");

        npc.setHostile(false);
        npc.setJoinable(true);

        player.getCurrentLocation()
              .getNonPlayerCollection()
              .addNPC("Warrior", npc);

        ParsedInput input = new ParsedInput();
        input.getArguments().add("Warrior");

        joinCommand.execute(input, player);

        assertEquals(
                null,
                player.getCurrentLocation()
                     .getNonPlayerCollection()
                     .findNPC("Warrior")
        );
    }
}
