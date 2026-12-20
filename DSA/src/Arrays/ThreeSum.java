package Arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class ThreeSum {

	public static void main(String[] args) {
		int[] arr = { 7, -6, 3, 8, -1, 8, -11 };
		int target = 0;

//bruteforce approach
		Set<String> set = new HashSet<>();
		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				for (int k = j + 1; k < arr.length; k++) {
					if (arr[i] + arr[j] + arr[k] == target && !set.contains(arr[i] + " " + arr[j] + " " + arr[k])) {
						System.out.println(arr[i] + " " + arr[j] + " " + arr[k]);
						set.add(arr[i] + " " + arr[j] + " " + arr[k]);
					}
				}
			}
		}
//using hashmap
		Map<Integer, Integer> map = new HashMap<>();
		Set<String> set1 = new HashSet<>();
		for (int i = 0; i < arr.length; i++) {
			map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
		}
		for (int x = 0; x < arr.length; x++) {
			for (int y = x + 1; y < arr.length; y++) {
				int complement = target - arr[x] - arr[y];
				if (map.containsKey(complement) && !set1.contains(arr[x] + " " + arr[y] + " " + complement)) {

					if (map.get(arr[x]) >= 1) {
						if (map.get(arr[y]) >= 1) {
		//			System.out.println(arr[x] + " " + arr[y] + " " + complement);
							set1.add(arr[x] + " " + arr[y] + " " + complement);
							map.put(arr[y], map.get(arr[y]) - 1);
							map.put(arr[x], map.get(arr[x]) - 1);
						}
					}
				}

			}
		}

		// using 2 pointer approach
		Arrays.sort(arr);
		for (int m = 0; m < arr.length; m++) {
			if (m == 0 || arr[m] != arr[m - 1]) {
				int n = m + 1, o = arr.length - 1;
				int tar=target-arr[m];
				while (n < o) {
					if (arr[n] + arr[o] == tar) {
						System.out.println(arr[m] + " " + arr[n] + " " + arr[o]);
						while (n < o && arr[n] == arr[n + 1])
							n++;
						while (n < o && arr[o] == arr[o - 1])
							o--;
						n++;
						o++;

					} else if (arr[n] + arr[o] < tar) {
						n++;
					} else {
						o--;
					}
				}
			}
		}
	}

}