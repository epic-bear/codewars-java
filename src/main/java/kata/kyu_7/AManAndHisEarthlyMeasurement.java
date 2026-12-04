package kata.kyu_7;

public class AManAndHisEarthlyMeasurement {
    public static void main(String[] args) {
        System.out.println(circumference(8.1,1.0, 800));
    }

    public static double circumference(double rodHeight, double shadowLength, double distanceToWell) {
        double theta = Math.atan(shadowLength / rodHeight);
        return 2.0 * Math.PI * distanceToWell / theta;
    }
}
