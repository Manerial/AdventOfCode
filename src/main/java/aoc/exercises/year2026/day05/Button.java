package aoc.exercises.year2026.day05;

public class Button {
    enum ButtonType {
        APPEND,
        MULTIPLY,
        DIVIDE,
        REPLACE,
        OCT,
        BKSP
    }

    private final ButtonType type;
    private final int value1;
    private final int value2;

    private Button(ButtonType type, int value1, int value2) {
        this.type = type;
        this.value1 = value1;
        this.value2 = value2;
    }

    public static Button parse(String str) {
        str = str.replace("[", "")
                .replace("]", "");
        if (str.startsWith("/")) {
            int value1 = Integer.parseInt(str.substring(1));
            return new Button(ButtonType.DIVIDE, value1, 0);
        } else if (str.startsWith("*")) {
            int value1 = Integer.parseInt(str.substring(1));
            return new Button(ButtonType.MULTIPLY, value1, 0);
        } else if (str.contains("->")) {
            String[] temp = str.split("->");
            int value1 = Integer.parseInt(temp[0]);
            int value2 = Integer.parseInt(temp[1]);
            return new Button(ButtonType.REPLACE, value1, value2);
        } else if (str.equals("bksp")) {
            return new Button(ButtonType.BKSP, 0, 0);
        } else if (str.equals("oct")) {
            return new Button(ButtonType.OCT, 0, 0);
        } else {
            return new Button(ButtonType.APPEND, Integer.parseInt(str), 0);
        }
    }

    public int compute(int value) {
        switch (type) {
            case APPEND:
                return Integer.parseInt(value + "" + value1);
            case MULTIPLY:
                return value * value1;
            case DIVIDE:
                return value / value1;
            case REPLACE:
                String valueStr = String.valueOf(value);
                String v1str = String.valueOf(value1);
                String v2str = String.valueOf(value2);
                return Integer.parseInt(valueStr.replace(v1str, v2str));
            case OCT:
                return Integer.parseInt(Integer.toOctalString(value));
            case BKSP:
                return value / 10;
            default:
                throw new IllegalStateException("Unsupported button type: " + type);
        }
    }
}
