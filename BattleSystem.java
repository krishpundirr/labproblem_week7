// File: BattleSystem.java
class Character {
    protected String name;
    public Character(String name) { this.name = name; }
    public void attack() { System.out.println(name + " attacks in a generic way!"); }
}

class Warrior extends Character {
    public Warrior(String name) { super(name); }
    @Override
    public void attack() { System.out.println(name + " swings a mighty sword! 🗡 High defense!"); }
}

class Mage extends Character {
    public Mage(String name) { super(name); }
    @Override
    public void attack() { System.out.println(name + " casts a powerful fireball! 🔥 Uses mana."); }
}

class Archer extends Character {
    public Archer(String name) { super(name); }
    @Override
    public void attack() { System.out.println(name + " shoots arrows from long range! 🏹"); }
}

public class BattleSystem {
    public static void main(String[] args) {
        Character[] army = {
            new Warrior("Thor"),
            new Mage("Merlin"),
            new Archer("Legolas")
        };

        for (Character c : army) {
            c.attack(); // dynamic dispatch in action
        }
    }
}
