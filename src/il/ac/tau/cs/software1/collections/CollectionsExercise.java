package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(
			List<Map<Character, Set<String>>> mapsList) {

		Map<Character, Integer> result = new HashMap<>();
		Map<Character, Map<String, Integer>> counts = new HashMap<>();

		for (Map<Character, Set<String>> dict : mapsList) {
			for (Character c : dict.keySet()) {

				if (!counts.containsKey(c)) {
					counts.put(c, new HashMap<>());
					result.put(c, 0);
				}

				Map<String, Integer> wordCounts = counts.get(c);

				for (String word : dict.get(c)) {
					int count = wordCounts.getOrDefault(word, 0) + 1;
					wordCounts.put(word, count);
					result.put(c, Math.max(result.get(c), count));
				}
			}
		}

		return result;
	}
	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) {
		List<Integer> result = new ArrayList<>(lst);

		Comparator<Integer> comparator = (a, b) ->
				Double.compare(Math.cos(a % p), Math.cos(b % p));

		Collections.sort(result, comparator);

		return result;
	}
}
