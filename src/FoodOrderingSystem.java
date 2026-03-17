import java.util.Scanner;
import java.util.ArrayList;

public class FoodOrderingSystem {
	
	// global variables
	private static ArrayList<FoodItem> orders = new ArrayList<FoodItem>();
	private static User currentUser = null;
	private static Scanner sc = new Scanner(System.in);
	
	public static void main(String[] args) {
		System.out.println("========================================");
		System.out.println("  Welcome to Food Ordering System  ");
		System.out.println("  By: Jahid Hossain");
		System.out.println("========================================");
		System.out.println();
		
		// register user first
		registerUser();
		
		// main menu loop
		boolean x = true;
		while (x) {
			System.out.println("\n---- Main Menu ----");
			System.out.println("1. View Menu");
			System.out.println("2. Place Order");
			System.out.println("3. View Cart");
			System.out.println("4. Checkout");
			System.out.println("5. Exit");
			System.out.print("Enter your choice: ");
			
			int choice = sc.nextInt();
			sc.nextLine(); // consume newline
			
			// using if-else for menu
			if (choice == 1) {
				displayMenu();
			} else if (choice == 2) {
				placeOrder();
			} else if (choice == 3) {
				viewCart();
			} else if (choice == 4) {
				checkout();
				x = false;
			} else if (choice == 5) {
				System.out.println("\nThank you for using Food Ordering System!");
				System.out.println("Exit successful...");
				x = false;
			} else {
				System.out.println("Invalid choice! Please try again.");
			}
		}
		
		sc.close();
	}
	
	// method to register user
	public static void registerUser() {
		System.out.println("\n---- User Registration ----");
		System.out.print("Enter your full name: ");
		String name = sc.nextLine();
		
		System.out.print("Enter your email: ");
		String email = sc.nextLine();
		
		System.out.print("Enter your phone number: ");
		String phone = sc.nextLine();
		
		// create user object
		currentUser = new User(name, email, phone);
		System.out.println("\nHello " + name + "! Registration successful.");
		System.out.println("Processing your account...");
	}
	
	// method to display menu
	public static void displayMenu() {
		System.out.println("\n========== MENU ==========");
		
		// Burgers
		System.out.println("\n--- Burgers ---");
		System.out.println("ID: 1 | Name: Cheese Burger | Type: Single | Price: 250 PKR");
		System.out.println("ID: 2 | Name: Double Burger | Type: Double | Price: 350 PKR");
		System.out.println("ID: 3 | Name: Triple Burger | Type: Triple | Price: 450 PKR");
		
		// Pizzas
		System.out.println("\n--- Pizzas ---");
		System.out.println("ID: 4 | Name: Pepperoni Pizza | Base Price: 500 PKR (varies by size)");
		System.out.println("ID: 5 | Name: Veggie Pizza | Base Price: 450 PKR (varies by size)");
		System.out.println("ID: 6 | Name: Chicken Pizza | Base Price: 550 PKR (varies by size)");
		
		// Drinks
		System.out.println("\n--- Drinks ---");
		System.out.println("ID: 7 | Name: Coca Cola | Base Price: 80 PKR (Small/Medium/Large)");
		System.out.println("ID: 8 | Name: Fanta | Base Price: 80 PKR (Small/Medium/Large)");
		System.out.println("ID: 9 | Name: Sprite | Base Price: 80 PKR (Small/Medium/Large)");
		
		System.out.println("\n==========================");
	}
	
	// method to place order
	public static void placeOrder() {
		System.out.println("\n---- Place Order ----");
		System.out.print("Enter item ID (1-9): ");
		
		int itemId = sc.nextInt();
		sc.nextLine();
		
		System.out.print("Enter quantity: ");
		int qty = sc.nextInt();
		sc.nextLine();
		
		System.out.println("Processing your order...");
		
		// create food item based on ID
		FoodItem item = null;
		
		// burgers
		if (itemId == 1) {
			item = new Burger(1, "Cheese Burger", 250, qty, "single");
		} else if (itemId == 2) {
			item = new Burger(2, "Double Burger", 350, qty, "double");
		} else if (itemId == 3) {
			item = new Burger(3, "Triple Burger", 450, qty, "triple");
		}
		// pizzas
		else if (itemId == 4) {
			System.out.print("Enter pizza size (small/medium/large): ");
			String size = sc.nextLine();
			item = new Pizza(4, "Pepperoni Pizza", 500, qty, size);
		} else if (itemId == 5) {
			System.out.print("Enter pizza size (small/medium/large): ");
			String size = sc.nextLine();
			item = new Pizza(5, "Veggie Pizza", 450, qty, size);
		} else if (itemId == 6) {
			System.out.print("Enter pizza size (small/medium/large): ");
			String size = sc.nextLine();
			item = new Pizza(6, "Chicken Pizza", 550, qty, size);
		}
		// drinks
		else if (itemId == 7) {
			System.out.print("Enter drink volume (small/medium/large): ");
			String vol = sc.nextLine();
			item = new Drink(7, "Coca Cola", 80, qty, vol);
		} else if (itemId == 8) {
			System.out.print("Enter drink volume (small/medium/large): ");
			String vol = sc.nextLine();
			item = new Drink(8, "Fanta", 80, qty, vol);
		} else if (itemId == 9) {
			System.out.print("Enter drink volume (small/medium/large): ");
			String vol = sc.nextLine();
			item = new Drink(9, "Sprite", 80, qty, vol);
		} else {
			System.out.println("Invalid item ID!");
			return;
		}
		
		// add to orders list
		if (item != null) {
			orders.add(item);
			System.out.println("Item added to cart successfully!");
		}
	}
	
	// method to view cart
	public static void viewCart() {
		System.out.println("\n========== Your Cart ==========");
		
		if (orders.size() == 0) {
			System.out.println("Your cart is empty!");
			return;
		}
		
		System.out.println("Items in your cart:");
		for (int i = 0; i < orders.size(); i++) {
			System.out.print((i + 1) + ". ");
			orders.get(i).displayItem();
		}
		
		System.out.println("================================");
	}
	
	// method for checkout and generate bill
	public static void checkout() {
		System.out.println("\n================ BILL ================");
		
		if (orders.size() == 0) {
			System.out.println("Your cart is empty! No order to checkout.");
			System.out.println("======================================");
			return;
		}
		
		System.out.println("Wait...");
		
		// display user info
		System.out.println("\nCustomer Details:");
		currentUser.displayUserInfo();
		
		System.out.println("\n--- Order Details ---");
		
		double totalAmount = 0;
		
		for (int i = 0; i < orders.size(); i++) {
			FoodItem temp = orders.get(i);
			double itemTotal = temp.calculateTotal();
			System.out.print((i + 1) + ". ");
			temp.displayItem();
			System.out.println("   Total: " + itemTotal + " PKR");
			totalAmount = totalAmount + itemTotal;
		}
		
		// calclate taxes and discount
		double tax = totalAmount * 0.05; // 5% tax
		double discount = 0;
		
		// give discount if total is more than 1000
		if (totalAmount > 1000) {
			discount = totalAmount * 0.10; // 10% discount
			System.out.println("\n*** You got 10% discount! ***");
		}
		
		double finalAmount = totalAmount + tax - discount;
		
		System.out.println("\n---- Summary ----");
		System.out.println("Subtotal: " + totalAmount + " PKR");
		System.out.println("Tax (5%): " + tax + " PKR");
		System.out.println("Discount: " + discount + " PKR");
		System.out.println("FINAL AMOUNT: " + finalAmount + " PKR");
		
		System.out.println("\nThank you for your order!");
		System.out.println("Your order will be ready soon...");
		System.out.println("=======================================");
	}
}
