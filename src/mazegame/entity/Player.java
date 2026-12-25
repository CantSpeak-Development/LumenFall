package mazegame.entity;

import mazegame.control.CommandState;

public class Player extends Character {
    
	private Location currentLocation;
	private FiniteInventory inventory;
	
	
	private int locationCount;
	private int locationsSeen;
	private int vendorCount;
	private int vendorsSeen;
	
	private CommandState activeState;
	private NonPlayer target;
	private Location spawn;
	
	public Player() {
		super();
		this.inventory = new FiniteInventory(this.getStrength());
	}
	
	public Player(String name) {
        super (name);
        this.locationCount = 0;
        this.vendorCount = 0;
    }
	
	public Player(String name, FiniteInventory starterKit, int locationCount, int vendorCount) {
		super(name);
		this.inventory = starterKit;
		this.locationCount = locationCount;
		this.vendorCount = vendorCount;
	}
 
    public Location getCurrentLocation() {
        return currentLocation;
    }

    public void setCurrentLocation(Location currentLocation) {
    	if (currentLocation.isHasBeenSeen()==false) {
    		currentLocation.setHasBeenSeen(true);
    		this.locationsSeen++;
    		if (currentLocation instanceof Vendor) {
    			this.vendorsSeen++;
    		}
    	}
    	
        this.currentLocation = currentLocation;
    }
    

	public Location getSpawn() {
		return spawn;
	}

	public void setSpawn(Location spawn) {
		this.spawn = spawn;
	}

	public FiniteInventory getInventory() {
		return inventory;
	}

	public void setInventory(FiniteInventory inventory) {
		this.inventory = inventory;
	}

	public int getLocationCount() {
		return locationCount;
	}

	public void setLocationCount(int locationCount) {
		this.locationCount = locationCount;
	}

	public int getVendorCount() {
		return vendorCount;
	}

	public void setVendorCount(int vendorCount) {
		this.vendorCount = vendorCount;
	}

	public CommandState getActiveState() {
		return activeState;
	}

	public void setActiveState(CommandState activeState) {
		this.activeState = activeState;
	}

	public int getLocationsSeen() {
		return locationsSeen;
	}

	public void setLocationsSeen(int locationsSeen) {
		this.locationsSeen = locationsSeen;
	}

	public int getVendorsSeen() {
		return vendorsSeen;
	}

	public void setVendorsSeen(int vendorsSeen) {
		this.vendorsSeen = vendorsSeen;
	}

	public NonPlayer getTarget() {
		return target;
	}

	public void setTarget(NonPlayer target) {
		this.target = target;
	}
    
    
}