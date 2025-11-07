package day1;

public class Main {
    public static void main(String[] args) {
        Dog dog1 = new Dog("Coco", 9);
        Dog dog2 = new Dog("Coco", 9);

        dog2.bark(12);
        dog1.eat("Hot lava chicken");
        dog2.eat("People");

        System.out.println(dog1);
        System.out.println(dog2);
        
        dog1 = dog2;

        System.out.println(dog1);
        System.out.println(dog2);

        Owner dogMan = new Owner("Steve", dog1);
        dogMan.walkDog(75);
        
        System.out.println(dog1.getAge());
        int c = 5;
        dog1.bark(c);

        
    }
}
