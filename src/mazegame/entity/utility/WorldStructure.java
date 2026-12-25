package mazegame.entity.utility;

import mazegame.LocalLanguage;
import mazegame.entity.Exit;
import mazegame.entity.Location;
import mazegame.entity.itemcollection.Key;

public class WorldStructure {

	//Builders for HardCoded Information
	public void connect(Location source, String direction, Location destination) {
		source.getExitCollection().addExit(
				direction,
				new Exit(
						String.format(LocalLanguage.instance.call("youSee"), destination.getLiteDescription(), direction),
						destination
						)
				);
	}

	public void connect(Location source, String to, Location destination, String from) {
		connect(source, to, destination);
		connect(destination, from, source);
	}
	
	public void lock(Location source, String direction, String description) {
		if (!source.getExitCollection().containsExit(direction.toLowerCase())) {
			return;
		}
		
		source.getExitCollection().getExit(direction.toLowerCase()).setIsLocked(true);
		source.getExitCollection().getExit(direction.toLowerCase()).setLockedDescription(description);
	}
	
	public void lock(Location source, String direction, Key key, String description) {
		key.addExit(source.getLabel(), direction.toLowerCase(), description);
	}
}
