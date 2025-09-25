package arrayDemo;

public class CopyArray {

	public static void main(String[] args) {
		//original array
				int array[]= {10, 12, 13, 15, 16, 17};
				//displaying original array
				System.out.println("This is original array : ");
				for (int num:array) {
					System.out.println(num + " ");
				}
				
				//copying array
				int[] copiedArray= new int[array.length];
				for(int i=0; i<array.length;i++) {
					copiedArray[i]=array[i];
					
				}
				
				//displaying copied array
				System.out.print("This is copied array from oringinal : ");
				for (int num1: copiedArray) {
					System.out.print(num1+ " ");
				}
	}

}
