import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Library{

    public static File loadBooks(String fileNameM){
        File libraryBooksFile = new File(fileNameM);
        return libraryBooksFile;
    }
    

    public void getAllBooks(){

    }

    public void removeBook(){

    }

    /*
    public void getBookById( int idNum){
        for (int i = 1; i < libraryBooks.length - 1; i ++){
            int strToInt = Integer.parseInt(libraryBooks[(i * 4) - 3]);
            if(strToInt == idNum){
                System.out.println("Book ID: " + i);
                System.out.println(libraryBooks[(i * 4) - 2]);
                System.out.println(libraryBooks[(i * 4) - 1]);
                System.out.println(libraryBooks[i * 4]);
            }
        }
    }
    */

    public static String[] getAllKeywords(List<Book> booksListM){
        String[] keyWords;
        for(int i = 0; i == booksListM.size(); i++){
            booksListM.get(i).getKeywordStrings();

        }
        return booksListM.get(0).getKeywordStrings();
    }

    /*
    public void getAllBooksByAuthor(){
        for (int i = 1; i < libraryBooks.length - 1; i++){
            if(libraryBooks[(i * 4) - 1].equals(author)){
                System.out.println("Book ID: " + libraryBooks[(i * 4) - 2]);
                System.out.println(libraryBooks[(i * 4) - 1]);
                System.out.println(libraryBooks[i * 4]);
                System.out.println(libraryBooks[(i * 4) + 1]);
            }
        }
    }
    */

    public void getAllBooksWithKeyword(){
        

    }

    public void getAllBooksWithTitleLike(){
        
    }

    public static void main(String[] args) throws FileNotFoundException{
        Library library = new Library();
        List<Book> booksList;
        booksList = new ArrayList<Book>();

        
        
        
        try(Scanner fileScanner = new Scanner(loadBooks("librarybooks.txt"))){
            String firstLine = fileScanner.nextLine();
            
            while(fileScanner.hasNextLine()){
                Book books = new Book();
                books.setID(Integer.valueOf(fileScanner.nextLine()));
                books.setTitle(fileScanner.nextLine());
                books.setAuthor(fileScanner.nextLine());
                books.setKeywords(fileScanner.nextLine());
                booksList.add(books);
            }          
        }

        String[] keyWords = getAllKeywords(booksList);
        System.out.println(keyWords[0]);
        System.out.println(keyWords[1]);
        
    
    }

}
