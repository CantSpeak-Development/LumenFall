package test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import org.junit.Before;
import org.junit.Test;

import mazegame.HardCodedData;
import mazegame.LocalLanguage;
import mazegame.control.CommandResponse;
import mazegame.control.ParsedInput;
import mazegame.control.commandcollection.UnlockCommand;
import mazegame.entity.Exit;
import mazegame.entity.Location;
import mazegame.entity.Player;
import mazegame.entity.itemcollection.Key;

public class UnlockCommandTest {

    private UnlockCommand unlockCommand;
    private Player player;
    private HardCodedData gameData;

    @Before public void setUp() {
        unlockCommand = new UnlockCommand();
        gameData = new HardCodedData();
        player = new Player();
        player.setCurrentLocation(gameData.getStartingLocation());
    }

    @Test public void testUnlockWithNoTarget() {
        ParsedInput input = new ParsedInput();

        CommandResponse response = unlockCommand.execute(input, player);

        assertEquals(LocalLanguage.instance.call("noTarget"), response.getMessage());
    }

    @Test public void testUnlockWithInvalidExit() {
        ParsedInput input = new ParsedInput();
        input.getArguments().add("definitelyNotAnExit");

        CommandResponse response = unlockCommand.execute(input, player);

        assertEquals(LocalLanguage.instance.call("noExit"), response.getMessage());
    }

    @Test public void testUnlockWithoutKey() {
    	Location location = player.getCurrentLocation();
        Exit exit = new Exit(null, location);
        
        location.getExitCollection().addExit("down", exit);

        location.getExitCollection().getExit("down").setIsLocked(true);

        ParsedInput input = new ParsedInput();
        input.getArguments().add("down");

        CommandResponse response = unlockCommand.execute(input, player);

        assertEquals(LocalLanguage.instance.call("lackKey"), response.getMessage());
    }

    @Test public void testUnlockWithCorrectKey() {
        Location location = player.getCurrentLocation();
        Exit exit = new Exit(null, location);
        
        location.getExitCollection().addExit("down", exit);

        Key key = new Key("BronzeKey", 0, 0, null);

        key.addExit(location.getLabel(), "down", "The Invisible Barrier fades away");

        player.getInventory().addItem(key);

        location.getExitCollection().getExit("down").setIsLocked(true);

        ParsedInput input = new ParsedInput();
        input.getArguments().add("down");

        CommandResponse response = unlockCommand.execute(input, player);

        assertEquals("The Invisible Barrier fades away", response.getMessage());

        assertFalse(location.getExitCollection().getExit("down").IsLocked());
    }


    @Test public void testUnlockAlreadyUnlockedExit() {
    	Location location = player.getCurrentLocation();
        Exit exit = new Exit(null, location);
        
        location.getExitCollection().addExit("down", exit);

        Key key = new Key("BronzeKey", 0, 0, null);

        key.addExit(location.getLabel(), "down", "The Invisible Barrier fades away");

        player.getInventory().addItem(key);

        location.getExitCollection().getExit("down").setIsLocked(false);

        ParsedInput input = new ParsedInput();
        input.getArguments().add("down");

        CommandResponse response = unlockCommand.execute(input, player);

        assertEquals(LocalLanguage.instance.call("notLock"), response.getMessage());
    }
}