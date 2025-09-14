

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("=== TP Expressions Lambda ===");

        etape1et2();
        etape3();
        etape4();
        etape5();
        etape6();
        etape7();
        etape8();
        etape9();
        etape10();
        etape11();
        etape12();
        etape13();
        etape14();
        etape15();
        etape16();
        etape17();
        etape18();

        System.out.println("\n=== Fin du TP Lambda ===");
    }

    // Étape 1 & 2 : Interfaces fonctionnelles simples
    static void etape1et2() {
        System.out.println("\n-- Étape 1 & 2 --");
        Calculateur addition = (a, b) -> a + b;
        System.out.println("5 + 3 = " + addition.calculer(5, 3));
    }

    // Étape 3 : Interfaces fonctionnelles prédéfinies
    static void etape3() {
        System.out.println("\n-- Étape 3 --");
        Predicate<String> estVide = s -> s.isEmpty();
        System.out.println("Test chaine vide : " + estVide.test(""));
    }

    // Étape 4 : Interfaces pour primitifs
    static void etape4() {
        System.out.println("\n-- Étape 4 --");
        IntPredicate estPair = n -> n % 2 == 0;
        System.out.println("6 est pair ? " + estPair.test(6));
    }

    // Étape 5 : Différentes syntaxes
    static void etape5() {
        System.out.println("\n-- Étape 5 --");
        Runnable r = () -> System.out.println("Hello Lambda");
        r.run();
    }

    // Étape 6 : Capture de variables
    static void etape6() {
        System.out.println("\n-- Étape 6 --");
        int facteur = 10;
        IntUnaryOperator mult = n -> n * facteur;
        System.out.println("5*10 = " + mult.applyAsInt(5));
    }

    // Étape 7 : Références de méthodes
    static void etape7() {
        System.out.println("\n-- Étape 7 --");
        Function<String, Integer> parser = Integer::parseInt;
        System.out.println("Parse '123' = " + parser.apply("123"));
    }

    // Étape 8 : API Stream basique
    static void etape8() {
        System.out.println("\n-- Étape 8 --");
        List<String> noms = Arrays.asList("Jean", "Pierre", "Marie");
        System.out.println("Noms en majuscules : " +
                noms.stream().map(String::toUpperCase).collect(Collectors.toList()));
    }

    // Étape 9 : Stream avancé
    static void etape9() {
        System.out.println("\n-- Étape 9 --");
        List<Personne> personnes = Arrays.asList(
            new Personne("Jean", 25, "Paris"),
            new Personne("Marie", 30, "Lyon")
        );
        double ageMoyen = personnes.stream().mapToInt(Personne::getAge).average().orElse(0);
        System.out.println("Âge moyen = " + ageMoyen);
    }

    // Étape 10 : Composition de fonctions
    static void etape10() {
        System.out.println("\n-- Étape 10 --");
        Function<String, Integer> longueur = String::length;
        Function<Integer, Boolean> estPair = n -> n % 2 == 0;
        System.out.println("Longueur paire ? " + longueur.andThen(estPair).apply("Hello"));
    }

    // Étape 11 : Gestion exceptions
    static void etape11() throws IOException {
        System.out.println("\n-- Étape 11 --");
        List<Long> tailles = Files.list(Paths.get("."))
                                  .map(IOFunction.unchecked(Files::size))
                                  .collect(Collectors.toList());
        System.out.println("Tailles fichiers: " + tailles);
    }

    // Étape 12 : Validation
    static void etape12() {
        System.out.println("\n-- Étape 12 --");
        Validateur<String> validateur = new Validateur<String>()
            .ajouterRegle(s -> s.contains("@"), "Doit contenir @");
        System.out.println(validateur.valider("test.com"));
    }

    // Étape 13 : CompletableFuture
    static void etape13() {
        System.out.println("\n-- Étape 13 --");
        CompletableFuture.supplyAsync(() -> "Hello async")
                         .thenAccept(System.out::println).join();
    }

    // Étape 14 : TriFunction
    static void etape14() {
        System.out.println("\n-- Étape 14 --");
        TriFunction<Double, Double, Double, Double> volume = (a,b,c) -> a*b*c;
        System.out.println("Volume 2x3x4 = " + volume.apply(2.0,3.0,4.0));
    }

    // Étape 15 : Compteur TODO
    static void etape15() throws IOException {
        System.out.println("\n-- Étape 15 --");
        long total = Files.walk(Paths.get("."))
                          .filter(p -> p.toString().endsWith(".java"))
                          .flatMap(p -> {
                              try { return Files.lines(p); }
                              catch(IOException e){ return Stream.empty(); }
                          })
                          .filter(l -> l.contains("TODO")).count();
        System.out.println("Total TODO = " + total);
    }

    // Étape 16 : Comparateur composé
    static void etape16() {
        System.out.println("\n-- Étape 16 --");
        List<Personne> personnes = Arrays.asList(
            new Personne("Jean","Dupont",30),
            new Personne("Paul","Dupont",20)
        );
        personnes.stream()
                 .sorted(Comparator.comparing(Personne::getNom)
                 .thenComparing(Personne::getAge))
                 .forEach(System.out::println);
    }

    // Étape 17 : Factorielle
    static void etape17() {
        System.out.println("\n-- Étape 17 --");
        int n=5;
        long fact = IntStream.rangeClosed(2, n).reduce(1, (a,b)->a*b);
        System.out.println("5! = " + fact);
    }

    // Étape 18 : Memoizer
    static void etape18() {
        System.out.println("\n-- Étape 18 --");

        // Utilisation d'une référence mutable
        final AtomicReference<Function<Integer, Long>> ref = new AtomicReference<>();

        ref.set(Main.memoize(n -> n <= 1 ? (long) n :
            ref.get().apply(n - 1) + ref.get().apply(n - 2)));

        Function<Integer, Long> fib = ref.get();

        System.out.println("Fibo(10) = " + fib.apply(10));
    }


    // --- Helpers ---
    @FunctionalInterface
    interface Calculateur { int calculer(int a, int b); }

    @FunctionalInterface
    interface IOFunction<T,R> {
        R apply(T t) throws IOException;
        static <T,R> Function<T,R> unchecked(IOFunction<T,R> f) {
            return t -> {
                try { return f.apply(t); }
                catch(IOException e){ throw new RuntimeException(e); }
            };
        }
    }

    static class Validateur<T> {
        private final List<Predicate<T>> regles = new ArrayList<>();
        private final List<String> messages = new ArrayList<>();
        public Validateur<T> ajouterRegle(Predicate<T> test, String msg) {
            regles.add(test); messages.add(msg); return this;
        }
        public List<String> valider(T valeur) {
            List<String> erreurs = new ArrayList<>();
            for(int i=0;i<regles.size();i++)
                if(!regles.get(i).test(valeur)) erreurs.add(messages.get(i));
            return erreurs;
        }
    }

    @FunctionalInterface
    interface TriFunction<A,B,C,R> {
        R apply(A a,B b,C c);
        default <V> TriFunction<A,B,C,V> andThen(Function<? super R,? extends V> after) {
            return (a,b,c) -> after.apply(apply(a,b,c));
        }
    }

    static class Personne {
        private String nom, prenom, ville;
        private int age;
        public Personne(String nom, int age, String ville) {
            this.nom=nom; this.age=age; this.ville=ville;
        }
        public Personne(String prenom, String nom, int age) {
            this.nom=nom; this.prenom=prenom; this.age=age;
        }
        public String getNom(){ return nom; }
        public String getPrenom(){ return prenom; }
        public int getAge(){ return age; }
        public String getVille(){ return ville; }
        public String toString(){ return (prenom!=null?prenom+" ":"")+nom+" ("+age+")"; }
    }

    static <T,R> Function<T,R> memoize(Function<T,R> f) {
        Map<T,R> cache = new ConcurrentHashMap<>();
        return t -> cache.computeIfAbsent(t, f);
    }
}
