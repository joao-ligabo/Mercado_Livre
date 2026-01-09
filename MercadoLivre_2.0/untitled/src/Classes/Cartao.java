package Classes;

import java.util.ArrayList;
import java.util.List;

public class Cartao {

    //Attribute
    private double saldo;
    private double limite;
    private List<Produto> produtos;

    //Constructor
    public Cartao(double limite) {
        this.limite = limite;
        this.saldo = limite;
        this.produtos = new ArrayList<>();
    }

    // Methods Get and Set
    public double getLimite() {
        return limite;
    }

    public double getSaldo() {
        return saldo;
    }

    public List<Produto> getProdutos() {
        return produtos;
    }

    public boolean lancaCompra(Produto produto){
        if(this.saldo >= produto.getPrecoProduto()){
            this.saldo -= produto.getPrecoProduto();
            this.produtos.add(produto);
            return true;
        }
        return false;
    }

}
