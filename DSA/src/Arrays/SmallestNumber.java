package Arrays;

public class SmallestNumber {

	public static void main(String[] args) {
		int num = 1000;
		String ans = "";
		for (int div = 9; div >= 2; div--) {
			while (num % div == 0) {
				num = num / div;
				ans = div + ans;
			}
		}
		if (num != 1)

		{
			System.out.println("-1");
		} else {
			System.out.println(Integer.parseInt(ans));
		}
	}

}
