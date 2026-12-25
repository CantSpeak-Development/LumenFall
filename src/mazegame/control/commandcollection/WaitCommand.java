package mazegame.control.commandcollection;

import mazegame.LocalLanguage;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.entity.Player;

public class WaitCommand implements Command {

	@Override
	public CommandResponse execute(ParsedInput userInput, Player thePlayer) {
		// TODO Auto-generated method stub
		return new CommandResponse (LocalLanguage.instance.call("wait"), false, true);
	}

}
