/**
 * The Library class. Handles storage and retrieval of books.
 *
 * @author Alfred Schweihofer III
 * @email aaschwei@mtu.edu
 * 
 * @author Ryan Morris
 * @email rpmorris@mtu.edu
 *
 * @author Ben Elven
 * @email bdevlen@mtu.edu
 *
 * @date 11/15/2026
 */


import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Library{

    public static void main(String[] args) throws FileNotFoundException{
        Library library = new Library();
        List<Book> booksList;
        booksList = new ArrayList<Book>();

        Scanner scannerChoice = new Scanner(System.in);
        System.out.println("What would you like to search for?");
        System.out.println("1. return a list of all books in the library.");
        System.out.println("2. remove a book from the books list.");
        System.out.println("3. Search for a book by ID.");
        System.out.println("4. return a list of every keyword used in the library");
        System.out.println("5. return a list of all books that were written by an author");
        System.out.println("6. return a list of all books that have a keyword");
        System.out.println("7. return a list of all books that contain a search term.");
        int choice = scannerChoice.nextInt();
        scannerChoice.close();

        if(choice == 1){
            library.getAllBooks(booksList);
        }
        else if(choice == 2){
            Scanner scannerRemover = new Scanner(System.in);
            System.out.println("What book would you like to remove?");
            String UserInputRemover = scannerRemover.next();
            library.removeBook(booksList, UserInputRemover);
            scannerRemover.close();
        
        }
        else if(choice == 3){
           Scanner scannerID = new Scanner(System.in);
            System.out.println("What ID is the book you're looking for?");
            int UserInputID = scannerID.nextInt();
            library.getBookById(booksList, UserInputID);
            scannerID.close();
        }
        else if(choice == 4){
            library.getAllKeywords(booksList);
        }
        else if(choice == 5){
            Scanner scannerAuthor = new Scanner(System.in);
            System.out.println("What author would you like to search for?");
            String UserInputAuthor = scannerAuthor.next();
            ArrayList<String> allBooksByAuthor = getAllBooksByAuthor(booksList, UserInputAuthor);
            scannerAuthor.close();
        }
        else if(choice == 6){
            Scanner scanner = new Scanner(System.in);
            System.out.println("What keyword would you like to search for?");
            String UserInput = scanner.nextLine();
            ArrayList<String> allBooksWithKeywords = getAllBooksWithKeyword(booksList, UserInput);
            scanner.close();
        }
        else if(choice == 7){
            Scanner scanner = new Scanner(System.in);
            System.out.println("What title would you like to search for?");
            String UserInput = scanner.nextLine();
            ArrayList<String> allBooksWithTitleLike = getAllBooksWithTitleLike(booksList, UserInput);
            scanner.close();
        }
        else{
            System.out.println("not a valid choice, pick again");
        }
        
        
        try(Scanner fileScanner = new Scanner(loadBooks("librarybooks.txt"))){
            String firstLine = fileScanner.nextLine();
            
            while(fileScanner.hasNextLine()){
                Book books = new Book();
                books.setID(Integer.valueOf(fileScanner.nextLine()));
                books.setTitle(fileScanner.nextLine());
                books.setAuthor(fileScanner.nextLine());
                books.setKeywords(fileScanner.nextLine());
                Scanner scanner = new Scanner(System.in);
        System.out.println("What keyword would you like to search for?");
        String UserInput = scanner.nextLine();
        ArrayList<String> allBooksWithKeywords = getAllBooksWithKeyword(booksList, UserInput);
        scanner.close();
                Scanner scannerID = new Scanner(System.in);
        System.out.println("What ID is the book you're looking for?");
        int UserInputID = scanner.nextInt();
        library.getBookById(booksList, UserInputID);
        scannerID.close();
                Scanner scannerAuthor = new Scanner(System.in);
        System.out.println("What author would you like to search for?");
        String UserInputAuthor = scanner.nextLine();
        ArrayList<String> allBooksByAuthor = getAllBooksByAuthor(booksList, UserInputAuthor);
        scannerAuthor.close();
                booksList.add(books);
            }          
        }

        //System.out.println(booksList.size());
        System.out.println(getAllKeywords(booksList)[40]);//fantasy fiction
        //System.out.println(getAllKeywords(booksList)[21]);//greek mythology
        
    }

    public static File loadBooks(String fileNameM){
        File libraryBooksFile = new File(fileNameM);
        return libraryBooksFile;
    }
    
//This code works by making a new String Array, and then collecting all of the Book Objects that are in the string
//We made sure to set the length to < the super list of books, so that when books are removed this stays unaffected
    public static ArrayList<String> getAllBooks(List<Book> booksListM){
        ArrayList<String>allBooks = new ArrayList<String>();
        for(int i = 0; i < booksListM.size(); i++){
            allBooks.add(booksListM.get(i).getTitle());
            

        }
        return allBooks;
    }
//This bit right here removes books from the super list of all book objects
//This goes through, and looks for a book with the name that you enter, and it finds and removes that object
    public void removeBook(List<Book> booksListM, String search){
        for (int i = 0; i < booksListM.size(); i++){
            if(search .equals(booksListM.get(i).getTitle())){
                booksListM.remove(i);
            }
        }
    
    }

    /*
    finds the book data with the coresponding ID to the users input
    @param booksListM the book list imported for our own use
    @param bookID the ID the user is searching for
    @return booksbyID all the data on the books with the coresponding ID
    */
    public static ArrayList<String> getBookById(List<Book> booksListM, int bookID){
        ArrayList<String> booksbyID = new ArrayList<String>();
        for(int i = 0; i < booksListM.size(); i++){
            if(bookID == booksListM.get(i).getID()){
                booksbyID.add(String.valueOf(booksListM.get(i).getID()));
                booksbyID.add(booksListM.get(i).getTitle());
                booksbyID.add(booksListM.get(i).getName());
                for(int j = 0; j < booksListM.get(i).getKeywordStrings().length; j++){
                    String[] TKeyWords = booksListM.get(i).getKeywordStrings();
                    booksbyID.add(TKeyWords[j]);
                }
            }
        }
        return booksbyID;
    }

    /*
    gets a list of all of the keywords found in the book list
    @param booksListM the book list imported for our own use
    @return noDupKeyWords all of the keywords excluding duplicates
    */
    public static String[] getAllKeywords(List<Book> booksListM){
        ArrayList<String> keyWords = new ArrayList<String>();
        for (int i = 0; i < booksListM.size(); i++){
            for (int j = 0; j < booksListM.get(i).getKeywordStrings().length; j++){
                String[] tKeyWords = booksListM.get(i).getKeywordStrings();
                keyWords.add(tKeyWords[j]);
            }
        }
        String[] keyWordsTransfer = (String[]) keyWords.toArray(new String[0]);
        String[] noDupKeyWords = Arrays.stream(keyWordsTransfer).distinct().toArray(String[]::new);

        return noDupKeyWords;
    }

    /*prompt user for author
        search through every book and check the author
        if statement to check if author is the same as prompt
        if input author matches the author of a book then it adds to an arraylist
    */
    public static ArrayList<String> getAllBooksByAuthor(List<Book> booksListM, String inputAuthor){
        ArrayList<String> booksFromAuthor = new ArrayList<String>();
        for (int i = 0; i < booksListM.size(); i++) {
            if(inputAuthor.equals(booksListM.get(i).getName())){
                booksFromAuthor.add(String.valueOf(booksListM.get(i).getID()));
                booksFromAuthor.add(booksListM.get(i).getTitle());
                booksFromAuthor.add(booksListM.get(i).getName());
                for (int j = 0; j < booksListM.get(i).getKeywordStrings().length; j++){
                    booksFromAuthor.add(booksListM.get(i).getKeywordStrings()[j]);
                }
            }
        }
        return booksFromAuthor;
    }

    /*
    gets all books with the coresponding keyword
    @param booksListM the book list imported for our own use
    @param userPrompt the users input
    @return bookWKeyWords all books with the coresponding keyword
    */
    public static ArrayList<String> getAllBooksWithKeyword(List<Book> booksListM, String userPrompt){
        ArrayList<String> bookWKeyWords = new ArrayList<String>();
        for(int i = 0; i < booksListM.size(); i++){
            String[] TKeywords = booksListM.get(i).getKeywordStrings();
            for(int j = 0; j < TKeywords.length; j += 4)
            if(userPrompt.equals(TKeywords[j])){
                bookWKeyWords.add(String.valueOf(booksListM.get(i).getID()));
                bookWKeyWords.add(booksListM.get(i).getTitle()); 
                bookWKeyWords.add(booksListM.get(i).getName());
                for (int k = 0; k < booksListM.get(i).getKeywordStrings().length; k++){
                    bookWKeyWords.add(booksListM.get(i).getKeywordStrings()[k]);
                }
            }
        }
        return bookWKeyWords;

    }

    /*
    Finds all books with titles like user prompt
    @param booksListM the book list imported for our own use
    @param userInputM the users input
    @return books all of the books with a title similar to the user input
    */
    public static ArrayList<String> getAllBooksWithTitleLike(List<Book> booksListM, String userInputM){
        ArrayList<String> books = new ArrayList<String>();
        for (int i = 0; i < booksListM.size(); i++){
            if(booksListM.get(i).getTitle().toLowerCase().contains(userInputM.toLowerCase())){
                books.add(booksListM.get(i).getTitle());
            }
        }
        return books;
    }

}
