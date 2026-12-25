package mazegame.entity.utility;

import java.util.ArrayList;

import mazegame.LocalLanguage;
import mazegame.entity.Character;
import mazegame.entity.NonPlayer;
import mazegame.entity.Player;

public class TurnQueue {

	private ArrayList<Character> turnList = new ArrayList<>();

	public void insertTurn(Character pc) {
		turnList.add(pc);
		turnList.sort((a, b) -> Integer.compare(b.getAgility(), a.getAgility()));
	}


	public Character getTurnAtIndex(int index) {
		return turnList.get(index);
	}

	public void removeTurn(Character pc) {
		turnList.remove(pc);
	}

	public ArrayList<Character> getTurnList() {
		return turnList;
	}
	
	public ArrayList<Character> getTurnList(boolean isHostile) {
	    ArrayList<Character> result = new ArrayList<>();

	    for (Character chr : turnList) {
	    	if (chr instanceof NonPlayer npc) {
	    		if (npc.getHostile() == isHostile) {
		            result.add(npc);
		        }
	    	} else {
	    		if (!isHostile) {
	    			result.add(chr);
	    		}
	    	}
	    }

	    return result;
	}
	
	public boolean isCombatOver(Player player) {
		for (NonPlayer npc :
			player.getCurrentLocation().getNonPlayerCollection().values()) {

			if (npc.getHostile()) {
				return false;
			}
		}

		return true;
	}
	
	

	public String printNPCStatus() {
		StringBuilder str = new StringBuilder();
		String enemy = "\n";
		String party = "\n";

		for (Character c : turnList) {
			if (!(c instanceof NonPlayer npc)) {
				party += String.format(LocalLanguage.instance.call("combatEntity"),
						c.getName()+" (You)", getHealthDisplay(c));
			} else {
				if (npc.getHostile()) {
					enemy += String.format(LocalLanguage.instance.call("combatEntity"),
							npc.getName(), getHealthDisplay(npc)
							);
				} else {
					party += String.format(LocalLanguage.instance.call("combatEntity"),
							npc.getName(), getHealthDisplay(npc));
				}
			}
		}
		str.append(enemy);
		str.append(party);
		str.append("\n");

		return str.toString();
	}

	private String getHealthDisplay(Character c) {
		String health = String.format(
				LocalLanguage.instance.call("healthRate"),
				c.getCurrentLifePoints(),
				c.getLifePoints()
				);

		if (c.getDefendedAmount() > 0) {
			health += String.format(LocalLanguage.instance.call("defendRate"), c.getDefendedAmount());
		}

		return health;
	}

}
