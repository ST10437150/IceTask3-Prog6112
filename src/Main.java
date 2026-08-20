public class Main {
    public static void main(String[] args) {
        // Dados de vendas por marca (Q1 a Q4)
        int[] nike = {100, 88, 75, 65};
        int[] adidas = {150, 92, 45, 95};
        int[] reebok = {70, 103, 90, 175};

        // Cabeçalho
        System.out.println("ULTIMATE SHOE SALES");
        System.out.println("====================================================");
        System.out.printf("%-10s %-10s %-10s %-10s%n", "QUARTER", "NIKE", "ADIDAS", "REEBOK");
        System.out.println("====================================================");

        // Mostrar dados por trimestre
        for (int i = 0; i < 4; i++) {
            System.out.printf("Q%-9d %-10d %-10d %-10d%n", (i + 1), nike[i], adidas[i], reebok[i]);
        }

        System.out.println("====================================================");

        // Cálculos
        int totalNike = soma(nike);
        int totalAdidas = soma(adidas);
        int totalReebok = soma(reebok);

        double avgNike = totalNike / 4.0;
        double avgAdidas = totalAdidas / 4.0;
        double avgReebok = totalReebok / 4.0;

        System.out.printf("%-12s %-10d %-10d %-10d%n", "TOTAL:", totalNike, totalAdidas, totalReebok);
        System.out.printf("%-12s %-10.1f %-10.1f %-10.1f%n", "AVERAGE:", avgNike, avgAdidas, avgReebok);
        System.out.printf("%-12s %-10d %-10d %-10d%n", "MIN:", minimo(nike), minimo(adidas), minimo(reebok));
        System.out.printf("%-12s %-10d %-10d %-10d%n", "MAX:", maximo(nike), maximo(adidas), maximo(reebok));

        System.out.println("====================================================");
    }

    public static int soma(int[] valores) {
        int total = 0;
        for (int v : valores) {
            total += v;
        }
        return total;
    }

    public static int minimo(int[] valores) {
        int min = valores[0];
        for (int v : valores) {
            if (v < min) {
                min = v;
            }
        }
        return min;
    }

    public static int maximo(int[] valores) {
        int max = valores[0];
        for (int v : valores) {
            if (v > max) {
                max = v;
            }
        }
        return max;
    }
}