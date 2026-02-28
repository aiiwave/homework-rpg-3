package com.narxoz.rpg.battle;

import java.util.ArrayList;
import java.util.List;

public class EncounterResult {
    private String winner;
    private int rounds;
    private final List<String> logs = new ArrayList<>();

    public void setWinner(String winner) { this.winner = winner; }
    public void setRounds(int rounds) { this.rounds = rounds; }
    public void addLog(String log) { logs.add(log); }

    public void display() {
        for (String log : logs) {
            System.out.println(log);
        }
        System.out.println("---------------------------");
        System.out.println("Жекпе-жек нәтижесі:");
        System.out.println("Жеңімпаз: " + winner);
        System.out.println("Раундтар саны: " + rounds);
    }
}