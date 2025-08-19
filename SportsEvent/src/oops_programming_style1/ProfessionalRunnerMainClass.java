package oops_programming_style1;

public class ProfessionalRunnerMainClass {

	public static void main(String[] args) {
		ProfessionalRunner pr1=new ProfessionalRunner();
		ProfessionalRunner pr2=new ProfessionalRunner();
		pr1.runnerName="Sai Teja";
		pr1.age=30;
		pr1.jerseyNumber=25;
		pr1.avgSpeed=6.3;
		pr2.runnerName="Hari Krishna";
		pr2.age=26;
		pr2.jerseyNumber=43;
		pr2.avgSpeed=7.8;
		System.out.println("Participate in " + ProfessionalRunner.distance + " km marathon." );
		double time1=(ProfessionalRunner.distance/pr1.avgSpeed)*60;
		double time2=(ProfessionalRunner.distance/pr2.avgSpeed)*60;
		System.out.println("Time taken in minutes by runner 1 : " +time1 +" minutes");
		System.out.println("Time taken in minutes by runner 2 : " +time2 +" minutes");
		System.out.println("------------Professional Runner 1 Details-------------");
		System.out.println("Runner Name : " + pr1.runnerName);
		System.out.println("Runner age : " + pr1.age + " yrs");
		System.out.println("Jersey Number : " + pr1.jerseyNumber);
		System.out.println("Avg Speed : " + pr1.avgSpeed + " kmph");
		System.out.println("------------Professional Runner 2 Details-------------");
		System.out.println("Runner Name : " + pr2.runnerName);
		System.out.println("Runner age : " + pr2.age+" yrs");
		System.out.println("Jersey Number : " + pr2.jerseyNumber);
		System.out.println("Avg Speed : " + pr2.avgSpeed + " kmph");
	}

}
