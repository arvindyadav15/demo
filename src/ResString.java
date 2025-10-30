
public class ResString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		/*
		 * String original, rev = "";
		 * Scanner in = new Scanner(System.in);

System.out.println("Enter a string/number to check if it is a palindrome");

original = in.nextLine();
		 */
		String str = "12321";
		String rev = "";
		for (int i = str.length() - 1; i >= 0; i--) {
		    rev += str.charAt(i);
		}
		
		if(rev.equals(str))
		{
			System.out.println("paindrom");
		}
		else
		{
			System.out.println("not paindrom");
		}
		System.out.println(rev);
		
		for (int i = 1; i <= 5; i++) {
		    for (int j = 1; j <= i; j++) {
		        System.out.print("*");
		    }
		    System.out.println();
		}
	}

}
