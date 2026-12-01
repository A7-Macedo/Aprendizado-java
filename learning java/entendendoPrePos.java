public class entendendoPrePos {
    public static void main(String[] args) {
        int i = 0;
        int x,z;
        x = i++; // modificado na linha seguida
        System.out.println("I:" + i);
        System.out.println("x: " + x);
        System.out.println();
        z = ++i; // modificado na mesma linha
        System.out.println("I: " + i );
        System.out.println("Z: " + z);
    }
}
