package mazegame.control.commandcollection;

import mazegame.LocalLanguage;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.entity.NonPlayer;
import mazegame.entity.Player;

public class TalkCommand implements Command {

	public CommandResponse execute(ParsedInput userInput, Player thePlayer) {
		String response = LocalLanguage.instance.call("noTarget");

		if(userInput.getArguments().size() == 0) {
			return new CommandResponse(response);
		}
		
		for (Object argument: userInput.getArguments()) {
			String query = argument.toString();

			NonPlayer npc = null;

			if((npc = thePlayer.getCurrentLocation().getNonPlayerCollection().findNPC(query)) != null) {
				response = String.format(LocalLanguage.instance.call("characterLine"), npc.getName(), npc.getSpeech().get(thePlayer.getCurrentLocation()));
				break;
			} else if((npc = thePlayer.getM_Party().findNPC(query)) != null) {
				response = String.format(LocalLanguage.instance.call("characterLine"), npc.getName(), npc.getSpeech().get(thePlayer.getCurrentLocation()));
				break;
			}

			response = LocalLanguage.instance.call("invalidCommand");
		}
		return new CommandResponse(response);
	}

}
