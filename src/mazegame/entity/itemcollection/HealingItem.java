package mazegame.entity.itemcollection;

import mazegame.LocalLanguage;
import mazegame.entity.Player;
import mazegame.entity.utility.Combat;

public class HealingItem extends UsefulItem {

	public HealingItem(String label, int value, double weight, String description) {
		super(label, value, weight, description);
	}

	@Override
	public String UseItem(Player thePlayer) {
		super.UseItem(thePlayer);
		//Do a Healing Action
		int delta = Combat.instance.Heal(thePlayer, thePlayer);
		
		if (delta <=0) {
			return LocalLanguage.instance.call("cantHeal");
		}
		
		
		thePlayer.setCurrentLifePoints(thePlayer.getCurrentLifePoints()+delta);
		
		return String.format(LocalLanguage.instance.call("canHeal"), delta);
	}
	
	

}
