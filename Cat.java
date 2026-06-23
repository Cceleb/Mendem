package Mendem;

public class Cat extends Animal implements Tracking {
    @Override
    public void makeSound() {
        System.out.println("This Cat is making noise");
    }

    @Override
    public void locate() {
        System.out.println("This Cat is being located");
    }
}
