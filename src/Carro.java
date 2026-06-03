public class Carro {

    //Atributos (caracteristicas do carro)
    String modelo;
    String cor;
    int ano;
    double velocidadeAtual;

    //Metodo para acelerar
    public void acelerar(double quantidade){
        velocidadeAtual += quantidade;
        System.out.println(modelo + "freou! velociade atual: " + velocidadeAtual + "km/h");

    }

    //metodo para frear
    public void frear(double quantidade) {
        velocidadeAtual -= quantidade;
        if (velocidadeAtual < 0) velocidadeAtual = 0;
        System.out.println(modelo + "freou! velocidade atual: " + velocidadeAtual + "km/h");
    }

    // metodo para exixbir informaçoes do carro
    public void exibirInfo() {
        System.out.println("=== informaçoes do Carro ===");
        System.out.println("modelo: " + modelo);
        System.out.println("ano " + ano);
    }
}

