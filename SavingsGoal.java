/*
* SavingsGoal.java
* @author Jub
* 14/12/2026
*/
public class SavingsGoal{
	public static void main(String [] args){
		System.out.println(reachingGoal(2000, 100, 70));
		System.out.println(reachingGoal(100000, 1000, 500));
	}	
	public static int reachingGoal(double target, double currentSaving, double monthlyContribution){
		int month;
		for(month = 0; target > currentSaving; month++){
			currentSaving += monthlyContribution;
			// System.out.println("Month " + month + ": " + currentSaving);
		}
		System.out.println("Congratulations! You hit the savings goal");
		return month;
	}
}