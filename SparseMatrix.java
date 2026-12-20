package Arrays;
import java.util.*;
public class SparseMatrix {

	public static void main(String[] args) {
		int arr[][] = {{0, 0, 3},{0, 0, 0},{4, 0, 0}};
	        int zero = 0;
	        int nonzero = 0;
	        for (int i = 0; i < 3; i++) {
	            for (int j = 0; j < 3; j++) {
	                if (arr[i][j] == 0) {
	                    zero++;
	                } else {
	                    nonzero++;
	                }
	            }
	        }
	        if (zero > nonzero) {
	            System.out.println("Sparse Matrix");
	        } else {
	            System.out.println("Not Sparse Matrix");
	        }
	}

}
