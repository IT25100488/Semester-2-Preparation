public class Calculator{
	
	public static int add(int a, int b){
		return a + b;
	}
	
	public static int multiply(int x, int y){
		return x*y;
	}
	
	public static int square(int n){
		return n*n;
	}
	
	
	public static void main(String[] args){
		
		int expression1 = square(add(multiply(3, 4), multiply(5, 7)));
		int expression2 = add(square(add(4, 7)), square(add(8, 3)));
		
		System.out.println("expression1 output : " +expression1);
		System.out.println("expression2 output : " +expression2);
		
	}
}	