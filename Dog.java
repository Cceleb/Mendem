package Mendem;

public class Dog extends Animal implements Tracking {
    @Override
    public void makeSound() {
        System.out.println("This Dog is making noise");
    }

    @Override
    public void locate() {
        System.out.println("This Dog is being located");
    }
}