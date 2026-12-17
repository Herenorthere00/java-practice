/*
* SavingsGoal6.java
* @author Jub
* 17/12/2026
*/
import java.util.ArrayList;
public class SavingsGoal6{
	int target, currentSaving, monthlyContribution;
	public SavingsGoal6(int target, int currentSaving, int monthlyContribution){
		this.target = target;
		this.currentSaving = currentSaving;
		this.monthlyContribution = monthlyContribution;
	}
	public static void main(String [] args){
		ArrayList<SavingsGoal6> goals = new ArrayList<>();
		SavingsGoal6 goal1 = new SavingsGoal6(200,10,7);
		SavingsGoal6 goal2 = new SavingsGoal6(100, 200, 10);
		SavingsGoal6 goal3 = new SavingsGoal6(100, 500, -2);
		SavingsGoal6 goal4 = new SavingsGoal6(50, 1, 0);
		SavingsGoal6 goal5 = new SavingsGoal6(1000, 250, 100);
		goals.add(goal1);
		goals.add(goal2);
		goals.add(goal3);
		goals.add(goal4);
		goals.add(goal5);
		for(SavingsGoal6 goal : goals){
			System.out.println(goal + ", Month: " + goal.reachingGoal());
		}
		System.out.println(totalMonthlyContribution(goals));
	}
	public int reachingGoal(){
		int month;
		int saving = currentSaving;
		if(saving >= target){
			month = 0;
		}else if(monthlyContribution <= 0){
			month = -1;
		}else{
			for(month = 0; saving < target; month++){
				saving += monthlyContribution;
			}
		}
		return month;
	}
	public static int totalMonthlyContribution(ArrayList<SavingsGoal6> goals){
		int total = 0;
		for(SavingsGoal6 goal : goals){
			total += goal.monthlyContribution;
		}
		return total;
	}
	@Override
	public String toString(){
		return "Target: " + target;
	}
}