import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;

public class Memoizer {
    public static void main(String[] args) {
        // --- Version non-memoized ---
        AtomicReference<Function<Integer, Long>> fibonacciRef = new AtomicReference<>();
        fibonacciRef.set(n -> {
            if (n <= 1) return (long) n;
            System.out.println("Calcul de fibonacci(" + n + ")");
            return fibonacciRef.get().apply(n - 1) + fibonacciRef.get().apply(n - 2);
        });
        Function<Integer, Long> fibonacci = fibonacciRef.get();

        // --- Version memoized ---
        AtomicReference<Function<Integer, Long>> fibonacciMemoRef = new AtomicReference<>();
        fibonacciMemoRef.set(memoize(n -> {
            if (n <= 1) return (long) n;
            System.out.println("Calcul de fibonacci(" + n + ")");
            return fibonacciMemoRef.get().apply(n - 1) + fibonacciMemoRef.get().apply(n - 2);
        }));
        Function<Integer, Long> fibonacciMemoized = fibonacciMemoRef.get();

        // Test version non-memoized
        System.out.println("Version non-memoized:");
        long start = System.currentTimeMillis();
        System.out.println("fibonacci(10) = " + fibonacci.apply(10));
        System.out.println("Temps: " + (System.currentTimeMillis() - start) + "ms");

        // Test version memoized
        System.out.println("\nVersion memoized:");
        start = System.currentTimeMillis();
        System.out.println("fibonacci(10) = " + fibonacciMemoized.apply(10));
        System.out.println("Temps: " + (System.currentTimeMillis() - start) + "ms");

        // Deuxième appel memoized (instantané car en cache)
        System.out.println("\nDeuxième appel memoized:");
        start = System.currentTimeMillis();
        System.out.println("fibonacci(10) = " + fibonacciMemoized.apply(10));
        System.out.println("Temps: " + (System.currentTimeMillis() - start) + "ms");
    }

    // Implémentation générique du memoizer
    public static <T, R> Function<T, R> memoize(Function<T, R> function) {
        Map<T, R> cache = new ConcurrentHashMap<>();
        return input -> cache.computeIfAbsent(input, function);
    }
}
