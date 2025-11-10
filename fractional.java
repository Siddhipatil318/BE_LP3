import java.util.*;

class Item {
    int weight, value;
    Item(int w, int v) { weight = w; value = v; }
}

public class fractional {
    public static void main(String[] args) {
        Item[] items = { new Item(10, 60), new Item(20, 100), new Item(30, 120) };
        int capacity = 50;

        Arrays.sort(items, (a, b) -> Double.compare((double)b.value/b.weight, (double)a.value/a.weight));

        double totalValue = 0;
        for (Item item : items) {
            if (capacity >= item.weight) {
                capacity -= item.weight;
                totalValue += item.value;
            } else {
                totalValue += (double)item.value * capacity / item.weight;
                break;
            }
        }
        System.out.println("Maximum value = " + totalValue);
    }
}


// // File: FractionalKnapsack.java
// import java.util.*;

// class Item {
//     String name;
//     double weight;
//     double profit;
//     Item(String name, double w, double p) { name = name; weight = w; profit = p; this.name = name; this.weight = w; this.profit = p; }
// }

// public class FractionalKnapsack {
//     public static double fractionalKnapsack(Item[] items, double capacity) {
//         // sort by profit/weight ratio descending
//         Arrays.sort(items, (a, b) -> Double.compare(b.profit / b.weight, a.profit / a.weight));
//         double totalProfit = 0.0;
//         for (Item it : items) {
//             if (capacity <= 0) break;
//             if (it.weight <= capacity) {
//                 capacity -= it.weight;
//                 totalProfit += it.profit;
//                 System.out.println("Take full item " + it.name + " weight=" + it.weight + " profit=" + it.profit);
//             } else {
//                 double fraction = capacity / it.weight;
//                 totalProfit += it.profit * fraction;
//                 System.out.println("Take fraction " + fraction + " of item " + it.name + " (added profit " + it.profit * fraction + ")");
//                 capacity = 0;
//             }
//         }
//         return totalProfit;
//     }

//     public static void main(String[] args) {
//         Item[] items = {
//             new Item("A", 10, 60),
//             new Item("B", 20, 100),
//             new Item("C", 30, 120)
//         };
//         double capacity = 50;
//         double maxProfit = fractionalKnapsack(items, capacity);
//         System.out.println("Maximum possible profit = " + maxProfit);
//     }
// }
