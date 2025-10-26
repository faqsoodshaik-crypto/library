 class Magazine extends BOOK implements LibraryOperations {
     private int issueNumber;  //unique property

     public Magazine(String title, String author, int yearofpublication, int issueNumber) {
         super(title, author, yearofpublication);
         this.issueNumber = issueNumber;
     }

     public int getIssueNumber() {
         return issueNumber;
     }

     public void setIssueNumber(int issueNumber) {
         this.issueNumber = issueNumber;
     }
     public void displaydetails(){
         System.out.println("Book Title;"+getTitle());
         System.out.println("Author;"+getAuthor());
         System.out.println("Year:"+getYearofpublication());
         System.out.println("Issue Number:"+issueNumber);
     }
     public void borrowBook(){
         System.out.println("This magazine returned succeessfully.\n");
     }
     public void returnBook(){
         System.out.println("magazine returned successfully.\n");
     }
 }
