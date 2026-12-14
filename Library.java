public class Library{

    public static String[] libraryBooks = "librarybooks.txt".split("//R");

    public static void loadBooks(int j){
        //books.setID(Integer.parseInt(libraryBooks[j]));
        //books.setTitle(libraryBooks[j + 1]);
        //books.setAuthor(libraryBooks[j + 2]);
        //books.setKeywords(libraryBooks[j + 3]);
    }

    public void getAllBooks(){

    }

    public void removeBook(){

    }

    public void getBookById( int idNum){
        for (int i = 1; i < libraryBooks.length; i ++){
            int strToInt = Integer.parseInt(libraryBooks[i * 4]);
            if(strToInt == idNum){
                System.out.println("Book ID: " + i);
                System.out.println(libraryBooks[(i * 4) + 1]);
                System.out.println(libraryBooks[(i * 4) + 2]);
                System.out.println(libraryBooks[(i * 4) + 3]);
            }
        }
    }

    public void getAllKeywords(){

    }

    public void getAllBooksByAuthor(){

    }

    public void getAllBooksWithKeyword(){

    }

    public void getAllBooksWithTitleLike(){
        
    }

    public static void main(String[] args){
        //for (int i = 1; i == Integer.parseInt(librarybooks[0]); i += 4){
        //Book books = new Book();
        //loadBooks(i);
        //}
    }

}
