package aoc.exercises.year2026.day02;

import utilities.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * <pre>
 * Instructions are <a href="https://adventofcode.com/2026/day/2">here</a>
 * </pre>
 */
public class AOCRunner extends AbstractAOC {
    List<Character> pattern = List.of('r', 'o', 'y', 'g', 'b', 'v');

    @Override
    public void run() {
        Map<Character, Map<Character, Integer>> pointsDistanceByPoint = computeAllDistances();

        List<Character> pointList = inputList.getFirst().chars()
                .mapToObj(c -> (char) c)
                .toList();

        solution1 = countSteps1(pointList, pointsDistanceByPoint);

        Map<Character, Integer> groupedPoints = pointList.stream()
                .collect(Collectors.toMap(
                        Function.identity(),
                        c -> 1,
                        Integer::sum
                ));

        List<Character> distinctPointsByDistance = getDistinctPointsByDistance(groupedPoints.keySet());

        solution2 = countSteps2(distinctPointsByDistance, pointsDistanceByPoint, groupedPoints);
    }

    private Map<Character, Map<Character, Integer>> computeAllDistances() {
        Map<Character, Map<Character, Integer>> nextPointsDistance = new HashMap<>();
        for (char c : pattern) {
            Map<Character, Integer> nextPoints = new HashMap<>();
            for (char c2 : pattern) {
                int distance = (pattern.indexOf(c2) - pattern.indexOf(c));
                if (distance <= 0) {
                    distance += 6;
                }
                nextPoints.put(c2, distance);
            }
            nextPointsDistance.put(c, nextPoints);
        }
        return nextPointsDistance;
    }

    private List<Character> getDistinctPointsByDistance(Set<Character> groupSteps) {
        List<Character> newPattern = new ArrayList<>();
        newPattern.add(pattern.getFirst());
        for (int i = pattern.size() - 1; i > 0; i--) {
            newPattern.add(pattern.get(i));
        }
        return groupSteps.stream()
                .sorted(Comparator.comparingInt(newPattern::indexOf))
                .toList();
    }

    private static int countSteps1(List<Character> pointList, Map<Character, Map<Character, Integer>> pointsDistanceByPoint) {
        char currentPoint = 'r';
        int stepCount = 0;
        for (char nextPoint : pointList) {
            stepCount += pointsDistanceByPoint.get(currentPoint).get(nextPoint);
            currentPoint = nextPoint;
        }
        return stepCount;
    }

    private static int countSteps2(List<Character> distinctPointsByDistance, Map<Character, Map<Character, Integer>> pointsDistanceByPoint, Map<Character, Integer> groupedPoints) {
        char currentPoint = 'r';
        int stepCount = 0;
        for (char nextPoint : distinctPointsByDistance) {
            stepCount += pointsDistanceByPoint.get(currentPoint).get(nextPoint);
            stepCount += 6 * (groupedPoints.get(nextPoint) - 1);
            currentPoint = nextPoint;
        }
        return stepCount;
    }
}