package libmgmtsystem;

import libmgmtsystem.LibraryItem;
public class Book extends LibraryItem{
	//In this function Book inherits all fields and methods of LibraryItem.
	//First we set the variables unique to the book private;
	private String author;
	private int pages;

	//Next, we use a constructor to initialize all Book attributes, and access the superclass common attributes in LibraryItem
	//For this one, we only set a constructor for variables author and pages
	public Book(String title, String publisher, int year, String author, int pages) {
			super(title, publisher, year);
			this.author = author;
			this.pages = pages;
		}
	
	// Finally, we use a void function for Display Details to make sure it displays the attributes
		
	public void displayDetails() {
		String bookTitle = getTitle();
		String bookPub = getPublisher();
		int bookYear = getYear();
		System.out.println( 
				"Title: " + bookTitle + "\n" +
				"Publisher: " + bookPub + "\n" +
				"Year: " + bookYear + "\n" +
				"Author: " + author + "\n" +
				"No. of Pages: " + pages);
		}
}
