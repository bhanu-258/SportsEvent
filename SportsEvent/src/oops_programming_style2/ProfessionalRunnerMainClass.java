package oops_programming_style2;

public class ProfessionalRunnerMainClass {

	public static void main(String[] args) {
		ProfessionalRunner pr1=new ProfessionalRunner();
		ProfessionalRunner pr2=new ProfessionalRunner();
		pr1.provideRunnerInfo("Hari Krishna", 27, 18, 6.7);
		pr2.provideRunnerInfo("Prasanna Kumar", 21, 35, 6.4);
		pr1.timeTaken();
		pr2.timeTaken();
		pr1.printDetails();
		pr2.printDetails();
		
	}

}
