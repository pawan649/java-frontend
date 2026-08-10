package array2d;

public class Exampleof2DArray {

	public static void main(String[] args) {
		int [][] TdArr= {{10,20,30},{40,50,60}};
		/*/System.out.println(TdArr[0][0]);
		System.out.println(TdArr[0][1]);
		System.out.println(TdArr[0][2]);*/
		for(int i=0;i<2;i++) {
			for(int j=0;j<3;j++) {
				System.out.print(TdArr[i][j]+" ");
			}
			System.out.println();
		}
		/*System.out.println(TdArr[1][0]);
		System.out.println(TdArr[1][1]);
		System.out.println(TdArr[1][2]);*/
	}

}
