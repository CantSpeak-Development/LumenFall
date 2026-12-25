package mazegame.control.commandcollection;

import mazegame.LocalLanguage;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.entity.FiniteInventory;
import mazegame.entity.Player;
import mazegame.entity.itemcollection.Armor;
import mazegame.entity.itemcollection.Item;
import mazegame.entity.itemcollection.Shield;
import mazegame.entity.itemcollection.Weapon;

public class EquipCommand implements Command {

	public EquipCommand() {
		// TODO Auto-generated constructor stub
	}

	@Override
	public CommandResponse execute(ParsedInput userInput, Player thePlayer) {
	    FiniteInventory player = (FiniteInventory) thePlayer.getInventory();

	    if (userInput.getArguments().isEmpty()) {
	        return new CommandResponse(LocalLanguage.instance.call("noTarget"));
	    }

	    String response = LocalLanguage.instance.call("lackItem");

	    for (Object argument : userInput.getArguments()) {
	        Item item = player.findItem(argument.toString());

	        if (item == null) {
	            continue;
	        }

	        if (item instanceof Shield shield) {
	            if (thePlayer.getM_Shield() != null) {
	                player.addItem(thePlayer.getM_Shield());
	            }

	            thePlayer.setM_Shield(shield);
	            player.removeItem(item.getLabel());
	            response = String.format(LocalLanguage.instance.call("equipItem"),item.getLabel());
	            break;

	        } else if (item instanceof Armor armor) {
	            if (thePlayer.getM_Armor() != null) {
	                player.addItem(thePlayer.getM_Armor());
	            }

	            thePlayer.setM_Armor(armor);
	            player.removeItem(item.getLabel());
	            response = String.format(LocalLanguage.instance.call("equipItem"),item.getLabel());
	            break;

	        } else if (item instanceof Weapon weapon) {
	            if (thePlayer.getM_Weapon() != null) {
	                player.addItem(thePlayer.getM_Weapon());
	            }

	            thePlayer.setM_Weapon(weapon);
	            player.removeItem(item.getLabel());
	            response = String.format(LocalLanguage.instance.call("equipItem"),item.getLabel());
	            break;

	        } else {
	            response = LocalLanguage.instance.call("equipFail");
	            break;
	        }
	    }

	    return new CommandResponse(response);
	}

}
