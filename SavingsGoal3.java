/*
* SavingsGoal3.java
* @author Jub
* 16/12/2026
*/
public class SavingsGoal3{
	int target, currentSaving, monthlyContribution;
	
	public SavingsGoal3(int target, int currentSaving, int monthlyContribution){
		this.target = target;
		this.currentSaving = currentSaving;
		this.monthlyContribution = monthlyContribution;
	}
	public static void main(String [] args){

		SavingsGoal3 goal1 = new SavingsGoal3(2000, 100, 70);
		SavingsGoal3 goal2 = new SavingsGoal3(1000, 2000, 1);
		SavingsGoal3 goal3 = new SavingsGoal3(5000, 60000, -50);
		SavingsGoal3 goal4 = new SavingsGoal3(1000, 50, -50);
		// it should return 28
		System.out.println(goal1.reachingGoal());
		// it should return 0
		System.out.println(goal2.reachingGoal());
		// it should return 0
		System.out.println(goal3.reachingGoal());
		// it should return -1
		System.out.println(goal4.reachingGoal());
	}
	
	// method
	public int reachingGoal(){
		int month;
		int saving = currentSaving;
		if(currentSaving >= target){
			month = 0;
		}
		else if(monthlyContribution <= 0){
			System.out.println("The monthly contribution is 0 or lower");
			month = -1;
		}else{
			for(month = 0; target > saving; month++){
			saving += monthlyContribution;
			}
			System.out.println("Congratulations! You hit the savings goal");
		}
		
		return month;
	}
	@Override
	public String toString(){
		return "Target: " + target + ", Current Saving: " + currentSaving + ", Monthly Contribution: " + monthlyContribution;
	}	
}