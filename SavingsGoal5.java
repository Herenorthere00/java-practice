/*
* SavingsGoal5.java
* @author Jub
* 16/12/2026
*/
public class SavingsGoal5{
	// fields
	int target, currentSaving, monthlyContribution;
	// constructor
	public SavingsGoal5(int target, int currentSaving, int monthlyContribution){
		this.target = target;
		this.currentSaving = currentSaving;
		this.monthlyContribution = monthlyContribution;
	}
	// main
	public static void main(String [] args){
		SavingsGoal5 goal1 = new SavingsGoal5(200, 10, 7);
		SavingsGoal5 goal2 = new SavingsGoal5(100, 200, 10);
		SavingsGoal5 goal3 = new SavingsGoal5(100, 500, -2);
		SavingsGoal5 goal4 = new SavingsGoal5(50, 1, 0);
		System.out.println(goal1.reachingGoal());
		System.out.println(goal2.reachingGoal());
		System.out.println(goal3.reachingGoal());
		System.out.println(goal4.reachingGoal());
		// System.out.println(goal1.target);
// 		System.out.println(goal1.currentSaving);
// 		System.out.println(goal1.monthlyContribution);

	}
	@Override
	public String toString(){
		return "Target: " + target + ", Current Saving: " + currentSaving + ", Monthly Contribution: " + monthlyContribution;
	}
	public int reachingGoal(){
		int month;
		int saving = currentSaving;
		if(currentSaving >= target){
			month = 0;
			System.out.println("The current saving has already met or exceeded the target");
		}else if(monthlyContribution <= 0){
			month = -1;
			System.out.println("The monthly contribution is 0 or lower");
		}else{	
			for(month = 0; saving < target; month++){
				saving += monthlyContribution;
			}
			System.out.println("Congratulations! You have reached the goal");
		}
		return month;
	}
}