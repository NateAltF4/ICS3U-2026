package day4;

public class Pokemain {
    public static void main(String[] args) {
        Pokemon pikachu = new Pokemon("Pikachu", 12, 35);
        Pokemon charmander = new Pokemon("Charmander", 10, 28);
        Trainer ash = new Trainer("Ash", pikachu);
        Trainer brock = new Trainer("Brock", charmander);
        Item potion = new Item("Potion", 20);

        System.out.println(ash.getPartner());
        System.out.println(ash.getPartnerStatus());
        System.out.println(potion.getInfo());
        ash.useItem(potion);
        System.out.println(pikachu.getStatus());
        System.out.println(brock.getPartnerStatus());
        brock.useItem(potion);
        System.out.println(brock.getPartnerStatus());
    }
}
