package desafioBanco;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Banco santander = new Banco();
        santander.setNome("Santander");
        Cliente jose = new Cliente();
        jose.setNome("Jose");

        Conta corrente = new ContaCorrente(jose, santander);
        Conta poupanca = new ContaPoupanca(jose, santander);

        corrente.depositar(1000);
        corrente.transferir(200, poupanca);
        poupanca.depositar(500);

        corrente.imprimirExtrato();
        poupanca.imprimirExtrato();
    }
}