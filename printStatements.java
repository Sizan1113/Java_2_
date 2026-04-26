import java.lang.classfile.TypeAnnotation.SupertypeTarget;
import java.util.Arrays;
import java.util.Scanner;

public class printStatements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String:");
        String sentence = sc.nextLine();
        String[] words = sentence.trim().split("\\s+");

        StringBuilder result = new StringBuilder();

        for (String word : words) {
            result.append(Character.toUpperCase(word.charAt(0)))
                  .append(word.substring(1))
                  .append(" ");
        }

        System.out.println(result.toString().trim());
        }
       }
    


