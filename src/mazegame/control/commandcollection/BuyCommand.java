package mazegame.control.commandcollection;

import mazegame.LocalLanguage;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.entity.FiniteInventory;
import mazegame.entity.Inventory;
import mazegame.entity.Player;
import mazegame.entity.itemcollection.Item;


public class BuyCommand implements Command {
	public CommandResponse execute (ParsedInput input, Player thePlayer) {
		Inventory merchant = thePlayer.getCurrentLocation().getInventory();
		FiniteInventory player = (FiniteInventory)thePlayer.getInventory();

		if(input.getArguments().size() == 0) {
			return new CommandResponse(merchant.toString());
		}

		String response = LocalLanguage.instance.call("getFail");
		for (Object argument: input.getArguments()) {

			Item item = merchant.findItem(argument.toString());

			if (item != null) {
				if (player.removeMoney(item.getValue())) {
					if (player.addItem(item)) {

						merchant.removeItem(item.getLabel());
						response = String.format(LocalLanguage.instance.call("buyItem"), item.getLabel(), item.getValue());
					} 
					else 
					{	
						response = LocalLanguage.instance.call("overWeight");
						//Refund the Money
						player.addMoney(item.getValue());
					}
				} 
				else
				{
					response = String.format(LocalLanguage.instance.call("tooBroke"), argument.toString());
				}
			} 
			else 
			{
				response = String.format(LocalLanguage.instance.call("notSale"), argument.toString());
			}

		}

		return new CommandResponse(response);
	}
}
