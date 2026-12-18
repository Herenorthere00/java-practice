/*
* StockMap.java
* @author Jub
* 17/12/2026
*/
import java.util.HashMap;
public class StockMap{
	public static void main(String [] args){
		HashMap<String, Integer> stock = new HashMap<>();
		
		stock.put("TV", 12);
		stock.put("Laptop",7);
		stock.put("Phone", 25);
		
		stock.put("TV", stock.get("TV") + 3);
		stock.put("Laptop", stock.get("Laptop") - 2);
		
		int total = 0;
		for(String product : stock.keySet()){
			System.out.println(product + ": " + stock.get(product));
			total += stock.get(product);
		}
		System.out.println("Total: " + total);
		for(String product : stock.keySet()){
			if(stock.get(product) <= 10){
				System.out.println(product + ": " + stock.get(product) + " *Low Stock");
			}
		}
		
		// System.out.println("TV: " + stock.get("TV"));
// 		System.out.println("Laptop: " + stock.get("Laptop"));
// 		System.out.println("Phone: " +stock.get("Phone"));
	}
}