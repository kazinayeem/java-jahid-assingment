public class FoodItem {
	
	// properties with encapsulation (private)
	private int itemId;
	private String name;
	private double price;
	private int quantity;
	
	// constructor
	public FoodItem(int itemId, String name, double price, int quantity) {
		this.itemId = itemId;
		this.name = name;
		this.price = price;
		this.quantity = quantity;
	}
	
	// getters and setters for encapsulation
	public int getItemId() {
		return itemId;
	}
	
	public void setItemId(int itemId) {
		this.itemId = itemId;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public double getPrice() {
		return price;
	}
	
	public void setPrice(double price) {
		this.price = price;
	}
	
	public int getQuantity() {
		return quantity;
	}
	
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	
	// abstract method for polymorphism (calclate total)
	public double calculateTotal() {
		return price * quantity;
	}
	
	// method for displaying item details
	public void displayItem() {
		System.out.println("ID: " + itemId + " | Name: " + name + " | Price: " + price + " | Quantity: " + quantity);
	}
}
