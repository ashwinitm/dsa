package Arrays;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = { 11, 3, 7, 9, 14, 2 };
		int target = 17;

//bruteforce apparoach
		for (int i = 0; i < arr.length - 1; i++) {
			for (int j = i; j <= arr.length - 1; j++) {
				int sum = arr[i] + arr[j];
				if (target == sum) {
					System.out.println(arr[i] + " " + arr[j]);
				}
			}
		}

//optimization version
		int[] res = new int[2];
		Map<Integer, Integer> map = new HashMap<>();
		for (int m = 0; m < arr.length; m++) {
			int psum = target - arr[m];
			if (map.containsKey(psum)) {
				res[0] = m;
				res[1] = map.get(psum);

			}
			map.put(arr[m], m);

		}
		System.out.println(res[0] + " " + res[1]);
	}
}