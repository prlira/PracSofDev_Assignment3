package libmgmtsystem;

import libmgmtsystem.LibraryItem;
public class DVD extends LibraryItem{
	//In this function DVD inherits all fields and methods of LibraryItem.
	//First we set the variables unique to the films private;
	private String director;
	private int duration;
	
	//Then we set the respective constructor and use super to call the LibraryItem common attributes
	public DVD(String title, String publisher, int year, int duration, String director) {
			super(title, publisher, year);
			this.director = director;
			this.duration = duration;
		}
		
	//Finally, we use a void function for Display Details to make sure it displays the attributes
	public void displayDetails() {
		String dvdTitle = getTitle();
		String dvdPub = getPublisher();
		int dvdYear = getYear();
		System.out.println("Title: " + dvdTitle + "\n" +
			    "Publisher: " + dvdPub + "\n" +
			    "Year: " + dvdYear + "\n" +
			    "Director: " + director + "\n" +
			    "Duration: " + duration);
		}
}
