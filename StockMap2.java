/*
* StockMap2.java
* @author Jub
* 18/12/2026
*/
import java.util.HashMap;
public class StockMap2{
	public static void main(String [] args){
		HashMap<String, Integer> stock = new HashMap<>();
		int total = 0;
		
		
		stock.put("Monitor", 8);
		stock.put("Keyboard", 4);
		stock.put("Mouse", 30);
		
		stock.put("Monitor", stock.get("Monitor") + 2);
		stock.put("Mouse", stock.get("Mouse") - 1);
		
		for(String product : stock.keySet()){
			System.out.println(product + ": " + stock.get(product));
			total += stock.get(product);
		}
		System.out.println(total);
		for(String product : stock.keySet()){
			if(stock.get(product) <= 10){
				System.out.println(product + ": " + stock.get(product) + " *Low Stock");
			}
		}
	}
	
}