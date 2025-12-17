//PAMELA EYRE VICTORIA R. LIRA (CDE)
//Practice: Software Development Assignment #3 | Java OOP-1
//WS 25-26'

package libmgmtsystem;
public class Main {
	public static void main(String[] args) {
		
		//Each library item has 3 examples.
		Book b1 = new Book("Earth Science", "Macmillan College", 1994, "Edward J. Tarbuck", 755);
		Book b2 = new Book("Principles of Igneous and Metamorphic Petrology", "Cambridge University Press", 2009, "John D. Winter", 802);
		Book b3 = new Book("Fundamentals of Geomorphology", "Taylor and Francis", 2007, "Richard Huggett", 488);
		
		Magazine m1 = new Magazine("Vogue Philippines", "Mega Global Licensing, Inc.", 2022, 7, "January");
		Magazine m2 = new Magazine("Tatler Philippines", "Tatler Asia Limited", 2001, 8, "March");
		Magazine m3 = new Magazine("MEGA", "One Mega Group, Inc.", 1992, 11, "November");
		
		DVD d1 = new DVD("Pulp Fiction", "Miramax Films", 1994, 154, "Quentin Tarantino");
		DVD d2 = new DVD("Midsommar", "A24", 2019, 141, "Ari Aster");
		DVD d3 = new DVD("The Handmaiden", "CJ Entertainment", 2016, 144, "Park Chanwook");
		
		//For the sake of demonstration, we will use 2000 as the baseline comparison year.
		int year = 2000;
		
		//These call the display details function for the items in the library which are under the superclass LibraryItem
		b1.displayDetails();
		b2.displayDetails();
		b3.displayDetails();
		System.out.println("\n");
		m1.displayDetails();
		m2.displayDetails();
		m3.displayDetails();
		System.out.println("\n");
		d1.displayDetails();
		d2.displayDetails();
		d3.displayDetails();
		System.out.println("\n");
		
		//The following are if-else statements to check if the Book was published before the set year.
		if(b1.isPublishedBefore(year)){
		    System.out.println("The book " + b1.getTitle() + " was published before " + year);
		} 
		else{
		    System.out.println("The book " + b1.getTitle() + " was not published before " + year);
		}
		
		if(b2.isPublishedBefore(year)){
		    System.out.println("The book " + b2.getTitle() + " was published before " + year);
		} 
		else{
		    System.out.println("The book " + b2.getTitle() + " was not published before " + year);
		}
		
		if(b3.isPublishedBefore(year)){
		    System.out.println("The book " + b3.getTitle() + " was published before " + year);
		} 
		else{
		    System.out.println("The book " + b3.getTitle() + " was not published before " + year);
		}
		System.out.println("\n");
		
		//The following are if-else statements to check if the Magazine was published before the set year.
		if(m1.isPublishedBefore(year)){
		    System.out.println("The magazine " + m1.getTitle() + " was issued before " + year);
		} 
		else{
		    System.out.println("The magazine " + m1.getTitle() + " was not issued before " + year);
		}
		if(m2.isPublishedBefore(year)){
		    System.out.println("The magazine " + m2.getTitle() + " was issued before " + year);
		} 
		else{
		    System.out.println("The magazine " + m2.getTitle() + " was not issued before " + year);
		}
		if(m3.isPublishedBefore(year)){
		    System.out.println("The magazine " + m3.getTitle() + " was issued before " + year);
		} 
		else{
		    System.out.println("The magazine " + m3.getTitle() + " was not issued before " + year);
		}
		
		//The following are if-else statements to check if the DVD film was made before the set year.
		
		System.out.println("\n");
		if(d1.isPublishedBefore(year)){
		    System.out.println("The film " + d1.getTitle() + " was made before " + year);
		} 
		else{
		    System.out.println("The film " + d1.getTitle() + " was not made before " + year);
		}
		
		if(d2.isPublishedBefore(year)){
		    System.out.println("The film " + d2.getTitle() + " was made before " + year);
		} 
		else{
		    System.out.println("The film " + d2.getTitle() + " was not made before " + year);
		}
		
		if(d3.isPublishedBefore(year)){
		    System.out.println("The film " + d3.getTitle() + " was made before " + year);
		} 
		else{
		    System.out.println("The film " + d3.getTitle() + " was not made before " + year);
		}
	}
	
}
