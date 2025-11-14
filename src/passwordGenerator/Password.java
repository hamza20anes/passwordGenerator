package passwordGenerator;
import java.math.*;
public class Password {
	private static final String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";
	private static final String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
	private static final String NUMBERS = "0123456789";
	private static final String SYMBOLS = "!@#$%^&*()-_=+[]{};:,.<>?";

	
	private int length;
	private boolean includeUppercase;
	private boolean includeLowercase;
	private boolean includeNumbers;
	private boolean includeSymbols;
	
	public Password(int lenth, boolean uppercase, boolean lowercase, boolean numbers, boolean symbols) {
		this.length=lenth;
		this.includeUppercase=uppercase;
		this.includeLowercase=lowercase;
		this.includeNumbers=numbers;
		this.includeSymbols=symbols;
	}
	
	public String generatePassword() {
		String password="";
		
		String pool=buildCharacterPool();
		
		for(int i=0; i<length;i++) {
			password=password + randomChar(pool);
		}
		return password;
	}
	
	private String buildCharacterPool() {
		String pool="";
		
		if (includeUppercase) {
			pool=pool + UPPERCASE;
		}
		if(includeLowercase) {
			pool=pool + LOWERCASE;
		}
		if(includeNumbers) {
			pool= pool+ NUMBERS;
		}
		if(includeSymbols) {
			pool=pool + SYMBOLS;
		}
		
		return pool;
	}
	
	private char randomChar(String pool) {
		int randomNum = (int)(Math.random() * pool.length());
		
		return pool.charAt(randomNum);
	}
	
	public String evaluateStrength(String password) {
	    int score = 0;

	    int len = password.length();
	    if (len >= 8 && len <= 11) score += 1;
	    else if (len >= 12 && len <= 15) score += 2;
	    else if (len > 15) score += 3;


	    boolean hasUpper = password.matches(".*[A-Z].*");
	    boolean hasLower = password.matches(".*[a-z].*");
	    boolean hasNumber = password.matches(".*[0-9].*");
	    boolean hasSymbol = password.matches(".*[^A-Za-z0-9].*");

	    if (hasUpper) score++;
	    if (hasLower) score++;
	    if (hasNumber) score++;
	    if (hasSymbol) score++;


	    if (password.matches(".*(.)\\1{2,}.*")) score--;
	    if (password.matches(".*(abc|123|qwe|xyz).*")) score--;

	
	    if (score <= 2) 
	    	return "Weak";
	    else 
	    	if (score <= 4) 
	    		return "Medium";
	    else 
	    	if (score <= 6) 
	    		return "Strong";
	    else 
	    	return "Very strong";
	}

}
