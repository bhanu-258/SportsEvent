package oops_programming_style3;

public class ProfessionalRunnerMainClass {

	public static void main(String[] args) {
		ProfessionalRunner pr1=new ProfessionalRunner();
		ProfessionalRunner pr2=new ProfessionalRunner();
		ProfessionalRunner pr3=new ProfessionalRunner();
		pr1.provideRunnerInfo("hari Prakash", 27, 18, 6.7);
		pr1.timeTaken();
		pr1.printDetails();
		System.out.println("------------------------------------------");
		pr2.provideRunnerInfo("Venkata Sai Pavan", 21, 20, 6.4);
		pr2.timeTaken();
		pr2.printDetails();
		System.out.println("------------------------------------------");
		pr3.provideRunnerInfo("Sai Krishna", 22, 18, 8.4);
		pr3.timeTaken();
		pr3.printDetails();
		
		
	}

}
