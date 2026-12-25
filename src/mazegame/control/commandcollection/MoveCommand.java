package mazegame.control.commandcollection;

import mazegame.entity.Player;
import mazegame.LocalLanguage;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.entity.Exit;

public class MoveCommand implements Command {

	public CommandResponse execute (ParsedInput userInput, Player thePlayer) {
		if (userInput.getArguments().size() == 0) {
			return new CommandResponse (LocalLanguage.instance.call("noTarget"));
		}
		String exitLabel = (String) userInput.getArguments().get(0);
   	 	Exit desiredExit = thePlayer.getCurrentLocation().getExitCollection().getExit(exitLabel);
   	 	if (desiredExit == null) {
   	 		return new CommandResponse(LocalLanguage.instance.call("noExit"));
   	 	}
   	 	if(desiredExit.IsLocked()) {
   	 		return new CommandResponse(LocalLanguage.instance.call("exitLock"));
   	 	}
   	 	
   	 	thePlayer.setCurrentLocation(desiredExit.getDestination());
   	 	return new CommandResponse(String.format(LocalLanguage.instance.call("moveSuccess"), exitLabel, thePlayer.getCurrentLocation().toString()));
	}
}

