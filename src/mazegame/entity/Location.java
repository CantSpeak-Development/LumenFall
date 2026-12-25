package mazegame.entity;

import java.util.HashMap;

import mazegame.LocalLanguage;
import mazegame.entity.utility.NonPlayerCharacterCollection;

public class Location {
	//	private HashMap<String, Exit> exits;
	private NonPlayerCharacterCollection characters;
	private Inventory items;
	private ExitCollection exitCollection;
	private String description;
	private String liteDescription;
	private String label;
	
	private boolean hasBeenSeen;

	public Location () {
		exitCollection = new ExitCollection();
		items = new Inventory();
		characters = new NonPlayerCharacterCollection();
		
		hasBeenSeen = false;
	}

	public Location (String description, String label, String liteDescription){
		this();
		this.setDescription(description);
		this.setLabel(label);
		this.liteDescription = liteDescription;
	}

	public boolean addNpc (String npcName, NonPlayer entity){
		if (characters.containsKey(npcName)){
			return false;
		}
		characters.put(npcName, entity);
		
		return true;
	}

	public NonPlayerCharacterCollection getNonPlayerCollection(){
		return characters;
	}

	public Inventory getInventory () {
		return items;
	}

	public ExitCollection getExitCollection () {
		return exitCollection;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getLabel() {
		return label;
	}

	public void setLabel(String label) {
		this.label = label;
	}	


	//public boolean containsExit(String exitLabel) {
	//	return exits.containsKey(exitLabel);
	//}

	//public String availableExits()
	// {
	//      StringBuilder returnMsg = new StringBuilder();
	//     for (Object label: this.exits.keySet())
	//     {
	//        returnMsg.append("[" + label.toString() + "] ");
	//     }
	//     return returnMsg.toString();
	// }


	public String getLiteDescription() {
		return liteDescription;
	}

	public void setLiteDescription(String liteDescription) {
		this.liteDescription = liteDescription;
	}

	public void setCharacters(NonPlayerCharacterCollection characters) {
		this.characters = characters;
	}
	
	

	public Inventory getItems() {
		return items;
	}

	public void setItems(Inventory items) {
		this.items = items;
	}

	public boolean isHasBeenSeen() {
		return hasBeenSeen;
	}

	public void setHasBeenSeen(boolean hasBeenSeen) {
		this.hasBeenSeen = hasBeenSeen;
	}

	public void setExitCollection(ExitCollection exitCollection) {
		this.exitCollection = exitCollection;
	}

	public String toString() {
	    String result = LocalLanguage.instance.call("newLine")
	            + this.label
	            + LocalLanguage.instance.call("newLine")
	            + this.description
	            + LocalLanguage.instance.call("newLine");

	    if (characters.size() > 0) {
	        result += String.format(LocalLanguage.instance.call("collection"),
	        		LocalLanguage.instance.call("nonPlayers"))
	        		+ characters.toString()
	                + LocalLanguage.instance.call("newLine");
	    }
	    
	    if (items.getItemList().size() > 0) {
	        result += String.format(LocalLanguage.instance.call("collection"),
	        		LocalLanguage.instance.call("items"))
	        		+ items.printLiteItemList()
            + LocalLanguage.instance.call("newLine");
	    }

	    result += String.format(LocalLanguage.instance.call("collection"),
        		LocalLanguage.instance.call("exits"))
	    		+ exitCollection.availableExits()
	            + LocalLanguage.instance.call("newLine");

	    return result;
	}

}
