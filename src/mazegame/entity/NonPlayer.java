package mazegame.entity;

import mazegame.entity.itemcollection.Item;
import mazegame.entity.utility.SpeechLinesCollection;

public class NonPlayer extends Character {

	private Boolean hostile;
	private Boolean joinable;
	private Inventory inventory;
	
	private String description;
	
	private SpeechLinesCollection speech;
	
	public NonPlayer() {
		// TODO Auto-generated constructor stub
	}
	
	public NonPlayer(String name) {
		super(name);
		this.inventory = new Inventory();
		this.speech = new SpeechLinesCollection();
	}
	
	public NonPlayer(NonPlayer npc) {
		super();
		this.setLifePoints(npc.getLifePoints());
		this.setCurrentLifePoints(npc.getLifePoints());
		this.setStrength(npc.getStrength());
		this.setAgility(npc.getAgility());
		this.hostile = npc.hostile;
		this.joinable = npc.joinable;
		this.inventory = npc.inventory;
		this.description = npc.description;
		this.speech = new SpeechLinesCollection();
	}
	
	public NonPlayer(NonPlayer npc,int hp, int str, int agi) {
		this(npc);
		this.setLifePoints(hp);
		this.setCurrentLifePoints(hp);
		this.setStrength(str);
		this.setAgility(agi);
	}

	public NonPlayer(String name, boolean isHostile, String description) {
		this(name);
		this.hostile = isHostile;
		this.setDescription(description);
		this.joinable = true;
	}
	
	public NonPlayer(String name, String description, Boolean joinable) {
		this(name);
		this.hostile = false;
		this.setDescription(description);
		this.joinable = joinable;
	}

	public Boolean getHostile() {
		return hostile;
	}

	public void setHostile(Boolean hostile) {
		this.hostile = hostile;
	}
	

	public Boolean getJoinable() {
		return joinable;
	}

	public void setJoinable(Boolean joinable) {
		this.joinable = joinable;
	}

	public Inventory getInventory() {
		return inventory;
	}

	public void setInventory(Inventory inventory) {
		this.inventory = inventory;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public SpeechLinesCollection getSpeech() {
		return speech;
	}

	public void setSpeech(SpeechLinesCollection speech) {
		this.speech = speech;
	}
	
}
