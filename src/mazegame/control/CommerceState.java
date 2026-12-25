package mazegame.control;

import mazegame.entity.Location;
import mazegame.entity.NonPlayer;
import mazegame.entity.Player;
import mazegame.entity.Vendor;
import mazegame.control.commandcollection.*;
 
public class CommerceState extends CommandState {
 
    public CommerceState()
    {
    	//Scene Control
		this.getAvailableCommands().put("move", new MoveCommand());
		this.getAvailableCommands().put("look", new LookCommand());
		
		//Commerce Control
        this.getAvailableCommands().put("buy", new BuyCommand());
        this.getAvailableCommands().put("sell", new SellCommand());
		
		//Character Management Management
        this.getAvailableCommands().put("unlock", new UnlockCommand());
		this.getAvailableCommands().put("status", new StatusCommand());
		this.getAvailableCommands().put("inventory", new InventoryCommand());
		this.getAvailableCommands().put("use", new UseCommand());
		
		//Party management
		this.getAvailableCommands().put("join", new JoinCommand());
		this.getAvailableCommands().put("leave", new LeaveCommand());
		this.getAvailableCommands().put("talk", new TalkCommand());
		
		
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
