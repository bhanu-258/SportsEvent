package oops_programming_style3;

public class ProRunnerValidation {
public static boolean verifyName(String name) {
	if(twoWords(name) && pascalCasing(name)) {
		return true;
	}
	else {
		return false;
	}
}
/*two words
 * pascal casing
 */
public static boolean twoWords(String name) {
	String[] allwords=name.split(" ");
	int wordCount=allwords.length;
	if(wordCount>=2) {
		return true;
	}
	else {
		return false;
	}
}
public static boolean pascalCasing(String name) {
	String[] allwords=name.split(" ");
	boolean isFirstCapital=true;
	for(int i=0;i<=allwords.length-1;i++) {
	char firstLetter=allwords[i].charAt(0);
	if(firstLetter<65 || firstLetter>90) {
		isFirstCapital=false;
		break;
	}
	}
	return isFirstCapital;
}
public static boolean verifyAge(int age) {
	if(age>=15 && age<=45) {
		return true;
	}
	else {
		return false;
	}
}

public static boolean verifyJerseyNumber(int jerseyNumber , int[] alljerseyNumbers) {
	boolean isPresent=false;
	for(int i=0;i<alljerseyNumbers.length;i++) {
		if(jerseyNumber==alljerseyNumbers[i]) {
			isPresent=true;
			break;
			
		}
	}
	return isPresent;
}
public static boolean verifyAvgSpeed(double avgSpeed) {
	if(avgSpeed>=5.0 && avgSpeed<=12.5) {
		return true;
	}
	else {
		return false;
	}
}
}
