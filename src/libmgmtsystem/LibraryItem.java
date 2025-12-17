package libmgmtsystem;

public class LibraryItem {
		private String title;
		private String publisher;
		private int year;
		//first we call all common variables of the different items
		
		public void displayDetails() {
		}
		//This is to make sure each item will only display details personal to them
		
		public LibraryItem(String title, String publisher, int year) {
			this.title = title;
			this.publisher = publisher;
			this.year = year;
		}
		//Above is the code to set the constructor of the common variables
		
		//The next one will be the getters for each of these variables.
		
		public String getTitle() {
			return this.title;
		}

		public String getPublisher() {
			return this.publisher;
		}
		
		public int getYear() {
			return this.year;
		}
		
		//Finally, we use boolean to know if the year of the item is less than the set year.
		public boolean isPublishedBefore(int year) {
			return this.year < year;
		}
}
