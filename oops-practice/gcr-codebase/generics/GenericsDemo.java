import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GenericsDemo {
    static class Pair<T, U> {
        private final T first;
        private final U second;

        Pair(T first, U second) {
            this.first = first;
            this.second = second;
        }

        public T getFirst() {
            return first;
        }

        public U getSecond() {
            return second;
        }

        @Override
        public String toString() {
            return "Pair[first=" + first + ", second=" + second + "]";
        }
    }

    static class Stack<T> {
        private final ArrayList<T> items = new ArrayList<>();

        public void push(T item) {
            items.add(item);
        }

        public T pop() {
            if (items.isEmpty()) {
                throw new IllegalStateException("Stack is empty");
            }
            return items.remove(items.size() - 1);
        }

        public T peek() {
            if (items.isEmpty()) {
                throw new IllegalStateException("Stack is empty");
            }
            return items.get(items.size() - 1);
        }

        public boolean isEmpty() {
            return items.isEmpty();
        }

        public int size() {
            return items.size();
        }
    }

    static class Repository<T> {
        private final ArrayList<T> items = new ArrayList<>();

        public void add(T item) {
            items.add(item);
        }

        public List<T> findAll() {
            return new ArrayList<>(items);
        }

        public T get(int index) {
            return items.get(index);
        }
    }

    public static <T extends Comparable<T>> T findMax(T[] arr) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array must not be null or empty");
        }

        T max = arr[0];
        for (T item : arr) {
            if (item.compareTo(max) > 0) {
                max = item;
            }
        }
        return max;
    }

    public static void printList(List<?> items) {
        for (Object item : items) {
            System.out.println(item);
        }
    }

    public static <T> void copyItems(List<? super T> destination, List<? extends T> source) {
        destination.addAll(source);
    }

    public static void main(String[] args) {
        Pair<String, Integer> pair = new Pair<>("Java", 21);
        System.out.println(pair);

        Stack<String> stack = new Stack<>();
        stack.push("First");
        stack.push("Second");
        stack.push("Third");
        System.out.println("Stack top: " + stack.peek());
        System.out.println("Popped item: " + stack.pop());
        System.out.println("Stack size after pop: " + stack.size());

        Integer[] numbers = {12, 44, 7, 99, 31};
        String[] names = {"Zara", "Kiran", "Anil", "Meera"};
        System.out.println("Max number: " + findMax(numbers));
        System.out.println("Max name: " + findMax(names));

        Repository<String> stringRepository = new Repository<>();
        stringRepository.add("Alpha");
        stringRepository.add("Beta");
        stringRepository.add("Gamma");
        System.out.println("Repository items: " + stringRepository.findAll());

        List<Integer> integerList = Arrays.asList(10, 20, 30);
        List<Number> numberList = new ArrayList<>();
        copyItems(numberList, integerList);
        System.out.println("Copied numbers: " + numberList);

        System.out.println("Print using wildcard List<?>:");
        printList(numberList);
    }
}