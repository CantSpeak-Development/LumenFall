package mazegame.entity.utility;

import java.util.ArrayList;
import java.util.HashMap;

import mazegame.LocalLanguage;
import mazegame.entity.Location;

public class SpeechLinesCollection extends HashMap<String, ArrayList<String>> {

	private static final long serialVersionUID = 1L;

	public String get(Location scene) {

		String key = "default";
		if(this.containsKey(scene.getLabel())) {
			key = scene.getLabel();
		}

		ArrayList<String> lines = super.get(key);


		if (lines == null || lines.isEmpty()) {
			return LocalLanguage.instance.call("talkNoLine");


		}

		return lines.get((int) (Math.random() * lines.size()))+"\n";
	}

	public String get(String status) {

		if(!this.containsKey(status)) {
			return null;
		}

		ArrayList<String> lines = super.get(status);


		if (lines == null || lines.isEmpty()) {
			return "";


		}

		return lines.get((int) (Math.random() * lines.size()))+"\n";
	}

	public void add(String status, String line) {
		this.computeIfAbsent(status, k -> new ArrayList<>()).add(line);
	}

	public void add(String line) {
		this.computeIfAbsent("default", k -> new ArrayList<>()).add(line);
	}


	public void add(Location location, String line) {
		String scene = "default";
		if (location != null) {
			scene = location.getLabel();
		}

		this.computeIfAbsent(scene, k -> new ArrayList<>()).add(line);
	}


}
