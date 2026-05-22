public class Main {

    public static void main(String[] args) {

        int a[] = {10, 20, 10, 30, 40, 50, 20, 60};
        int n = a.length;
        int i, j;
        int count;

        System.out.println("Unique elements in the array:");

        for (i = 0; i < n; i++) {
            count = 0;

            // Count how many times a[i] appears
            for (j = 0; j < n; j++) {
                if (a[i] == a[j]) {
                    count++;
                }
            }

            // If it appears only once, print it
            if (count == 1) {
                System.out.println(a[i]);
            }
        }
    }
}
