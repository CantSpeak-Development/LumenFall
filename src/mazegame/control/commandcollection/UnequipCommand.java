package mazegame.control.commandcollection;

import mazegame.LocalLanguage;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.entity.FiniteInventory;
import mazegame.entity.Player;

public class UnequipCommand implements Command {

	public UnequipCommand() {
		// TODO Auto-generated constructor stub
	}

	@Override
	public CommandResponse execute(ParsedInput userInput, Player thePlayer) {
		FiniteInventory player = (FiniteInventory) thePlayer.getInventory();

		if (userInput.getArguments().size() == 0) {
			return new CommandResponse(LocalLanguage.instance.call("noTarget"));
		}

		for (Object argument : userInput.getArguments()) {
			String itemName = argument.toString();

			if (thePlayer.getM_Shield() != null &&
					thePlayer.getM_Shield().getLabel().equalsIgnoreCase(itemName)) {

				player.addItem(thePlayer.getM_Shield());
				thePlayer.setM_Shield(null);

			} else if (thePlayer.getM_Armor() != null &&
					thePlayer.getM_Armor().getLabel().equalsIgnoreCase(itemName)) {

				player.addItem(thePlayer.getM_Armor());
				thePlayer.setM_Armor(null);

			} else if (thePlayer.getM_Weapon() != null &&
					thePlayer.getM_Weapon().getLabel().equalsIgnoreCase(itemName)) {

				player.addItem(thePlayer.getM_Weapon());
				thePlayer.setM_Weapon(null);

			} else {
				return new CommandResponse(LocalLanguage.instance.call("lackunequip"));
			}
		}

		return new CommandResponse(LocalLanguage.instance.call("unequipItem"));
	}


}
