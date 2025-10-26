public class LibraryManaqgement {
    public static void main(String[] args) {
        BOOK b1 = new TextBook("Java programming","James Gosling",2020,"Computer Science");
        BOOK b2 = new Magazine("Reader's Digest", "John Doe",2024,12);
        BOOK b3 = new Novel("The Silent Sea","Clive Cussler",2010,"Adventure");
        BOOK[] books = { b1, b2, b3};

        for (BOOK book : books){
            book.displaydetails();
            if (book instanceof LibraryOperations){
                ((LibraryOperations)book).borrowBook();
            }
        }
    }
}
