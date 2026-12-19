package Arrays;
import java.util.*;
public class LeftRotation {

	public static void main(String[] args) {
		int arr[] = {1,2,3,4,5};
		int n = arr.length;
		int k=2;
		for(int r=1; r<=k; r++) {
			int first = arr[0];
			for(int i=0; i<n-1; i++) {
				arr[i]=arr[i+1];
			}
			arr[n-1]=first;
		}
		System.out.println("After Left Rotation");
		for(int i=0; i<n; i++) {
			System.out.print(arr[i]+" ");
		}
	}

}
