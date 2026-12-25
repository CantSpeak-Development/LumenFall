package test;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

import mazegame.HardCodedData;
import mazegame.LocalLanguage;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.control.commandcollection.TalkCommand;
import mazegame.entity.Location;
import mazegame.entity.NonPlayer;
import mazegame.entity.Player;

public class TalkCommandTest {

    private TalkCommand talkCommand;
    private Player player;

    @Before
    public void setUp() {
        talkCommand = new TalkCommand();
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
    public void testTalkWithNoPerson() {

        ParsedInput input = new ParsedInput();

        CommandResponse response =
                talkCommand.execute(input, player);

        assertEquals(
        		LocalLanguage.instance.call("noTarget"),
                response.getMessage()
        );
    }

    @Test
    public void testTalkToNPCNotInScene() {

        ParsedInput input = new ParsedInput();
        input.getArguments().add("Goblin");

        CommandResponse response =
                talkCommand.execute(input, player);

        assertEquals(
        		LocalLanguage.instance.call("invalidCommand"),
                response.getMessage()
        );
    }

    @Test
    public void testTalkToNPCInScene() {

        NonPlayer npc = new NonPlayer("Merchant");

        player.getCurrentLocation()
              .getNonPlayerCollection()
              .addNPC("Merchant", npc);

        ParsedInput input = new ParsedInput();
        input.getArguments().add("Merchant");

        CommandResponse response =
                talkCommand.execute(input, player);

        String expected =
        		String.format(LocalLanguage.instance.call("characterLine"),
        				npc.getName(),
        				npc.getSpeech().get(
                                player.getCurrentLocation()
                        ));

        assertEquals(
                expected,
                response.getMessage()
        );
    }

    @Test
    public void testTalkToNPCInParty() {

        NonPlayer npc = new NonPlayer("Warrior");

        player.getM_Party().addNPC(
                npc.getName(),
                npc
        );

        ParsedInput input = new ParsedInput();
        input.getArguments().add("Warrior");

        CommandResponse response =
                talkCommand.execute(input, player
        );

        String expected =
        		String.format(LocalLanguage.instance.call("characterLine"),
        				npc.getName(),
        				npc.getSpeech().get(
                                player.getCurrentLocation()
                        ));
        assertEquals(
                expected,
                response.getMessage()
        );
    }

    @Test
    public void testTalkUsesFirstMatchingNPC() {

        NonPlayer merchant = new NonPlayer("Merchant");
        NonPlayer warrior = new NonPlayer("Warrior");

        player.getCurrentLocation()
              .getNonPlayerCollection()
              .addNPC("Merchant", merchant);

        player.getM_Party().addNPC(
                warrior.getName(),
                warrior
        );

        ParsedInput input = new ParsedInput();

        input.getArguments().add("Merchant");
        input.getArguments().add("Warrior");

        CommandResponse response =
                talkCommand.execute(input, player);

        String expected =
        		String.format(LocalLanguage.instance.call("characterLine"),
        				merchant.getName(),
        				merchant.getSpeech().get(
                                player.getCurrentLocation()
                        ));

        assertEquals(
                expected,
                response.getMessage()
        );
    }
}
