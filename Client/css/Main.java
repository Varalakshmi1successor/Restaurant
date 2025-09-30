import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        String s = "abcdefg";
        int p = 3;
        int k = 2;
        
        String result = maximizeGrade(s, p, k);
        System.out.println(result);
        return result;
        }
        char[] grades = s.toCharArray();
        
        // Sort the grades array from index p to p+k
        Arrays.sort(grades, p - 1, p + k);
        
        // Find the lexicographically smallest grade in the sorted range
        char smallestGrade = grades[p - 1];
        
        // Swap the smallest grade with the grade at index p
        for (int i = p - 1; i < p + k; i++) {
            if (grades[i] == smallestGrade) {
                char temp = grades[i];
                grades[i] = grades[p - 1];
                grades[p - 1] = temp;
                break;
            }
        }
        
        return new String(grades);
    }
}