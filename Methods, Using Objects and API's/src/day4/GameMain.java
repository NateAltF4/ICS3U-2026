package day4;

public class GameMain {
    public static void main(String[] args) {
        Weapon ironBlade = new Weapon("Iron Blade", 15);
        Weapon shadowBow = new Weapon("Shadow Bow", 12);
        Monster goblin = new Monster("Goblin", 50);
        Monster greenSlime = new Monster("Green Slime", 40);
        Player zara = new Player("Zara", ironBlade);
        Player kai = new Player("Kai", shadowBow);

        System.out.println(zara.getWeaponInfo());
        zara.attack(goblin);
        System.out.println(goblin.getHealth());

        kai.attack(greenSlime);
        System.out.println(greenSlime.getStatus());
        System.out.println(kai.getWeaponInfo());
    }
}
