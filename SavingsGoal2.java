/*
* SavingsGoal2.java
* @author Jub
* 14/12/2026
*/
public class SavingsGoal2{
	int target, currentSaving, monthlyContribution;
	
	public SavingsGoal2(int target, int currentSaving, int monthlyContribution){
		this.target = target;
		this.currentSaving = currentSaving;
		this.monthlyContribution = monthlyContribution;
	}
	public static void main(String [] args){
		SavingsGoal2 goal1 = new SavingsGoal2(2000, 100, 70);
		SavingsGoal2 goal2 = new SavingsGoal2(5000, 150, 500);
		// SavingsGoal2 goal1 = new SavingsGoal2();
// 		SavingsGoal2 goal2 = new SavingsGoal2();
// 		goal1.target = 2000;
// 		goal1.currentSaving = 100;
// 		goal1.monthlyContribution = 70;
// 		goal2.target = 5000;
// 		goal2.currentSaving = 150;
// 		goal2.monthlyContribution = 500;
		
		//Will .reachingGoal() need System.out.println to print the outcome or not?
		// goal1.reachingGoal();
// 		goal2.reachingGoal();
		//codes above resulted with just congratulation~ message without omitting month
		//trying System.out.println
		System.out.println(goal1.reachingGoal());
		
		System.out.println(goal2.reachingGoal());
		//now it omits the result as well as the congratulation message. 
		//What I learnt from this is that if you want to print return, need to put System.out.println
	}
	public String toString(){
		return "Target: " + target + ", Current Saving: " + currentSaving + ", Monthly Contribution: " + monthlyContribution;
	}	
	// method
	// would this method be okay without declaring variables that are already written on the constructor?
	public int reachingGoal(){
		int month;
		int saving = currentSaving;
		for(month = 0; target > saving; month++){
			saving += monthlyContribution;
			// System.out.println("Month " + month + ": " + currentSaving);
		}
		System.out.println("Congratulations! You hit the savings goal");
		return month;
	}
}