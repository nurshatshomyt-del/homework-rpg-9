package com.narxoz.rpg.artifact;

public class CurseDetector implements ArtifactVisitor {

    private int cursedCount = 0;

    @Override
    public void visit(Weapon weapon) {
        if (weapon.getAttackBonus() > 10) {
            cursedCount++;
            System.out.println("Cursed weapon detected: " + weapon.getName());
        } else {
            System.out.println("Weapon is safe: " + weapon.getName());
        }
    }

    @Override
    public void visit(Potion potion) {
        System.out.println("Potion is safe: " + potion.getName());
    }

    @Override
    public void visit(Scroll scroll) {
        if (scroll.getSpellName().toLowerCase().contains("shadow")) {
            cursedCount++;
            System.out.println("Cursed scroll detected: " + scroll.getName());
        } else {
            System.out.println("Scroll is safe: " + scroll.getName());
        }
    }

    @Override
    public void visit(Ring ring) {
        if (ring.getMagicBonus() > 8) {
            cursedCount++;
            System.out.println("Cursed ring detected: " + ring.getName());
        } else {
            System.out.println("Ring is safe: " + ring.getName());
        }
    }

    @Override
    public void visit(Armor armor) {
        System.out.println("Armor is safe: " + armor.getName());
    }

    public int getCursedCount() {
        return cursedCount;
    }
}