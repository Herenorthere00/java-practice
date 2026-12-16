/*
* SavingsGoal4.java
* @author Jub
* 16/12/2026
*/
public class SavingsGoal4{
	//At the first try I forgot to declare variables. maybe that's why when I executed the code without them, it made exception error: cannot find symbol
	int target, currentSaving, monthlyContribution;
	public SavingsGoal4(int target, int currentSaving, int monthlyContribution){
		this.target = target;
		this.currentSaving = currentSaving;
		this.monthlyContribution = monthlyContribution;
	}
	public static void main(String [] args){
		// normal result input
		SavingsGoal4 goal1 = new SavingsGoal4(200, 10, 7);
		// 0 currentSaving >= target
		SavingsGoal4 goal2 = new SavingsGoal4(100, 200, 10);
		// 0 monthlyContribution <= 0 but currentSaving => target
		SavingsGoal4 goal3 = new SavingsGoal4(100, 500, -2);
		// -1 monthlyContribution <= 0
		SavingsGoal4 goal4 = new SavingsGoal4(50, 1, 0);
		// wanted to try if I add inputs into [], it works
		// SavingsGoal4[] goals = new SavingsGoal[goal1, goal2, goal3, goal4]();
		// did not work
		SavingsGoal4[] goals = {goal1, goal2, goal3, goal4};
		
		//trying if I can just apply method into array
		for(int i = 0; goals.length > i; i++){
			System.out.println(goals[i]);
			System.out.println("Month: " + goals[i].reachingGoal());
		}
	}
	public int reachingGoal(){
		int month = 0;
		int saving = currentSaving;
		if(currentSaving >= target){
		}else if(monthlyContribution <= 0){
			System.out.println("The monthly Contribution is 0 or lower");
			month = -1;
		}else{
			while(saving < target){
				month++;
				saving += monthlyContribution;
			}
		}
		return month;
	}
	@Override
	public String toString(){
		return "Target: " + target + ", Current Saving: " + currentSaving + ", Monthly Contribution: " + monthlyContribution;
	}
}