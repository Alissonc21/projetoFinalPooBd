package projetoFinal;

public class Conta {

    private int id;
    private int numConta;
    private String tipo;
    private double saldo;
    private int clienteId;

    public Conta() {
        this.tipo = "CORRENTE";
        this.saldo = 0.0;
    }

    public Conta(int numConta, String tipo, int clienteId) {
        this.numConta = numConta;
        this.tipo = tipo;
        this.saldo = 0.0;
        this.clienteId = clienteId;
    }

    public Conta(int id, int numConta, String tipo, double saldo, int clienteId) {
        this.id = id;
        this.numConta = numConta;
        this.tipo = tipo;
        this.saldo = saldo;
        this.clienteId = clienteId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getNumConta() {
        return numConta;
    }

    public void setNumConta(int numConta) {
        this.numConta = numConta;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public int getClienteId() {
        return clienteId;
    }

    public void setClienteId(int clienteId) {
        this.clienteId = clienteId;
    }

    @Override
    public String toString() {
        return String.format("Conta Nº %d [%s] | Saldo: R$ %.2f | ID Cliente: %d",
                numConta, tipo, saldo, clienteId);
    }
}
