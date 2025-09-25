package methods;

public class MethodDemo {

	public static void main(String[] args) {//inbuilt method
		int a=10;
		int b=20;
		int result1= a+b;
		System.out.println(result1);
		
		int d=30;
		int e=40;
		int result2= d+e;
		System.out.println(result2);
		
		//calling a method
		sum(5, 20);//calling method
		System.out.println("after calling sum");
		sum(100, 200);
		System.out.println("end of main");
		
	}
		
		//using method
		
		  static void sum(int x, int y){//user defined method
			int sum=x+y;
			System.out.println(sum);
			
		}
		
		
		
		}


