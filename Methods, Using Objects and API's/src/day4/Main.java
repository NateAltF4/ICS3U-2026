package day4;

public class Main {
    public static void main(String[] args) {
        Book wonder = new Book("Wonder", "R.J. Palacio", 310);
        Book hatchet = new Book("Hatchet", "Gary Paulsen", 192);
        LibraryCard madison = new LibraryCard("Madison");
        LibraryCard avery = new LibraryCard("Avery");

        System.out.println(wonder.getSummary());
        madison.checkOutBook(wonder);
        madison.checkOutBook(wonder);
        System.out.println(madison.getBooksCheckedOut());
        System.out.println(madison.getLastBookTitle());

        avery.checkOutBook(hatchet);
        System.out.println(avery.getStatus());
        System.out.println(avery.getLastBookTitle());
    }
}
