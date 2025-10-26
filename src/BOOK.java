abstract class BOOK {//Abstract class
    //private variable (Encapsulation)
    private String title;
    private String author;
    private  int yearofpublication;
    //constructor
    public BOOK(String title, String author, int yearofpublication){
        this.title=title;
        this.author=author;
        this.yearofpublication=yearofpublication;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getYearofpublication() {
        return yearofpublication;
    }

    public void setYearofpublication(int yearofpublication) {
        this.yearofpublication = yearofpublication;
    }
    public abstract void displaydetails();
}
