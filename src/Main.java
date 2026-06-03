public class Main {
    static void main(String[] args) {

        //criando o primeiro objeto carro
        Carro carro1 = new Carro();
        carro1.modelo = "civic";
        carro1.cor = "preto";
        carro1.ano = 2026;

        //criando segundo objeto carro
        Carro carro2 = new Carro();
        carro2.modelo = "corolla";
        carro2.cor = "azul";
        carro2.ano = 2022;

        //usando metodo
        carro1.exibirInfo();
        carro1.acelerar(60);
        carro1.acelerar(40);
        carro1.frear(30);

        System.out.println();

        carro2.exibirInfo();
        carro2.acelerar(80);
    }
}
