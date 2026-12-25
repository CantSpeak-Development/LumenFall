package mazegame.control.commandcollection;

import mazegame.LocalLanguage;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.entity.NonPlayer;
import mazegame.entity.Party;
import mazegame.entity.Player;
import mazegame.entity.utility.Combat;
import mazegame.entity.utility.NonPlayerCharacterCollection;

public class DefendCommand implements Command {


	@Override
	public CommandResponse execute(ParsedInput userInput, Player thePlayer) {
		Party party = thePlayer.getM_Party();
		NonPlayerCharacterCollection scene = thePlayer.getCurrentLocation().getNonPlayerCollection();

		if(userInput.getArguments().size() == 0) {
			Combat.instance.Defend(thePlayer, thePlayer);
			return new CommandResponse( String.format(LocalLanguage.instance.call("defend"), thePlayer.getName()), false, true);
		}

		for (Object argument: userInput.getArguments()) {	

			NonPlayer npc = scene.findNPC(argument.toString());

			if(npc != null) {
				if (!npc.getHostile()) {
					Combat.instance.Defend(thePlayer, npc);
					return new CommandResponse (String.format(LocalLanguage.instance.call("defendOther"), thePlayer.getName(), npc.getName()), false, true);
				} else {
					return new CommandResponse (LocalLanguage.instance.call("defendHostile"));
				}
			}
		}

		return new CommandResponse (LocalLanguage.instance.call("noTarget"));
	}

}
