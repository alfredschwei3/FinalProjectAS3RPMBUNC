package FinalProjectAS3RPMBUNC;

public class Book {
    private String bookTitle;
    private String authorName;
    private int ID;
    private String[] keywords;



public Book() {
    
    }

    public String setTitle(){
        
        this.bookTitle = bookTitle;

        return bookTitle;
    }

    public String setAuthor(String authorNameM) {

        this.authorName = authorNameM;
        
        return authorName;
    }

    public int setID(int IDM){
        
        this.ID= IDM;
        
        return this.ID;

    }

    public String[] setKeywords(String keywordsm){

        this.keywords = keywordsm.split(",");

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


