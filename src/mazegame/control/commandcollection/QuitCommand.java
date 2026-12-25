package mazegame.control.commandcollection;

import mazegame.LocalLanguage;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.entity.Player;

public class QuitCommand implements Command {

	public QuitCommand() {
	}

	public CommandResponse execute(ParsedInput userInput, Player thePlayer) {
		return new CommandResponse (LocalLanguage.instance.call("quitLine"), true);
	}

}
