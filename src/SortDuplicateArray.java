import java.lang.reflect.Array;
import java.util.Arrays;

public class SortDuplicateArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arry = {2,3,2,4,5,4};
		
		Arrays.sort(arry);
		for(int i=0; i<=arry.length-1;i++ )
			
		{
			if (arry[i]==arry[i+1])
			{
			System.out.println("Duplicate: "+arry[i] );
			
			}
			
	//		System.out.println(arry[i]);
		}
				
				
	}

}
