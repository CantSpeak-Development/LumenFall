package mazegame;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class LocalLanguage extends HashMap<String, String> {

	private static final long serialVersionUID = 1L;
	public static LocalLanguage instance = new LocalLanguage();

	private final ArrayList<String> dropWords;

	public LocalLanguage() {
		super();

		//Drop Words
		dropWords = new ArrayList<>(
				Arrays.asList("an", "and", "the", "this", "to")
				);

		//Aesthetics
		put("newLine", "\n--------\n");
		put("empty", "-");
		put("entity", "[%s] ");
		put("combatEntity", "[%s %s]");
		put("healthRate", "%d/%d");
		put("defendRate", "(+%d)");
		put("collection", "%s :: \n");

		//Currency/Units
		put("currency", "c");
		put("currencyName", "marks");
		put("currencyNameSingle", "mark");
		put("unit", "kg");


		put("exits", "Routes");

		//Stats
		put("strength", "Might");
		put("agility", "Finesse");
		put("health", "Vitality");

		//Equipment/Inventory
		put("weapon", "Weapons");
		put("armor", "Armor");
		put("shield", "Shields");
		put("equipment", "Equipment");
		put("items", "Items");

		put("inventory", "-- Pack ---\n%s");
		put("inventoryHeader", String.format(
				"%-25s %10s %10s%n",
				"Item", "Value", "Bulk"
			));

		put("inventoryRow",
				"%-25s %10s %10s%n"
			);
		
		put("emptyInventory", "Your Pack is Empty\n");

		put("equipped",
				"-- Equipped ---\n"
						+ call("weapon") + ": %s\n"
						+ call("armor") + ": %s\n"
						+ call("shield") + ": %s\n"
				);

		//Party/Characters
		put("partyName", "Team");
		put("party", "-- Roster ---\n%s");
		put("partyHeader", String.format(
				"%-25s %-10s%n",
				"Member", call("health")
				));
		put("partyRow", "%-25s %-10s%n");

		put("nonPlayers", "People");
		put("characterLine", call("entity") + "%s");
		put("noNpcs", "No One is Here");
		put("talkNoLine", "They offer no response");

		put("noMoney", "No " + call("currencyName"));
		put("oneMoney", "One " + call("currencyNameSingle"));
		put("money", "You have %d " + call("currencyName"));

		//Start
		put("enterName", "Enter Your Name:");
		put("welcomeMessage", "Welcome to Lumenfall -> A World of Wonder Awaits");
		put("welcomePlayer", "Greetings, %s and good luck\n");
		put("quitLine", "Your journey ends here -- Until next time\n");
		put("winGame", "The Journey is complete for now, but well done\n");

		//End
		put("closeLine",
				"Thanks for Playing!\n"
						+ "----------------------------------"
				);
		put("deathMessage", "\nGAME OVER\n");
		put("winMessage", "\n\nYou won the fight!");

		//Maze
		put("youSee", "You notice %s to the %s");
		put("mazeStatus",
				"Journey Record"
						+ call("newLine")
						+ "Current Objective: %s\n"
						+ "Places Discovered: %d of %d\n"
						+ "Markets Discovered: %d of %d"
				);
		put("statusLine", "%s: %s\n");
		put("noExit", "No Route Leads From Here");
		put("notLock", "That Route is Not Sealed");
		put("wrongKey", "That Key does not Unlock this Route");
		put("exitLock", "This Route is Sealed");
		put("moveSuccess","You head %s\n%s");

		//Status
		put("status",
				"Name: %s\n"
						+ call("statusLine")
						+ call("statusLine")
						+ call("statusLine")
				);

		//Help
		put("help", "Available Actions" + call("newLine"));

		//Commands
		put("invalidCommand", "That Action is Unavailable");
		put("noTarget", "You must choose a Target");
		put("failedLook", "You find nothing matching that here!");

		//Items
		put("getFail", "You cannot take that");
		put("get", "Taken: %s");
		put("sellFail", "That cannot be traded");
		put("sellItem", "Traded %s for %d" + call("currency"));
		put("buyItem", "Purchased %s for %d" + call("currency"));
		put("tooBroke", "You lack the " + call("currencyName") + " for %s");
		put("notSale", "%s is not being offered");
		put("overWeight", "Your Pack cannot hold any more");
		put("cantDrop", "You cannot leave that behind!");
		put("dropItem", "Dropped: %s");
		put("lackItem", "That is not in your Pack");
		put("lackKey", "You don't have the Key for this Route");
		put("equipItem", "Equipped: %s");
		put("unequipItem", "Unequipped: %s");
		put("lackunequip", "That is not currently Equipped");
		put("equipFail", "That cannot be Equipped");
		put("useItem", "Used: %s");
		put("useFail", "That cannot be used here");

		//Party
		put("joinFail", "They refuse to join your "+call("partyName"));
		put("joinHostile", "Hostile beings cannot join your "+call("partyName"));
		put("joinSuccess", "%s has joined your "+call("partyName"));
		put("leaveSuccess", "%s has left the "+call("partyName"));

		//Combat
		put("combatStart", "AN ENCOUNTER BEGINS!\n");
		put("notCombat", "There is no active Encounter");
		put("defend", "%s braces for the assault\n");
		put("defendOther", "%s guards %s\n");
		put("attack", "%s strikes %s for %dpts\n");
		put("wait", "You hold your position.\n");
		put("nonHostile", "You cannot strike a peaceful target!");
		put("defendHostile", "You cannot guard an enemy!");
		put("cantFlee", "You lack the means to withdraw");
		put("canFlee", "You withdraw from the Encounter!");
		put("cantHeal", "Player has no need for healing");
		put("canHeal", "Player restored %s " + call("health"));
	}

	public String call(String query) {
		return get(query);
	}

	public ArrayList<String> getDropWords() {
		return dropWords;
	}
}