public class ExemploLoop {
    static void main(String[] args) {
         //exemplo 1: tabuada do 7
        System.out.println("=== tabuada do 7 ===");

        for (int i = 1; i <= 10; i++) {
            System.out.println("7 x " + i +" = " + (7 * i));
        }

        //exemplo 2 contagem regressiva
        System.out.println("\n=== Contagem regressiva ===");

        for (int i = 10; i >= 1; i--) {
            System.out.println(i);
        }
        System.out.println("lançar");
    }
}
