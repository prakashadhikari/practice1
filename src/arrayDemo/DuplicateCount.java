package arrayDemo;

public class DuplicateCount {

	public static void main(String[] args) {
	   
	        int[] arr = {1, 2, 3, 2, 4, 1, 5, 3, 6};
	        int count = 0;

	        boolean[] visited = new boolean[arr.length];

	        for (int i = 0; i < arr.length; i++) {
	            if (visited[i]) continue;

	            int dupCount = 1;

	            for (int j = i + 1; j < arr.length; j++) {
	                if (arr[i] == arr[j]) {
	                    visited[j] = true;
	                    dupCount++;
	                }
	            }

	            if (dupCount > 1) {
	                count++;
	            }
	        }

	        System.out.println("Number of duplicate elements: " + count);
	    }
	

	}


