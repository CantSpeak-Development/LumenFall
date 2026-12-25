package mazegame.control.commandcollection;

import mazegame.LocalLanguage;
import mazegame.control.CombatState;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.entity.Player;

public class FleeCommand implements Command {

	public CommandResponse execute(ParsedInput userInput, Player thePlayer) {
		// TODO Auto-generated method stub
		if(thePlayer.getActiveState() instanceof CombatState) {
			
			if(!thePlayer.getInventory().removeMoney(10)) {
				return new CommandResponse(LocalLanguage.instance.call("cantFlee"));
			};
			thePlayer.setCurrentLocation(thePlayer.getSpawn());
			return new CommandResponse(LocalLanguage.instance.call("canFlee"));
		}
		
		return new CommandResponse(LocalLanguage.instance.call("notCombat"));
	}

}
