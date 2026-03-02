package com.narxoz.rpg.battle;

import java.util.List;

public final class BattleEngine {
    private static BattleEngine instance;

    private BattleEngine() {}

    public static BattleEngine getInstance() {
        if (instance == null) {
            instance = new BattleEngine();
        }
        return instance;
    }

    public EncounterResult runEncounter(List<Combatant> teamA, List<Combatant> teamB) {
        EncounterResult result = new EncounterResult();
        int rounds = 0;
        result.addLog("Жекпе-жек басталды!");

        while (isTeamAlive(teamA) && isTeamAlive(teamB)) {
            rounds++;
            result.addLog("--- " + rounds + "-Раунд ---");

            executeTurn(teamA, teamB, result);
            if (!isTeamAlive(teamB)) break;

            executeTurn(teamB, teamA, result);
        }

        result.setRounds(rounds);
        result.setWinner(isTeamAlive(teamA) ? "Батырлар тобы" : "Жауыздар тобы");
        return result;
    }

    private void executeTurn(List<Combatant> attackers, List<Combatant> defenders, EncounterResult result) {
        for (Combatant attacker : attackers) {
            if (attacker.isAlive()) {
                Combatant target = defenders.stream()
                        .filter(Combatant::isAlive)
                        .findFirst()
                        .orElse(null);

                if (target != null) {
                    int damage = attacker.getAttackPower();
                    target.takeDamage(damage);
                    result.addLog(attacker.getName() + " -> " + target.getName() + " нысанасына " + damage + " шабуыл жасады");
                }
            }
        }
    }

    private boolean isTeamAlive(List<Combatant> team) {
        return team.stream().anyMatch(Combatant::isAlive);
    }
}