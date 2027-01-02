package OOPS;

public class PolyMorPhism {

    public static class Dog{

        void speak(){
            System.out.println("Bhau Bhau");
        }


    }
    public static class Cat{

void speak(){
    System.out.println("Meau Meow");
}

    }
    public static class Lion {
        void speak() {
            System.out.println("GHRRRRR");

        }

        public static class Human {
            void speak() {
                System.out.println("Hello");
            }
        }


        public static void main(String[] args) {
            Human h = new Human();
            Dog d= new Dog();
            Cat c=new Cat();
            Lion L= new Lion();


        d.speak();
        h.speak();
        c.speak();
        L.speak();
        }
    }
}
