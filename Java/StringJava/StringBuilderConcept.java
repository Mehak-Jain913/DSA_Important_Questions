public class StringBuilderConcept {
    public static void main(String args[]) {
        StringBuilder sb = new StringBuilder("apple");
        /*
         * a->p
         * p->a
         */
        for (int i = 0; i < sb.length(); i++) {
            if (sb.charAt(i) == 'a') {
                sb.deleteCharAt(i);
                sb.insert(i, 'p');
            }
            else if (sb.charAt(i) == 'p') {
                sb.deleteCharAt(i);
                sb.insert(i, 'a');
            }
        }
        System.out.println(sb);
    }
}
