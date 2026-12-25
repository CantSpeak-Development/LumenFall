package mazegame.control;

import java.util.ArrayList;

import mazegame.LocalLanguage;
import mazegame.boundary.IMazeClient;
import mazegame.boundary.IMazeData;
import mazegame.entity.Character;
import mazegame.entity.Location;
import mazegame.entity.NonPlayer;
import mazegame.entity.Party;
import mazegame.entity.Player;
import mazegame.entity.itemcollection.Item;
import mazegame.entity.utility.Combat;
import mazegame.entity.utility.NonPlayerCharacterCollection;
import mazegame.entity.utility.TurnQueue;

public class CombatHandler {

    private IMazeData gameData;
    private Player thePlayer;
    private TurnQueue queue;

    public CombatHandler(IMazeData gameData, IMazeClient gameClient) {
        this.gameData = gameData;
    }

    public CommandResponse handleCombatTurn(
            CommandResponse playerResponse,
            Player thePlayer) {

        this.thePlayer = thePlayer;

        StringBuilder response = new StringBuilder();

        if (!(thePlayer.getActiveState() instanceof CombatState)) {
            queue = null;
            return new CommandResponse(response.toString());
        }

        // Start combat
        if (queue == null) {

            handleTurnOrder(
                    thePlayer.getM_Party(),
                    thePlayer.getCurrentLocation().getNonPlayerCollection()
            );

            response.append(
                    LocalLanguage.instance.call("combatStart")
            );

            response.append(queue.printNPCStatus());

            return new CommandResponse(response.toString());
        }

        if (!playerResponse.isAdvancesCombat()) {
            return new CommandResponse(response.toString());
        }

        /*
         * Process NPC turns.
         */
        for (int i = 0; i < queue.getTurnList().size(); i++) {

            Character chr = queue.getTurnAtIndex(i);

            if (chr instanceof NonPlayer npc) {

                /*
                 * Skip dead NPCs.
                 */
                if (npc.getCurrentLifePoints() <= 0) {
                    continue;
                }

                response.append(
                        handleNPCState(queue, npc)
                );
            }
        }

        /*
         * Remove dead NPCs and display their death dialogue.
         *
         * This must happen before checking whether the
         * final boss has died.
         */
        checkDeadCharacters(response);

        /*
         * FINAL BOSS DEFEATED
         */
        if (gameData.getFinalBoss() != null
                && gameData.getFinalBoss().getCurrentLifePoints() <= 0) {

            response.append(
                    LocalLanguage.instance.call("winGame")
            );

            queue = null;

            return new CommandResponse(
                    response.toString(),
                    true
            );
        }

        /*
         * PLAYER DIED
         */
        if (thePlayer.getCurrentLifePoints() <= 0) {

            response.append(
                    LocalLanguage.instance.call("deathMessage")
            );

            queue = null;

            return new CommandResponse(
                    response.toString(),
                    true
            );
        }

        /*
         * NORMAL COMBAT VICTORY
         *
         * This means all hostile NPCs have been defeated,
         * but the final boss was not the one defeated.
         */
        if (queue.isCombatOver(thePlayer)) {

            queue = null;

            response.append(
                    LocalLanguage.instance.call("winMessage")
            );

            return new CommandResponse(
                    response.toString()
            );
        }

        response.append(
                queue.printNPCStatus()
        );

        return new CommandResponse(
                response.toString()
        );
    }

    private void handleTurnOrder(Party party, NonPlayerCharacterCollection scene) {
        queue = new TurnQueue();
        queue.insertTurn(thePlayer);

        for (NonPlayer npc: party.values()) {
            queue.insertTurn(npc);
        }

        for (NonPlayer npc: scene.values()) {
            if (npc.getHostile()) {
                queue.insertTurn(npc);
            }
        }
    }

    private String handleNPCState(TurnQueue order, Character chr) {
        if (chr instanceof NonPlayer npc) {
            return determineAction(npc, order.getTurnList(!npc.getHostile()));
        }

        return null;
    }

    private String determineAction(NonPlayer npc, ArrayList < Character > targets) {
        double attackChance = 0.6;

        double npcHealthPercent = (double) npc.getCurrentLifePoints() / npc.getLifePoints();

        if (targets == null || targets.isEmpty()) {
            Combat.instance.Defend(npc, npc);

            return String.format(LocalLanguage.instance.call("defend"), npc.getName());
        }

        Character bestTarget = null;
        double bestTargetScore = -Double.MAX_VALUE;

        for (Character target: targets) {
            double targetHealthPercent = (double) target.getCurrentLifePoints() / target.getLifePoints();

            int expectedDamage = Combat.instance.calculateExpectedDamage(target, npc);

            double targetScore = 0;

            if (targetHealthPercent < 0.30) {
                targetScore += 3.0;
            } else if (targetHealthPercent < 0.60) {
                targetScore += 1.0;
            }

            if (expectedDamage > npc.getCurrentLifePoints() * 0.25) {
                targetScore += 2.0;
            }

            if (expectedDamage >= target.getCurrentLifePoints()) {
                targetScore += 5.0;
            }

            if (targetScore > bestTargetScore) {
                bestTargetScore = targetScore;
                bestTarget = target;
            }
        }

        if (npcHealthPercent < 0.30) {
            attackChance -= 0.25;
        }

        if (bestTarget != null) {
            double bestTargetHealthPercent = (double) bestTarget.getCurrentLifePoints() / bestTarget.getLifePoints();

            if (bestTargetHealthPercent < 0.30) {
                attackChance += 0.20;
            }
        }

        attackChance = Math.max(0.0, Math.min(1.0, attackChance));

        if (Math.random() < attackChance && bestTarget != null) {
            int dmg = Combat.instance.Attack(npc, bestTarget);

            return String.format(LocalLanguage.instance.call("attack"), npc.getName(), bestTarget.getName(), dmg);
        }

        Combat.instance.Defend(npc, npc);

        return String.format(LocalLanguage.instance.call("defend"), npc.getName());
    }

    private Boolean checkDeadCharacters(StringBuilder response) {
        for (int i = 0; i < queue.getTurnList().size(); i++) {
            Character chr = queue.getTurnAtIndex(i);

            if (chr.getCurrentLifePoints() <= 0) {
                if (chr instanceof NonPlayer npc) {
                    onDeath(npc, thePlayer.getCurrentLocation(), response);

                    queue.removeTurn(npc);
                    i--;
                } else {
                    return true;
                }
            }
        }

        return false;
    }

    public void onDeath(NonPlayer npc, Location scene, StringBuilder response) {

        String onDeathMessage = npc.getSpeech().get("OnDeath");

        if (onDeathMessage != null && !onDeathMessage.isBlank()) {
            response.append(String.format(LocalLanguage.instance.call("characterLine"), npc.getName(), onDeathMessage));
        }

        for (Item item: npc.getInventory().getItemList().values()) {
            scene.getInventory().addItem(item);
        }

        if (npc.getHostile()) {
            scene.getNonPlayerCollection().removeNPC(npc);
        } else {
            thePlayer.getM_Party().removeNPC(npc);
        }
    }
}