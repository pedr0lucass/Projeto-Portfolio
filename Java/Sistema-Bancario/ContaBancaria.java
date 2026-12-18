
public class ContaBancaria implements OperacoesBancarias {
    private int numero;
    private String titular;
    private double saldo;

    public ContaBancaria(int numero, String titular, double saldo) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldo;
    }

    public void depositar(double valor) throws ValorInvalidoException {
        if (valor > 0) {
            this.saldo += valor;
        } else {
            throw new ValorInvalidoException("Não pode depositar um valor negativo");
        }
    }

    public void sacar(double valor) throws SaldoInsuficienteException, ValorInvalidoException {
        if (valor <= 0) {
            throw new ValorInvalidoException("Valor inválido para saque");
        } else if (saldo >= valor) {
            this.saldo -= valor;
        } else {
            throw new SaldoInsuficienteException("Saldo insuficiente");
        }
    }

    @Override
    public double consultarSaldo() {
        return this.saldo;
    }

    public void exibirDados() {
        System.out.println("Dados da Conta Bancária:");
        System.out.println("Número: " + numero);
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: R$ " + saldo);
    }
}
