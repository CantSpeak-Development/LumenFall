package mazegame.entity;

import mazegame.LocalLanguage;
import mazegame.entity.utility.NonPlayerCharacterCollection;

public class Party extends NonPlayerCharacterCollection{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;


	public Party() {
		super();
	}
	

	public String printStatus() {
		if (this.size() == 0)
            return "";
        StringBuilder response = new StringBuilder();
        response.append(LocalLanguage.instance.call("partyHeader"));
        for (Character npc: this.values()) {
        	response.append(String.format(LocalLanguage.instance.call("partyRow"),
					npc.getName(),
					String.format(
							LocalLanguage.instance.call("healthRate"),npc.getCurrentLifePoints(), npc.getLifePoints()
							)
					)
        			);
        }
        return response.toString();
	}
}
