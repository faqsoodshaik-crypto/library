class TextBook extends BOOK implements LibraryOperations{   // subclass of BOOK
    private String subject;
    public TextBook(String title, String author, int yearofpublication, String subject){
        super(title, author, yearofpublication);
        this.subject=subject;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    //@Override
    public void displaydetails(){
        System.out.println("Book Title;"+getTitle());
        System.out.println("Author;"+getAuthor());
        System.out.println("Year:"+getYearofpublication());
        System.out.println("Subject:"+subject);
    }
    public void borrowBook(){
        System.out.println("this textbook can be borrowed for 15 days.\n");
    }
    public void returnBook(){
        System.out.println("Textbook returned successfully.\n");
    }
}
