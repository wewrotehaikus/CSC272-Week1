public class DifferenceObjectsClasses {

    // The Dog class is the blueprint.
    static class Dog {

        String name;
        int age;
        String breed;

        // Constructor
        public Dog(String name, int age, String breed) {
            this.name = name;
            this.age = age;
            this.breed = breed;
        }

        // Behavior
        public void bark() {
            System.out.println(name + " says woof!");
        }
    }

    public static void main(String[] args) {

        /*
         * Dog is the class.
         * It acts as a blueprint that defines
         * what information a dog should have.
         */

        Dog enzo = new Dog("Enzo", 1, "Golden Retriever");

        /*
         * enzo is an object.
         * It is a real instance created
         * from the Dog class.
         */

        System.out.println("Name: " + enzo.name);
        System.out.println("Age: " + enzo.age);
        System.out.println("Breed: " + enzo.breed);

        enzo.bark();

        Dog lola = new Dog("Lola", 5, "Boston Terrier");

        System.out.println("Name: " + lola.name);
        lola.bark();
    }
}