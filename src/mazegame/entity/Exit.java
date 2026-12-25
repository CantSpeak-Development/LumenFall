package mazegame.entity;

public class Exit {
	private String description;
	private String lockedDescription;
	private Location destination;
	private Boolean locked;
	
	public Exit (String description, Location destination)
	{
		this.setDescription(description);
		this.setDestination(destination);
		this.locked =false;
	}
	
	public Exit (String description, Location destination, Boolean locked)
	{
		this.setDescription(description);
		this.setDestination(destination);
		this.locked =locked;
	}

	public Location getDestination() {
		return destination;
	}

	public void setDestination(Location destination) {
		this.destination = destination;
	}
	

	public String getLockedDescription() {
		return lockedDescription;
	}

	public void setLockedDescription(String lockedDescription) {
		this.lockedDescription = lockedDescription;
	}

	public String getDescription() {
		
		
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
	
	

	public Boolean IsLocked() {
		return locked;
	}

	public void setIsLocked(Boolean isLocked) {
		this.locked = isLocked;
	}
	
	

}
