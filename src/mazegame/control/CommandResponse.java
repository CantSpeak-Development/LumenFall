package mazegame.control;

public class CommandResponse {
	
	private Boolean finishedGame;
	private boolean advancesCombat;
	private String message;

	
	public CommandResponse(String message) {
		this.message = message;
		finishedGame = false;
	}
	
	public CommandResponse(String message, Boolean quitFlag) {
		this(message);
		finishedGame = quitFlag;
	}
	
	public CommandResponse(String message, boolean quitFlag, boolean advancesCombat) {
		this(message);
		this.finishedGame = quitFlag;
		this.advancesCombat = advancesCombat;
	}
	
	public void SetFinishedGame(Boolean quitFlag) {
		finishedGame = quitFlag;
	}
	
	public boolean isFinishedGame() {
		return finishedGame;
	}
	
	public boolean isAdvancesCombat() {
		return advancesCombat;
	}

	public void setAdvancesCombat(boolean advancesCombat) {
		this.advancesCombat = advancesCombat;
	}

	public String getMessage() {
		return message;
	}
	
	public void setMessage(String message) {
		this.message = message;
	}

}
