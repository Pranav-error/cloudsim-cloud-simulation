package flanagan.analysis;

public class Regression {
    private final double[] residuals;
    private double rSquared = 0.0;
    private double[] bestEstimates = new double[] {0.0};

    public Regression(double[] x, double[] y) {
        this(x, y, (double[]) null);
    }

    public Regression(double[][] xMatrix, double[] y) {
        // fallback: use first row of xMatrix as x
        double[] x = (xMatrix != null && xMatrix.length > 0) ? xMatrix[0] : null;
        if (x == null) {
            this.residuals = new double[0];
            return;
        }
        if (y == null) {
            this.residuals = new double[0];
        } else {
            this.residuals = new double[y.length];
            for (int i = 0; i < y.length; i++) this.residuals[i] = 0.0;
        }
    }

    public Regression(double[][] xMatrix, double[][] yMatrix) {
        if (yMatrix == null || yMatrix.length == 0) {
            this.residuals = new double[0];
        } else {
            this.residuals = new double[yMatrix[0].length];
            for (int i = 0; i < this.residuals.length; i++) this.residuals[i] = 0.0;
        }
    }

    public Regression(double[] x, double[] y, double[] weights) {
        if (y == null) {
            this.residuals = new double[0];
        } else {
            this.residuals = new double[y.length];
            for (int i = 0; i < y.length; i++) this.residuals[i] = 0.0;
        }
    }

    public Regression(double[] x, double[][] yMatrix) {
        if (yMatrix == null || yMatrix.length == 0) {
            this.residuals = new double[0];
        } else {
            // flatten first row as a simple fallback
            this.residuals = new double[yMatrix[0].length];
            for (int i = 0; i < this.residuals.length; i++) this.residuals[i] = 0.0;
        }
    }

    public Regression(double[] x, double[][] yMatrix, double[] weights) {
        this(x, yMatrix);
    }

    public void linear() {
        // no-op stub
    }

    public double getCoefficientOfDetermination() {
        return rSquared;
    }

    public double[] getBestEstimates() {
        return bestEstimates.clone();
    }

    public double[] getResiduals() {
        return residuals.clone();
    }
}
