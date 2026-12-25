package mazegame.entity;

import mazegame.entity.itemcollection.*;
import mazegame.entity.utility.DiceRoller;

public class Character {
	private int agility;
    private int lifePoints;
    private int currentLifePoints;
    private String name;
    private int strength;
    
    private int defence;
    //public Dice m_Dice;
    protected Party m_Party;
    //public Item m_Item;
    protected Shield m_Shield;
    protected Weapon m_Weapon;
    protected Armor m_Armor;
    
    public Character()
    {
    	this.strength = DiceRoller.GetInstance().generateAbilityScore();
    	this.agility = DiceRoller.GetInstance().generateAbilityScore();
    	this.lifePoints = DiceRoller.GetInstance().generateAbilityScore();
    	this.currentLifePoints = this.lifePoints;
    	
    	this.m_Party = new Party();
    }

    public Character(String name)
    {
    	this();
        this.setName(name);
    }

	public int getAgility() {
		return agility;
	}

	public void setAgility(int agility) {
		this.agility = agility;
	}

	public int getLifePoints() {
		return lifePoints;
	}

	public void setLifePoints(int lifePoints) {
		this.lifePoints = lifePoints;
	}

	public int getCurrentLifePoints() {
		return currentLifePoints;
	}

	public void setCurrentLifePoints(int currentLifePoints) {
		this.currentLifePoints = currentLifePoints;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getStrength() {
		return strength;
	}

	public void setStrength(int strength) {
		this.strength = strength;
	}

	public int getDefendedAmount() {
		return defence;
	}

	public void setDefendedAmount(int defence) {
		this.defence = defence;
	}

	public Party getM_Party() {
		return m_Party;
	}

	public void setM_Party(Party m_Party) {
		this.m_Party = m_Party;
	}

	public Shield getM_Shield() {
		return m_Shield;
	}

	public void setM_Shield(Shield m_Shield) {
		this.m_Shield = m_Shield;
	}

	public Weapon getM_Weapon() {
		return m_Weapon;
	}

	public void setM_Weapon(Weapon m_Weapon) {
		this.m_Weapon = m_Weapon;
	}

	public Armor getM_Armor() {
		return m_Armor;
	}

	public void setM_Armor(Armor m_Armor) {
		this.m_Armor = m_Armor;
	}

	@Override
	public String toString() {
		return "Character [name=" + name + "]";
	}
	
	
	
	
	
}


