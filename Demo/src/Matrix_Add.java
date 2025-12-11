
public class Matrix_Add {

	public static void main(String[] args) {
		int Mat1[][] = { {4,3,03},
					     {14,6,04},
					     {1,2,1} };
		
			  int Mat2[][] = { {3,4,0},
					           {14,6,0},
					           {0,2,2} };
			  
			  MatrixAddition(Mat1,Mat2);
		}

	private static void MatrixAddition(int[][] mat1, int[][] mat2) {
		
		int Result[][] = new int[3][3];
		
		for(int i=0; i<3; i++)
		{
			for(int j=0; j<3; j++)
			{
				Result[i][j] = mat1[i][j] + mat2[i][j];
			}
		}
		
		for(int i=0; i<3; i++)
		{
			System.out.print("| ");
			for(int j=0; j<3; j++)
			{
				System.out.print(Result[i][j]+" ");
			}
			System.out.print("|");
			System.out.println();
		}
		
		
	}

}
