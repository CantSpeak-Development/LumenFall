package mazegame;

import mazegame.boundary.IMazeData;
import mazegame.entity.FiniteInventory;
import mazegame.entity.Location;
import mazegame.entity.NonPlayer;
import mazegame.entity.Vendor;
import mazegame.entity.itemcollection.*;
import mazegame.entity.utility.*;

public class HardCodedData implements IMazeData {

	private Location startUp;

	private Location a1;
	private Location a2;
	private Location a3;

	private Location b1;
	private Location b2;
	private Location b3;
	private Location b4;

	private Location c1;
	private Location c2;
	private Location c3;
	
	private NonPlayer finalBoss;

	private LocationCollection locations;

	public HardCodedData() {
		locations = new LocationCollection();

		createScenes();
		populateWeightLimitTable();
		populateStrengthTable();
		populateAgilityTable();
	}

	public Location getStartingLocation() {
		return startUp;
	}

	public void setStartingLocation(Location location) {
		this.startUp = location;
	}

	private void createScenes() {
		assignLocations();
		populateCharacters();
		placeItems();
	}
	
	public NonPlayer getFinalBoss() {
		return finalBoss;
	}

	private void assignLocations() {
		WorldStructure w = new WorldStructure();

		a1 = createLocation(
				"The Arrival Plaza",
				"A bright civic plaza at the edge of the city, surrounded by clean architecture, flowering trees, and softly glowing information displays. People come and go beneath banners celebrating the city's founding, but something about the silence feels unusual.",
				"A welcoming city plaza"
				);

		a2 = createLocation(
				"The Central Hall",
				"A grand transit hall connecting the city's major districts. Sunlight pours through enormous glass panels while elevated walkways and quiet electric vehicles move overhead. At first glance it feels peaceful; beneath that calm lies the sense that something has gone wrong.",
				"A grand central transit hall"
				);

		a3 = createLocation(
				"The Crossroads",
				"The Central Hall opens into a vast crossroads where three districts meet. Signs point toward the Market District and the city's outer battle grounds, while gardens and public sculptures soften the sleek surroundings. It is a place built to bring people together.",
				"A crossroads between districts"
				);

		b1 = createLocation(
				"Market Approach",
				"A lively street leading into the city's commercial district. Independent stalls sit alongside polished storefronts, selling food, equipment, clothing, and curious pieces of modern technology. Bright signs and friendly merchants give the district a welcoming atmosphere.",
				"A busy market street"
				);

		b2 = createVendor(
				"The Armory",
				"A well-appointed shop dedicated to the equipment of adventurers and city defenders. Racks of carefully maintained weapons line the walls, while sturdy armor and shields are displayed beneath bright showroom lights. Everything here is practical, reliable, and built to protect those who venture beyond the city's safe districts.",
				"A well-stocked weapons and armor shop"
				);

		b3 = createVendor(
				"The Apothecary",
				"A welcoming shop filled with healing potions, useful supplies, and practical tools for travelers. Shelves of brightly colored bottles sit alongside neatly arranged adventuring equipment. The proprietor seems accustomed to helping people prepare for dangerous journeys, and knows that a well-prepared traveler is a safe traveler.",
				"A shop for potions and useful items"
				);

		b4 = createLocation(
				"The Transit Gate",
				"A sleek teleportation terminal built into the edge of the Market District. A circular gateway of shimmering light stands within a polished metal frame, surrounded by quiet control panels and destination indicators. The gate can instantly transport authorized travelers to distant parts of the city, but access to its destination is currently restricted.",
				"A restricted teleportation gate"
				);

		c1 = createLocation(
				"Training Grounds",
				"A spacious public training complex where citizens, adventurers, and city defenders practice beneath the watch of automated safety systems. Holographic targets and adaptive arenas make it possible to train for almost any threat.",
				"A modern training complex"
				);

		c2 = createLocation(
				"The Guardian Quarter",
				"A fortified district where the city's defenders maintain their equipment and coordinate emergency response. Despite the imposing architecture, the area is designed around protection rather than intimidation, with gardens, shelters, and public facilities built into the defenses.",
				"The city's defensive quarter"
				);

		c3 = createLocation(
				"The Vanguard Gate",
				"The final stronghold at the edge of the civilized districts. Beyond its enormous gates lies the unknown frontier, where the city's influence gives way to untamed territory. Banners of past heroes hang beside modern security systems, reminding every traveler that courage is still needed even in an age of progress.",
				"The gateway to the frontier"
				);

		w.connect(a1, "south", a2, "north");
		w.connect(a2, "south", a3, "north");

		w.connect(a3, "west", b1, "east");
		w.connect(a3, "southeast", c1, "northwest");

		w.connect(b1, "south", b2, "north");
		w.connect(b1, "north", b3, "south");

		w.connect(b3, "west", b4);
		w.connect(b4, "through", c2);

		w.connect(c1, "south", c2, "north");
		w.connect(c2, "south", c3, "north");

		w.lock(b3, "west", "The path to B4 is locked.");

		setStartingLocation(a1);
	}

	private void populateCharacters() {
		NonPlayer allyTemplate =
				new NonPlayer("-", "A Friend to Join you on your Adventures", true);

		NonPlayer foeTemplate =
				new NonPlayer("-", true, "A Person to fight you");

		NpcDataLoader npcParser =
		        new NpcDataLoader(this::getSpeechLocation);

		NonPlayer bitty = npcParser.load("bitty.txt", allyTemplate);
		NonPlayer a3Ally = npcParser.load("mara.txt", new NonPlayer(allyTemplate, 12, 9, 12));
		NonPlayer b1Ally = npcParser.load("juno.txt", new NonPlayer(allyTemplate, 10, 8, 9));
		NonPlayer c2Ally = npcParser.load("rowan.txt", new NonPlayer(allyTemplate, 16, 11, 10));
		
		fill(a1, bitty, "Bitty");
		fill(a3, a3Ally, "Mara");
		fill(b1, b1Ally, "Juno");
		fill(c2, c2Ally, "Rowan");

		NonPlayer a2Monster = npcParser.load("glitchling.txt", new NonPlayer(
				foeTemplate, 12, 9, 8));
		NonPlayer c1Monster = npcParser.load("riftHound.txt", new NonPlayer(
				foeTemplate, 20, 12, 10));
		NonPlayer c3Monster = npcParser.load("nullWarden.txt", new NonPlayer(
				foeTemplate, 35, 15, 13));

		fill(a2, a2Monster, "Glitchling");
		fill(c1, c1Monster, "Rift Hound");
		fill(c3, c3Monster, "Nullwarden");
		finalBoss = c3Monster;
		
	}

	private void placeItems() {
		WorldStructure w = new WorldStructure();

		Key transitKey = new Key(
				"Transit Key",
				0,
				0,
				"A city-issued access key for restricted transit routes."
				);

		w.lock(
				b3,
				"west",
				transitKey,
				"The Transit Gate accepts the key and powers up."
				);

		fill(a2, transitKey);

		Weapon serviceBlade = new Weapon(
				"Service Blade",
				5,
				10,
				"A dependable all-purpose weapon issued to city adventurers and defenders.",
				5
				);

		Weapon fieldDagger = new Weapon(
				"Field Dagger",
				2,
				6,
				"A compact utility blade designed for quick defense and everyday fieldwork.",
				3
				);

		fill(b2, serviceBlade);
		fill(b2, fieldDagger);

		Armor fieldArmor = new Armor(
				"Field Armor",
				5,
				5,
				"Light protective gear designed for mobility without sacrificing essential protection.",
				2,
				0
				);

		Armor guardianArmor = new Armor(
				"Guardian Armor",
				10,
				10,
				"Reinforced protective armor used by trained city defenders and experienced adventurers.",
				6,
				-6
				);

		fill(b2, fieldArmor);
		fill(b2, guardianArmor);

		Shield utilityShield = new Shield(
				"Utility Shield",
				4,
				5,
				"A lightweight defensive shield built for everyday adventuring and emergency response.",
				0
				);

		Shield guardianShield = new Shield(
				"Guardian Shield",
				8,
				10,
				"A reinforced shield designed to withstand sustained combat and protect those behind it.",
				-4
				);

		fill(b2, utilityShield);
		fill(b2, guardianShield);

		HealingItem recoveryTonic = new HealingItem(
				"Recovery Tonic",
				2,
				5,
				"A concentrated restorative tonic used to recover Vitality after injury."
				);

		fill(b3, recoveryTonic);
		fill(b3, recoveryTonic);
		fill(b3, recoveryTonic);
		fill(b3, recoveryTonic);
		fill(b3, recoveryTonic);
		fill(b3, recoveryTonic);
	}

	public FiniteInventory generateStarterInventory(int str) {
		FiniteInventory inv = new FiniteInventory(str);

		inv.addItem(new Weapon(
				"Training Blade",
				5,
				10,
				"A well-used practice blade, sharpened and ready for real work. It is nothing special, but it is yours now.",
				1
				));

		inv.addItem(new Armor(
				"Field Jacket",
				5,
				5,
				"A lightweight protective jacket made for young adventurers who are still learning the ropes.",
				0,
				0
				));

		inv.addItem(new Shield(
				"Compact Shield",
				5,
				10,
				"A small, lightweight shield that is easy to carry and even easier to underestimate.",
				1
				));

		inv.addItem(new HealingItem(
				"Recovery Tonic",
				2,
				5,
				"A bright, fizzy tonic that helps patch you up after a bad hit. It tastes better than it looks."
				));

		inv.addMoney(11);
		return inv;
	}

	private void fill(Location location, NonPlayer npc, String name) {
		npc.setName(name);
		location.addNpc(name, npc);
	}

	private void fill(Location location, Item item) {
		location.getInventory().addItem(item);
	}

	private Location createLocation(String name, String description, String lite) {
		Location location = new Location(description, name, lite);
		locations.add(location);
		return location;
	}

	private Location createVendor(String name, String description, String lite) {
		Location location = new Vendor(description, name, lite);
		locations.add(location);
		return location;
	}

	public int[] getLocationCount() {
		int total = 0;
		int vendor = 0;

		for (Location location: locations.values()) {
			total++;

			if (location instanceof Vendor) {
				vendor++;
			}
		}

		return new int[] {
				total,
				vendor
		};
	}

	public void populateStrengthTable() {
		StrengthTable strengthModifiers = StrengthTable.getInstance();

		strengthModifiers.setModifier(1, -5);
		strengthModifiers.setModifier(2, -4);
		strengthModifiers.setModifier(3, -4);
		strengthModifiers.setModifier(4, -3);
		strengthModifiers.setModifier(5, -3);
		strengthModifiers.setModifier(6, -2);
		strengthModifiers.setModifier(7, -2);
		strengthModifiers.setModifier(8, -1);
		strengthModifiers.setModifier(9, -1);
		strengthModifiers.setModifier(10, 0);
		strengthModifiers.setModifier(11, 0);
		strengthModifiers.setModifier(12, 1);
		strengthModifiers.setModifier(13, 1);
		strengthModifiers.setModifier(14, 2);
		strengthModifiers.setModifier(15, 2);
		strengthModifiers.setModifier(16, 3);
		strengthModifiers.setModifier(17, 3);
		strengthModifiers.setModifier(18, 4);
		strengthModifiers.setModifier(19, 4);
		strengthModifiers.setModifier(20, 5);
		strengthModifiers.setModifier(21, 5);
		strengthModifiers.setModifier(22, 5);
		strengthModifiers.setModifier(23, 5);
		strengthModifiers.setModifier(24, 5);
		strengthModifiers.setModifier(25, 5);
		strengthModifiers.setModifier(26, 8);
		strengthModifiers.setModifier(27, 8);
		strengthModifiers.setModifier(28, 8);
		strengthModifiers.setModifier(29, 8);
		strengthModifiers.setModifier(30, 10);
		strengthModifiers.setModifier(31, 10);
		strengthModifiers.setModifier(32, 10);
		strengthModifiers.setModifier(33, 10);
		strengthModifiers.setModifier(34, 10);
		strengthModifiers.setModifier(35, 10);
		strengthModifiers.setModifier(36, 12);
		strengthModifiers.setModifier(37, 12);
		strengthModifiers.setModifier(38, 12);
		strengthModifiers.setModifier(39, 12);
		strengthModifiers.setModifier(40, 12);
		strengthModifiers.setModifier(41, 15);
		strengthModifiers.setModifier(42, 15);
		strengthModifiers.setModifier(43, 15);
		strengthModifiers.setModifier(44, 17);
		strengthModifiers.setModifier(45, 17);
		strengthModifiers.setModifier(46, 18);
	}

	public void populateAgilityTable() {
		AgilityTable agilityModifiers = AgilityTable.getInstance();

		agilityModifiers.setModifier(1, -5);
		agilityModifiers.setModifier(2, -5);
		agilityModifiers.setModifier(3, -5);
		agilityModifiers.setModifier(4, -3);
		agilityModifiers.setModifier(5, -3);
		agilityModifiers.setModifier(6, -2);
		agilityModifiers.setModifier(7, -2);
		agilityModifiers.setModifier(8, -1);
		agilityModifiers.setModifier(9, -1);
		agilityModifiers.setModifier(10, 0);
		agilityModifiers.setModifier(11, 0);
		agilityModifiers.setModifier(12, 1);
		agilityModifiers.setModifier(13, 1);
		agilityModifiers.setModifier(14, 2);
		agilityModifiers.setModifier(15, 2);
		agilityModifiers.setModifier(16, 3);
		agilityModifiers.setModifier(17, 3);
		agilityModifiers.setModifier(18, 4);
		agilityModifiers.setModifier(19, 4);
		agilityModifiers.setModifier(20, 6);
		agilityModifiers.setModifier(21, 6);
		agilityModifiers.setModifier(22, 6);
		agilityModifiers.setModifier(23, 6);
		agilityModifiers.setModifier(24, 6);
		agilityModifiers.setModifier(25, 6);
		agilityModifiers.setModifier(26, 8);
		agilityModifiers.setModifier(27, 8);
		agilityModifiers.setModifier(28, 8);
		agilityModifiers.setModifier(29, 8);
		agilityModifiers.setModifier(30, 8);
		agilityModifiers.setModifier(31, 8);
		agilityModifiers.setModifier(32, 11);
		agilityModifiers.setModifier(33, 11);
		agilityModifiers.setModifier(34, 11);
		agilityModifiers.setModifier(35, 11);
		agilityModifiers.setModifier(36, 11);
		agilityModifiers.setModifier(37, 11);
		agilityModifiers.setModifier(38, 13);
		agilityModifiers.setModifier(39, 13);
		agilityModifiers.setModifier(40, 13);
		agilityModifiers.setModifier(41, 13);
		agilityModifiers.setModifier(42, 13);
		agilityModifiers.setModifier(43, 13);
		agilityModifiers.setModifier(44, 15);
		agilityModifiers.setModifier(45, 15);
		agilityModifiers.setModifier(46, 15);
	}

	public void populateWeightLimitTable() {
		WeightLimit weightModifier = WeightLimit.getInstance();

		weightModifier.setModifier(1, 6);
		weightModifier.setModifier(2, 13);
		weightModifier.setModifier(3, 20);
		weightModifier.setModifier(4, 26);
		weightModifier.setModifier(5, 33);
		weightModifier.setModifier(6, 40);
		weightModifier.setModifier(7, 46);
		weightModifier.setModifier(8, 53);
		weightModifier.setModifier(9, 60);
		weightModifier.setModifier(10, 66);
		weightModifier.setModifier(11, 76);
		weightModifier.setModifier(12, 86);
		weightModifier.setModifier(13, 100);
		weightModifier.setModifier(14, 116);
		weightModifier.setModifier(15, 133);
		weightModifier.setModifier(16, 153);
		weightModifier.setModifier(17, 173);
		weightModifier.setModifier(18, 200);
		weightModifier.setModifier(19, 233);
		weightModifier.setModifier(20, 266);
		weightModifier.setModifier(21, 306);
		weightModifier.setModifier(22, 346);
		weightModifier.setModifier(23, 400);
		weightModifier.setModifier(24, 466);
		weightModifier.setModifier(25, 533);
		weightModifier.setModifier(26, 613);
		weightModifier.setModifier(27, 693);
		weightModifier.setModifier(28, 800);
		weightModifier.setModifier(29, 933);
		weightModifier.setModifier(30, 1013);
		weightModifier.setModifier(31, 1093);
		weightModifier.setModifier(32, 1300);
		weightModifier.setModifier(33, 1433);
		weightModifier.setModifier(34, 1513);
		weightModifier.setModifier(35, 1593);
		weightModifier.setModifier(36, 1700);
		weightModifier.setModifier(37, 1833);
		weightModifier.setModifier(38, 1913);
		weightModifier.setModifier(39, 1993);
		weightModifier.setModifier(40, 2100);
		weightModifier.setModifier(41, 2233);
		weightModifier.setModifier(42, 2313);
		weightModifier.setModifier(43, 2393);
		weightModifier.setModifier(44, 2500);
		weightModifier.setModifier(45, 2633);
		weightModifier.setModifier(46, 2713);
	}
	
	private Location getSpeechLocation(String id) {

	    return switch (id) {
	        case "a1" -> a1;
	        case "a2" -> a2;
	        case "a3" -> a3;

	        case "b1" -> b1;
	        case "b2" -> b2;
	        case "b3" -> b3;
	        case "b4" -> b4;

	        case "c1" -> c1;
	        case "c2" -> c2;
	        case "c3" -> c3;

	        default -> throw new IllegalArgumentException(
	            "Unknown NPC speech location: " + id
	        );
	    };
	}

	
}
