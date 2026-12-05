package aoc.exercises.year2026.day05;

import utilities.*;

import java.util.*;
import java.util.stream.*;

/**
 * <pre>
 * Instructions are <a href="https://adventofcode.com/2026/day/5">here</a>
 * </pre>
 */
public class AOCRunner extends AbstractAOC {
    private final List<Button> buttons = new ArrayList<>();
    private static final int LIMIT = 10_000;
    private final boolean[] reachedValues = new boolean[LIMIT];
    private final List<List<Integer>> reachedByButtonPushed = new ArrayList<>();

    @Override
    public void run() {
        String[] buttonsStr = inputList.getFirst().split(" ");
        for (String buttonStr : buttonsStr) {
            buttons.add(Button.parse(buttonStr));
        }

        reachedValues[0] = true;
        List<Integer> noButton = new ArrayList<>(List.of(0));
        reachedByButtonPushed.add(noButton);
        searchAllReachableValues();

        solution1 = reachedByButtonPushed.stream()
                .limit(4)
                .mapToInt(list -> list.stream().mapToInt(Integer::intValue).sum())
                .sum();
        solution2 = IntStream.range(0, LIMIT)
                .filter(i -> reachedValues[i])
                .sum();
    }

    private void searchAllReachableValues() {
        int buttonPushed = 0;
        List<Integer> reachedWithNewButton;
        do {
            reachedWithNewButton = new ArrayList<>();
            reachedByButtonPushed.add(reachedWithNewButton);
            for (int value : reachedByButtonPushed.get(buttonPushed)) {
                reachedWithNewButton.addAll(getReachableValues(value));
            }
            buttonPushed++;
        } while (!reachedWithNewButton.isEmpty());
    }

    private List<Integer> getReachableValues(int oldValue) {
        List<Integer> reachedWithNewButton = new ArrayList<>();
        for (Button button : buttons) {
            int newValue = button.compute(oldValue);
            if (oldValue == newValue) {
                continue;
            }
            if (newValue >= LIMIT) {
                continue;
            }
            if (reachedValues[newValue]) {
                continue;
            }

            reachedValues[newValue] = true;
            reachedWithNewButton.add(newValue);
        }
        return reachedWithNewButton;
    }
}