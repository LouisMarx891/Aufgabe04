package h3;

public class H3_main {
	public static void main(String[] args) {
		float celsiusFloat = 4.28f ;
		float fahrenheitFloat ; 
		
		double celsiusDouble = 4.28f ;
		double fahrenheitDouble ;
	
		fahrenheitFloat = celsiusFloat * 9 / 5 +32;
		fahrenheitDouble = celsiusDouble * 9 / 5 + 32;
	
		System.out.println("Mit float: " + fahrenheitFloat);
        System.out.println("Mit double: " + fahrenheitDouble);
	}

}
