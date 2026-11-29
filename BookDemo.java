
import java.util.Scanner;

class Book
{
    int bookID;
    String title;
    String author;
    double price;

    static int totalBooks = 0;

 
    Book(int bookID, String title, String author, double price)
    {
        this.bookID = bookID;
        this.title = title;
        this.author = author;
        this.price = price;

        totalBooks++;
    }

   
    void display()
    {
        System.out.println("Book ID: " + bookID);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: Rs." + price);
    }

    void search(int id)
    {
        if(bookID == id)
        {
            System.out.println("Book Found!");
            display();
        }
        else
        {
            System.out.println("Book Not Found!");
        }
    }

    void search(String name)
    {
        if(title.equalsIgnoreCase(name))
        {
            System.out.println("Book Found!");
            display();
        }
        else
        {
            System.out.println("Book Not Found!");
        }
    }

    Book costlier(Book b)
    {
        if(this.price > b.price)
            return this;
        else
            return b;
    }
}

public class BookDemo
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of books: ");
        int n = sc.nextInt();
        sc.nextLine();

        Book b[] = new Book[n];

        
        for(int i = 0; i < n; i++)
        {
            System.out.println("\nEnter details of Book " + (i + 1));

            System.out.print("Enter Book ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Title: ");
            String title = sc.nextLine();

            System.out.print("Enter Author: ");
            String author = sc.nextLine();

            System.out.print("Enter Price: ");
            double price = sc.nextDouble();

            b[i] = new Book(id, title, author, price);
        }

       
        System.out.println("\n----- BOOK DETAILS -----");

        for(int i = 0; i < n; i++)
        {
            System.out.println("\nBook " + (i + 1));
            b[i].display();
        }
        System.out.println("\n----- SEARCH BY BOOK ID -----");

        System.out.print("Enter Book ID to search: ");
        int searchID = sc.nextInt();

        boolean found = false;

        for(int i = 0; i < n; i++)
        {
            if(b[i].bookID == searchID)
            {
                b[i].search(searchID);
                found = true;
                break;
            }
        }

        if(!found)
            System.out.println("Book Not Found!");

        sc.nextLine();

     
        System.out.println("\n----- SEARCH BY TITLE -----");

        System.out.print("Enter Book Title to search: ");
        String searchTitle = sc.nextLine();

        found = false;

        for(int i = 0; i < n; i++)
        {
            if(b[i].title.equalsIgnoreCase(searchTitle))
            {
                b[i].search(searchTitle);
                found = true;
                break;
            }
        }

        if(!found)
            System.out.println("Book Not Found!");

       
        System.out.println("\n----- COSTLIER BOOK -----");

        Book expensive = b[0];

        for(int i = 1; i < n; i++)
        {
            expensive = expensive.costlier(b[i]);
        }

        System.out.println("Costlier Book Details:");
        expensive.display();

        
        System.out.println("\nTotal Books Created: " + Book.totalBooks);
          System.out.println("MOHAMMED NABEEL-1WN25CS138");

        sc.close();
    }
}
