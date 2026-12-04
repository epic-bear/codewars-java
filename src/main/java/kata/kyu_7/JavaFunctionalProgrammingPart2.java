package kata.kyu_7;

import java.util.function.ToDoubleFunction;

public class JavaFunctionalProgrammingPart2 {
    public static void main(String[] args) {
        System.out.println(FunctionalProgramming.f.applyAsDouble(new Triangle(10, 5)));
    }

    public static class FunctionalProgramming {
        public static ToDoubleFunction<Triangle> f = triangle -> {
            triangle.setArea((triangle.height * triangle.base) / 2.0);
            return triangle.getArea();
        };
    }

    public static class Triangle {
        public final int height;
        public final int base;
        private double area;

        public Triangle(int height, int base) {
            this.height = height;
            this.base = base;
        }

        public void setArea(double a) {
            area = a;
        }
        public double getArea() {
            return area;
        }
    }
}
