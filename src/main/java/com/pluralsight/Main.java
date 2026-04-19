package com.pluralsight;

import com.pluralsight.Models.Book;

public class Main {

    public static void main(){

        Book book1 = new Book();

        Book[] inventoryOfBooks = {
                new Book(1, "To Kill a Mockingbird", "978-0061120084"),
                new Book(2, "1984", "978-0451524935"),
                new Book(3, "The Great Gatsby", "978-0743273565"),
                new Book(4, "Pride and Prejudice", "978-1503290563"),
                new Book(5, "The Catcher in the Rye", "978-0316769488"),
                new Book(6, "The Hobbit", "978-0547928227"),
                new Book(7, "Fahrenheit 451", "978-1451673319"),
                new Book(8, "Moby-Dick", "978-1503280786"),
                new Book(9, "War and Peace", "978-0199232765"),
                new Book(10, "Jane Eyre", "978-1503278196"),
                new Book(11, "Brave New World", "978-0060850524"),
                new Book(12, "The Lord of the Rings", "978-0544003415"),
                new Book(13, "The Kite Runner", "978-1594631931"),
                new Book(14, "Harry Potter and the Sorcerer's Stone", "978-0590353427"),
                new Book(15, "The Hunger Games", "978-0439023528"),
                new Book(16, "The Book Thief", "978-0375842207"),
                new Book(17, "Crime and Punishment", "978-0486415871"),
                new Book(18, "Wuthering Heights", "978-0141439556"),
                new Book(19, "The Chronicles of Narnia", "978-0066238500"),
                new Book(20, "Animal Farm", "978-0451526342")
        };





        book1.optionsForHomeScreen(inventoryOfBooks);
    }



}
