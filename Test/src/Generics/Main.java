package Generics;

/*
 * Q1: T is a placeholder for whatever type the caller supplies.
 *     "extends Comparable<T>" means that type must be orderable —
 *     it must have a compareTo() method — so getHighest/getLowest work.
 *
 * Q2: Both Integer and String already implement Comparable<T> in the
 *     Java standard library, so both satisfy the bound. The compiler
 *     simply substitutes the chosen type at compile time.
 *
 * Q3: int is a primitive — it has no class, implements no interfaces,
 *     and cannot satisfy "extends Comparable<T>". You must use the
 *     wrapper class Integer instead.
 */
public class Main {

    public static void main(String[] args) {

        GradeBook<Integer> numericBook = new GradeBook<>("COP 2331");
        numericBook.addGrade(88);
        numericBook.addGrade(95);
        numericBook.addGrade(72);
        numericBook.addGrade(61);

        numericBook.printAll();
        System.out.println("Highest: " + numericBook.getHighest());
        System.out.println("Lowest:  " + numericBook.getLowest());

        System.out.println();

        GradeBook<String> letterBook = new GradeBook<>("COP 2331 Lab");
        letterBook.addGrade("A");
        letterBook.addGrade("B");
        letterBook.addGrade("C");
        letterBook.addGrade("A");

        System.out.println("Highest: " + letterBook.getHighest());
        System.out.println("Lowest:  " + letterBook.getLowest());
    }
}