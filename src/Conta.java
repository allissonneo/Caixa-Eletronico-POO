public class Conta {
    private double saldo;
    public Conta(double saldoInicial){
        this.saldo = saldoInicial;
    }
    public double getSaldo(){
        return saldo;
    }
    public void sacar(double valor) throws SaldoInsuficienteException{
        if(valor <=0) {
            throw new IllegalArgumentException("O valor do saque deve ser maior que zero!");
        }
        if(valor > saldo) {
            throw new SaldoInsuficienteException("O valor do saque não pode ser maior que o saldo da conta!");
        }
        saldo -= valor;
    };
    public void depositar(double valor){
        if(valor <=0){
            throw new IllegalArgumentException("O valor do depósito tem que ser maior que zero!");
        }
        saldo += valor;
    }
}
