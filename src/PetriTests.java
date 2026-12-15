public class PetriTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS  " + name);
        } else {
            failed++;
            System.out.println("FAIL  " + name);
        }
    }

    public static void main(String[] args) {
        // --- Normal cases ---
        Microbe m1 = new Microbe("Alpha", "E.coli", 60, 1.5);
        check("normal constructor sets fields",
                m1.getName().equals("Alpha") && m1.getSpecies().equals("E.coli")
                        && m1.getEnergy() == 60 && m1.getSize() == 1.5
                        && m1.getGeneration() == 1 && m1.isAlive());

        check("metabolism rounds up size * 3", m1.metabolism() == 5);

        Microbe parent = new Microbe("Bob", "Bacillus", 81, 1.0);
        Microbe daughter = parent.divide();
        check("divide splits odd energy and increments generation",
                daughter != null && parent.getEnergy() == 40 && daughter.getEnergy() == 40
                        && daughter.getGeneration() == 2 && daughter.getName().equals("Bob-g2"));

        PetriDish dish = new PetriDish("LabDish", 5);
        dish.add(new Microbe("A", "E.coli", 40, 1.0));
        dish.add(new Microbe("B", "E.coli", 2, 2.0)); // metabolism 6 -> dies on live()
        dish.add(new Microbe("C", "Bacillus", 70, 1.0));
        dish.tick();
        int removed = dish.removeDead();
        check("removeDead shifts living microbes left without gaps",
                removed == 1 && dish.getCount() == 2
                        && dish.get(0).getName().equals("A")
                        && dish.get(1).getName().equals("C")
                        && dish.get(2) == null);

        // --- Boundary cases ---
        Microbe zeroEnergy = new Microbe("Zero", "E.coli", 0, 0.5);
        check("energy 0 and size 0.5 are valid at creation",
                zeroEnergy.getEnergy() == 0 && zeroEnergy.getSize() == 0.5 && zeroEnergy.isAlive());

        zeroEnergy.live();
        check("live() kills microbe when energy reaches 0",
                !zeroEnergy.isAlive() && zeroEnergy.getEnergy() == 0);

        Microbe exactDivide = new Microbe("Exact", "E.coli", 80, 10.0);
        check("canDivide is true at exact energy 80 and size 10.0",
                exactDivide.canDivide() && exactDivide.getSize() == 10.0);

        exactDivide.eat(Integer.MAX_VALUE);
        check("eat caps energy at 100 without integer overflow",
                exactDivide.getEnergy() == 100);

        PetriDish tinyDish = new PetriDish("Tiny", 1);
        Microbe mother = new Microbe("Mom", "E.coli", 90, 1.0);
        tinyDish.add(mother);
        int addedInFull = tinyDish.tick(); // mother energy 90 -> 87 -> divides (43), daughter lost
        check("daughter is lost when dish is full but parent still halves energy",
                addedInFull == 0 && tinyDish.getCount() == 1 && mother.getEnergy() == 43);

        // --- Invalid cases ---
        Microbe invalid = new Microbe("   ", null, -10, Double.NaN);
        check("invalid constructor arguments fall back to defaults",
                invalid.getName().equals("microbe") && invalid.getSpecies().equals("unknown")
                        && invalid.getEnergy() == 50 && invalid.getSize() == 1.0);

        check("setters reject blank name and out-of-range size",
                !invalid.setName("") && !invalid.setSize(10.1) && !invalid.setSize(Double.NaN)
                        && invalid.getName().equals("microbe") && invalid.getSize() == 1.0);

        zeroEnergy.eat(50);
        check("dead microbe cannot eat and negative food is rejected",
                !zeroEnergy.isAlive() && zeroEnergy.getEnergy() == 0 && !invalid.eat(-5));

        PetriDish badDish = new PetriDish("", 0);
        check("dish rejects blank label and invalid capacity",
                badDish.getLabel().equals("dish") && badDish.getCapacity() == 10 && !badDish.add(null));

        System.out.println("\nResult: " + passed + " passed, " + failed + " failed");
    }
}