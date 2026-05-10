package com.narxoz.rpg.vault;

import com.narxoz.rpg.artifact.*;
import com.narxoz.rpg.combatant.Hero;
import com.narxoz.rpg.combatant.HeroMemento;
import com.narxoz.rpg.memento.Caretaker;

import java.util.List;

public class ChronomancerEngine {

    public VaultRunResult runVault(List<Hero> party) {
        System.out.println("=== Chronomancer Vault Started ===");

        Inventory inventory = new Inventory();
        inventory.addArtifact(new Weapon("Dragon Sword", 100, 8, 12));
        inventory.addArtifact(new Potion("Healing Potion", 30, 1, 25));
        inventory.addArtifact(new Scroll("Shadow Curse", 80, 1, "Shadow Blast"));
        inventory.addArtifact(new Ring("Ring of Mana", 120, 1, 9));
        inventory.addArtifact(new Armor("Golden Armor", 150, 15, 10));

        System.out.println("\n--- Gold Appraisal ---");
        GoldAppraiser goldAppraiser = new GoldAppraiser();
        inventory.accept(goldAppraiser);

        System.out.println("\n--- Enchantment Scan ---");
        EnchantmentScanner scanner = new EnchantmentScanner();
        inventory.accept(scanner);

        System.out.println("\n--- Curse Detection ---");
        CurseDetector curseDetector = new CurseDetector();
        inventory.accept(curseDetector);

        System.out.println("\n--- Weight Calculation ---");
        WeightCalculator weightCalculator = new WeightCalculator();
        inventory.accept(weightCalculator);

        Hero hero = party.get(0);
        Caretaker caretaker = new Caretaker();

        System.out.println("\nBefore snapshot:");
        System.out.println(hero);

        HeroMemento snapshot = hero.createMemento();
        caretaker.save(snapshot);

        System.out.println("\nSnapshot saved.");

        System.out.println("\nVault trap activated!");
        hero.takeDamage(40);
        hero.spendMana(10);
        hero.spendGold(20);

        System.out.println("After trap:");
        System.out.println(hero);

        HeroMemento restored = caretaker.undo();
        hero.restoreFromMemento(restored);

        System.out.println("\nTime rewind activated.");
        System.out.println("After restore:");
        System.out.println(hero);

        return new VaultRunResult(
                inventory.size(),
                1,
                1
        );
    }
}