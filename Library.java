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

    
    

    
    public static void loadBooks(){

    }
    

    public void getAllBooks(){

    }

    public void removeBook(){

    }

    public void getBookById(){

    }

    public void getAllKeywords(){

    }

    public void getAllBooksByAuthor(){

    }

    public void getAllBooksWithKeyword(){

    }

    public void getAllBooksWithTitleLike(){
        
    }

    public static void main(String[] args) throws FileNotFoundException{

        File libraryBooksFile = new File("librarybooks.txt");
        
        try(Scanner fileScanner = new Scanner(libraryBooksFile)){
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
