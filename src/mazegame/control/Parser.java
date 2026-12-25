package mazegame.control;

import java.util.ArrayList;
import java.util.Arrays;

import mazegame.LocalLanguage;

public class Parser {
	private ArrayList<String> validCommands;

	public Parser(ArrayList<String> validCommands) {
		this.validCommands = validCommands;
	}

	public ParsedInput parse(String rawInput) {
		ParsedInput parsedInput = new ParsedInput();

		String lowercaseInput = rawInput.toLowerCase();

		// Split input into tokens, keeping quoted text together.
		ArrayList<String> stringTokens = new ArrayList<String>();

		boolean insideQuotes = false;
		StringBuilder currentToken = new StringBuilder();

		for (int i = 0; i < lowercaseInput.length(); i++) {
			char c = lowercaseInput.charAt(i);

			if (c == '"') {
				insideQuotes = !insideQuotes;
			}
			else if (Character.isWhitespace(c) && !insideQuotes) {
				if (currentToken.length() > 0) {
					stringTokens.add(currentToken.toString());
					currentToken.setLength(0);
				}
			}
			else {
				currentToken.append(c);
			}
		}

		// Add the final token.
		if (currentToken.length() > 0) {
			stringTokens.add(currentToken.toString());
		}

		for (String token : stringTokens) {
			if (validCommands.contains(token)) {
				parsedInput.setCommand(token);
			}
			else if (!LocalLanguage.instance.getDropWords().contains(token)) {
				parsedInput.getArguments().add(token);
			}
		}

		return parsedInput;
	}
}
