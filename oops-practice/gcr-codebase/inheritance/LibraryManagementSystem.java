public class LibraryManagementSystem {
    static class Book {
        protected final String title;
        protected final int publicationYear;

        Book(String title, int publicationYear) {
            this.title = title;
            this.publicationYear = publicationYear;
        }

        public void displayInfo() {
            System.out.println("Book Title: " + title);
            System.out.println("Publication Year: " + publicationYear);
        }
    }

    static class Author extends Book {
        private final String name;
        private final String bio;

        Author(String title, int publicationYear, String name, String bio) {
            super(title, publicationYear);
            this.name = name;
            this.bio = bio;
        }

        @Override
        public void displayInfo() {
            super.displayInfo();
            System.out.println("Author Name: " + name);
            System.out.println("Author Bio: " + bio);
        }
    }

    public static void main(String[] args) {
        Author author = new Author("Effective Java", 2018, "Joshua Bloch", "Java expert and former chief Java architect at Sun Microsystems.");
        author.displayInfo();
    }
}