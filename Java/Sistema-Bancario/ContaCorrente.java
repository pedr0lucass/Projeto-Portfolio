public class ContaCorrente implements OperacoesBancarias {
    private int numero;
    private String titular;
    private double saldo;
    private double limite;

    public ContaCorrente(int numero, String titular, double saldo, double limite) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldo;
        this.limite = limite;
    }


    @Override
    public void depositar(double valor) throws ValorInvalidoException {
        if (valor > 0) {
            this.saldo += valor;
        } else
            throw new ValorInvalidoException("Valor invalido para o saque da conta corrente");

    }

    @Override
    public void sacar(double valor) throws SaldoInsuficienteException, ValorInvalidoException {
        if (valor <= 0) {
            throw new ValorInvalidoException("Valor invalido para o saque");
        } else if (saldo + limite >= valor) {
            this.saldo -= valor;
        } else {
            throw new SaldoInsuficienteException("Saldo da conta corrente insuficiente");
        }
    }

    @Override
    public double consultarSaldo() {
        return this.saldo;
    }
    public double consultarLimiteDisponivel() {
        if (saldo < 0) {
            return limite + saldo;
        }else {
            return limite;
        }
    }
}




