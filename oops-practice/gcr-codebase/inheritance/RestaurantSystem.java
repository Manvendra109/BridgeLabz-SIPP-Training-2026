public class RestaurantSystem {
    static class Person {
        protected final String name;
        protected final int id;

        Person(String name, int id) {
            this.name = name;
            this.id = id;
        }

        public void displayPerson() {
            System.out.println("Name: " + name);
            System.out.println("ID: " + id);
        }
    }

    interface Worker {
        void performDuties();
    }

    static class Chef extends Person implements Worker {
        Chef(String name, int id) {
            super(name, id);
        }

        @Override
        public void performDuties() {
            System.out.println(name + " is preparing meals and managing the kitchen.");
        }
    }

    static class Waiter extends Person implements Worker {
        Waiter(String name, int id) {
            super(name, id);
        }

        @Override
        public void performDuties() {
            System.out.println(name + " is taking orders and serving customers.");
        }
    }

    public static void main(String[] args) {
        Chef chef = new Chef("Priya", 301);
        Waiter waiter = new Waiter("Rahul", 302);

        chef.displayPerson();
        chef.performDuties();

        System.out.println();

        waiter.displayPerson();
        waiter.performDuties();
    }
}