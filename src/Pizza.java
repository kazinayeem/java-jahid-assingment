public class Pizza extends FoodItem {
	
	private String size; // small, medium, large
	
	// constuctor
	public Pizza(int itemId, String name, double price, int quantity, String size) {
		super(itemId, name, price, quantity);
		this.size = size;
	}
	
	// getter and setter for size
	public String getSize() {
		return size;
	}
	
	public void setSize(String size) {
		this.size = size;
	}
	
	// override calculateTotal - pizza price depends on size
	@Override
	public double calculateTotal() {
		double sizeMultiplier = 1.0;
		
		// calclate the price based on size
		if (size.equals("small")) {
			sizeMultiplier = 1.0;
		} else if (size.equals("medium")) {
			sizeMultiplier = 1.3;
		} else if (size.equals("large")) {
			sizeMultiplier = 1.6;
		}
		
		return (getPrice() * sizeMultiplier) * getQuantity();
	}
	
	// override the display method
	@Override
	public void displayItem() {
		System.out.println("ID: " + getItemId() + " | Name: " + getName() + " | Size: " + size + " | Base Price: " + getPrice() + " | Quantity: " + getQuantity());
	}
}
