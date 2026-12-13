public class Book {
    private String bookTitle;
    private String authorName;
    private int ID;
    private String[] keywords;



public Book(String bookTitleM, String authorNameM, int IDM, String keywordsM) {
    this.bookTitle = bookTitleM;
    this.authorName = authorNameM;
    this.ID = IDM;
    this.keywords = keywordsM.split(",");

    }

    public String getTitle() {
        return bookTitle;
    }

    public String getaName() {
        return authorName;
    }

    public int ID() {
        return ID;
    }

    public String[] getKeywordStrings() {
        return keywords;
    }











}


