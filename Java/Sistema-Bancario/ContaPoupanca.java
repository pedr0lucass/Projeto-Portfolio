public class ContaPoupanca implements OperacoesBancarias {
    private int numero;
    private String titular;
    private double saldo;

    public ContaPoupanca(int numero, String titular, double saldo) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldo;
    }

    @Override
    public void depositar(double valor) throws ValorInvalidoException {
        if (valor > 0) {
            this.saldo += valor;
        }else {
            throw new ValorInvalidoException("Valor de deposito invalido");
        }

    }

    @Override
    public void sacar(double valor) throws SaldoInsuficienteException, ValorInvalidoException {
        if (valor <= 0) {
            throw new ValorInvalidoException("Valor invalido para o saque");
        } else if (saldo >= valor) {
            this.saldo -= valor;
        }else  {
            throw new SaldoInsuficienteException("Saldo insuficiente");
        }

    }

    @Override
    public double consultarSaldo() {
        return this.saldo;
    }
}
