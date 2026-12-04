package kata.kyu_7;

import java.util.Comparator;

public class HerdingCats {
    public static void main(String[] args) {

    }

    public class CatWeightComparator implements Comparator<Cat>
    {
        @Override
        public int compare(Cat cat1, Cat cat2)
        {
           return Double.compare(cat1.weight, cat2.weight);
        }
    }

    public class Cat implements Comparable<Cat>
    {
        public String name;
        public double weight;

        public Cat(String name, double weight) {
            this.name = name;
            this.weight = weight;
        }

        @Override
        public int compareTo(Cat c) {
            return 0;
        }

        @Override
        public boolean equals(Object o) {
            return false;
        }
    }

}
