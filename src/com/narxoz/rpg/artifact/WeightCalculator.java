package com.narxoz.rpg.artifact;

public class WeightCalculator implements ArtifactVisitor {

    private int totalWeight = 0;

    @Override
    public void visit(Weapon weapon) {
        totalWeight += weapon.getWeight();
        System.out.println("Weapon weight: " + weapon.getName() + " = " + weapon.getWeight());
    }

    @Override
    public void visit(Potion potion) {
        totalWeight += potion.getWeight();
        System.out.println("Potion weight: " + potion.getName() + " = " + potion.getWeight());
    }

    @Override
    public void visit(Scroll scroll) {
        totalWeight += scroll.getWeight();
        System.out.println("Scroll weight: " + scroll.getName() + " = " + scroll.getWeight());
    }

    @Override
    public void visit(Ring ring) {
        totalWeight += ring.getWeight();
        System.out.println("Ring weight: " + ring.getName() + " = " + ring.getWeight());
    }

    @Override
    public void visit(Armor armor) {
        totalWeight += armor.getWeight();
        System.out.println("Armor weight: " + armor.getName() + " = " + armor.getWeight());
    }

    public int getTotalWeight() {
        return totalWeight;
    }
}