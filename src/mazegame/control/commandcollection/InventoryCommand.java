package mazegame.control.commandcollection;

import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.entity.Player;

public class InventoryCommand implements Command {

	public CommandResponse execute(ParsedInput userInput, Player thePlayer) {
		
		String inv = thePlayer.getInventory().toString();
		inv += "\n "+ thePlayer.getInventory().printGold();
		inv += "\nCapacity " + (thePlayer.getInventory().getWeight())+"/"+thePlayer.getInventory().getWeightLimit();
		CommandResponse response= new CommandResponse(inv); 
		return response;
	}
}
