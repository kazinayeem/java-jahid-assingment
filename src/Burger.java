public class Burger extends FoodItem {
	
	// extra property for burger
	private String burgerType; // single, double, triple
	
	// constructor
	public Burger(int itemId, String name, double price, int quantity, String burgerType) {
		super(itemId, name, price, quantity);
		this.burgerType = burgerType;
	}
	
	// getter and setter
	public String getBurgerType() {
		return burgerType;
	}
	
	public void setBurgerType(String burgerType) {
		this.burgerType = burgerType;
	}
	
	// override the calculateTotal method (polymorphism)
	@Override
	public double calculateTotal() {
		// some burgers may have extra cost based on type
		double extraCost = 0;
		if (burgerType.equals("double")) {
			extraCost = 50;
		} else if (burgerType.equals("triple")) {
			extraCost = 100;
		}
		return (getPrice() + extraCost) * getQuantity();
	}
	
	// override display method for more details
	@Override
	public void displayItem() {
		System.out.println("ID: " + getItemId() + " | Name: " + getName() + " | Type: " + burgerType + " | Price: " + getPrice() + " | Quantity: " + getQuantity());
	}
}
