package mazegame.entity.utility;

import java.util.HashMap;

import mazegame.LocalLanguage;
import mazegame.entity.NonPlayer;
import mazegame.entity.itemcollection.Item;

public class NonPlayerCharacterCollection extends HashMap<String, NonPlayer> {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public NonPlayerCharacterCollection () {
		super ();
	}
	
	
	public NonPlayer findNPC(String name) {
		for (NonPlayer npc : this.values()) {
			if (npc.getName().equalsIgnoreCase(name)) {
				return npc;
			}
		}
		return null;
	}
	
	public boolean addNPC(String name, NonPlayer entity)
	{
		if (this.containsKey(name)){
			
			return false;
		}
		this.put(name, entity);
		
		return true;
	}
	
	public void removeNPC(NonPlayer npc) {
		this.remove(npc.getName());
	}

	public String toString () {
		StringBuilder returnMsg = new StringBuilder();
        if (this.size() == 0)
            returnMsg.append(LocalLanguage.instance.call("noNpcs"));
        else
        {
            for (String name: this.keySet())
                returnMsg.append(String.format(LocalLanguage.instance.call("entity"),name));
        }
        
        return returnMsg.toString();
	}
}
