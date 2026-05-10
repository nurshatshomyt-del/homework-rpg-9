package com.narxoz.rpg.artifact;

public class EnchantmentScanner implements ArtifactVisitor {

    @Override
    public void visit(Weapon weapon) {
        System.out.println("Weapon enchantment: +" + weapon.getAttackBonus() + " attack");
    }

    @Override
    public void visit(Potion potion) {
        System.out.println("Potion effect: heals " + potion.getHealing() + " HP");
    }

    @Override
    public void visit(Scroll scroll) {
        System.out.println("Scroll spell: " + scroll.getSpellName());
    }

    @Override
    public void visit(Ring ring) {
        System.out.println("Ring magic: +" + ring.getMagicBonus() + " magic");
    }

    @Override
    public void visit(Armor armor) {
        System.out.println("Armor enchantment: +" + armor.getDefenseBonus() + " defense");
    }
}