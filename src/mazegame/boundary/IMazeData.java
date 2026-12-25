package mazegame.boundary;

import mazegame.entity.Location;
import mazegame.entity.NonPlayer;
import mazegame.entity.FiniteInventory;

public interface IMazeData {
	Location getStartingLocation();	
	FiniteInventory generateStarterInventory(int str);
	int[] getLocationCount();
	NonPlayer getFinalBoss();
}
