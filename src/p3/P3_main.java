package p3;

public class P3_main {

	public static void main (String [] args) {
		int[] a = {1, -4, -5, 5, -2};
	    int[] b = {1, -4, -5, 4, -2};
	    int[] c = {2, 4, 6, 4};
	    int[] d = {6, 4, 2};
	    int[] e = {1, -3, 3, 4, -4};

	    System.out.println(methode(a));  
	    System.out.println(methode(b)); 
	    System.out.println(methode(c)); 
	    System.out.println(methode(d)); 
	    System.out.println(methode(e)); 
	    
	}
	
	public static int methode(int[] a) { int max = -1;
	int k = a.length - 1;
	for (int i = 0; i < k; i++) {
	for (int j = 0; j < k; j++) { if (a[j] > a[i]) {
	max = a[j]; }
	} }
	return max; }
	
	
}
