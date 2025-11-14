package passwordGenerator;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		int length;
		boolean includeUppercase;
		boolean includeLowercase;
		boolean includeNumbers;
		boolean includeSymbols;
		boolean toContinue=true;
		
		System.out.println("===== PASSWORD GENERATOR =====");
		Scanner scanner = new Scanner(System.in);
		while(toContinue) {
			System.out.print("Password length:?");
			length=scanner.nextInt();
			scanner.nextLine();
			includeUppercase=askYesNo(scanner,"Include uppercase letters? (Y/N):");
			includeLowercase=askYesNo(scanner,"Include lowercase letters? (Y/N):");
			includeNumbers=askYesNo(scanner,"Include numbers? (Y/N):");
			includeSymbols=askYesNo(scanner,"Include symbols? (Y/N):");
			
			if (!includeUppercase && !includeLowercase && !includeNumbers && !includeSymbols) {
			    System.out.println("Error: You must select at least one type!!!");
			    continue;
			}
			Password pwd = new Password(length,includeUppercase,includeLowercase,includeNumbers,includeSymbols);
			
			System.out.println("\n Generating password ...\n\n");

			String pwdgenerated = pwd.generatePassword();
			System.out.println("Password Generated:"+pwdgenerated);
			System.out.println("Strengh: "+pwd.evaluateStrength(pwdgenerated));
			
			toContinue=askYesNo(scanner,"Do you want to generate another one? (Y/N)");
		}
		scanner.close();
	}
	
	private static boolean askYesNo(Scanner scanner, String message) {
		System.out.print(message);
		String answer=scanner.nextLine();
		
		if(answer.equals("Y")) {
			return true;
		}
		return false;
	}

}
