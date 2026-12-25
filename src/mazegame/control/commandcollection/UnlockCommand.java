package mazegame.control.commandcollection;

import mazegame.LocalLanguage;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.entity.Player;
import mazegame.entity.Exit;
import mazegame.entity.Location;
import mazegame.entity.itemcollection.Item;
import mazegame.entity.itemcollection.Key;

public class UnlockCommand implements Command {

	public CommandResponse execute(ParsedInput userInput, Player thePlayer) {
		Location scene = thePlayer.getCurrentLocation();

		if (userInput.getArguments().size() == 0) {
			return new CommandResponse(LocalLanguage.instance.call("noTarget"));
		}

		for (Object argument : userInput.getArguments()) {

			String query = argument.toString();

			if (!scene.getExitCollection().containsExit(query)) {
				return new CommandResponse(LocalLanguage.instance.call("noExit"));
			}

			Exit theExit = scene.getExitCollection().getExit(query);

			boolean hasKey = false;

			for (Item item : thePlayer.getInventory().getItemList().values()) {
				if (item instanceof Key key) {
					hasKey = true;

					// Check whether this key works for this room and exit
					if (key.containsRoom(scene.getLabel())
							&& key.containsExit(scene.getLabel(), query)) {

						String path = key.getExits(scene.getLabel()).get(query);

						// Unlock the exit
						if (theExit.IsLocked()) {
							theExit.setIsLocked(false);
							return new CommandResponse(path);

						} else {
							return new CommandResponse(LocalLanguage.instance.call("notLock"));
						}
					}
				}
			}

			if (!hasKey) {
				return new CommandResponse(LocalLanguage.instance.call("lackKey"));
			}

			// Player has a key, but none of their keys work
			return new CommandResponse(LocalLanguage.instance.call("wrongKey"));
		}

		return new CommandResponse(LocalLanguage.instance.call("lackKey"));
	}


}