package memorizingtool; // Chapter 1

import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.file.NoSuchFileException;
import java.util.*;

/**
 * It is all about memorizing Booleans. You see, regular Booleans are so forgetful!
 * They constantly change their value, and it's just too much for us to handle.
 * It probably has a magical power to store Boolean values indefinitely. You can pass a Boolean to it, and it will remember it forever.
 *
 * This class must be a lifesaver for forgetful programmers like me. No more worrying about Booleans changing unexpectedly.
 * We can now rely on the trustworthy BooleanMemorize class to keep our Booleans intact. I can't wait to use it in my next project!
 */
public class BooleanMemorize {
    private ArrayList<Boolean> list = new ArrayList<>();
    boolean finished = false;
    private List<Object> args = new ArrayList<>();
    private Map<String, Class<?>[]> commands;
    // Once upon a time in a small village nestled between rolling hills, there lived...

    public BooleanMemorize() {
        list.clear();
        commands = new HashMap<>();
        commands.put("/help", new Class<?>[]{});
        commands.put("/menu", new Class<?>[]{});
        commands.put("/add", new Class<?>[]{Boolean.class});
        commands.put("/remove", new Class<?>[]{int.class});
        commands.put("/replace", new Class<?>[]{int.class, Boolean.class});
        commands.put("/replaceAll", new Class<?>[]{Boolean.class, Boolean.class});
        commands.put("/index", new Class<?>[]{Boolean.class});
        commands.put("/sort", new Class<?>[]{String.class});
        commands.put("/frequency", new Class<?>[]{});
        commands.put("/print", new Class<?>[]{int.class});
        commands.put("/printAll", new Class<?>[]{String.class});
        commands.put("/getRandom", new Class<?>[]{});
        commands.put("/count", new Class<?>[]{Boolean.class});
        commands.put("/size", new Class<?>[]{});
        commands.put("/equals", new Class<?>[]{int.class, int.class});
        commands.put("/readFile", new Class<?>[]{String.class});
        commands.put("/writeFile", new Class<?>[]{String.class});
        commands.put("/clear", new Class<?>[]{});
        commands.put("/compare", new Class<?>[]{int.class, int.class});
        commands.put("/mirror", new Class<?>[]{});
        commands.put("/unique", new Class<?>[]{});
        commands.put("/flip", new Class<?>[]{int.class});
        commands.put("/negateAll", new Class<?>[]{});
        commands.put("/and", new Class<?>[]{int.class, int.class});
        commands.put("/or", new Class<?>[]{int.class, int.class});
        commands.put("/logShift", new Class<?>[]{int.class});
        commands.put("/convertTo", new Class<?>[]{String.class});
        commands.put("/morse", new Class<?>[]{});
    }

    void Run() {
        Scanner scanner = new Scanner(System.in);
        while (!finished) {
            args.clear();
            System.out.println("Perform action:");
            if (!scanner.hasNextLine()) {
                return;
            }
            String line = scanner.nextLine();
            if (line.isEmpty()) {
                continue;
            }
            String[] data = line.split(" ");

            Class<?>[] paramTypes = commands.get(data[0]);
            if (paramTypes == null) {
                System.out.println("No such command");
                continue;
            }
            if (data.length - 1 != paramTypes.length) {
                System.out.println("Incorrect amount of arguments");
                continue;
            }

            try {
                for (int i = 1; i < data.length; i++) {
                    Class<?> paramType = paramTypes[i - 1];
                    if (paramType.equals(int.class)) {
                        args.add(Integer.parseInt(data[i]));
                    } else if (paramType.equals(Boolean.class)) {
                        if ("true".equals(data[i])) {
                            args.add(true);
                        } else if ("false".equals(data[i])) {
                            args.add(false);
                        } else {
                            throw new IllegalArgumentException("Invalid boolean value");
                        }
                    } else {
                        args.add(data[i]);
                    }
                }

                this.getClass().getDeclaredMethod(data[0].substring(1), paramTypes).invoke(this, args.toArray());
            } catch (IndexOutOfBoundsException e) {
                System.out.println("Index out of bounds!");
                continue;
            } catch (InvocationTargetException e) {
                if (e.getCause() instanceof IndexOutOfBoundsException) {
                    System.out.println("Index out of bounds!");
                    continue;
                } else if (e.getCause() instanceof NoSuchFileException
                        || e.getCause() instanceof FileNotFoundException) {
                    System.out.println("File not found!");
                    continue;
                } else if (e.getCause() instanceof IOException) {
                    System.out.println("I/O error: " + e.getCause().getMessage());
                    continue;
                } else if (e.getCause() instanceof IllegalArgumentException) {
                    printParseError(line);
                    continue;
                } else {
                    System.out.println("Command failed: " + e.getCause());
                    continue;
                }
            } catch (NoSuchMethodException | IllegalAccessException e) {
                System.out.println("Command failed: " + e.getMessage());
                continue;
            } catch (IllegalArgumentException e) {
                printParseError(line);
                continue;
            }
        }
    }

    private void printParseError(String line) {
        String context = line == null ? "" : line.trim();
        if (context.isEmpty()) {
            System.out.println("Some arguments can't be parsed!");
        } else {
            System.out.println("Some arguments can't be parsed! (" + context + ")");
        }
    }

    void help() { // a curious young girl named Lily. Lily had a heart full of...
        System.out.println(
                "===================================================================================================================\n" +
                        "Usage: COMMAND [<TYPE> PARAMETERS]\n" +
                        "===================================================================================================================\n" +
                        "General commands:\n" +
                        "===================================================================================================================\n" +
                        "/help - Display this help message\n" +
                        "/menu - Return to the menu\n" +
                        "\n" +
                        "/add [<T> ELEMENT] - Add the specified element to the list\n" +
                        "/remove [<int> INDEX] - Remove the element at the specified index from the list\n" +
                        "/replace [<int> INDEX] [<T> ELEMENT] - Replace the element at specified index with the new one\n" +
                        "/replaceAll [<T> OLD] [<T> NEW] - Replace all occurrences of specified element with the new " +
                        "one\n" +
                        "\n" +
                        "/index [<T> ELEMENT] - Get the index of the first specified element in the list\n" +
                        "/sort [ascending/descending] - Sort the list in ascending or descending order\n" +
                        "/frequency - The frequency count of each element in the list\n" +
                        "/print [<int> INDEX] - Print the element at the specified index in the list\n" +
                        "/printAll [asList/lineByLine/oneLine] - Print all elements in the list in specified format\n" +
                        "/getRandom - Get a random element from the list\n" +
                        "/count [<T> ELEMENT] - Count the number of occurrences of the specified element in the list\n" +
                        "/size - Get the number of elements in the list\n" +
                        "/equals [<int> INDEX1] [<int> INDEX2] - Check if two elements are equal\n" +
                        "/clear - Remove all elements from the list\n" +
                        "/compare [<int> INDEX1] [<int> INDEX2] Compare elements at the specified indices in the list\n" +
                        "/mirror - Mirror elements' positions in list\n" +
                        "/unique - Unique elements in the list\n" +
                        "/readFile [<string> FILENAME] - Import data from the specified file and add it to the list\n" +
                        "/writeFile [<string> FILENAME] - Export the list data to the specified file");
        System.out.println(
                "===================================================================================================================\n" +
                        "Boolean-specific commands:\n" +
                        "===================================================================================================================\n" +
                        "/flip [<int> INDEX] - Flip the specified boolean\n" +
                        "/negateAll - Negate all the booleans in memory\n" +
                        "/and [<int> INDEX1] [<int> INDEX2] - Calculate the bitwise AND of the two specified elements\n" +
                        "/or [<int> INDEX1] [<int> INDEX2] - Calculate the bitwise OR of the two specified elements\n" +
                        "/logShift [<int> NUM] - Perform a logical shift of elements in memory by the specified amount\n" +
                        "/convertTo [string/number] - Convert the boolean(bit) sequence in memory to the specified type\n" +
                        "/morse - Convert the boolean(bit) sequence to Morse code\n" +
                        "===================================================================================================================");
    }

    void menu() {
        list.clear();
        args.clear();
        commands.clear();
        this.finished = true;
        System.gc();
    }

    void add(Boolean element) {
        list.add(element);
        System.out.println("Element " + element + " added");
    }

    void remove(int index) {
        list.remove(index);
        System.out.println("Element on " + index + " position removed");
    }

    void replace(int index, Boolean element) {
        list.set(index, element);
        System.out.println("Element on " + index + " position replaced with " + element);
    }

    // adventure and a mind hungry for knowledge. Every day, she would wander through the...
    void replaceAll(Boolean from, Boolean to) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).equals(from)) {
                list.set(i, to);
            }
        }
        System.out.println("Each " + from + " element replaced with " + to);
    }

    void index(Boolean value) {
        int i = list.indexOf(value);
        if (i == -1) {
            System.out.println("There is no such element");
        } else {
            System.out.println("First occurrence of " + value + " is on " + i + " position");
        }
    }

    void sort(String way) {
        if (!way.equals("ascending") && !way.equals("descending")) {
            System.out.println("Incorrect argument, possible arguments: ascending, descending");
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            for (int j = i + 1; j < list.size(); j++) {
                boolean shouldSwap = false;
                if (way.equals("ascending")) {
                    if (list.get(i) && !list.get(j)) {
                        shouldSwap = true;
                    }
                } else if (way.equals("descending")) {
                    if (!list.get(i) && list.get(j)) {
                        shouldSwap = true;
                    }
                }
                if (shouldSwap) {
                    Boolean temp = list.get(i);
                    list.set(i, list.get(j));
                    list.set(j, temp);
                }
            }
        }
        System.out.printf("Memory sorted %s\n", way);
    }

    void frequency() {
        if (list.isEmpty()) {
            System.out.println("There are no elements in a list");
            return;
        }
        Map<Boolean, Long> counts = new HashMap<>();
        for (Boolean b : list) {
            if (counts.get(b) == null) {
                counts.put(b, 1L);
            } else {
                counts.put(b, counts.get(b) + 1);
            }
        }

        System.out.println("Frequency:");
        for (Map.Entry<Boolean, Long> entry : counts.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }

    void print(int index) {
        System.out.println("Element on " + index + " position is " + list.get(index));
    }

    void getRandom() {
        if (list.isEmpty()) {
            System.out.println("There are no elements memorized");
            return;
        }
        Random random = new Random();
        System.out.println("Random element: " + list.get(random.nextInt(list.size())));
    }

    void printAll(String type) {
        if (!type.equals("asList") && !type.equals("lineByLine") && !type.equals("oneLine")) {
            System.out.println("Incorrect argument, possible arguments: asList, lineByLine, oneLine");
            return;
        }
        switch (type) {
            case "asList":
                System.out.println("List of elements:\n" + Arrays.toString(list.toArray()));
                break;
            case "lineByLine":
                System.out.println("List of elements:\n");
                for (Boolean i : list) {
                    System.out.println(i);
                }
                break;
            case "oneLine":
                System.out.println("List of elements:");
                for (int i = 0; i < list.size() - 1; i++) {
                    System.out.print(list.get(i) + " ");
                }
                if (list.size() > 0) {
                    System.out.print(list.get(list.size() - 1));
                }
                System.out.println();
                break;
        }
    }
    // village, observing the world around her and asking questions that often left the villagers perplexed...
    void count(Boolean value) {
        int amount = 0;
        for (Boolean i : list) {
            if (i == value) {
                amount++;
            }
        }
        System.out.println("Amount of " + value + ": " + amount);
    }

    void size() {
        System.out.println("Amount of elements: " + list.size());
    }

    void equals(int i, int j) {
        boolean res = list.get(i).equals(list.get(j));
        System.out.printf("%d and %d elements are%s equal: %s\n",
                i, j, res ? "" : " not", list.get(i) + (res ? " = " : " != ") + list.get(j));
    }

    void readFile(String path) throws IOException {
        FileReaderBoolean readerThread = new FileReaderBoolean();
        ArrayList<Boolean> list2 = readerThread.read(path);
        list.addAll(list2);
        System.out.println("Data imported: " + list2.size());
    }

    void writeFile(String path) throws IOException {
        FileWriterBoolean writer = new FileWriterBoolean();
        writer.write(path, list);
        System.out.println("Data exported: " + list.size());
    }

    void clear() {
        list.clear();
        System.out.println("Data cleared");
    }

    void compare(int i, int j) {
        if (list.get(i) && !list.get(j)) {
            System.out.println("Result: " + list.get(i) + " > " + list.get(j));
        } else if (!list.get(i) && list.get(j)) {
            System.out.println("Result: " + list.get(i) + " < " + list.get(j));
        } else {
            System.out.println("Result: " + list.get(i) + " = " + list.get(j));
        }
    }

    void mirror() {
        ArrayList<Boolean> list2 = new ArrayList<>();
        for (int i = list.size() - 1; i >= 0; i--) {
            list2.add(list.get(i));
        }
        list = list2;
        System.out.println("Data reversed");
    }

    void unique() {
        Map<Boolean, Long> counts = new HashMap<>();
        for (Boolean i : list) {
            if (counts.get(i) == null) {
                counts.put(i, 1L);
            } else {
                counts.put(i, counts.get(i) + 1);
            }
        }
        ArrayList<Boolean> list2 = new ArrayList<>();
        for (Map.Entry<Boolean, Long> entry : counts.entrySet()) {
            list2.add(entry.getKey());
        }
        System.out.println("Unique values: " + Arrays.toString(list2.toArray()));
    }

    void flip(int index) {
        list.set(index, !list.get(index));
        System.out.println("Element on " + index + " position flipped");
    }

    void negateAll() {
        list.replaceAll(e -> !e);
        System.out.println("All elements negated");
    }

    void and(int i, int j) {
        boolean a = list.get(i), b = list.get(j);
        boolean res = a && b;
        System.out.printf("Operation performed: (%b && %b) is %b\n", a, b, res);
    }

    void or(int i, int j) {
        boolean a = list.get(i), b = list.get(j);
        boolean res = a || b;
        System.out.printf("Operation performed: (%b || %b) is %b\n", a, b, res);
    }

    void logShift(int n) {
        int outputValue = n;
        int size = list.size();

        if (size == 0) {
            return;
        }
        n %= size;
        if (n < 0) {
            n += size;
        }
        for (int i = 0; i < n; i++) {
            Boolean last = list.get(size - 1);
            for (int j = size - 1; j > 0; j--) {
                list.set(j, list.get(j - 1));
            }
            list.set(0, last);
        }
        System.out.println("Elements shifted by " + outputValue);
    }

    void convertTo(String type) {
        if (list.isEmpty()) {
            System.out.println("No data memorized");
            return;
        }
        StringBuilder binary = new StringBuilder();
        for (boolean b : list) {
            if (b) {
                binary.append("1");
            } else {
                binary.append("0");
            }
        }
        switch (type.toLowerCase()) {
            case "number":
                System.out.println("Converted: " + Long.parseLong(binary.toString(), 2));
                break;
            case "string":
                int byteSize = Byte.SIZE;
                StringBuilder sb = new StringBuilder();
                if (binary.length() % byteSize != 0) {
                    System.out.println("Amount of elements is not divisible by 8, so the last " + binary.length() % byteSize + " of " +
                            "them will be ignored");
                }
                for (int i = 0; i < binary.length(); i += byteSize) {
                    String segment = binary.substring(i, Math.min(i + byteSize, binary.length()));
                    int asciiValue = Integer.parseInt(segment, 2);
                    sb.append((char) asciiValue);
                }
                String asciiSequence = sb.toString();
                System.out.println("Converted: " + asciiSequence);
                break;
            default:
                System.out.println("Incorrect argument, possible arguments: string, number");
                break;
        }
    }

    void morse() {
        if (list.isEmpty()) {
            System.out.println("No data memorized");
            return;
        }
        StringBuilder morseCode = new StringBuilder("Morse code: ");
        for (boolean b : list) {
            if (b) {
                morseCode.append(".");
            } else {
                morseCode.append("_");
            }
        }
        System.out.println(morseCode);
    }
}
