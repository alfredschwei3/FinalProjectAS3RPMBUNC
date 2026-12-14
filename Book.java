package FinalProjectAS3RPMBUNC;

public class Book {
    private String bookTitle;
    private String authorName;
    private int ID;
    private String[] keywords;



public Book() {
    
    }

    public String setTitle(String bookTitleM){
        
        this.bookTitle = bookTitleM;

        return bookTitle;
    }

    public String setAuthor(String authorNameM) {

        this.authorName = authorNameM;
        
        return this.authorName;
    }

    public int setID(int IDM){
        
        this.ID= IDM;
        
        return this.ID;

    }

    public String[] setKeywords(String keywordsM){

        this.keywords = keywordsM.split(",");

        return this.keywords;
        
    }

    
    public String getTitle() {
        return this.bookTitle;
    }

    public String getName() {
        return this.authorName;
    }

    public int getID() {
        return this.ID;
    }

    public String[] getKeywordStrings() {
        return this.keywords;
    }

}


