package test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

import mazegame.control.ParsedInput;
import mazegame.control.commandcollection.HelpCommand;
import mazegame.control.CommandResponse;
import mazegame.HardCodedData;
import mazegame.LocalLanguage;
import mazegame.control.CombatState;
import mazegame.entity.Location;
import mazegame.entity.Player;

public class HelpCommandTest {

    private HelpCommand helpCommand;
    private Player player;

    @Before
    public void setUp() {
    	HardCodedData gameData = new HardCodedData();
        gameData.populateStrengthTable();
        gameData.populateAgilityTable();
        gameData.populateWeightLimitTable();
        
        Location battleLocation = new Location();
        

        // Create your actual Player object here.
        player = new Player();
        
        player.setCurrentLocation(battleLocation);
    	
        helpCommand = new HelpCommand();
    }

    @Test
    public void testHelpCommandWithNoArguments() {

        player.setActiveState(new CombatState());

        ParsedInput input = new ParsedInput();

        CommandResponse response =
                helpCommand.execute(input, player);

        String expectedStart = LocalLanguage.instance.call("help");

        assertTrue(
                response.getMessage().startsWith(expectedStart)
        );
    }
}
