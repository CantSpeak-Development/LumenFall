package test;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

import mazegame.HardCodedData;
import mazegame.LocalLanguage;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.control.commandcollection.JoinCommand;
import mazegame.control.commandcollection.LeaveCommand;
import mazegame.entity.Location;
import mazegame.entity.NonPlayer;
import mazegame.entity.Player;

public class LeaveCommandTest {

	private LeaveCommand leaveCommand;
	private Player player;

	@Before
	public void setUp() {
		HardCodedData gameData = new HardCodedData();
		gameData.populateStrengthTable();
		gameData.populateAgilityTable();
		gameData.populateWeightLimitTable();

		Location battleLocation = new Location();
		// Create your actual Player object here.
		player = new Player();

		player.setCurrentLocation(battleLocation);
		
		leaveCommand = new LeaveCommand();
	}

	@Test
	public void testLeaveWithNoPerson() {

		ParsedInput input = new ParsedInput();

		CommandResponse response =
				leaveCommand.execute(input, player);

		assertEquals(
				LocalLanguage.instance.call("noTarget"),
				response.getMessage()
				);
	}

	@Test
	public void testLeavePersonNotInParty() {

		ParsedInput input = new ParsedInput();
		input.getArguments().add("Warrior");

		CommandResponse response =
				leaveCommand.execute(input, player);

		assertEquals(
				LocalLanguage.instance.call("invalidCommand"),
				response.getMessage()
				);
	}

	@Test
	public void testLeaveNPCSuccessfully() {

		NonPlayer npc = new NonPlayer("Warrior");

		// Add NPC to the player's party
		player.getM_Party().addNPC(
				npc.getName(),
				npc
				);

		ParsedInput input = new ParsedInput();
		input.getArguments().add("Warrior");

		CommandResponse response =
				leaveCommand.execute(input, player);

		String expected = String.format(LocalLanguage.instance.call("characterLine"),npc.getName(),npc.getSpeech().get("onLeave"))
				+String.format(LocalLanguage.instance.call("leaveSuccess"),npc.getName());

		assertEquals(
				expected,
				response.getMessage()
				);
	}

	@Test
	public void testNPCIsRemovedFromPartyAfterLeaving() {

		NonPlayer npc = new NonPlayer("Warrior");

		player.getM_Party().addNPC(
				npc.getName(),
				npc
				);

		ParsedInput input = new ParsedInput();
		input.getArguments().add("Warrior");

		leaveCommand.execute(input, player);

		assertEquals(
				null,
				player.getM_Party().findNPC("Warrior")
				);
	}

	@Test
	public void testNPCIsAddedBackToSceneAfterLeaving() {

		NonPlayer npc = new NonPlayer("Warrior");

		player.getM_Party().addNPC(
				npc.getName(),
				npc
				);

		ParsedInput input = new ParsedInput();
		input.getArguments().add("Warrior");

		leaveCommand.execute(input, player);

		assertEquals(
				npc,
				player.getCurrentLocation()
				.getNonPlayerCollection()
				.findNPC("Warrior")
				);
	}
}
