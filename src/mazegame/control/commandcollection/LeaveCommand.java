package mazegame.control.commandcollection;

import mazegame.LocalLanguage;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.entity.NonPlayer;
import mazegame.entity.Party;
import mazegame.entity.Player;
import mazegame.entity.itemcollection.Item;
import mazegame.entity.utility.NonPlayerCharacterCollection;

public class LeaveCommand implements Command {

	@Override
	public CommandResponse execute(ParsedInput userInput, Player thePlayer) {
		Party party = thePlayer.getM_Party();
		NonPlayerCharacterCollection scene = thePlayer.getCurrentLocation().getNonPlayerCollection();

		if(userInput.getArguments().size() == 0) {
			return new CommandResponse(LocalLanguage.instance.call("noTarget"));
		}

		for (Object argument: userInput.getArguments()) {
			NonPlayer npc = party.findNPC(argument.toString());

			if(npc != null) {
				if(scene.addNPC(npc.getName(), npc)) {
					party.removeNPC(npc);
					String response = String.format(LocalLanguage.instance.call("characterLine"),npc.getName(),npc.getSpeech().get("onLeave"))
		    				+String.format(LocalLanguage.instance.call("leaveSuccess"),npc.getName());
					return new CommandResponse(response);
				}
			}
		}



		return new CommandResponse(LocalLanguage.instance.call("invalidCommand"));
	}

}
