public class Library {
    private String name;
    private Book[] books;
    private int bookCount;
    private int availableBooksCount;

    public Library(String name, int capacity) {
        this.name = name;   // поле = параметр
        this.books = new Book[capacity];
        this.bookCount = 0;
    }

    public void addBook(Book book) {
        if (this.bookCount < this.books.length) {
            this.books[bookCount] = book;
            this.bookCount++;
        }
    }

    public void findByAuthor(String author) {
        Book[] authorBooks = new Book[this.books.length];
        if (bookCount == 0) return;
        int authorBooksCount = 0;
        for (int i = 0; i < this.books.length; i++) {
            if (this.books[i] != null && this.books[i].getAuthor().equals(author)) {
                authorBooks[authorBooksCount] = this.books[i];
                authorBooksCount++;
            }
        }
        if (authorBooksCount > 0) {
            System.out.println("Книги автора \"" + author + "\":");
            for (int i = 0; i < authorBooksCount; i++) {
                System.out.println(authorBooks[i].getTitle() + " (" + authorBooks[i].getYear() + ")");
            }
        } else {
            System.out.println("В библиотеке нет книг автора \"" + author + "\"");
        }
        System.out.println(" ");
    }

    public void updateAvailableBooksCount() {
        for (int i = 0; i < this.books.length; i++) {
            if (this.books[i] != null && this.books[i].getIsAvailable()) this.availableBooksCount++;
        }
    }

    public void printAvailable() {
        Book[] availableBooks = new Book[this.books.length];
        if (bookCount == 0) return;
        int availableBooksCount = 0;
        for (int i = 0; i < this.books.length; i++) {
            if (this.books[i] != null && this.books[i].getIsAvailable()) {
                availableBooks[availableBooksCount] = this.books[i];
                availableBooksCount++;
            }
        }
        if (availableBooksCount > 0) {
            System.out.println("Доступные книги: ");
            for (int i = 0; i < availableBooksCount; i++) {
                System.out.println(availableBooks[i].getTitle() + " (" + availableBooks[i].getYear() + ")");
            }
        } else {
            System.out.println("В библиотеке доступных книг");
        }
        System.out.println(" ");
    }

    public Book getBestBook() {
        if (bookCount > 0) {
            Book maxRatingBook = books[0];
            for (int i = 0; i < books.length; i++) {
                if (books[i].getRating() == 5) {
                    return books[i];
                }
                if (books[i].getRating() > maxRatingBook.getRating()) {
                    maxRatingBook = books[i];
                }
            }
            return maxRatingBook;
        }
        return null;
    }


    public void getStats() {
        updateAvailableBooksCount();
        System.out.println("Библиотека " + name);
        System.out.println("Всего книг: " + bookCount);
        System.out.println("Доступно: " + this.availableBooksCount);
        System.out.println("Выдано: " + (bookCount - this.availableBooksCount));
    }
}

