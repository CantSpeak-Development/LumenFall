package test;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

import mazegame.HardCodedData;
import mazegame.LocalLanguage;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.control.commandcollection.QuitCommand;
import mazegame.entity.Location;
import mazegame.entity.Player;

public class QuitCommandTest {

    private QuitCommand quitCommand;
    private Player player;

    @Before
    public void setUp() {
        quitCommand = new QuitCommand();
        HardCodedData gameData = new HardCodedData();
        gameData.populateStrengthTable();
        gameData.populateAgilityTable();
        gameData.populateWeightLimitTable();
        
        Location battleLocation = new Location();
        

        // Create your actual Player object here.
        player = new Player();
        
        player.setCurrentLocation(battleLocation);
    }

    @Test
    public void testQuitCommand() {

        ParsedInput input = new ParsedInput();

        CommandResponse response =
                quitCommand.execute(input, player);

        assertEquals(
        		LocalLanguage.instance.call("quitLine"),
                response.getMessage()
        );

        assertEquals(
                true,
                response.isFinishedGame()
        );
    }
}
