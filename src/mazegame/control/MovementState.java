package mazegame.control;

import mazegame.entity.Location;
import mazegame.entity.Player;
import mazegame.entity.Vendor;
import mazegame.control.commandcollection.*;
import mazegame.entity.NonPlayer;

public class MovementState extends CommandState {
	public MovementState() {
		//Scene Control
		this.getAvailableCommands().put("move", new MoveCommand());
		this.getAvailableCommands().put("look", new LookCommand());

		//Environment Interaction
		this.getAvailableCommands().put("unlock", new UnlockCommand());
		this.getAvailableCommands().put("attack", new AttackCommand());

		//Character Management
		this.getAvailableCommands().put("status", new StatusCommand());
		this.getAvailableCommands().put("equip", new EquipCommand());
		this.getAvailableCommands().put("unequip", new UnequipCommand());
		
		//Party management
		this.getAvailableCommands().put("join", new JoinCommand());
		this.getAvailableCommands().put("leave", new LeaveCommand());
		this.getAvailableCommands().put("talk", new TalkCommand());
		
		//Inventory Management
		this.getAvailableCommands().put("inventory", new InventoryCommand());
		this.getAvailableCommands().put("get", new GetCommand());
		this.getAvailableCommands().put("drop", new DropCommand());
		this.getAvailableCommands().put("use", new UseCommand());

		//Standards
		this.getAvailableCommands().put("getmazestatus", new GetMazeStatusCommand());
		this.getAvailableCommands().put("help", new HelpCommand());
		this.getAvailableCommands().put("quit", new QuitCommand());
   }

   public CommandState update(Player thePlayer)
   {
	   Location activeScene = thePlayer.getCurrentLocation();
   	CommandState state = null;
	   
	   for (Object obj : activeScene.getNonPlayerCollection().values()) {
		   NonPlayer npc = (NonPlayer)obj;
		   
		   if (npc.getHostile()) {
			   state = new CombatState();
			   //If there's even one hostile Mob in the location, it's a fight
		   }
	   }
	   
       if (activeScene instanceof Vendor)
           state = new CommerceState();
       
       
       if (state == null) {
       	state = new MovementState();
       }
       
       thePlayer.setActiveState(state);
       
       return state;
   }
}

