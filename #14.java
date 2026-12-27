public class MaxAbs {
    public static int abs(int x) {
        if (x < 0) {
            return -x;
        }
        return x;
    }

    public static int max(int a, int b) {
        if (a >= b) {
            return a;
        }
        return b;
    }

    public static int maxAbs(int a, int b) {
        return max(abs(a), abs(b));
    }
}


/* Программа
xa := abs(a)
xb := abs(b)
r  := max(xa, xb)
*/
