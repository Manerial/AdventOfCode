package aoc.exercises.year2026.day03;

import aoc.common_objects.*;
import utilities.*;

import java.util.*;

/**
 * <pre>
 * Instructions are <a href="https://adventofcode.com/2026/day/3">here</a>
 * </pre>
 */
public class AOCRunner extends AbstractAOC {
    private final Map<Integer, List<Position>> positionsByLine = new HashMap<>();
    private final Set<Position> allPositions = new HashSet<>();

    @Override
    public void run() {
        for (int y = 0; y < inputList.size(); y++) {
            String line = inputList.get(y);
            List<Position> positions = new ArrayList<>();
            for (int x = 0; x < line.length(); x++) {
                if (line.charAt(x) == '#') {
                    Position position = new Position(x, y);
                    positions.add(position);
                    allPositions.add(position);
                }
            }
            positionsByLine.put(y, positions);
        }

        long squares = 0;
        long squaresRotated = 0;
        for (List<Position> positions : positionsByLine.values()) {
            for (Position position : positions) {
                int x = position.getX();
                int y = position.getY();
                squares += countSquaresForLine(x, y, y);
                for (int y2 = y + 1; y2 < inputList.size(); y2++) {
                    squaresRotated += countSquaresForLine(x, y, y2);
                }
            }
        }

        solution1 = squares;
        solution2 = squares + squaresRotated;
    }

    private long countSquaresForLine(int x, int y, int lineIndex) {
        return positionsByLine.get(lineIndex).stream()
                .filter(p -> p.getX() > x)
                .filter(p -> hasSquare(x, y, p.getX(), p.getY()))
                .count();
    }

    private boolean hasSquare(int x1, int y1, int x2, int y2) {
        int deltaX = x2 - x1;
        int deltaY = y2 - y1;

        Position position3 = new Position(x1 - deltaY, y1 + deltaX);
        Position position4 = new Position(x2 - deltaY, y2 + deltaX);

        return allPositions.contains(position3) && allPositions.contains(position4);
    }
}