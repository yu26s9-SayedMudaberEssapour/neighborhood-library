package com.pluralsight.Models;

import com.pluralsight.ui.Console;

public class Book {

    private  int id;
    private  String isbn;
    private  String title;
    private  boolean isCheckedout;
    private  String checkedOutTO;


    public Book(){

    }

    public Book(int id, String title, String isbn){
        this.id = id;
        this.title = title;
        this.isbn = isbn;
    }

    public Book(int id, String isbn, String title, boolean isCheckedout, String checkedOutTO) {

        this.id = id;
        this.isbn = isbn;
        this.title= title;
        this.isCheckedout = isCheckedout;
        this.checkedOutTO = checkedOutTO;
    }



    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isCheckedout() {
        return isCheckedout;
    }

    public void setCheckedout(boolean checkedout) {
        isCheckedout = checkedout;
    }

    public String getCheckedOutTO() {
        return checkedOutTO;
    }

    public void setCheckedOutTO(String checkedOutTO) {
        this.checkedOutTO = checkedOutTO;
    }


    public void checkOut(String name){
        checkedOutTO = name; //name of the person who checked it out
        isCheckedout = true;

    }


    public void checkIn(){
        checkedOutTO = "";
        isCheckedout = false;

    }




    //---------------------------------------------------------------------
    static Console console = new Console();



    public void optionsForHomeScreen(Book[] inventoryOfBooks){
        System.out.println("Press (1) if you want to be shown available books: ");
        System.out.println("Press (2) if you want to be shown Checked Out Books: ");
        System.out.println("Press (0) if you want to exit");
        String input = console.promptForString("Responce: ");


        if(input.equalsIgnoreCase("1")){
            showAvailableBooks(inventoryOfBooks);
        }
        else if(input.equalsIgnoreCase("2")){
            showCheckOutBooks(inventoryOfBooks);


        }
        else if(input.equalsIgnoreCase("0")){
            System.out.println("You have exited the program");
        }

    }





    StringBuilder checkedOutBooks = new StringBuilder();


    public void showAvailableBooks(Book[] inventoryOfBooks){
        //displaying a list of all books that are not currently checkout out
        //displaying id, title, and isbn


        for(int i = 0; i < inventoryOfBooks.length; i++){
            System.out.println("ID: " + inventoryOfBooks[i].getId() + " Title: " + inventoryOfBooks[i].getTitle() + " ISBN " + inventoryOfBooks[i].getIsbn());}


        //prompt the user to checkout any of these books or to exit and go back to the home screen

        boolean wantToCheckout = console.promptForYesNo("Would you like to checkout a book? Please answre yes/no");

        if(wantToCheckout){
            String name = console.promptForString("What is your name: ");
            //id, isbn, title, and name
            String id = console.promptForString("Please type the id of the book:");
            String isbn = console.promptForString("Please type the isbn of the book:");
            String title = console.promptForString("Please type the title of the book:");


            checkOut(name);

            String CheckedoutNameIdIsbnTitle = toString() + " " + name;

            //should add the checked out book in here.
            checkedOutBooks.append(CheckedoutNameIdIsbnTitle);



        }
        else{
            //goes back to home screen
            optionsForHomeScreen(inventoryOfBooks);

        }


    }

    public void showCheckOutBooks(Book[] inventoryOfBooks){
        //this displays a list of all books that are currently checkout. Display
        //id, isbn, title, and name of the person who has the book checked out.

        System.out.println(checkedOutBooks);

        //prompt the user to
        // C - to check in a book

        String userInput = console.promptForString("Please enter C if you want to checkin a book: \n Please enter X if you want to exit and go back to home screen: ");

        //X - go back to home screen.




        if(userInput.equalsIgnoreCase("c")){
            checkInABook(inventoryOfBooks);
        }
        else if(userInput.equalsIgnoreCase("x")){
            optionsForHomeScreen(inventoryOfBooks);
        }
    }


    //update this


    public void checkInABook(Book[] inventoryOfBooks){
        int id = console.promptForInt("Please Enter the Id of a book that you want to check-in: ");
        System.out.println("id of the book that you want to checkin: " + id);





        optionsForHomeScreen(inventoryOfBooks);

    }


    @Override
    public String toString() {
        return id + " | " + title + " | " + isbn;
    }


}
