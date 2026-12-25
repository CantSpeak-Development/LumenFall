package test;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.control.commandcollection.GetMazeStatusCommand;
import mazegame.HardCodedData;
import mazegame.LocalLanguage;
import mazegame.control.CombatState;
import mazegame.entity.Location;
import mazegame.entity.Player;

public class GetMazeStatusCommandTest {

	private GetMazeStatusCommand statusCommand;
	private Player player;
	private HardCodedData gameData;

	@Before
	public void setUp() {
		statusCommand = new GetMazeStatusCommand();

		gameData = new HardCodedData();
		gameData.populateStrengthTable();
		gameData.populateAgilityTable();
		gameData.populateWeightLimitTable();

		Location battleLocation = new Location();


		// Create your actual Player object here.
		player = new Player();

		player.setCurrentLocation(battleLocation);
	}

	@Test
	public void testGetMazeStatus() {

		// The command requires an active state
		player.setActiveState(new CombatState());

		ParsedInput input = new ParsedInput();

		CommandResponse response =
				statusCommand.execute(input, player);

		String expected = String.format(LocalLanguage.instance.call("mazeStatus"), 
				player.getActiveState().getClass().getSimpleName(),
				player.getLocationsSeen(), player.getLocationCount(),
				player.getVendorsSeen(), player.getVendorCount()
				); 

		assertEquals(
				expected,
				response.getMessage()
				);
	}

	@Test
	public void testMazeStatusContainsCurrentState() {

		player.setActiveState(new CombatState());

		ParsedInput input = new ParsedInput();

		CommandResponse response =
				statusCommand.execute(input, player);

		assertEquals(
				true,
				response.getMessage().contains(
						player.getActiveState().getClass().getSimpleName()
						)
				);
	}

	@Test
	public void testMazeStatusContainsLocationInformation() {

		player.setActiveState(new CombatState());

		ParsedInput input = new ParsedInput();

		CommandResponse response =
				statusCommand.execute(input, player);

		String message = response.getMessage();

		assertEquals(
				true,
				message.contains(
								+ player.getLocationsSeen()
								+ " of "
								+ player.getLocationCount()
						)
				);
	}

	@Test
	public void testMazeStatusContainsShopInformation() {

		player.setActiveState(new CombatState());

		ParsedInput input = new ParsedInput();

		CommandResponse response =
				statusCommand.execute(input, player);

		String message = response.getMessage();

		assertEquals(
				true,
				message.contains(
								+ player.getVendorsSeen()
								+ " of "
								+ player.getVendorCount()
						)
				);
	}
}
