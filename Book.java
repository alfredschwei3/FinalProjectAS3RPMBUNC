
public class Book {
    private String bookTitle;
    private String authorName;
    private int ID;
    private String[] keywords;



public Book(int IDM, String bookTitleM, String authorNameM,  String keywordsM) {
    
    }

    public String setTitle(){
        
        this.bookTitle = bookTitle;

        return bookTitle;
    }

    public String setAuthor() {

        this.authorName = authorNameM;
        
        return authorName;
    }

    public int setID(){
        
        this.ID= IDM;
        
        return ID;

    }

    public String[] setKeywords(){
        
        this.keywords = keywordsM.split(",");
        
        return keywords;

    }

    
    public String getTitle() {
        return bookTitle;
    }

    public String getName() {
        return authorName;
    }

    public int getID() {
        return ID;
    }

    public String[] getKeywordStrings() {
        return keywords;
    }

}



