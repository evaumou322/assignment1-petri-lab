//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Microbe invalid = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input -> " + invalid);
        System.out.println();


        PetriDish dish = new PetriDish("Dish A", 12);
        dish.add(new Microbe("Inabat", "E.coli", 70, 1.0));
        dish.add(new Microbe("Goliath", "Bacillus", 55, 4.0));
        dish.add(new Microbe("Alpha", "E.coli", 50, 1.5));
        dish.add(new Microbe("Beta", "Bacillus", 60, 1.2));
        dish.add(new Microbe("Tiny", "E.coli", 45, 0.5));
        dish.add(invalid);

        dish.printReport();
        System.out.println();


        for (int t = 1; t <= 9; t++) {
            if (t <= 2) {
                dish.feedAll(15);
            }
            int born = dish.tick();
            System.out.println("--- Tick " + t + " (new daughters: " + born + ") ---");
            dish.printReport();

            int removed = dish.removeDead();
            if (removed > 0) {
                System.out.println("Removed dead microbes: " + removed);
            }
            System.out.println();
        }


        System.out.println("Final dish: " + dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}