package mazegame.control;

import mazegame.LocalLanguage;
import mazegame.control.commandcollection.Command;
import mazegame.entity.Player;

public class CommandHandler {
    private CommandState availableCommands;
    
    public CommandHandler () {
        availableCommands = new MovementState();
    }
    
    public CommandResponse processTurn(String userInput, Player thePlayer) {
    	availableCommands = availableCommands.update(thePlayer);
    	thePlayer.setActiveState(availableCommands);
    	ParsedInput validInput = parse(userInput);

    	Command theCommand = (Command) availableCommands.getCommand(validInput.getCommand());

    	if (theCommand == null) {
    		return new CommandResponse((LocalLanguage.instance.call("invalidCommand")));
    	}

    	CommandResponse response = theCommand.execute(validInput, thePlayer);
    	// Player may have changed location/state during the command
    	availableCommands = availableCommands.update(thePlayer);
    	thePlayer.setActiveState(availableCommands);

    	return response;
    }


    
    private ParsedInput parse(String userInput) {
        Parser theParser = new Parser(availableCommands.getLabels());
        return theParser.parse(userInput);
    }
}


