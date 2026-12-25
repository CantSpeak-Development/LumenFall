package mazegame.control.commandcollection;

import mazegame.LocalLanguage;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.entity.Player;

public class StatusCommand  implements Command {

	public CommandResponse execute(ParsedInput userInput, Player thePlayer) {

		StringBuilder status = new StringBuilder();		

		status.append(String.format(LocalLanguage.instance.call("status"),
				thePlayer.getName(),
				LocalLanguage.instance.call("health"), String.format(
						LocalLanguage.instance.call("healthRate"),
						thePlayer.getCurrentLifePoints(),thePlayer.getLifePoints()),
				LocalLanguage.instance.call("strength"), thePlayer.getStrength(),
				LocalLanguage.instance.call("agility"), thePlayer.getAgility()
				));
		
		status.append(String.format(LocalLanguage.instance.call("equipped"), 
				(thePlayer.getM_Weapon() == null ? LocalLanguage.instance.call("empty") : thePlayer.getM_Weapon()),
				(thePlayer.getM_Armor() == null ? LocalLanguage.instance.call("empty") : thePlayer.getM_Armor()),
				(thePlayer.getM_Shield() == null ? LocalLanguage.instance.call("empty") : thePlayer.getM_Shield())
				));

		
		status.append(String.format(LocalLanguage.instance.call("inventory"), thePlayer.getInventory().printItemList()));
		status.append(String.format(LocalLanguage.instance.call("party"),thePlayer.getM_Party().printStatus()));

		
		CommandResponse response= new CommandResponse(status.toString()); 
		return response;
	}
}