public class Pattern {
    int a;

    public static void main(String[] args) {
        int n = 5;
        Pattern p = new Pattern();
        System.out.println(p.a);
        int count = 0;
        int num = 0;
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                if (i % 2 == 0) {
                    System.out.print(2 * count + " ");
                    count++;
                } else {
                    System.out.print(2 * num + 1 + " ");
                    num++;
                }
            }
            System.out.println();
        }
        System.out.println(count);
    }
}

/*
 * output
 * 1
 * 0 2
 * 3 5 7
 * 4 6 8 10
 * 9 11 13 15 17
 */
