package mazegame.control;

import mazegame.LocalLanguage;
import mazegame.boundary.IMazeClient;
import mazegame.boundary.IMazeData;
import mazegame.entity.Player;
import mazegame.entity.utility.DiceRoller;

public class DungeonMaster {
	private IMazeClient gameClient;
	private IMazeData gameData;
	private Player thePlayer;

	private CommandHandler playerTurnHandler;
	private CombatHandler combatHandler;

	public DungeonMaster(IMazeData gameData, IMazeClient gameClient) {
		this.gameData = gameData;
		this.gameClient = gameClient;

		playerTurnHandler = new CommandHandler();
		combatHandler = new CombatHandler(gameData, gameClient);
	}

	public void printWelcome() {
		gameClient.playerMessage(LocalLanguage.instance.call("welcomeMessage"));
	}

	public void setupPlayer() {
		String playerName = gameClient.getReply(LocalLanguage.instance.call("enterName"));
		thePlayer = new Player(playerName);

		thePlayer.setStrength(DiceRoller.GetInstance().generateAbilityScore());
		thePlayer.setAgility(DiceRoller.GetInstance().generateAbilityScore());


		thePlayer.setInventory(gameData.generateStarterInventory(thePlayer.getStrength()));
		int[] sceneCount= gameData.getLocationCount();
		thePlayer.setLocationCount(sceneCount[0]);
		thePlayer.setVendorCount(sceneCount[1]);

		thePlayer.setSpawn(gameData.getStartingLocation());
		thePlayer.setCurrentLocation(thePlayer.getSpawn());

		//Start Game
		gameClient.playerMessage(String.format(LocalLanguage.instance.call("welcomePlayer"), playerName));
		gameClient.playerMessage(thePlayer.getCurrentLocation().toString());

		// gameClient.getReply("<<Hit Enter to exit>>");
	}


	public void runGame() {
		printWelcome();
		setupPlayer();

		CommandResponse playerResponse;
		do {
			playerResponse = handlePlayerTurn();
			CommandResponse npcResponse = combatHandler.handleCombatTurn(playerResponse, thePlayer);

			if(npcResponse.isFinishedGame()) {
				playerResponse.SetFinishedGame(true);
			}
			
			if (npcResponse != null) {

				gameClient.playerMessage(npcResponse.getMessage());
			}

		} while (!playerResponse.isFinishedGame());
	}

	private CommandResponse handlePlayerTurn() {
		CommandResponse playerResponse = playerTurnHandler.processTurn(gameClient.getCommand(), thePlayer);

		gameClient.playerMessage(playerResponse.getMessage());
		return playerResponse;
	}
}