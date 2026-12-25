package mazegame.control.commandcollection;

import mazegame.LocalLanguage;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.entity.FiniteInventory;
import mazegame.entity.Inventory;
import mazegame.entity.Player;
import mazegame.entity.itemcollection.Item;

public class GetCommand implements Command{

	@Override
	public CommandResponse execute(ParsedInput userInput, Player thePlayer) {
		Inventory scene = thePlayer.getCurrentLocation().getInventory();
		FiniteInventory player = (FiniteInventory)thePlayer.getInventory();
		
		String response = LocalLanguage.instance.call("getFail");
		if(userInput.getArguments().size() == 0) {
			return new CommandResponse(LocalLanguage.instance.call("noTarget"));
			}
		
		for (Object argument: userInput.getArguments()) {
			
			Item item = scene.findItem(argument.toString());

			if (item != null) {
				if (player.addItem(item)) {
					scene.removeItem(item.getLabel());
					response = String.format(LocalLanguage.instance.call("get"), item.getLabel());
				} else {
					response = LocalLanguage.instance.call("overWeight");
				}
			}
			
		}
		
		
		
		return new CommandResponse(response);
	}

}
