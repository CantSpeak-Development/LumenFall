package mazegame.entity.itemcollection;

import mazegame.entity.Player;

public abstract class Item {
	
	private String label;
	private int value;
	private double weight;
	private String description;

	public Item (String label, int value, double weight, String description)
	{
		this.label = label;
		this.value = value;
		this.weight = weight;
		this.description = description;
	}

	public String getLabel() {

		return label;
	}
	
	public int getValue() 
	{
		return value;
	}
	
	public double getWeight()
	{
		return weight;
	}
	
	public String getDescription()
	{
		return description;
	}

	@Override
	public String toString() {
		return "Item [label=" + label + ", value=" + value + ", weight=" + weight + ", description=" + description
				+ "]";
	}
	
	
}
