public class Drink extends FoodItem {
	
	private String volume; // small, medium, large (in ml)
	
	// constructor
	public Drink(int itemId, String name, double price, int quantity, String volume) {
		super(itemId, name, price, quantity);
		this.volume = volume;
	}
	
	// getter and setter
	public String getVolume() {
		return volume;
	}
	
	public void setVolume(String volume) {
		this.volume = volume;
	}
	
	// override calculateTotal - drinks have volume pricing
	@Override
	public double calculateTotal() {
		double volumePrice = getPrice();
		
		// recieve different price for different volumes
		if (volume.equals("small")) {
			volumePrice = getPrice(); // no change
		} else if (volume.equals("medium")) {
			volumePrice = getPrice() + 15;
		} else if (volume.equals("large")) {
			volumePrice = getPrice() + 30;
		}
		
		return volumePrice * getQuantity();
	}
	
	// override display
	@Override
	public void displayItem() {
		System.out.println("ID: " + getItemId() + " | Name: " + getName() + " | Volume: " + volume + " | Price: " + getPrice() + " | Quantity: " + getQuantity());
	}
}
