package libmgmtsystem;

import libmgmtsystem.LibraryItem;

public class Magazine extends LibraryItem{
	//In this function Magazine inherits all fields and methods of LibraryItem.
	//First, we set private the details that are unique to the magazine.
	private int issueNumber;
	private String month;
	
	// We use a constructor to initialize all Magazine attributes, and access the superclass attributes in LibraryItem
	public Magazine(String title, String publisher, int year, int issueNumber, String month) {
		super(title, publisher, year);
		this.issueNumber = issueNumber;
		this.month = month;
	}
	
	//We use a void function since we are only displaying these details for the magazines.
	public void displayDetails() {
		String magTitle = getTitle();
		String magPub = getPublisher();
		int magYear = getYear();
		System.out.println( 
				"Title: " + magTitle + "\n" +
			    "Publisher: " + magPub + "\n" +
			    "Year: " + magYear + "\n" +
			    "Issue No.: " + issueNumber + "\n" +
			    "Month: " + month);
	}
}