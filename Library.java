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

    public void getAllKeywords(){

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
        
        
        
        try(Scanner fileScanner = new Scanner(loadBooks("librarybooks.txt"))){
            String firstLine = fileScanner.nextLine();
            while(fileScanner.hasNextLine()){
                Book books = new Book();
                books.setID(Integer.valueOf(fileScanner.nextLine()));
                books.setTitle(fileScanner.nextLine());
                books.setAuthor(fileScanner.nextLine());
                books.setKeywords(fileScanner.nextLine());
                System.out.println(books.getID());
                System.out.println(books.getTitle());
                System.out.println(books.getName());
                System.out.println(books.getKeywordStrings());
            }          
        }

        
    
    }

}
