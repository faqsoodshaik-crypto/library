 class Novel extends BOOK implements LibraryOperations {
    private String genre;
    public Novel(String title, String author, int yearofpublication, String genre){
        super(title, author, yearofpublication);
        this.genre=genre;
    }

     public String getGenre() {
         return genre;
     }

     public void setGenre(String genre) {
         this.genre = genre;
     }
     @Override
     public void displaydetails(){
         System.out.println("Book Title;"+getTitle());
         System.out.println("Author;"+getAuthor());
         System.out.println("Year:"+getYearofpublication());
         System.out.println("Genre:"+genre);
     }
     public void borrowBook(){
         System.out.println("This novel can be borrowed for 10 day.\n");
     }
     public void returnBook(){
         System.out.println("Novel returned successfully.\n");
     }
 }
