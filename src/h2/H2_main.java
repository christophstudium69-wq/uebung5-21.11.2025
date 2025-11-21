package h2;

public class H2_main {
	public static void main(String[] args) {
		int n      = 48889;
		int digits = 0;
		int[] a;
		int i = 0;
		int j = 0;
		
		i = 0;
		j = 8;
		digits = 0;
		a = new int[9];
		
		System.out.println("number = " + n);
		
		while (n != 0) {
		int tmp = n;                      // tmp = temporary value
		n = n/10;
		i = tmp -n*10;
//		System.out.println("i = " + i);
		a[j] = i;
		j--;
		digits++;
		}
		System.out.println("digits = " + digits);
		System.out.println("Array[a] = " + a[0]+ a[1]+ a[2]+ a[3]+ a[4]+ a[5]+ a[6]+ a[7]+ a[8]);
	}
}