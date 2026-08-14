package Cinema;

public class Ingresso {
    private String tipo;
    private Sessao sessao;
    private Cliente cliente;
    private Funcionario funcionario;

    public Ingresso() {
    }

    public Ingresso(String tipo, Sessao sessao, Cliente cliente, Funcionario funcionario) {
        this.tipo = tipo;
        this.sessao = sessao;
        this.cliente = cliente;
        this.funcionario = funcionario;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Sessao getSessao() {
        return sessao;
    }

    public void setSessao(Sessao sessao) {
        this.sessao = sessao;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Funcionario getFuncionario() {
        return funcionario;
    }

    public void setFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
    }
}
