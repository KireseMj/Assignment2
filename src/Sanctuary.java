/**
 * removed all comments due to compilation errors
 */

import java.util.ArrayList;

public class Sanctuary {
    private String name;
    private String island;
    private int capacity;
    private ArrayList<Animal> animals;

    public Sanctuary(String name, String island, int capacity) {
        this.name = name;
        this.island = island;
        this.capacity = capacity;
        this.animals = new ArrayList<>();
    }

    public String getName()               { return name; }
    public String getIsland()             { return island; }
    public int getCapacity()              { return capacity; }
    public ArrayList<Animal> getAnimals() { return animals; }

    public int getAnimalCount() { return animals.size(); }

    public boolean addAnimal(Animal a) {
        if (a == null) return false;
        if (animals.size() >= capacity) return false;
        if (!a.getIsland().equals(island)) return false;
        animals.add(a);
        return true;
    }

    public Animal removeAnimal(int animalId) {
        for (int i = 0; i < animals.size(); i++) {
            if (animals.get(i).getAnimalId() == animalId) {
                return animals.remove(i);
            }
        }
        return null;
    }

    public void printRoster() {
        for (Animal a : animals) {
            System.out.println("  " + a.toString());
        }
    }

    public ArrayList<Animal> getAnimalsOfType(String type) {
        ArrayList<Animal> result = new ArrayList<>();
        for (Animal a : animals) {
            if (a.getType().equals(type)) result.add(a);
        }
        return result;
    }

    public double getDailyFoodBudget() {
        double total = 0;
        for (Animal a : animals) total += a.getDailyFoodCostTTD();
        return Math.round(total * 100.0) / 100.0;
    }

    public Animal getMostExpensiveAnimal() {
        if (animals.isEmpty()) return null;
        Animal max = animals.get(0);
        for (Animal a : animals) {
            if (a.getDailyFoodCostTTD() > max.getDailyFoodCostTTD()) max = a;
        }
        return max;
    }

    public ArrayList<Animal> getRelocatableAnimals() {
        ArrayList<Animal> result = new ArrayList<>();
        for (Animal a : animals) {
            if (a instanceof Relocatable) result.add(a);
        }
        return result;
    }

    public boolean transferAnimal(int animalId, Sanctuary target) {
        Animal a = removeAnimal(animalId);
        if (a == null) return false;
        if (!(a instanceof Relocatable)) {
            animals.add(a);
            return false;
        }
        Relocatable r = (Relocatable) a;
        r.relocateTo(target.getIsland());
        boolean added = target.addAnimal(a);
        if (!added) {
            r.relocateTo(this.island);
            animals.add(a);
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return String.format("%s (%s) [%d/%d animals]",
                name, island, animals.size(), capacity);
    }
}