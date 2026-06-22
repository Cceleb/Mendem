//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Animalia {
    public static void main(String[] args) {
//        class Animal {
//            void eat() {
//                System.out.println("eating");
//            }
//        }
//        class Dog extends Animal {
//            void bark() {
//                System.out.println("barking");
//            }
//        }

//        class Cat extends Animal {
//            void meow() {
//                System.out.println("meowing");
//            }
//            void eat() {
//                System.out.println("eating fish");
//            }
//        }
        abstract class Animal {
            abstract void makeSound();

            void eat() {
                System.out.println("This Animal is eating");
            }
        }

        interface Tracking {
            void locate();
        }
        class Dog extends Animal implements Tracking {
            void makeSound() {
                System.out.println("This Dog is making noise");
            }
            public void locate() {
                System.out.println("This Dog is being located");
            }
        }
        class Cat extends Animal implements Tracking {
            void makeSound() {
                System.out.println("This Cat is making noise");
            }

            @Override
            public void locate() {
                System.out.println("This Cat is being located");
            }
        }

        Dog myDog = new Dog();
        myDog.eat();
        myDog.makeSound();
        myDog.locate();
        Cat myCat = new Cat();
        myCat.eat();
        myCat.makeSound();
        myCat.locate();
    }
}


