public class Main {
    public static void main(String[] args) {
        Book[] books = {
                new Book("Мастер и маргарита", "Булгаков М.", 1967, 4),
                new Book("Собачье сердце", "Булгаков М.", 1925, 4),
                new Book("Собачье сердце 2", "Булгаков М.", 1926, 2),
                new Book("Зеленый слоник", "Светлана баскова", 1999, 1),
                new Book("Собачье сердце 3", "Булгаков М.", 1927, 2),
                new Book("1984", "Оруэлл Д.", 1949, 5),
                new Book("1984", "Оруэлл Д.", 1949, 5),
        };

        books[2].returnBook();

        Library lib = new Library("либа", 10);

        for (int i = 0; i < books.length; i++) {
            lib.addBook(books[i]);
        }

        books[2].borrow();
        books[3].borrow();
        books[4].borrow();

        lib.findByAuthor("Булгаков М.");
        lib.printAvailable();
        lib.getStats();
        System.out.println("Лучшая книга в библиотеке: " + lib.getBestBook().getTitle());
    }
}