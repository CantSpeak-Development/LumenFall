package mazegame.entity.itemcollection;

import java.util.HashMap;

public class Key extends Item {

	private HashMap<String,HashMap<String,String>> exits;

	public Key(String label, int value, double weight, String description) {
		super(label, value, weight, description);
		this.exits = new HashMap<String, HashMap<String,String>>();
	}

	public boolean addExit(String room, String direction, String description) {
		HashMap<String, String> roomExits = exits.get(room);

		if (roomExits == null) {
			roomExits = new HashMap<String, String>();
			exits.put(room, roomExits);
		}

		if (roomExits.containsKey(direction)) {
			return false;
		}

		roomExits.put(direction, description);
		return true;
	}
	
	public boolean containsExit (String room, String direction) {
		return exits.get(room).containsKey(direction);
	}
	
	public String getUnlockDesc(String room, String direction) {
		return exits.get(room).get(direction);
	}
	
	public HashMap<String, String> getExits(String room){
		return exits.get(room);
	}
	

	public boolean containsRoom (String room) {
		return exits.containsKey(room);
	}



}
