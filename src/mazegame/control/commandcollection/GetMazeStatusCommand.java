package mazegame.control.commandcollection;

import mazegame.LocalLanguage;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.entity.Player;

public class GetMazeStatusCommand implements Command {


	@Override
	public CommandResponse execute(ParsedInput userInput, Player thePlayer) {

		CommandResponse response= new CommandResponse(
				String.format(LocalLanguage.instance.call("mazeStatus"), 
						thePlayer.getActiveState().getClass().getSimpleName(),
						thePlayer.getLocationsSeen(), thePlayer.getLocationCount(),
						thePlayer.getVendorsSeen(), thePlayer.getVendorCount()
						)); 
		return response;
	}

}
