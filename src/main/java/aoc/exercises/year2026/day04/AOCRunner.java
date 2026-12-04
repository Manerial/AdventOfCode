package aoc.exercises.year2026.day04;

import utilities.*;

import java.util.*;

/**
 * <pre>
 * Instructions are <a href="https://adventofcode.com/2026/day/4">here</a>
 * </pre>
 */
public class AOCRunner extends AbstractAOC {

    @Override
    public void run() {
        List<String> sequences = new ArrayList<>();
        for (String line : inputList) {
            sequences.add(getSequence(line));
        }
        solution1 = sequences.stream()
                .mapToInt(String::length)
                .sum();

        String longSequence = getSequence(String.join("", inputList));
        solution2 = longSequence.length();
    }

    private String getSequence(String line) {
        for (int chunkSize = 1; chunkSize <= line.length(); chunkSize++) {
            List<String> chunks = getChunks(line, chunkSize);
            String merged = mergeChunks(chunks);
            if (merged != null) {
                return merged;
            }
        }
        throw new IllegalArgumentException("Invalid line: " + line);
    }

    private String mergeChunks(List<String> chunks) {
        String firstChunk = chunks.getFirst();
        StringBuilder mergedChunk = new StringBuilder();
        for (int i = 0; i < firstChunk.length(); i++) {
            List<Character> charsAtI = getCharsAtI(chunks, i);
            if (charsAtI.isEmpty()) {
                mergedChunk.append(".");
            } else if (charsAtI.size() == 1) {
                mergedChunk.append(charsAtI.getFirst());
            } else {
                return null;
            }
        }
        return mergedChunk.toString();
    }

    private static List<Character> getCharsAtI(List<String> chunks, int i) {
        return chunks.stream()
                .map(s -> s.length() > i ? s.charAt(i) : '?')
                .filter(c -> c != '?')
                .distinct()
                .toList();
    }

    private List<String> getChunks(String line, int chunkSize) {
        List<String> chunks = new ArrayList<>();
        for (int i = 0; i < line.length(); i += chunkSize) {
            chunks.add(line.substring(i, Math.min(i + chunkSize, line.length())));
        }
        return chunks;
    }
}