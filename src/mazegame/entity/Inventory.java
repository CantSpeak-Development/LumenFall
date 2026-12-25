package mazegame.entity;

import java.util.HashMap;

import mazegame.LocalLanguage;
import mazegame.entity.itemcollection.Item;

public class Inventory {

	private Money currency;
	private HashMap<String, Item> itemList;

	public Inventory() {
		itemList = new HashMap<String, Item>();
		currency = new Money();
	}

	public boolean addItem(Item theItem) {
		itemList.put(theItem.getLabel(), theItem);
		return true;
	}

	public Item removeItem(String itemName) {
		if (itemList.containsKey(itemName)) {
			itemList.remove(itemName);
			return itemList.get(itemName);
		} else {
			return null;
		}
	}

	public void addMoney(int goldPieces) {
		currency.Add(goldPieces);
	}

	public boolean removeMoney(int goldPieces) {
		return currency.Subtract(goldPieces);
	}
	
	public void setMoney(int i) {
		currency = new Money(i); 
		
	}
	
	public int getMoney() {
		return currency.getTotal();
		
	}


	public String printItemList() {
		if (itemList.size() == 0)
			return LocalLanguage.instance.call("emptyInventory");
		StringBuilder response = new StringBuilder();
		response.append(LocalLanguage.instance.call("inventoryHeader"));

		for (String item : itemList.keySet()) {
			Item result = itemList.get(item);

			response.append(String.format(LocalLanguage.instance.call("inventoryRow"),
					result.getLabel(),
					result.getValue()+LocalLanguage.instance.call("currency"),
					result.getWeight()+LocalLanguage.instance.call("unit")
					));
		}
		return response.toString();
	}
	
	public String printLiteItemList() {
		if (itemList.size() == 0)
			return LocalLanguage.instance.call("emptyInventory");
        StringBuilder response = new StringBuilder();
        for (String item: itemList.keySet()) {
            response.append(String.format(LocalLanguage.instance.call("entity"), itemList.get(item).getLabel()));
        }
        return response.toString();
	}

	public String printGold() {
		return currency.toString();
	}

	public String toString() {
		return printItemList();
	}

	public HashMap<String, Item> getItemList(){
		return itemList;
	}

	public Item findItem(String itemLabel) {
		for (Item item : itemList.values()) {
			if (item.getLabel().equalsIgnoreCase(itemLabel)) {
				return item;
			}
		}
		return null;
	}

}
