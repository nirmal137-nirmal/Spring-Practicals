package in.co.autowiringbyConstructor;

public class Inventory {

	private int bookStock;

	public int getBookStock() {
		return bookStock;
	}

	public void setBookStock(int bookStock) {
		this.bookStock = bookStock;
	}
	
	
	
   //constructor
	public Inventory(int bookStock) {
		this.bookStock = bookStock;
	}
	
	public int sold(int items) {

		if (items > this.bookStock) {
			throw new RuntimeException("Out of Stock");
		}

		this.bookStock = this.bookStock - items;

		return this.bookStock;
	}

	
}
