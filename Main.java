import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int capacity = 10;
        int[] weights = {2, 3, 4, 5};
        int[] values = {3, 4, 5, 6};

        System.out.println("Вместимость рюкзака: " + capacity);
        System.out.println("Веса: " + Arrays.toString(weights));
        System.out.println("Стоимости: " + Arrays.toString(values));
        
        KnapsackResult result = solveKnapsack(weights, values, capacity);

        System.out.println("--Результат--");
        System.out.println("Максимальная стоимость: " + result.maxValue);
        System.out.println("Индексы выбранных предметов: " + Arrays.toString(result.selectedItems));
        System.out.println("Веса выбранных предметов: " + Arrays.toString(result.selectedWeights));
        System.out.println("Стоимости выбранных предметов: " + Arrays.toString(result.selectedValues));
        System.out.println("Общий вес: " + result.totalWeight);
    }

    public static KnapsackResult solveKnapsack(int[] weights, int[] values, int capacity) {
        int n = weights.length;
        int[][] dp = new int[n + 1][capacity + 1];

        // Заполнение таблицы динамического программирования (DP)
        for (int i = 1; i <= n; i++) {
            int currentWeight = weights[i-1];
            int currentValue = values[i-1];
            for (int w = 0; w <= capacity; w++) {
                if (currentWeight <= w) {
                    // Выбор максимальной стоимости: с текущим предметом или без него
                    dp[i][w] = Math.max(dp[i-1][w], dp[i-1][w - currentWeight] + currentValue);
                } else {
                    dp[i][w] = dp[i-1][w];
                }
            }
        }

        System.out.println("Таблица");
        printDPTable(dp, n, capacity);
        System.out.println();
        
        int maxValue = dp[n][capacity];

        // Обратный ход: восстановление набора взятых предметов
        boolean[] taken = new boolean[n];
        int w = capacity;
        for (int i = n; i > 0; i--) {
            // Если значение изменилось, значит текущий предмет был включен в рюкзак
            if (dp[i][w] != dp[i-1][w]) {
                taken[i-1] = true;
                w -= weights[i-1];
            }
        }

        // Подсчет количества выбранных предметов
        int selectedCount = 0;
        for (boolean t : taken) {
            if (t) selectedCount++;
        }

        int[] selectedItems = new int[selectedCount];
        int[] selectedWeights = new int[selectedCount];
        int[] selectedValues = new int[selectedCount];
        int totalWeight = 0;
        int index = 0;
        
        // Заполнение массивов с результатами для выбранных предметов
        for (int i = 0; i < n; i++) {
            if (taken[i]) {
                selectedItems[index] = i;
                selectedWeights[index] = weights[i];
                selectedValues[index] = values[i];
                totalWeight += weights[i];
                index++;
            }
        }
        
        return new KnapsackResult(maxValue, selectedItems, selectedWeights, selectedValues, totalWeight);
    }

    public static void printDPTable(int[][] dp, int n, int capacity) {
        // Вывод заголовка столбцов (вместимость от 0 до capacity)
        System.out.print("dp[i][w] | ");
        for (int w = 0; w <= capacity; w++) {
            System.out.printf("%4d ", w);
        }
        System.out.println();

        System.out.print("---------+-");
        for (int w = 0; w <= capacity; w++) {
            System.out.print("----");
        }
        System.out.println();

        // Вывод строк таблицы
        for (int i = 0; i <= n; i++) {
            System.out.printf("i=%d (%d)  | ", i, i);
            for (int w = 0; w <= capacity; w++) {
                System.out.printf("%4d ", dp[i][w]);
            }
            System.out.println();
        }
    }
}

class KnapsackResult {
    int maxValue;
    int[] selectedItems;
    int[] selectedWeights;
    int[] selectedValues;
    int totalWeight;

    public KnapsackResult(int maxValue, int[] selectedItems, int[] selectedWeights, int[] selectedValues, int totalWeight) {
        this.maxValue = maxValue;
        this.selectedItems = selectedItems;
        this.selectedWeights = selectedWeights;
        this.selectedValues = selectedValues;
        this.totalWeight = totalWeight;
    }
}
