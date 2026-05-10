package com.narxoz.rpg;

import com.narxoz.rpg.artifact.Inventory;
import com.narxoz.rpg.combatant.Hero;
import com.narxoz.rpg.vault.VaultRunResult;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Homework 9 Demo: Visitor + Memento ===");

        Hero hero1 = new Hero("Arman", 100, 50, 20, 5, 100, new Inventory());
        Hero hero2 = new Hero("Dana", 80, 70, 15, 3, 50, new Inventory());

        List<Hero> party = List.of(hero1, hero2);

        ChronomancerEngine engine = new ChronomancerEngine();
        VaultRunResult result = engine.runVault(party);

        System.out.println("\nFinal Result:");
        System.out.println(result);
    }
}