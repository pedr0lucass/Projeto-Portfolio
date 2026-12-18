public class Main {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria(1456, "Flávio", 500);
        ContaPoupanca poupanca = new ContaPoupanca(48276, "Flávio", 1000);
        ContaCorrente corrente = new ContaCorrente(8873, "Flávio", 500, 5000);

        conta.exibirDados();

        try {
            //Conta Bancaria
            conta.depositar(780);
            conta.sacar(250);

            System.out.println("Conta Bancaria");
            conta.exibirDados();
            System.out.println("Saldo Atual: " + conta.consultarSaldo());

            //Conta Poupança
            poupanca.depositar(500);
            poupanca.sacar(150);
            System.out.println("Conta Poupanca");
            System.out.println("Saldo Atual: " + poupanca.consultarSaldo());

            //Conta Corrente
            corrente.sacar(1612);
            System.out.println("Conta Corrente");
            System.out.println("Saldo Atual: " + corrente.consultarSaldo());
            System.out.println("Limite Disponível: " + corrente.consultarLimiteDisponivel());

        } catch (ValorInvalidoException exception) {
            System.out.println("valor inválido");

        } catch (SaldoInsuficienteException exception) {
            System.out.println("saldo insuficiente");
        }

    }
    }
