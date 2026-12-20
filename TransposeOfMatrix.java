package Arrays;
import java.util.*;
public class TransposeOfMatrix {

	public static void main(String[] args) {
		int arr [][] = {{1,2},{3,4}};
		int trans [][] = new int[2][2];
		for(int i=0; i<2; i++) {
			for(int j=0; j<2; j++) {
				trans[j][i] = arr[i][j];
			}
		}
		for(int i=0; i<2; i++) {
			for(int j=0; j<2; j++) {
				System.out.print(trans[i][j]+" ");
			}
			System.out.println();
		}

	}

}
