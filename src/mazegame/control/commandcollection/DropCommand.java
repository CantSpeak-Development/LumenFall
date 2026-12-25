package mazegame.control.commandcollection;

import mazegame.LocalLanguage;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.entity.FiniteInventory;
import mazegame.entity.Inventory;
import mazegame.entity.Player;
import mazegame.entity.itemcollection.Item;

public class DropCommand implements Command {


	@Override
	public CommandResponse execute(ParsedInput userInput, Player thePlayer) {
		Inventory scene = thePlayer.getCurrentLocation().getInventory();
		FiniteInventory player = (FiniteInventory)thePlayer.getInventory();
		
		String response = LocalLanguage.instance.call("cantDrop");
		if(userInput.getArguments().size() == 0) {
			return new CommandResponse(LocalLanguage.instance.call("noTarget"));
			}
		
		for (Object argument: userInput.getArguments()) {
			
			Item item = player.findItem(argument.toString());

			if (item != null) {
				if (scene.addItem(item)) {
					player.removeItem(item.getLabel());
					response = String.format(LocalLanguage.instance.call("dropItem"),item.getLabel());
				}
			}
			
		}
		
		
		
		return new CommandResponse(response);
	}

}
