package mazegame.entity.utility;

import mazegame.entity.Location;
import mazegame.entity.NonPlayer;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class NpcDataLoader {

    private final Function<String, Location> locationResolver;

    public NpcDataLoader(Function<String, Location> locationResolver) {

        this.locationResolver = locationResolver;
    }

    public NonPlayer load(
            String filename,
            NonPlayer baseline) {

        String name = null;
        String description = "";

        String currentSection = null;

        List<String> currentLines = new ArrayList<>();

        /*
         * Make a new NPC from the baseline.
         *
         * This preserves the baseline NPC's properties while
         * giving this NPC its own SpeechLinesCollection.
         */
        NonPlayer npc = new NonPlayer(baseline);

        try {

            InputStream input =
                    getClass().getResourceAsStream(
                            "/npcs/" + filename
                    );

            if (input == null) {

                throw new RuntimeException(
                        "Could not find NPC file: " + filename
                );
            }

            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(
                                    input,
                                    StandardCharsets.UTF_8
                            )
                    );

            String line;

            while ((line = reader.readLine()) != null) {

                line = line.trim();

                /*
                 * Ignore blank lines.
                 */
                if (line.isEmpty()) {
                    continue;
                }

                /*
                 * NAME:
                 */
                if (line.startsWith("NAME:")) {

                    name = line
                            .substring("NAME:".length())
                            .trim();

                    continue;
                }

                /*
                 * DESCRIPTION:
                 */
                if (line.startsWith("DESCRIPTION:")) {

                    description = line
                            .substring("DESCRIPTION:".length())
                            .trim();

                    continue;
                }

                /*
                 * New section:
                 *
                 * [a1]
                 * [a2]
                 * [onJoin]
                 * [onLeave]
                 * [default]
                 */
                if (line.startsWith("[")
                        && line.endsWith("]")) {

                    /*
                     * Save anything from the previous section.
                     */
                    addDialogue(
                            npc,
                            currentSection,
                            currentLines
                    );

                    currentSection = line.substring(
                            1,
                            line.length() - 1
                    ).trim();

                    currentLines.clear();

                    continue;
                }

                /*
                 * --- separates multiple dialogue lines
                 * belonging to the same section.
                 */
                if (line.equals("---")) {

                    addDialogue(
                            npc,
                            currentSection,
                            currentLines
                    );

                    currentLines.clear();

                    continue;
                }

                /*
                 * Normal dialogue text.
                 */
                currentLines.add(line);
            }

            /*
             * Save the final section.
             */
            addDialogue(
                    npc,
                    currentSection,
                    currentLines
            );

            /*
             * Apply the basic NPC data.
             */
            if (name == null || name.isBlank()) {

                throw new RuntimeException(
                        "NPC file has no NAME: " + filename
                );
            }

            npc.setName(name);
            npc.setDescription(description);

            return npc;

        } catch (IOException e) {

            throw new RuntimeException(
                    "Could not read NPC file: " + filename,
                    e
            );
        }
    }

    private void addDialogue(
            NonPlayer npc,
            String section,
            List<String> lines) {

        if (section == null || lines.isEmpty()) {
            return;
        }

        for (String line : lines) {

            /*
             * Special event dialogue.
             */
            if (section.equals("onJoin")) {

                npc.getSpeech().add(
                        "onJoin",
                        line
                );

            }

            else if (section.equals("onLeave")) {

                npc.getSpeech().add(
                        "onLeave",
                        line
                );

            }
            else if (section.equals("killPlayer")) {

                npc.getSpeech().add(
                        "killPlayer",
                        line
                );
            }

            /*
             * Default dialogue.
             */
            else if (section.equals("default")) {

                npc.getSpeech().add(line);

            }

            /*
             * Location dialogue.
             */
            else {

                Location location =
                        locationResolver.apply(section);

                if (location == null) {

                    throw new RuntimeException(
                            "Unknown NPC speech location: "
                            + section
                    );
                }

                npc.getSpeech().add(
                        location,
                        line
                );
            }
        }
    }
}