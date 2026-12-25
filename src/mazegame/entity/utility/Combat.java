package mazegame.entity.utility;

import mazegame.entity.Character;

public class Combat {

	public static Combat instance = new Combat();

	public Combat() {

	}

	public int Attack(Character source, Character target) {
	    int dmgAmount = DiceRoller.GetInstance().roll(1)+ StrengthTable.getInstance().getModifier(source.getStrength());

	    if (source.getM_Weapon() != null) {
	        dmgAmount += source.getM_Weapon().getStrMod();
	    }

	    if (target.getM_Armor() != null) {
	        dmgAmount -= target.getM_Armor().getStrMod();
	    }

	    int recievedAmount = dmgAmount - target.getDefendedAmount();
	    recievedAmount = Math.max(recievedAmount, 0);

	    target.setDefendedAmount(
	        Math.max(target.getDefendedAmount() - dmgAmount, 0)
	    );

	    target.setCurrentLifePoints(
	        target.getCurrentLifePoints() - recievedAmount
	    );

	    return recievedAmount;
	}
	public int Defend(Character source, Character target) {
		target.setDefendedAmount(0);
		int defAmount = AgilityTable.getInstance().getModifier(source.getAgility());
		if (source.getM_Shield() != null) {
			defAmount += source.getM_Shield().getAgiMod();
		}
		
		target.setDefendedAmount(defAmount);  
		return defAmount;
	}

	public int Heal(Character source, Character target) {
		
		int recover = DiceRoller.GetInstance().roll(2);
		
		int delta = Math.min(target.getLifePoints() - target.getCurrentLifePoints(), recover);
		return delta;
	}
	
	public int calculateExpectedDamage(Character source, Character target) {
		int dmgAmount = StrengthTable.getInstance().getModifier(source.getStrength());
		if (source.getM_Weapon() != null) {
			dmgAmount += source.getM_Weapon().getStrMod();
		}
		
		if (target.getM_Armor() != null) {
			dmgAmount -= target.getM_Armor().getStrMod();
		}
		
		
		int recievedAmount = dmgAmount - target.getDefendedAmount() ;
		recievedAmount = Math.max(recievedAmount, 0);		
		return recievedAmount;
	}
}
