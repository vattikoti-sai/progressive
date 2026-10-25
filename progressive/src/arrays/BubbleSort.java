package arrays;

import java.util.Arrays;

public class BubbleSort {
  static int counti=0;
 static int countj=0;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = { 9, 8, 7, 6 };
		for (int i = 0; i < arr.length - 1; i++) {
			counti++;
			for (int j = 0; j < arr.length - 1-i; j++) {
				countj++;
				if (arr[j] > arr[j + 1]) {
					
                     int temp=arr[j];
                     arr[j]=arr[j+1];
                     arr[j+1]=temp;
				}
			}
		}
		System.out.println("for loop i count is :"+counti);
		System.out.println("for loop j count is :"+countj);
		System.out.println(Arrays.toString(arr));
	}

}
