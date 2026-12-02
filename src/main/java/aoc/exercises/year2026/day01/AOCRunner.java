package aoc.exercises.year2026.day01;

import utilities.*;

import java.util.*;

/**
 * <pre>
 * Instructions are <a href="https://adventofcode.com/2026/day/1">here</a>
 * </pre>
 */
public class AOCRunner extends AbstractAOC {
    @Override
    public void run() {
        Map<Integer, Integer> countItems = new HashMap<>();
        for (String s : inputList) {
            countItems.merge(Integer.parseInt(s), 1, Integer::sum);
        }

        List<Map.Entry<Integer, Integer>> byCount = countItems.entrySet().stream()
                .sorted()
                .toList();

        int n = byCount.size();
        solution1 = byCount.get(n - 1).getKey()
                * byCount.get(n - 2).getKey()
                * byCount.get(n - 3).getKey();
        solution2 = byCount.get(0).getKey()
                * byCount.get(1).getKey()
                * byCount.get(2).getKey();
    }
}