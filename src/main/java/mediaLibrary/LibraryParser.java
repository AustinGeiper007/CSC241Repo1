package mediaLibrary;

import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;
import java.util.ArrayList;

public class LibraryParser extends DefaultHandler {
    // Lists of different medias
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Movie> movies = new ArrayList<>();
    private ArrayList<Game> games = new ArrayList<>();

    // Temp storage for data
    private String title;
    private String bookAuthor;
    private String movieYear;
    private String movieLength;

    @Override
    public void startElement(String uri, String localName, String qName, Attributes attributes) {
        if(qName.equals("book")){
            // when the tag is a book tag, get the title and author
            bookAuthor = attributes.getValue("author");
            title = attributes.getValue("title");

            // Code to check work (comment out later
            //System.out.println("Book Title: " + title);
            //System.out.println("Book author: " + bookAuthor);
        } else if(qName.equals("movie")){
            title = attributes.getValue("title");
            movieYear = attributes.getValue("year");
            movieLength = attributes.getValue("length");

            //System.out.println("Movie Title: " + title);
            //System.out.println("Movie Year: " + movieYear);
            //System.out.println("Movie Length: " + movieLength);
        } else if(qName.equals("game")){
            title = attributes.getValue("title");

            //System.out.println("Game Title: " + title);
        }

    }

    @Override
    public void endElement(String uri, String localName, String qName) {
        if(qName.equals("book")){
            //build the book and add to arraylist
            Book newBook = new Book(title, bookAuthor);
            books.add(newBook);
        } else if(qName.equals("movie")){
            Movie newMovie = new Movie(title, movieYear, movieLength);
            movies.add(newMovie);
        } else if (qName.equals("game")){
            Game newGame = new Game(title);
            games.add(newGame);
        }
        // Clear global vars
        title = "";
        bookAuthor = "";
        movieLength = "";
        movieYear = "";
    }

    @Override
    public void endDocument() {
        // When do parsing, print out library
        System.out.println("Books in the library");
        for (Book b : books){
            System.out.println("   " + b);
        }
        System.out.println("Movies in the library");
        for (Movie m : movies){
            System.out.println("   " + m);
        }
        System.out.println("Games in the library");
        for (Game g : games){
            System.out.println("   " + g);
        }
    }
}
