package com.narxoz.rpg.artifact;

public class GoldAppraiser implements ArtifactVisitor {

    private int totalValue = 0;

    @Override
    public void visit(Weapon weapon) {
        int value = weapon.getValue() + weapon.getAttackBonus() * 10;
        totalValue += value;
        System.out.println("Weapon appraised: " + weapon.getName() + " = " + value + " gold");
    }

    @Override
    public void visit(Potion potion) {
        int value = potion.getValue() + potion.getHealing() * 2;
        totalValue += value;
        System.out.println("Potion appraised: " + potion.getName() + " = " + value + " gold");
    }

    @Override
    public void visit(Scroll scroll) {
        int value = scroll.getValue() + 30;
        totalValue += value;
        System.out.println("Scroll appraised: " + scroll.getName() + " = " + value + " gold");
    }

    @Override
    public void visit(Ring ring) {
        int value = ring.getValue() + ring.getMagicBonus() * 15;
        totalValue += value;
        System.out.println("Ring appraised: " + ring.getName() + " = " + value + " gold");
    }

    @Override
    public void visit(Armor armor) {
        int value = armor.getValue() + armor.getDefenseBonus() * 12;
        totalValue += value;
        System.out.println("Armor appraised: " + armor.getName() + " = " + value + " gold");
    }

    public int getTotalValue() {
        return totalValue;
    }
}