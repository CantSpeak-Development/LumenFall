package mazegame.entity.itemcollection;

import mazegame.LocalLanguage;

public class Equipment extends Item {

	int strMod;
	int agiMod;
	
	public Equipment(String label, int value, double weight, String description, int strMod, int agiMod) {
		super(label, value, weight, description);
		this.strMod = strMod;
		this.agiMod = agiMod;
	}
	
	public String toString() {
		String item = super.getLabel();
		if (strMod > 0 || agiMod > 0) {
			
			item += " ";
					
			if (strMod > 0) {
				item += LocalLanguage.instance.call("strength")+" +"+ strMod;
			}
			if (strMod > 0 && agiMod > 0) {
				item += ", ";
			}
			
			if (agiMod > 0) {
				item += LocalLanguage.instance.call("agility")+" +"+ agiMod;
			}
			item = String.format(LocalLanguage.instance.call("entity"), item);
		}
		
		return item;
	}
	
	public int getStrMod() {
		return strMod;
	}

	public void setStrMod(int strMod) {
		this.strMod = strMod;
	}

	public int getAgiMod() {
		return agiMod;
	}

	public void setAgiMod(int agiMod) {
		this.agiMod = agiMod;
	}

}
