package test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

import mazegame.HardCodedData;
import mazegame.LocalLanguage;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.control.commandcollection.StatusCommand;
import mazegame.entity.FiniteInventory;
import mazegame.entity.Location;
import mazegame.entity.Player;
import mazegame.entity.itemcollection.Armor;
import mazegame.entity.itemcollection.Shield;
import mazegame.entity.itemcollection.Weapon;

public class StatusCommandTest {

	private StatusCommand statusCommand;
	private Player player;

	@Before
	public void setUp() {
		statusCommand = new StatusCommand();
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
	public void testStatusWithEquippedItems() {

		Armor armor = new Armor("Leather Armor", 20, 0, null, 0, 0);
		Weapon weapon = new Weapon("Sword", 30, 0, null, 0);
		Shield shield = new Shield("Wooden Shield", 15, 0, null, 0);

		player.setM_Armor(armor);
		player.setM_Weapon(weapon);
		player.setM_Shield(shield);

		ParsedInput input = new ParsedInput();

		CommandResponse response =
				statusCommand.execute(input, player);

		String message = response.getMessage();

		assertTrue(
				message.contains( String.format(LocalLanguage.instance.call("equipped"),
						weapon,
						armor,
						shield))
				);
	}

	@Test
	public void testStatusContainsInventory() {

		ParsedInput input = new ParsedInput();

		CommandResponse response =
				statusCommand.execute(input, player);

		String expectedInventory =
				player.getInventory().printItemList();

		assertTrue(
				response.getMessage().contains(expectedInventory)
				);
	}

	@Test
	public void testStatusContainsPartyStatus() {

		ParsedInput input = new ParsedInput();

		CommandResponse response =
				statusCommand.execute(input, player);

		String expectedPartyStatus =
				player.getM_Party().printStatus();

		assertTrue(
				response.getMessage().contains(expectedPartyStatus)
				);
	}

	@Test
	public void testStatusExactOutput() {

		ParsedInput input = new ParsedInput();

		CommandResponse response =
				statusCommand.execute(input, player);

		StringBuilder status = new StringBuilder();		

		status.append(String.format(LocalLanguage.instance.call("status"),
				player.getName(),
				LocalLanguage.instance.call("health"), String.format(
						LocalLanguage.instance.call("healthRate"),
						player.getCurrentLifePoints(),player.getLifePoints()),
				LocalLanguage.instance.call("strength"), player.getStrength(),
				LocalLanguage.instance.call("agility"), player.getAgility()
				));

		status.append(String.format(LocalLanguage.instance.call("equipped"), 
				(player.getM_Weapon() == null ? LocalLanguage.instance.call("empty") : player.getM_Weapon()),
				(player.getM_Armor() == null ? LocalLanguage.instance.call("empty") : player.getM_Armor()),
				(player.getM_Shield() == null ? LocalLanguage.instance.call("empty") : player.getM_Shield())
				));


		status.append(String.format(LocalLanguage.instance.call("inventory"), player.getInventory().printItemList()));
		status.append(String.format(LocalLanguage.instance.call("party"),player.getM_Party().printStatus()));

		assertEquals(
				status.toString(),
				response.getMessage()
				);
	}
}
