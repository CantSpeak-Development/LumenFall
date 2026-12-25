package mazegame.control;

import mazegame.control.commandcollection.*;
import mazegame.entity.Location;
import mazegame.entity.NonPlayer;
import mazegame.entity.Player;
import mazegame.entity.Vendor;

public class CombatState extends CommandState {

	public CombatState() {

		//Environment Interaction
		this.getAvailableCommands().put("attack", new AttackCommand());
		this.getAvailableCommands().put("defend", new DefendCommand());
		this.getAvailableCommands().put("flee", new FleeCommand());
		this.getAvailableCommands().put("wait", new WaitCommand());

		//Character Management
		this.getAvailableCommands().put("status", new StatusCommand());
		this.getAvailableCommands().put("inventory", new InventoryCommand());
		
		this.getAvailableCommands().put("use", new UseCommand());
		this.getAvailableCommands().put("look", new LookCommand());

		//Standards
		this.getAvailableCommands().put("getmazestatus", new GetMazeStatusCommand());
		this.getAvailableCommands().put("help", new HelpCommand());
		this.getAvailableCommands().put("quit", new QuitCommand());
	}

	@Override
	public CommandState update(Player thePlayer) {
		Location activeScene = thePlayer.getCurrentLocation();

		for (Object obj : activeScene.getNonPlayerCollection().values()) {
			NonPlayer npc = (NonPlayer)obj;

			if (npc.getHostile()) {
				return new CombatState();
				//If there's even one hostile Mob in the location, it's a fight
			}
		}

		if (activeScene instanceof Vendor)
			return new CommerceState();

		return new MovementState();

	}}
