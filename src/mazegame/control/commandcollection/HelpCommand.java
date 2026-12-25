package mazegame.control.commandcollection;

import mazegame.LocalLanguage;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.entity.Player;

public class HelpCommand implements Command {

	@Override
	public CommandResponse execute(ParsedInput userInput, Player thePlayer) {
		StringBuilder status = new StringBuilder();
		
		status.append(LocalLanguage.instance.call("help"));
		for (String command : thePlayer.getActiveState().getAvailableCommands().keySet()) {
			status.append(String.format(LocalLanguage.instance.call("entity"),command));
		}
		
				
		CommandResponse response= new CommandResponse(status.toString()); 
		return response;
	}

}
