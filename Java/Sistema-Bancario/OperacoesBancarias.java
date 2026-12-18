public interface OperacoesBancarias  {
    public void depositar( double valor) throws ValorInvalidoException;

    public void sacar( double valor) throws SaldoInsuficienteException, ValorInvalidoException;

    public double consultarSaldo();







}
