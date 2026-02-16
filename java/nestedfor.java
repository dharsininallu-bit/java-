class nestedfor{
    public static void main(String[] args) {

        int n = 3;

        // upper half + middle
        for (int i = 1; i <= n; i++) {

            // spaces
            for (int s = i; s < n; s++) {
                System.out.print("   ");
            }

            // ascending letters
            for (int j = 1; j <= i; j++) {
                System.out.print((char)('A' + j - 1) + " ");
            }

            // descending letters
            for (int j = i - 1; j >= 1; j--) {
                System.out.print((char)('A' + j - 1) + " ");
            }

            System.out.println();
        }

        // lower half
        for (int i = n - 1; i >= 1; i--) {

            // spaces
            for (int s = n; s > i; s--) {
                System.out.print("   ");
            }

            // ascending letters
            for (int j = 1; j <= i; j++) {
                System.out.print((char)('A' + j - 1) + " ");
            }

            // descending letters
            for (int j = i - 1; j >= 1; j--) {
                System.out.print((char)('A' + j - 1) + " ");
            }

            System.out.println();
        }
    }
}
