package oops_programming_style3;

public class ProfessionalRunner {
private String runnerName;
private int age;
private int jerseyNumber;
private static int distance=40;
private double avgSpeed;
private double newTime;
private static int[] alljerseyNumber=new int[499];
private static int index=0;
public void provideRunnerInfo(String runnerName,int age,int jerseyNumber,double avgSpeed) {
	boolean nameStatus=ProRunnerValidation.verifyName(runnerName);
	boolean ageStatus=ProRunnerValidation.verifyAge(age);
	boolean jerseyNumberStatus=ProRunnerValidation.verifyJerseyNumber(jerseyNumber, alljerseyNumber);
	boolean avgSpeedStatus=ProRunnerValidation.verifyAvgSpeed(avgSpeed);
	if(nameStatus) {
		this.runnerName=runnerName;
	}
	else {
		System.err.println("Invalid name");
	}
	
	if(ageStatus) {
		this.age=age;
	}
	else {
		System.err.println("Invalid age");
	}
	
	if(jerseyNumberStatus) {
		System.err.println("Invalid Jersey Number");

     }
	else {
		
		this.jerseyNumber=jerseyNumber;
	    alljerseyNumber[index]=jerseyNumber;
	    index++;
		
	}
	
	if(avgSpeedStatus) {
		this.avgSpeed=avgSpeed;
	}
	else {
		System.err.println("Invalid Avg Speed");
	}
}
public void timeTaken() {
	 newTime=(distance/avgSpeed)*60;
}
public void printDetails() {
	System.out.println("Runner Name : " + runnerName);
	System.out.println("Runner age : " + age + " yrs");
	System.out.println("Jersey Number : " + jerseyNumber);
	System.out.println("Avg Speed : " + avgSpeed + " kmph");
	System.out.println("Distance  : " + distance + " km");
	System.out.println("Time in Min : " + newTime + " min");
}
}





