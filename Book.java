//This creates how the Book will be set up with parameters.
public class Book {
    private String bookTitle; 
    private String authorName;
    private int ID;
    private String[] keywords;



public Book() {
    
    }

    //This sets the book title
    //@param bootTitleM is the book title
    public void setTitle(String bookTitleM){
        
        this.bookTitle = bookTitleM;
    }

    //This sets the author name
    // @param authorNameM is the author name
    public void setAuthor(String authorNameM) {

        this.authorName = authorNameM;
    }

    //This sets the ID
    // @param IDM is the ID
    public void setID(int IDM){
        
        this.ID = IDM;
    }

    //This sets the keywords using a string split to split them up
    //@param keywordsM is the keywords that comes in
    public void setKeywords(String keywordsM){

        this.keywords = keywordsM.split(",");
    }


    //This is a method to call later and get the Title
    public String getTitle() {
        return this.bookTitle;
    }

    //This is a method to call later and get the Author Name
    public String getName() {
        return this.authorName;
    }

    //This is a method to call later and get the ID
    public int getID() {
        return this.ID;
    }

    //This is the method that you can call later and get the Keywords
    public String[] getKeywordStrings() {
        return this.keywords;
    }

}


