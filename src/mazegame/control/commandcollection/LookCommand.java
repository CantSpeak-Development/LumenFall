package mazegame.control.commandcollection;

import mazegame.LocalLanguage;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.entity.Exit;
import mazegame.entity.ExitCollection;
import mazegame.entity.FiniteInventory;
import mazegame.entity.NonPlayer;
import mazegame.entity.Player;
import mazegame.entity.itemcollection.Item;

public class LookCommand implements Command {

	private CommandResponse response;

	public CommandResponse execute(ParsedInput userInput, Player thePlayer) {
		response = new CommandResponse(LocalLanguage.instance.call("failedLook"));
		if(userInput.getArguments().size() == 0) {
			response.setMessage(thePlayer.getCurrentLocation().toString());
			return response;
		}

		//Check the Locations
		for (Object argument: userInput.getArguments()) {
			String query = argument.toString();

			//Check if it's a scene
			if (thePlayer.getCurrentLocation().getExitCollection().containsExit(query)) {
				Exit theExit = thePlayer.getCurrentLocation().getExitCollection().getExit(query);
				return new CommandResponse(theExit.getDescription());
			}

			//Check if in the Inventory
			Item item = thePlayer.getInventory().findItem(query);
			if (item != null) {
				return new CommandResponse(item.getDescription());
			}

			item = thePlayer.getCurrentLocation().getInventory().findItem(query);
			if (item != null) {
				return new CommandResponse(item.getDescription());
			}

			if (thePlayer.getM_Shield() != null &&
					thePlayer.getM_Shield().getLabel().equalsIgnoreCase(query)) {
				return new CommandResponse(thePlayer.getM_Shield().getDescription());
			}

			if (thePlayer.getM_Armor() != null &&
					thePlayer.getM_Armor().getLabel().equalsIgnoreCase(query)) {
				return new CommandResponse(thePlayer.getM_Armor().getDescription());
			}

			if (thePlayer.getM_Weapon() != null &&
					thePlayer.getM_Weapon().getLabel().equalsIgnoreCase(query)) {
				return new CommandResponse(thePlayer.getM_Weapon().getDescription());
			}

			//Check if it's one of the NPCs
			NonPlayer npc = thePlayer.getCurrentLocation().getNonPlayerCollection().findNPC(query);

			if((npc = thePlayer.getCurrentLocation().getNonPlayerCollection().findNPC(query)) != null) {
				return new CommandResponse(npc.getDescription());
			} else if((npc= thePlayer.getM_Party().findNPC(query)) != null) {
				return new CommandResponse(npc.getDescription());
			}
		}

		return response;
	}
}

