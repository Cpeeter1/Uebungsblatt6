package h1;

public class H1_main {
	public static void main (String [] args) {
		
	
	
	int[] a = {1, 2, 3, 4, 5};
    int[] b = {4, 3, 2, 1};
    int[] c = {2, 4, 6, 4};
    int[] d = {6, 4, 2};
    int[] e = {5,4,3,2,1};

    System.out.println(isMirrorArray(a, b));  
    System.out.println(isMirrorArray(b, a));  
    System.out.println(isMirrorArray(c, d)); 
    System.out.println(isMirrorArray(a, d)); 
    System.out.println(isMirrorArray(a, e));
	}
	
	
public static boolean isMirrorArray (int []a, int[] b) {
	
	if (a.length != b.length) {
		return false;
	}
	
	
			
	
	int n = b.length-1; 
	int i = 0;
	boolean p = true; 
	
	
	while (i < a.length) {
		if (a[i] == b[n]) {
			p = true;
			i ++;
			n --;	
	}
		else {
			p = false;
			break; 
		}
		
	}
	return p;
		
		
		
	}

}
