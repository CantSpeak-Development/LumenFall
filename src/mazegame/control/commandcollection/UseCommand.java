package mazegame.control.commandcollection;

import mazegame.LocalLanguage;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.entity.FiniteInventory;
import mazegame.entity.Player;
import mazegame.entity.itemcollection.HealingItem;
import mazegame.entity.itemcollection.Item;
import mazegame.entity.itemcollection.UsefulItem;

public class UseCommand implements Command {

	@Override
	public CommandResponse execute(ParsedInput userInput, Player thePlayer) {
		FiniteInventory player = (FiniteInventory) thePlayer.getInventory();

		if (userInput.getArguments().isEmpty()) {
			return new CommandResponse(LocalLanguage.instance.call("noTarget"));
		}

		String response = "Can't use that here";

		for (Object argument : userInput.getArguments()) {
			Item item = player.findItem(argument.toString());

			if (item != null) {
				if(item instanceof UsefulItem) {
					player.removeItem(item.getLabel());
					UsefulItem uItem = (UsefulItem)item;
					response = uItem.UseItem(thePlayer);
					break;
				}
			}
		}

		return new CommandResponse(response);
	}
}
