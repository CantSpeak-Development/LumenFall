package mazegame.entity.itemcollection;

import mazegame.LocalLanguage;
import mazegame.entity.Player;

public class UsefulItem extends Item {

	public UsefulItem(String label, int value, double weight, String description) {
		super(label, value, weight, description);
	}

	public String UseItem(Player thePlayer) {

		
		return String.format(LocalLanguage.instance.call("strength"),this.getLabel());

	}
}
