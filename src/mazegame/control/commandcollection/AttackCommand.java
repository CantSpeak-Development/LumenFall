package mazegame.control.commandcollection;


import mazegame.LocalLanguage;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.entity.NonPlayer;
import mazegame.entity.Party;
import mazegame.entity.Player;
import mazegame.entity.utility.Combat;
import mazegame.entity.utility.NonPlayerCharacterCollection;

public class AttackCommand implements Command {
	public CommandResponse execute (ParsedInput userInput, Player thePlayer) {
		Party party = thePlayer.getM_Party();
		NonPlayerCharacterCollection scene = thePlayer.getCurrentLocation().getNonPlayerCollection();

		if(userInput.getArguments().size() == 0) {
			return new CommandResponse(LocalLanguage.instance.call("noTarget"));
		}

		for (Object argument: userInput.getArguments()) {	

			NonPlayer npc = scene.findNPC(argument.toString());

			if(npc != null) {
				if (npc.getHostile()) {
					int dmg = Combat.instance.Attack(thePlayer, npc);
					return new CommandResponse (String.format(LocalLanguage.instance.call("attack"), thePlayer.getName(), npc.getName(),dmg), false, true);
				} else {
					return new CommandResponse (LocalLanguage.instance.call("nonHostile"));
				}
			}
		}

		return new CommandResponse (LocalLanguage.instance.call("noTarget"));
	}
}
