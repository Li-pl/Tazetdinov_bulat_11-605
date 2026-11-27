public class dz2_1 {

    public static void main(String[] args) {
        startApp();
    }

    public static void ArrayFixer() {
        System.out.println("Инициализация системы...");
    }

    public static  void startApp() {
        int[] currentData = {10, 20, 30};
        int[] backupData = {10, 20, 30};

        System.out.println("Проверка резервной копии:");
        boolean isEqual = true;

        if (currentData.length != backupData.length) {
            isEqual = false;
        } else {
            for (int i = 0; i < currentData.length; i++) {
                if (currentData[i] != backupData[i]) {
                    isEqual = false;
                    break;
                }
            }
        }

        if (isEqual) {
            System.out.println("Данные совпадают. Резервная копия актуальна.");
        } else {
            System.out.println("Внимание! Данные рассинхронизированы.");
        }
        int[] multipliers = new int[5];
        System.out.println("Подготовка коэффициентов завершена.");

        System.out.println("Умножение текущих данных...");
        for (int i = 0; i < currentData.length; i++) {
            currentData[i] = currentData[i] * 2;
        }

        int totalSum=0;
        for (int i = 0; i < currentData.length; i++) {
            totalSum = totalSum + currentData[i];
        }
        System.out.println("Общая сумма после умножения: " + totalSum);

        System.out.println("Размер обработанного массива: " + currentData.length);// без скобок, так как это не метод
    }
}
