package h2;

public class H2_main {
	
	
	
	public static void main (String [] args) {
		
		
		
		int[] a = {1, 2, 3, 4, 5};
	    int[] b = {4, 3, 2, 1};
	    int[] c = {2, 4, 6, 4};
	    int[] d = {6, 4, 2};
	    int[] e = {1, 2, 3, 4, 5};

	    System.out.println(compareArrays(a, b));  
	    System.out.println(compareArrays(b, a));  
	    System.out.println(compareArrays(c, d)); 
	    System.out.println(compareArrays(a, d)); 
	    System.out.println(compareArrays(a, e));
	    System.out.println(compareArrays(e, a));
		}
		
	public static boolean compareArrays(int[]a, int[]b) {

		
	if (a.length != b.length) {
		return false;
	} 
	
	else {
		int i = 0;
		while (i < a.length) {
			if (a[i]==b[i]) {
				i++;
				continue; 
			}
			else {
				return false;
			}
			
		}
	}
	return true;
}
}
