package test;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

import mazegame.HardCodedData;
import mazegame.LocalLanguage;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.control.commandcollection.MoveCommand;
import mazegame.entity.Exit;
import mazegame.entity.Location;
import mazegame.entity.Player;

public class MoveCommandTest {

    private MoveCommand moveCommand;
    private Player player;

    @Before
    public void setUp() {
        moveCommand = new MoveCommand();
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
    public void testMoveWithNoDirection() {

        ParsedInput input = new ParsedInput();

        CommandResponse response =
                moveCommand.execute(input, player);

        assertEquals(
        		LocalLanguage.instance.call("noTarget"),
                response.getMessage()
        );
    }

    @Test
    public void testMoveToNonExistentExit() {

        ParsedInput input = new ParsedInput();
        input.getArguments().add("north");

        CommandResponse response =
                moveCommand.execute(input, player);

        assertEquals(
        		LocalLanguage.instance.call("noExit"),
                response.getMessage()
        );
    }

    @Test
    public void testMoveThroughExit() {

        // Create two locations
        Location A1 = new Location(
                "A1",
                "First Location",
                "A1"
        );

        Location A2 = new Location(
                "A2",
                "Second Location",
                "A2"
        );

        // Create an exit from A1 to A2
        Exit exit = new Exit(
                "You see " + A2.getLiteDescription() + " to the down",
                A2
        );

        A1.getExitCollection().addExit(
                "down",
                exit
        );

        // Put the player at A1
        player.setCurrentLocation(A1);
    

        // Tell the player to move down
        ParsedInput input = new ParsedInput();
        input.getArguments().add("down");

        CommandResponse response =
                moveCommand.execute(input, player);

        // Player should now be at A2
        assertEquals(
                A2,
                player.getCurrentLocation()
        );
    }

    @Test
    public void testMoveUsesFirstArgumentOnly() {

        Location A1 = new Location(
                "A1",
                "First Location",
                "A1"
        );

        Location A2 = new Location(
                "A2",
                "Second Location",
                "A2"
        );

        Exit exit = new Exit(
                "You see " + A2.getLiteDescription() + " to the down",
                A2
        );

        A1.getExitCollection().addExit(
                "down",
                exit
        );

        player.setCurrentLocation(A1);

        ParsedInput input = new ParsedInput();

        // The command only uses argument 0
        input.getArguments().add("down");
        input.getArguments().add("somethingElse");

        CommandResponse response =
                moveCommand.execute(input, player);

        assertEquals(
                A2,
                player.getCurrentLocation()
        );
    }
}
