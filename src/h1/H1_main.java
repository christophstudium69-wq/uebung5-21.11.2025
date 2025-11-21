package h1;

public class H1_main {
	public static void main(String[] args) {
	int[] myArray = 	{5,6,7,10};
	
	reverseInPlace(myArray);
	printArray(myArray);
	}
	
	private static void reverseInPlace(int[] myArray) {
		int left = 0;
		int right = myArray.length -1;
		while (left < right) {
        //tmp = temporary variable, so data of myArray[left] isn't lost!
		int tmp        = myArray[left];  
		myArray[left]  = myArray[right];
		myArray[right] = tmp;
		left++;
		right--;
		}
	}
	private static void printArray(int[] myArray) {
		for (int i = 0; i < myArray.length; i++) {
		System.out.println(myArray[i]);
		}
	}
}