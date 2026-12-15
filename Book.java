public class Book {
    private String bookTitle;
    private String authorName;
    private int ID;
    private String[] keywords;



public Book() {
    
    }

    public void setTitle(String bookTitleM){
        
        this.bookTitle = bookTitleM;
    }

    public void setAuthor(String authorNameM) {

        this.authorName = authorNameM;
    }

    public void setID(int IDM){
        
        this.ID = IDM;
    }

    public void setKeywords(String keywordsM){

        this.keywords = keywordsM.split(",");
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


