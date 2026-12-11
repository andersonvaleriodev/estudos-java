// Cada arquivo public em Java tem o mesmo nome do arquivo: ContaSimples.java
public class ContaSimples {

    // Atributos: sao as informacoes que o objeto guarda sobre si
    String titular;
    double saldo;

    // Metodo: e uma acao que o objeto sabe executar
    void depositar(double valor) {
        if (valor > 0) {
            saldo = saldo + valor;
        }
    }

    // Outro metodo para mostrar o estado atual do objeto no terminal
    void exibirResumo() {
        System.out.println("Titular: " + titular);
        System.out.println("Saldo atual: R$ " + saldo);
    }

    // O metodo main e o ponto de partida quando rodamos o programa
    public static void main(String[] args) {
        // Aqui criamos (instanciamos) um objeto do tipo ContaSimples
        ContaSimples minhaConta = new ContaSimples();
        minhaConta.titular = "Lucas";
        minhaConta.saldo = 100.0;

        minhaConta.depositar(50.0);
        minhaConta.exibirResumo();
    }
}