package assessment03;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

class Product implements Comparable<Product> {
	int productid;
	String productName;
	String productCategory;
	double productPrice;
	double productDiscount;
	int productQuantity;

	Product(int id, String name, String category, double price, double discount, int quantity) {
		this.productid = id;
		this.productName = name;
		this.productCategory = category;
		this.productPrice = price;
		this.productDiscount = discount;
		this.productQuantity = quantity;
	}

	@Override
	public int compareTo(Product p) {
		return this.productid - p.productid;
	}

	public void display() {
		System.out.println(productid + " | " + productName + " | " + productCategory + " | " + productPrice + " | "
				+ productDiscount + " | " + productQuantity);
	}

}

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		List<Product> list = new ArrayList<>();
		list.add(new Product(101, "iphone10", "Mobile", 20000, 0.2, 2));
		list.add(new Product(102, "Dell", "Laptop", 20000, 0.3, 4));
		list.add(new Product(103, "iphone13", "Mobile", 10000, 0.5, 1));
		list.add(new Product(104, "Lenovo", "Laptop", 70000, 0.8, 3));
		list.add(new Product(105, "iphone12", "Mobile", 50000, 0.5, 6));

		while (true) {
			System.out.println("1.Sort by Id");
			System.out.println("2.List Mobiles with price more than 40000");
			System.out.println("3.Exit");
			System.out.println("Enter the option for sorting");

			int opt = sc.nextInt();
			switch (opt) {
			case 1:
				Collections.sort(list); 
				for (Product p : list) {
					p.display();
				}
				break;

			case 2:
				for (Product p : list) {
					if (p.productCategory.equalsIgnoreCase("Mobile") && p.productPrice > 40000) {
						p.display();
					}
				}
				break;

			case 3:
				System.out.println("Exit");
				break;

			default:
				System.out.println("Invalid choice!");
			}
		}
	}
}