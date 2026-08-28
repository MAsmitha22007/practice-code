public class BuffetBacktracking {
    static String[] food = {"dhal"};
    static int[] calories = {100,500,250};
    static int caloriesLimit = 200;

    public static void combineFoodCal(int index, String currentPlate, int currentCalorie) {

        if (currentCalorie > caloriesLimit) {
            return;
        }
        System.out.println(currentPlate + " -> " + currentCalorie + " cal");
        for (int i = index; i < food.length; i++) {
            combineFoodCal(i + 1, currentPlate + " " + food[i], currentCalorie + calories[i]);
        }
    }

    public static void main(String[] args) {
        combineFoodCal(0, "", 0);
    }
}