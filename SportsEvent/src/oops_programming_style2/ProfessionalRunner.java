package oops_programming_style2;

public class ProfessionalRunner {
public String runnerName;
public int age;
public int jerseyNumber;
public static int distance=40;
public double avgSpeed;
public double newTime;
public void provideRunnerInfo(String a,int b,int c,double d) {
	runnerName=a;
	age=b;
	jerseyNumber=c;
	avgSpeed=d;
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
