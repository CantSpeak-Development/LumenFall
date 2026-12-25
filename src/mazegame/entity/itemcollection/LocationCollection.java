package mazegame.entity.itemcollection;

import java.util.HashMap;

import mazegame.entity.Location;

public class LocationCollection extends HashMap<String, Location> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	
	public void add(Location location) {
		this.put(location.getLabel(), location);
	}

}
