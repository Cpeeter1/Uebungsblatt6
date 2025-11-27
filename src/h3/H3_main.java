package h3;

public class H3_main {
	

	public static void main (String [] args) {
		
		
		
		int[] a = {1, 2, 3, 4, 5};
	    int[] b = {4, 3, 2, 1};
	    int[] c = {2, 4, 6, 4};
	    int[] d = {6, 4, 2, 4};
	    int[] e = {1, 2, 3, 4, 5};

	    System.out.println(compareArraysVal(a, b));  
	    System.out.println(compareArraysVal(b, a));  
	    System.out.println(compareArraysVal(c, d)); 
	    System.out.println(compareArraysVal(a, d)); 
	    System.out.println(compareArraysVal(a, e));
	    System.out.println(compareArraysVal(e, a));
		}
		
	public static boolean compareArraysVal(int[]a, int[]b) {

		int[] aSortiert = a.clone();
		int[] bSortiert = b.clone();
		
		if (aSortiert.length != bSortiert.length) {
			return false;
		} 
		
		else {
			for (int i=1; i<aSortiert.length; i++) {
				int key = aSortiert[i];
				int j = i-1;
				while (j>=0 && aSortiert[j]> key) {
					aSortiert[j+1]=aSortiert[j];
						j--;
				}
				aSortiert[j+1] = key; 
				}
			for (int k=1; k<bSortiert.length; k++) {
				int key = bSortiert[k];
				int l = k-1;
				while (l>=0 && bSortiert[l]> key) {
					bSortiert[l+1]=bSortiert[l];
						l--;
				}
				bSortiert[l+1] = key; 
			}
				
					
			
				
				
		{
			int p = 0;
			while (p < aSortiert.length) {
				if (aSortiert[p]==bSortiert[p]) {
					p++;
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
}
	

