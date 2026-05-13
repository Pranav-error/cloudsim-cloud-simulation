package flanagan.analysis;

import java.util.Arrays;

public class Stat {
    public static double median(double[] a) {
        if (a == null || a.length == 0)
            return 0.0;
        double[] b = a.clone();
        Arrays.sort(b);
        int n = b.length;
        if ((n & 1) == 1) return b[n/2];
        return (b[n/2 - 1] + b[n/2]) / 2.0;
    }

    public static double median(double[][] a) {
        if (a == null || a.length == 0) return 0.0;
        // flatten
        int total = 0;
        for (double[] row : a) total += row == null ? 0 : row.length;
        double[] flat = new double[total];
        int idx = 0;
        for (double[] row : a) if (row != null) for (double v : row) flat[idx++] = v;
        return median(flat);
    }
}
