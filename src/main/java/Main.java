// ==========================================
// 1. Napisz program, który pozwala wprowadzić 5 liczb z klawiatury i znaleźć ich sumę i średnią.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double sum = 0;
        System.out.println("Podaj 5 liczb:");
        for (int i = 0; i < 5; i++) {
            System.out.print("Liczba " + (i + 1) + ": ");
            sum += scanner.nextDouble();
        }
        System.out.println("Suma: " + sum);
        System.out.println("Średnia: " + (sum / 5));
    }
}

// ==========================================
// 2. Napisz program, który wyświetla liczby pierwsze z 500 liczb naturalnych.
public class Main {
    public static void main(String[] args) {
        System.out.println("Liczby pierwsze z zakresu 1-500:");
        for (int i = 2; i <= 500; i++) {
            boolean isPrime = true;
            for (int j = 2; j * j <= i; j++) {
                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) System.out.print(i + " ");
        }
    }
}

// ==========================================
// 3. Napisz program, który sprawdzi, czy liczba jest dodatnia czy ujemna.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Podaj liczbę: ");
        int number = scanner.nextInt();
        if (number > 0) System.out.println("Dodatnia");
        else if (number < 0) System.out.println("Ujemna");
        else System.out.println("Zero");
    }
}

// ==========================================
// 4. Napisz program, który pobierze od użytkownika trzy liczby i wypisze największą z nich.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Podaj 3 liczby:");
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();
        int max = a;
        if (b > max) max = b;
        if (c > max) max = c;
        System.out.println("Największa: " + max);
    }
}

// ==========================================
// 5. Napisz program, który składa się z dwóch funkcji obliczających silnię (iteracyjnie i rekurencyjnie).
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Podaj liczbę: ");
        int n = scanner.nextInt();
        System.out.println("Iteracyjnie: " + silniaIter(n));
        System.out.println("Rekurencyjnie: " + silniaRek(n));
    }

    public static long silniaIter(int n) {
        long result = 1;
        for (int i = 1; i <= n; i++) result *= i;
        return result;
    }

    public static long silniaRek(int n) {
        if (n <= 1) return 1;
        return n * silniaRek(n - 1);
    }
}

// ==========================================
// 6. Napisz program, który znajduje Największą Wspólną Wielokrotność (NWW) dwóch liczb.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Podaj dwie liczby:");
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int tempA = a, tempB = b;
        while (tempB != 0) {
            int c = tempA % tempB;
            tempA = tempB;
            tempB = c;
        }
        int nwd = tempA;
        System.out.println("NWW: " + ((a * b) / nwd));
    }
}

// ==========================================
// 7. Napisz program, który przelicza prędkość z m/s na km/h.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Podaj prędkość w m/s: ");
        double ms = scanner.nextDouble();
        System.out.println("Wynik: " + (ms * 3.6) + " km/h");
    }
}

// ==========================================
// 8. Napisz program, który będzie kalkulatorem walut z PLN na EUR i odwrotnie.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("1. PLN -> EUR");
        System.out.println("2. EUR -> PLN");
        int choice = scanner.nextInt();
        System.out.print("Podaj kwotę: ");
        double amount = scanner.nextDouble();
        double rate = 4.30;
        if (choice == 1) System.out.println(amount + " PLN = " + (amount / rate) + " EUR");
        else System.out.println(amount + " EUR = " + (amount * rate) + " PLN");
    }
}

// ==========================================
// 9. Napisz program, który sprawdza czy dane słowo jest palindromem.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Podaj słowo: ");
        String word = scanner.next();
        String reversed = new StringBuilder(word).reverse().toString();
        if (word.equalsIgnoreCase(reversed)) System.out.println("To jest palindrom.");
        else System.out.println("To NIE jest palindrom.");
    }
}

// ==========================================
// 10. Napisz program, który losuje liczbę oczek (1-6) dla dwóch kostek i porównuje wynik.
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random rand = new Random();
        int k1 = rand.nextInt(6) + 1;
        int k2 = rand.nextInt(6) + 1;
        System.out.println("Kostka 1: " + k1);
        System.out.println("Kostka 2: " + k2);
        if (k1 == k2) System.out.println("Wygrana! (Dublet)");
        else System.out.println("Brak wygranej.");
    }
}

// ==========================================
// 11. Napisz program, który na podstawie daty stwierdza czy jest to rok przestępny czy nie.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Podaj rok: ");
        int year = scanner.nextInt();
        boolean leap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
        System.out.println("Rok przestępny: " + leap);
    }
}

// ==========================================
// 12. Napisz program, który liczy obecny wiek osoby na podstawie jej daty urodzenia.
import java.util.Scanner;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Podaj rok urodzenia: ");
        int year = scanner.nextInt();
        System.out.print("Podaj miesiąc (1-12): ");
        int month = scanner.nextInt();
        System.out.print("Podaj dzień: ");
        int day = scanner.nextInt();

        LocalDate birthDate = LocalDate.of(year, month, day);
        LocalDate now = LocalDate.now();
        long age = ChronoUnit.YEARS.between(birthDate, now);
        System.out.println("Wiek: " + age + " lat");
    }
}

// ==========================================
// 13. Napisz program, który służy do określania płci osoby na podstawie jej peselu.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Podaj PESEL: ");
        String pesel = scanner.next();
        if (pesel.length() == 11) {
            int digit = Character.getNumericValue(pesel.charAt(9));
            System.out.println(digit % 2 == 0 ? "Kobieta" : "Mężczyzna");
        } else {
            System.out.println("Błędny PESEL");
        }
    }
}

// ==========================================
// 14. Napisz program, który wylosuje liczbę (0-100), a następnie prosi o zgadnięcie.
import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int target = new Random().nextInt(101);
        int guess;
        System.out.println("Zgadnij liczbę 0-100:");
        do {
            guess = scanner.nextInt();
            if (guess < target) System.out.println("Za mało!");
            else if (guess > target) System.out.println("Za dużo!");
        } while (guess != target);
        System.out.println("Brawo! To była liczba " + target);
    }
}

// ==========================================
// 15. Napisz program, który wypisze długość danego łańcucha.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Podaj tekst: ");
        String text = scanner.next();
        System.out.println("Długość: " + text.length());
    }
}

// ==========================================
// 16. Napisz program, który zlicza sumę elementów macierzy.
public class Main {
    public static void main(String[] args) {
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}};
        int sum = 0;
        for (int[] row : matrix) {
            for (int val : row) {
                sum += val;
            }
        }
        System.out.println("Suma elementów macierzy: " + sum);
    }
}

// ==========================================
// 17. Napisz program, który kopiuje wszystkie elementy jednej tablicy do drugiej.
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] original = {10, 20, 30};
        int[] copy = new int[original.length];
        for (int i = 0; i < original.length; i++) {
            copy[i] = original[i];
        }
        System.out.println("Oryginał: " + Arrays.toString(original));
        System.out.println("Kopia: " + Arrays.toString(copy));
    }
}

// ==========================================
// 18. Napisz program, który zlicza całkowitą liczbę znaków interpunkcyjnych w danym ciągu.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Wpisz zdanie z interpunkcją: ");
        String text = scanner.nextLine();
        int count = 0;
        for (char c : text.toCharArray()) {
            if ("!.,;:?-".indexOf(c) != -1) count++;
        }
        System.out.println("Liczba znaków interpunkcyjnych: " + count);
    }
}

// ==========================================
// 19. Napisz program, który sprawdza, czy dwa ciągi są anagramem.
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Słowo 1: "); String s1 = scanner.next();
        System.out.print("Słowo 2: "); String s2 = scanner.next();
        char[] c1 = s1.toCharArray();
        char[] c2 = s2.toCharArray();
        Arrays.sort(c1);
        Arrays.sort(c2);
        System.out.println("Czy to anagram? " + Arrays.equals(c1, c2));
    }
}

// ==========================================
// 20. Napisz program, który znajduje pierwiastki równania kwadratowego.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Podaj a, b, c dla ax^2 + bx + c = 0");
        double a = scanner.nextDouble();
        double b = scanner.nextDouble();
        double c = scanner.nextDouble();

        double delta = b * b - 4 * a * c;

        if (delta > 0) {
            System.out.println("x1 = " + (-b - Math.sqrt(delta)) / (2 * a));
            System.out.println("x2 = " + (-b + Math.sqrt(delta)) / (2 * a));
        } else if (delta == 0) {
            System.out.println("x0 = " + (-b / (2 * a)));
        } else {
            System.out.println("Brak rozwiązań rzeczywistych");
        }
    }
}

// ==========================================
// 21. Napisz program, który wyświetli wszystkie liczby Armstronga od 1 do 600.
public class Main {
    public static void main(String[] args) {
        System.out.println("Liczby Armstronga (1-600):");
        for (int i = 1; i <= 600; i++) {
            int num = i, sum = 0, digits = String.valueOf(i).length();
            while (num > 0) {
                sum += Math.pow(num % 10, digits);
                num /= 10;
            }
            if (sum == i) System.out.println(i);
        }
    }
}

// ==========================================
// 22. Napisz program, który pozwala znaleźć najmniejszą liczbę spośród trzech liczb.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Podaj 3 liczby:");
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();
        System.out.println("Min: " + Math.min(a, Math.min(b, c)));
    }
}

// ==========================================
// 23. Napisz program, który usunie trzeci element z tablicy znakowej.
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        char[] array = {'A', 'B', 'C', 'D', 'E'};
        System.out.println("Przed: " + Arrays.toString(array));

        // Tworzymy nową tablicę o 1 mniejszą
        char[] newArray = new char[array.length - 1];
        int k = 0;
        for (int i = 0; i < array.length; i++) {
            if (i == 2) continue; // Pomiń indeks 2 (trzeci element)
            newArray[k++] = array[i];
        }
        System.out.println("Po usunięciu 3. elementu: " + Arrays.toString(newArray));
    }
}

// ==========================================
// 24. Napisz program, który zlicza liczbę słów w ciągu znaków.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Wpisz zdanie: ");
        String text = scanner.nextLine();
        if (text.trim().isEmpty()) {
            System.out.println("Liczba słów: 0");
        } else {
            System.out.println("Liczba słów: " + text.trim().split("\\s+").length);
        }
    }
}

// ==========================================
// 25. Napisz program, który obliczy sumę cyfr w liczbie całkowitej.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Podaj liczbę: ");
        int num = scanner.nextInt();
        int sum = 0;
        num = Math.abs(num);
        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }
        System.out.println("Suma cyfr: " + sum);
    }
}

// ==========================================
// 26. Napisz program, który zamieni podane dwa elementy w tablicy znakowej.
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        char[] array = {'a', 'b', 'c', 'd'};
        System.out.println("Przed: " + Arrays.toString(array));
        // Zamiana indeksu 0 i 3
        char temp = array[0];
        array[0] = array[3];
        array[3] = temp;
        System.out.println("Po zamianie: " + Arrays.toString(array));
    }
}

// ==========================================
// 27. Napisz program, który posortuje tablicę liczb całkowitych w porządku rosnącym i malejącym.
import java.util.Arrays;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        Integer[] array = {5, 2, 8, 1, 9};

        Arrays.sort(array);
        System.out.println("Rosnąco: " + Arrays.toString(array));

        Arrays.sort(array, Collections.reverseOrder());
        System.out.println("Malejąco: " + Arrays.toString(array));
    }
}

// ==========================================
// 28. Napisz program, który odwróci tablicę z wartościami całkowitymi.
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5};
        for (int i = 0; i < array.length / 2; i++) {
            int temp = array[i];
            array[i] = array[array.length - 1 - i];
            array[array.length - 1 - i] = temp;
        }
        System.out.println("Odwrócona: " + Arrays.toString(array));
    }
}

// ==========================================
// 29. Napisz program, który pozwala znaleźć wspólne elementy między dwiema tablicami.
public class Main {
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4};
        int[] arr2 = {3, 4, 5, 6};
        System.out.print("Wspólne elementy: ");
        for (int i : arr1) {
            for (int j : arr2) {
                if (i == j) {
                    System.out.print(i + " ");
                }
            }
        }
    }
}

// ==========================================
// 30. Napisz program, który pozwala znaleźć zduplikowane wartości w tablicy.
public class Main {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 2, 4, 5, 5};
        System.out.print("Duplikaty: ");
        for (int i = 0; i < array.length; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] == array[j]) {
                    System.out.print(array[i] + " ");
                }
            }
        }
    }
}

// ==========================================
// 31. Napisz program, który służy do sprawdzania wprowadzanych samogłosek i spółgłosek.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Podaj znak: ");
        char c = scanner.next().toLowerCase().charAt(0);
        if ("aeiouyąęó".indexOf(c) != -1) {
            System.out.println("To samogłoska.");
        } else if (Character.isLetter(c)) {
            System.out.println("To spółgłoska.");
        } else {
            System.out.println("To nie jest litera.");
        }
    }
}

// ==========================================
// 32. Napisz program, który pozwala znaleźć drugą najniższą liczbę z tablicy.
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] array = {10, 5, 20, 5, 8};
        Arrays.sort(array);
        // Szukamy pierwszego elementu większego od minimum
        int min = array[0];
        for (int num : array) {
            if (num > min) {
                System.out.println("Druga najniższa: " + num);
                return;
            }
        }
        System.out.println("Brak drugiej najniższej (wszystkie równe).");
    }
}

// ==========================================
// 33. Napisz program, który pozwala znaleźć liczbę parzystych i nieparzystych liczb w tablicy.
public class Main {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5, 6};
        int even = 0, odd = 0;
        for (int num : array) {
            if (num % 2 == 0) even++;
            else odd++;
        }
        System.out.println("Parzyste: " + even + ", Nieparzyste: " + odd);
    }
}

// ==========================================
// 34. Napisz program, który policzy różnicę między największą i najmniejszą wartością w tablicy.
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] array = {10, 2, 50, 4};
        Arrays.sort(array);
        int diff = array[array.length - 1] - array[0];
        System.out.println("Różnica Max - Min: " + diff);
    }
}

// ==========================================
// 35. Napisz program, który poprosi użytkownika o wprowadzenie liczby, a następnie wyświetli ją odwróconą.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Podaj liczbę: ");
        String num = scanner.next();
        String reversed = new StringBuilder(num).reverse().toString();
        System.out.println("Odwrócona: " + reversed);
    }
}

// ==========================================
// 36. Napisz program, który przyjmuje liczby do momentu przerwania, a na końcu wyświetla max i min.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        int input;

        System.out.println("Podawaj liczby (0 kończy):");
        while ((input = scanner.nextInt()) != 0) {
            if (input < min) min = input;
            if (input > max) max = input;
        }

        if (min != Integer.MAX_VALUE) {
            System.out.println("Min: " + min);
            System.out.println("Max: " + max);
        } else {
            System.out.println("Nie podano żadnych liczb.");
        }
    }
}

// ==========================================
// 37. Napisz program, który usuwa wszystkie spacje z łańcucha.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Wpisz tekst ze spacjami:");
        String text = scanner.nextLine();
        System.out.println("Bez spacji: " + text.replace(" ", ""));
    }
}

// ==========================================
// 38. Napisz program, który sprawdza czy została podana liczba całkowita.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Wpisz coś: ");
        if (scanner.hasNextInt()) {
            System.out.println("To jest liczba całkowita.");
        } else {
            System.out.println("To nie jest liczba całkowita.");
        }
    }
}

// ==========================================
// 39. Napisz program, który sumuje liczby parzyste. Liczba 5 kończy wprowadzanie.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int sum = 0;
        int num;
        System.out.println("Podawaj liczby (5 kończy):");
        while ((num = scanner.nextInt()) != 5) {
            if (num % 2 == 0) {
                sum += num;
            }
        }
        System.out.println("Suma parzystych: " + sum);
    }
}

// ==========================================
// 40. Napisz program, który sumuje elementy tablicy jednowymiarowej.
public class Main {
    public static void main(String[] args) {
        int[] array = {10, 20, 30};
        int sum = 0;
        for (int val : array) sum += val;
        System.out.println("Suma tablicy: " + sum);
    }
}

// ==========================================
// 41. Napisz program, który zamienia małe litery na wielkie i odwrotnie (Swap Case).
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Tekst: ");
        char[] chars = scanner.next().toCharArray();
        for (int i = 0; i < chars.length; i++) {
            if (Character.isUpperCase(chars[i])) {
                chars[i] = Character.toLowerCase(chars[i]);
            } else {
                chars[i] = Character.toUpperCase(chars[i]);
            }
        }
        System.out.println("Wynik: " + new String(chars));
    }
}

// ==========================================
// 42. Napisz program, który liczy medianę z tablicy jednowymiarowej.
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        double[] array = {1, 5, 2, 8, 3};
        Arrays.sort(array);
        double median;
        int n = array.length;
        if (n % 2 == 0) {
            median = (array[n / 2] + array[n / 2 - 1]) / 2.0;
        } else {
            median = array[n / 2];
        }
        System.out.println("Mediana: " + median);
    }
}

// ==========================================
// 43. Napisz program, który konwertuje wszystkie znaki na małe litery.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Tekst: ");
        String text = scanner.next();
        System.out.println(text.toLowerCase());
    }
}

// ==========================================
// 44. Napisz program, który pozwala znaleźć indeks elementu tablicy.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int[] array = {10, 20, 30, 40};
        Scanner scanner = new Scanner(System.in);
        System.out.print("Szukana liczba: ");
        int target = scanner.nextInt();
        int index = -1;
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                index = i;
                break;
            }
        }
        System.out.println("Indeks: " + index);
    }
}

// ==========================================
// 45. Napisz program, który obliczy średnią wartość z elementów tablicy.
public class Main {
    public static void main(String[] args) {
        int[] array = {2, 4, 6, 8};
        double sum = 0;
        for (int x : array) sum += x;
        System.out.println("Średnia: " + (sum / array.length));
    }
}

// ==========================================
// 46. Napisz program, który konwertuje wszystkie znaki na wielkie litery.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Tekst: ");
        System.out.println(scanner.next().toUpperCase());
    }
}

// ==========================================
// 47. Napisz program, który pozwala dodać dwie macierze tego samego rozmiaru 3x3.
public class Main {
    public static void main(String[] args) {
        int[][] a = {{1, 1, 1}, {1, 1, 1}, {1, 1, 1}};
        int[][] b = {{2, 2, 2}, {2, 2, 2}, {2, 2, 2}};
        int[][] c = new int[3][3];

        System.out.println("Suma macierzy:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                c[i][j] = a[i][j] + b[i][j];
                System.out.print(c[i][j] + " ");
            }
            System.out.println();
        }
    }
}

// ==========================================
// 48. Napisz program, który posegreguje tablicę zer i jedynek.
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] array = {1, 0, 1, 0, 1, 0, 0};
        Arrays.sort(array);
        System.out.println("Posegregowana: " + Arrays.toString(array));
    }
}

// ==========================================
// 49. Napisz program, który wypisze wszystkie unikalne elementy z tablicy znakowej.
import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        char[] array = {'a', 'b', 'a', 'c', 'b'};
        Set<Character> unique = new HashSet<>();
        for (char c : array) unique.add(c);
        System.out.println("Unikalne: " + unique);
    }
}

// ==========================================
// 50. Napisz program, który sprawdza, czy dana macierz 3x3 jest macierzą jednostkową.
public class Main {
    public static void main(String[] args) {
        int[][] matrix = {
            {1, 0, 0},
            {0, 1, 0},
            {0, 0, 1}
        };
        boolean isIdentity = true;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (i == j && matrix[i][j] != 1) isIdentity = false;
                if (i != j && matrix[i][j] != 0) isIdentity = false;
            }
        }
        System.out.println("Czy jednostkowa: " + isIdentity);
    }
}

// ==========================================
// 51. Napisz program, który przesuwa elementy tablicy w lewo (rotacja).
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4};
        int first = array[0];
        for (int i = 0; i < array.length - 1; i++) {
            array[i] = array[i + 1];
        }
        array[array.length - 1] = first;
        System.out.println("Po przesunięciu w lewo: " + Arrays.toString(array));
    }
}

// ==========================================
// 52. Napisz program, który sprawdza, czy liczba jest liczbą doskonałą.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Podaj liczbę: ");
        int n = scanner.nextInt();
        int sum = 0;
        for (int i = 1; i < n; i++) {
            if (n % i == 0) sum += i;
        }
        System.out.println("Czy doskonała? " + (sum == n));
    }
}

// ==========================================
// 53. Napisz program, który dokonuje konwersji wierszy na kolumny (transpozycja).
public class Main {
    public static void main(String[] args) {
        int[][] m = {{1, 2}, {3, 4}};
        System.out.println("Transpozycja:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print(m[j][i] + " ");
            }
            System.out.println();
        }
    }
}

// ==========================================
// 54. Napisz program, który pozwala na zgadywanie ukrytego słowa.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String secret = "java";
        String guess = "";
        System.out.println("Zgadnij słowo (4 litery):");
        while (!guess.equals(secret)) {
            guess = scanner.next();
            if (!guess.equals(secret)) System.out.println("Źle, próbuj dalej.");
        }
        System.out.println("Brawo!");
    }
}

// ==========================================
// 55. Napisz program, który oblicza ocenę ucznia na podstawie średniej.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Podaj średnią (0-100): ");
        double avg = scanner.nextDouble();

        if (avg >= 80) System.out.println("Ocena: A");
        else if (avg >= 60) System.out.println("Ocena: B");
        else if (avg >= 40) System.out.println("Ocena: C");
        else System.out.println("Ocena: D");
    }
}