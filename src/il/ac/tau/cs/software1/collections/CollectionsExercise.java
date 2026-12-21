package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		var maxCounts = new HashMap<Character, Integer>();
		var charStrCounts = new HashMap<Character, Map<String, Integer>>();

		for (var map : mapsList) {
			for (var entry : map.entrySet()) {
				Character c = entry.getKey();
				Set<String> strs = entry.getValue();
				Map<String, Integer> charCount = charStrCounts.computeIfAbsent(c, k -> new HashMap<>());
				int maxCount = maxCounts.getOrDefault(c, 0);

				for (String s : strs) {
					int sCount = charCount.getOrDefault(s, 0) + 1;
					charCount.put(s, sCount);

					if (sCount > maxCount) {
						maxCount = sCount;
					}
				}

				maxCounts.put(c, maxCount);
			}
		}

		return maxCounts;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		// Using lst.stream().sorted(...).toList() seems more appropriate, but the 
		// problem required we use Collections.sort, which operates in-place.

		List<Integer> result = new ArrayList<>(lst);
		Collections.sort(result, (a, b) -> Double.compare(Math.cos(a % p), Math.cos(b % p)));

		return result;
	}
}
