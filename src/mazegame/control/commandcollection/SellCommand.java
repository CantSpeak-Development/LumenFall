package mazegame.control.commandcollection;

import mazegame.LocalLanguage;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.entity.FiniteInventory;
import mazegame.entity.Inventory;
import mazegame.entity.Player;
import mazegame.entity.itemcollection.Item;

public class SellCommand implements Command {
	
	
	public CommandResponse execute(ParsedInput userInput, Player thePlayer) {
		Inventory merchant = thePlayer.getCurrentLocation().getInventory();
	    FiniteInventory player = (FiniteInventory) thePlayer.getInventory();

	    if (userInput.getArguments().isEmpty()) {
	        return new CommandResponse(LocalLanguage.instance.call("noTarget"));
	    }

	    String response = LocalLanguage.instance.call("sellFail");

	    for (Object argument : userInput.getArguments()) {
	        Item item = player.findItem(argument.toString());

	        if (item != null) {
	            player.removeItem(item.getLabel());
	            merchant.addItem(item);
	            player.addMoney(item.getValue());
	            response = String.format(LocalLanguage.instance.call("sellItem"), item.getLabel(), item.getValue());
	            break;
	        }
	    }

	    return new CommandResponse(response);
	}

}
