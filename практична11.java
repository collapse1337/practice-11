package practice11;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.Stack;
import java.util.Vector;

public class Practice11 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        System.out.println("=== БЛОК 1 ===");
        demonstrateWrapperTwins();
        showCompilerUnderTheHood();
        List<Integer> parsed = parseNumbersFromStrings(new String[]{"120", "-45", "300", "abc", "1024", ""});
        System.out.println("3. Parsed list: " + parsed);
        findMinAndMax(parsed);
        testIntegerPool();
        ArrayList<Integer> temps = new ArrayList<>();
        temps.add(18);
        temps.add(22);
        temps.add(null);
        temps.add(15);
        temps.add(null);
        temps.add(20);
        try {
            int bad = temps.get(2);
            System.out.println(bad);
        } catch (NullPointerException e) {
            System.out.println("6. Caught NPE on unboxing null (null.intValue()): " + e.getClass().getSimpleName());
        }
        System.out.println("6. Sum ignoring nulls: " + sumIgnoringNulls(temps));
        System.out.println("7. Digits: " + extractDigitsFromText("Server-04: CPU 85%, RAM 16GB"));
        double dVal = Double.parseDouble("36.6");
        Double dObj = Double.valueOf("99.95");
        System.out.printf("7. Double parsed=%.2f, obj=%.2f, isNaN=%s, isInf=%s%n",
                dVal, dObj, Double.isNaN(dVal), Double.isInfinite(dVal));
        convertNumberSystems(42);

        System.out.println("\n=== БЛОК 2 ===");
        demonstrateArrayVsArrayList();
        System.out.println("10. Capacity steps (1..100): " + traceArrayListCapacity(100));
        Object[] old10 = new Object[10];
        for (int i = 0; i < 10; i++) old10[i] = i + 1;
        Object[] grown15 = growArrayManually(old10);
        System.out.println("11. Grown array (len=" + grown15.length + "): " + Arrays.toString(grown15));
        demonstratePipelineAdd();
        demonstrateGetAndSet();
        SimpleArrayList simple = new SimpleArrayList();
        for (int i = 1; i <= 12; i++) simple.add("item-" + i);
        System.out.println("14. SimpleArrayList size=" + simple.size() + ", capacity=" + simple.getCapacity());
        demonstrateCapacityManagement();
        ArrayList<Integer> scores = new ArrayList<>(List.of(45, 88, 92, 59, 74, 100, 38, 65));
        ArrayList<Integer> passed = extractPassedScores(scores, 60);
        System.out.println("16. Initial size=" + scores.size() + ", expelled=" + (scores.size() - passed.size()) + ", passed=" + passed);

        System.out.println("\n=== БЛОК 3 ===");
        demonstrateRemoveIndexVsValue();
        ArrayList<String> langs = new ArrayList<>(List.of("Java", "Python", "C++", "Java", "Kotlin", "Java"));
        System.out.println("18. contains Kotlin=" + langs.contains("Kotlin") + ", contains Rust=" + langs.contains("Rust"));
        System.out.println("18. first Java=" + langs.indexOf("Java") + ", last Java=" + langs.lastIndexOf("Java")
                + ", count Java=" + countOccurrences(langs, "Java"));
        demonstrateCartLifecycle();
        demonstrateToArrayConversion();
        manageTaskList();
        System.out.println("22. Deduplicated ints: " + deduplicate(List.of(5, 12, 5, 8, 12, 20, 5)));
        System.out.println("22. Deduplicated strings: " + deduplicate(List.of("a", "b", "a", "c", "b")));
        List<String> javaPassed = new ArrayList<>(List.of("Аліна", "Богдан", "Валентин", "Дмитро"));
        List<String> dbPassed = new ArrayList<>(List.of("Богдан", "Дмитро", "Олена"));
        System.out.println("23. Both exams: " + intersectLists(javaPassed, dbPassed));
        System.out.println("23. Only first exam: " + differenceLists(javaPassed, dbPassed));
        List<String> repl = new ArrayList<>(List.of("foo", "bar", "foo", "baz"));
        int replacedCnt = replaceAllValues(repl, "foo", "qux");
        System.out.println("24. Replaced " + replacedCnt + " items: " + repl);

        System.out.println("\n=== БЛОК 4 ===");
        demonstrateTypeInference();
        demonstrateVarDiamondDanger();
        exploreCollectionHierarchy();
        ArrayList<String> al = new ArrayList<>(List.of("A", "B", "C"));
        LinkedList<String> ll = new LinkedList<>(List.of("D", "E", "F"));
        Vector<String> vec = new Vector<>(List.of("G", "H", "I"));
        Stack<String> stk = new Stack<>();
        stk.push("J");
        stk.push("K");
        stk.push("L");
        printElements(al);
        printSummary(ll);
        System.out.println("28. First/Last of Vector: " + getFirstAndLast(vec));
        demonstrateListBranchClasses();
        demonstrateIteratorTraversal();
        ArrayList<Integer> cmeData = new ArrayList<>(List.of(15, -3, 42, -10, 8, -1, 25));
        try {
            for (Integer x : cmeData) {
                if (x < 0) cmeData.remove(x);
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("31. Caught ConcurrentModificationException when modifying list directly inside for-each!");
        }
        removeNegativesWithIterator(cmeData);
        System.out.println("31. Cleaned with Iterator.remove(): " + cmeData);
        demonstrateIteratorAndListIteratorLogs();

        System.out.println("\n=== БЛОК 5 ===");
        List<Integer> mixedNums = new ArrayList<>(List.of(11, 24, 7, 38, 19, 4, 52, 13));
        List<Integer> evens = new ArrayList<>();
        List<Integer> odds = new ArrayList<>();
        splitEvenAndOdd(mixedNums, evens, odds);
        System.out.println("33. Evens (size=" + evens.size() + "): " + evens + ", max=" + maxOrMinConst(evens));
        System.out.println("33. Odds (size=" + odds.size() + "): " + odds + ", max=" + maxOrMinConst(odds));
        List<Integer> rangeList = new ArrayList<>(List.of(1, 5, 10, 15, 20, 25, 30, 35, 40, 45));
        int removedInRange = removeInRange(rangeList, 10, 30);
        System.out.println("34. Removed in [10..30]: " + removedInRange + ", remaining=" + rangeList);
        List<String> revList = new ArrayList<>(List.of("one", "two", "three", "four", "five"));
        reverseInPlace(revList);
        System.out.println("35. Reversed in-place: " + revList);
        String[] mergedArr = mergeUniqueToArray(List.of("Java", "Python", "Go"), List.of("Python", "Rust", "Java", "C#"));
        System.out.println("36. Merged unique array: " + Arrays.toString(mergedArr));
        List<Integer> rotList = new ArrayList<>(List.of(1, 2, 3, 4, 5));
        rotateRight(rotList, 2);
        System.out.println("37. Rotated right by 2: " + rotList);
        analyzeReceiptLines(List.of("Хліб: 35", "Молоко: 48", "Помилка сканера: N/A", "Кава: 240", "Пакет: 5", "Сир: 185"));
        benchmarkArrayListVsLinkedList();
        System.out.println("40. Practice11 all 40 tasks completed.");
    }

    // 1
    public static void demonstrateWrapperTwins() {
        Byte bObj = Byte.valueOf((byte) 12);
        Short sObj = Short.valueOf((short) 320);
        Integer iObj = Integer.valueOf(42);
        Long lObj = Long.valueOf(9_000_000_000L);
        Float fObj = Float.valueOf(3.14f);
        Double dObj = Double.valueOf(2.71828);
        Character cObj = Character.valueOf('Z');
        Boolean boolObj = Boolean.valueOf(true);

        // ArrayList<int> does not compile because collections only hold reference types (Object).
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(iObj);

        Object[] wrappers = {bObj, sObj, iObj, lObj, fObj, dObj, cObj, boolObj};
        System.out.print("1. Wrappers: ");
        for (Object w : wrappers) {
            System.out.print(w.getClass().getSimpleName() + "=" + w + " ");
        }
        System.out.println("| list=" + numbers);
    }

    // 2
    public static void showCompilerUnderTheHood() {
        int a = 42;
        Integer boxed = a;
        ArrayList<Integer> list = new ArrayList<>();
        list.add(100);
        int unboxed = list.get(0);

        Integer boxedExplicit = Integer.valueOf(a);
        ArrayList<Integer> listExplicit = new ArrayList<>();
        listExplicit.add(Integer.valueOf(100));
        int unboxedExplicit = listExplicit.get(0).intValue();

        Double dBox = Double.valueOf(3.14);
        double dPrim = dBox.doubleValue();
        Boolean bBox = Boolean.valueOf(true);
        boolean bPrim = bBox.booleanValue();

        System.out.printf("2. Auto(boxed=%d, unboxed=%d) == Explicit(boxed=%d, unboxed=%d), d=%.2f, b=%s%n",
                boxed, unboxed, boxedExplicit, unboxedExplicit, dPrim, bPrim);
    }

    // 3
    public static List<Integer> parseNumbersFromStrings(String[] inputs) {
        ArrayList<Integer> result = new ArrayList<>();
        int sum = 0;
        for (String s : inputs) {
            try {
                int prim = Integer.parseInt(s);
                sum += prim;
                Integer obj = Integer.valueOf(s);
                result.add(obj);
            } catch (NumberFormatException e) {
                System.out.println("3. Warning: invalid number string '" + s + "'");
            }
        }
        System.out.println("3. Sum of valid primitives: " + sum);
        return result;
    }

    // 4
    public static void findMinAndMax(List<Integer> numbers) {
        System.out.printf("4. Constants: Int=[%d .. %d], Byte=[%d .. %d], Short=[%d .. %d], Long=[%d .. %d]%n",
                Integer.MIN_VALUE, Integer.MAX_VALUE,
                Byte.MIN_VALUE, Byte.MAX_VALUE,
                Short.MIN_VALUE, Short.MAX_VALUE,
                Long.MIN_VALUE, Long.MAX_VALUE);

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for (Integer n : numbers) {
            if (n != null) {
                if (n < min) min = n;
                if (n > max) max = n;
            }
        }
        System.out.println("4. min=" + min + ", max=" + max);

        int overflowed = Integer.MAX_VALUE + 1;
        boolean safeToInc = Integer.MAX_VALUE > max;
        System.out.println("4. MAX_VALUE + 1 == MIN_VALUE: " + (overflowed == Integer.MIN_VALUE) + ", safeToInc=" + safeToInc);
    }

    // 5
    public static void testIntegerPool() {
        Integer a = 100;
        Integer b = 100;
        Integer x = 250;
        Integer y = 250;

        System.out.println("5. Cached (100): == is " + (a == b) + ", equals is " + a.equals(b));
        System.out.println("5. Uncached (250): == is " + (x == y) + ", equals is " + x.equals(y));
    }

    // 6
    public static int sumIgnoringNulls(List<Integer> list) {
        int sum = 0;
        for (Integer el : list) {
            if (el != null) {
                sum += el;
            }
        }
        return sum;
    }

    // 7
    public static List<Integer> extractDigitsFromText(String text) {
        ArrayList<Integer> digits = new ArrayList<>();
        if (text == null) return digits;
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (Character.isDigit(ch)) {
                digits.add(Character.getNumericValue(ch));
            }
        }
        return digits;
    }

    // 8
    public static void convertNumberSystems(int number) {
        System.out.printf("8. %d -> bin=%s, oct=%s, hex=%s; '101010'(2)=%d, 'FF'(16)=%d%n",
                number,
                Integer.toBinaryString(number),
                Integer.toOctalString(number),
                Integer.toHexString(number),
                Integer.parseInt("101010", 2),
                Integer.parseInt("FF", 16));
    }

    // 9
    public static void demonstrateArrayVsArrayList() {
        String[] fixedArray = new String[]{"Київ", "Львів", "Одеса"};
        try {
            fixedArray[3] = "Харків";
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("9. Fixed array cannot grow without new array: " + e.getClass().getSimpleName());
        }

        ArrayList<String> dynamicList = new ArrayList<>();
        dynamicList.add("Київ");
        dynamicList.add("Львів");
        dynamicList.add("Одеса");
        dynamicList.add("Харків");
        dynamicList.add("Дніпро");
        dynamicList.add(1, "Житомир");
        dynamicList.remove(0);
        System.out.println("9. ArrayList after ops: " + dynamicList);
    }

    // 10
    public static List<Integer> traceArrayListCapacity(int elementsCount) {
        List<Integer> growthLog = new ArrayList<>();
        int capacity = 0;
        for (int size = 1; size <= elementsCount; size++) {
            if (size > capacity) {
                if (capacity == 0) {
                    capacity = 10;
                } else {
                    capacity = capacity + (capacity >> 1);
                }
                growthLog.add(capacity);
            }
        }
        return growthLog;
    }

    // 11
    public static Object[] growArrayManually(Object[] oldData) {
        int newCapacity = oldData.length + (oldData.length >> 1);
        Object[] newData = new Object[newCapacity];
        System.arraycopy(oldData, 0, newData, 0, oldData.length);
        newData[oldData.length] = 11;

        Object[] shifted = new Object[newCapacity];
        System.arraycopy(newData, 0, shifted, 0, 2);
        shifted[2] = "INSERTED_AT_2";
        System.arraycopy(newData, 2, shifted, 3, newCapacity - 3);
        return shifted;
    }

    // 12
    public static void demonstratePipelineAdd() {
        ArrayList<String> pipeline = new ArrayList<>();
        pipeline.add("Compile");
        pipeline.add("Package");
        pipeline.add("Deploy");
        System.out.println("12. Base (size=" + pipeline.size() + "): " + pipeline);

        pipeline.add(0, "Checkout Git");
        System.out.println("12. +Checkout (size=" + pipeline.size() + "): " + pipeline);

        pipeline.add(2, "Run Unit Tests");
        System.out.println("12. +Tests (size=" + pipeline.size() + "): " + pipeline);
    }

    // 13
    public static void demonstrateGetAndSet() {
        ArrayList<Integer> speeds = new ArrayList<>(List.of(60, 85, 110, 95, 130));
        System.out.printf("13. First=%d, Mid=%d, Last=%d%n",
                speeds.get(0), speeds.get(speeds.size() / 2), speeds.get(speeds.size() - 1));

        for (int i = 0; i < speeds.size(); i++) {
            int val = speeds.get(i);
            if (val > 100) {
                Integer old = speeds.set(i, 100);
                System.out.println("13. Capped index " + i + ", old=" + old + " -> now " + speeds.get(i));
            }
        }
    }

    // 14
    static class SimpleArrayList {
        private Object[] data = new Object[10];
        private int size = 0;

        public void add(Object element) {
            if (size == data.length) {
                int newCap = data.length + (data.length >> 1);
                Object[] next = new Object[newCap];
                System.arraycopy(data, 0, next, 0, size);
                data = next;
            }
            data[size++] = element;
        }

        public Object get(int index) {
            if (index < 0 || index >= size) throw new IndexOutOfBoundsException(index);
            return data[index];
        }

        public int size() {
            return size;
        }

        public int getCapacity() {
            return data.length;
        }
    }

    // 15
    public static void demonstrateCapacityManagement() {
        ArrayList<String> logs = new ArrayList<>(500);
        logs.ensureCapacity(1000);
        logs.add("Boot OK");
        logs.add("Ready");
        logs.trimToSize();
        System.out.println("15. Logs trimmed to size=" + logs.size());
    }

    // 16
    public static ArrayList<Integer> extractPassedScores(List<Integer> allScores, int minPassScore) {
        ArrayList<Integer> passed = new ArrayList<>();
        for (int i = 0; i < allScores.size(); i++) {
            int s = allScores.get(i);
            if (s >= minPassScore) {
                passed.add(s);
            }
        }
        return passed;
    }

    // 17
    public static void demonstrateRemoveIndexVsValue() {
        ArrayList<Integer> numbers = new ArrayList<>(List.of(10, 20, 30, 1, 40, 2));
        Integer removedByIdx = numbers.remove(1);
        System.out.println("17. After remove(1) [removed " + removedByIdx + "]: " + numbers);

        boolean r1 = numbers.remove(Integer.valueOf(1));
        boolean r2 = numbers.remove(Integer.valueOf(2));
        System.out.println("17. After remove(Integer.valueOf(1))=" + r1 + ", remove(Integer.valueOf(2))=" + r2 + ": " + numbers);
    }

    // 18
    public static int countOccurrences(List<String> list, String target) {
        int count = 0;
        for (String item : list) {
            if (Objects.equals(item, target)) count++;
        }
        return count;
    }

    // 19
    public static void demonstrateCartLifecycle() {
        ArrayList<String> cart = new ArrayList<>();
        System.out.println("19. Init isEmpty=" + cart.isEmpty() + ", size=" + cart.size());
        cart.add("Laptop");
        cart.add("Mouse");
        cart.add("Keyboard");
        cart.add("USB Hub");
        System.out.println("19. Filled isEmpty=" + cart.isEmpty() + ", size=" + cart.size());
        cart.clear();
        System.out.println("19. After clear() isEmpty=" + cart.isEmpty() + ", size=" + cart.size());
    }

    // 20
    public static void demonstrateToArrayConversion() {
        ArrayList<String> cities = new ArrayList<>(List.of("Київ", "Львів", "Одеса", "Харків", "Дніпро"));
        Object[] objArray = cities.toArray();
        String[] strArray = cities.toArray(new String[0]);
        ArrayList<String> rebuilt = new ArrayList<>(Arrays.asList(strArray));
        System.out.println("20. objLen=" + objArray.length + ", strArr=" + Arrays.toString(strArray) + ", rebuilt=" + rebuilt);
    }

    // 21
    public static void manageTaskList() {
        ArrayList<String> tasks = new ArrayList<>();
        if (tasks.isEmpty()) {
            tasks.add("Write code");
            tasks.add("Review PR");
            tasks.add("Push to Git");
            tasks.add("Update docs");
            tasks.add("Test build");
            tasks.add(0, "Hotfix bug");
        }
        String first = tasks.get(0);
        tasks.set(0, first + " [DONE]");
        boolean hasGit = tasks.contains("Push to Git");
        tasks.remove("Update docs");
        tasks.remove(tasks.size() - 1);
        String[] arr = tasks.toArray(new String[0]);
        System.out.println("21. hasGit=" + hasGit + ", size=" + tasks.size() + ", arr=" + Arrays.toString(arr));
        tasks.clear();
    }

    // 22
    public static <T> ArrayList<T> deduplicate(List<T> source) {
        ArrayList<T> unique = new ArrayList<>();
        for (T item : source) {
            if (!unique.contains(item)) {
                unique.add(item);
            }
        }
        return unique;
    }

    // 23
    public static List<String> intersectLists(List<String> a, List<String> b) {
        ArrayList<String> res = new ArrayList<>();
        for (String s : a) {
            if (b.contains(s) && !res.contains(s)) {
                res.add(s);
            }
        }
        return res;
    }

    public static List<String> differenceLists(List<String> a, List<String> b) {
        ArrayList<String> res = new ArrayList<>(a);
        res.removeAll(b);
        return res;
    }

    // 24
    public static int replaceAllValues(List<String> list, String oldValue, String newValue) {
        int count = 0;
        for (int i = 0; i < list.size(); i++) {
            if (Objects.equals(list.get(i), oldValue)) {
                list.set(i, newValue);
                count++;
            }
        }
        return count;
    }

    // 25
    public static void demonstrateTypeInference() {
        List<Integer> list1 = new ArrayList<>();
        var list2 = new ArrayList<Integer>();
        var names = new ArrayList<String>(List.of("Анна", "Богдан"));

        list1.add(10);
        list2.add(20);
        names.add("Віктор");
        System.out.println("25. list1=" + list1 + ", list2=" + list2 + ", names=" + names);
    }

    // 26
    public static void demonstrateVarDiamondDanger() {
        var unsafeList = new ArrayList<>();
        unsafeList.add(42);
        unsafeList.add("Java");
        unsafeList.add(true);

        try {
            Integer n = (Integer) unsafeList.get(1);
            System.out.println(n);
        } catch (ClassCastException e) {
            System.out.println("26. ClassCastException from var + <> (ArrayList<Object>): " + e.getMessage());
        }

        var safeList = new ArrayList<Integer>();
        safeList.add(42);
        System.out.println("26. Safe list: " + safeList);
    }

    // 27
    public static void exploreCollectionHierarchy() {
        ArrayList<String> arrayList = new ArrayList<>();
        LinkedList<String> linkedList = new LinkedList<>();
        Vector<String> vector = new Vector<>();
        Stack<String> stack = new Stack<>();
        Set<String> set = new HashSet<>();
        Queue<String> queue = new ArrayDeque<>();

        System.out.printf("27. ArrayList: List=%s, Collection=%s, Iterable=%s%n",
                arrayList instanceof List, arrayList instanceof Collection, arrayList instanceof Iterable);
        System.out.printf("27. LinkedList: List=%s, Collection=%s, Iterable=%s%n",
                linkedList instanceof List, linkedList instanceof Collection, linkedList instanceof Iterable);
        System.out.printf("27. Vector/Stack: List=%s, Stack=%s, Iterable=%s%n",
                vector instanceof List, stack instanceof Stack, stack instanceof Iterable);
        System.out.printf("27. Set/Queue: Set=%s, Queue=%s, Collection=%s%n",
                set instanceof Set, queue instanceof Queue, queue instanceof Collection);
    }

    // 28
    public static <E> void printElements(Iterable<E> iterable) {
        Iterator<E> it = iterable.iterator();
        StringBuilder sb = new StringBuilder("28. Iterated: [");
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) sb.append(", ");
        }
        System.out.println(sb.append("]").toString());
    }

    public static <E> void printSummary(Collection<E> collection) {
        System.out.println("28. Collection size=" + collection.size() + ", isEmpty=" + collection.isEmpty());
    }

    public static <E> E getFirstAndLast(List<E> list) {
        if (list.isEmpty()) return null;
        System.out.println("28. First=" + list.get(0));
        return list.get(list.size() - 1);
    }

    // 29
    public static void demonstrateListBranchClasses() {
        ArrayList<String> al = new ArrayList<>(List.of("first", "second"));
        LinkedList<String> ll = new LinkedList<>();
        ll.addFirst("head");
        ll.addLast("tail");
        Vector<String> vec = new Vector<>();
        vec.addElement("v1");
        vec.addElement("v2");
        Stack<String> bookStack = new Stack<>();
        bookStack.push("Book 1");
        bookStack.push("Book 2");
        bookStack.push("Book 3");
        String top = bookStack.peek();
        String popped = bookStack.pop();
        System.out.printf("29. AL[0]=%s, LL=%s, Vec[1]=%s, Stack peek=%s, pop=%s, rem=%s%n",
                al.get(0), ll, vec.elementAt(1), top, popped, bookStack);
    }

    // 30
    public static void demonstrateIteratorTraversal() {
        ArrayList<String> modules = new ArrayList<>(List.of("Core Java", "OOP", "Collections", "Streams", "Multithreading"));
        Iterator<String> it = modules.iterator();
        int totalChars = 0;
        System.out.print("30. Modules: ");
        while (it.hasNext()) {
            String m = it.next();
            totalChars += m.length();
            System.out.print(m + (it.hasNext() ? " | " : ""));
        }
        System.out.println(" -> totalChars=" + totalChars);
    }

    // 31
    public static void removeNegativesWithIterator(List<Integer> list) {
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            Integer val = it.next();
            if (val != null && val < 0) {
                it.remove();
            }
        }
    }

    // 32
    public static void demonstrateIteratorAndListIteratorLogs() {
        ArrayList<String> logs = new ArrayList<>(List.of("INFO: Start", "DEBUG: Init", "ERROR: Timeout", "DEBUG: Retry", "INFO: Done"));
        Iterator<String> it = logs.iterator();
        while (it.hasNext()) {
            if (it.next().startsWith("DEBUG:")) {
                it.remove();
            }
        }

        ListIterator<String> listIt = logs.listIterator();
        while (listIt.hasNext()) {
            String entry = listIt.next();
            if (entry.startsWith("ERROR")) {
                listIt.set("CRITICAL ERROR: Timeout");
            }
        }
        StringBuilder reverseVisit = new StringBuilder();
        while (listIt.hasPrevious()) {
            reverseVisit.append(listIt.previous()).append(" <- ");
        }
        System.out.println("32. Logs after edit: " + logs + " | back=" + reverseVisit);
    }

    // 33
    public static void splitEvenAndOdd(List<Integer> source, List<Integer> evens, List<Integer> odds) {
        Iterator<Integer> it = source.iterator();
        while (it.hasNext()) {
            int n = it.next();
            if (n % 2 == 0) evens.add(n);
            else odds.add(n);
        }
    }

    public static int maxOrMinConst(List<Integer> list) {
        int max = Integer.MIN_VALUE;
        for (int n : list) if (n > max) max = n;
        return max;
    }

    // 34
    public static int removeInRange(List<Integer> list, int min, int max) {
        int removed = 0;
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            int val = it.next();
            if (val >= min && val <= max) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    // 35
    public static <T> void reverseInPlace(List<T> list) {
        int n = list.size();
        for (int i = 0; i < n / 2; i++) {
            T left = list.get(i);
            T right = list.get(n - 1 - i);
            list.set(i, right);
            list.set(n - 1 - i, left);
        }
    }

    // 36
    public static String[] mergeUniqueToArray(List<String> first, List<String> second) {
        var merged = new ArrayList<String>();
        for (String s : first) {
            if (!merged.contains(s)) merged.add(s);
        }
        for (String s : second) {
            if (!merged.contains(s)) merged.add(s);
        }
        return merged.toArray(new String[0]);
    }

    // 37
    public static <T> void rotateRight(List<T> list, int k) {
        if (list.isEmpty()) return;
        int steps = k % list.size();
        for (int i = 0; i < steps; i++) {
            T last = list.remove(list.size() - 1);
            list.add(0, last);
        }
    }

    // 38
    public static void analyzeReceiptLines(List<String> receiptLines) {
        var prices = new ArrayList<Integer>();
        for (String line : receiptLines) {
            int colonIdx = line.indexOf(':');
            if (colonIdx != -1) {
                String rawVal = line.substring(colonIdx + 1).trim();
                try {
                    prices.add(Integer.parseInt(rawVal));
                } catch (NumberFormatException ignored) {
                }
            }
        }

        Iterator<Integer> it = prices.iterator();
        while (it.hasNext()) {
            if (it.next() < 40) {
                it.remove();
            }
        }

        int total = 0;
        for (int p : prices) total += p;
        System.out.println("38. Prices >= 40: " + prices + ", total=" + total);
    }

    // 39
    public static void benchmarkArrayListVsLinkedList() {
        final int n = 20_000;
        List<Integer> al = new ArrayList<>();
        List<Integer> ll = new LinkedList<>();

        long t0 = System.nanoTime();
        for (int i = 0; i < n; i++) al.add(0, i);
        long alInsertNs = System.nanoTime() - t0;

        t0 = System.nanoTime();
        for (int i = 0; i < n; i++) ll.add(0, i);
        long llInsertNs = System.nanoTime() - t0;

        long sumAl = 0;
        t0 = System.nanoTime();
        for (int i = 0; i < n; i++) sumAl += al.get(al.size() / 2);
        long alGetNs = System.nanoTime() - t0;

        long sumLl = 0;
        t0 = System.nanoTime();
        for (int i = 0; i < n; i++) sumLl += ll.get(ll.size() / 2);
        long llGetNs = System.nanoTime() - t0;

        System.out.printf("39. Insert0(20k): AL=%.2fms vs LL=%.2fms | GetMid(20k, sums=%d/%d): AL=%.2fms vs LL=%.2fms%n",
                alInsertNs / 1e6, llInsertNs / 1e6, sumAl, sumLl, alGetNs / 1e6, llGetNs / 1e6);
    }
}
```[cite: 11]

### Запуск в консоли (из корня проекта)
```bash
javac -d out src/practice11/Practice11.java
java -cp out practice11.Practice11