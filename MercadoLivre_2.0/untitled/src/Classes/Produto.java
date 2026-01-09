package Classes;


public class Produto implements Comparable<Produto> {

    //Attribute
    private String nomeProduto;
    private double precoProduto;

    //Constructor
    public Produto(String nomeProduto, double precoProduto) {
        this.nomeProduto = nomeProduto;
        this.precoProduto = precoProduto;
    }

    //Method Get
    public String getNomeProduto() {
        return nomeProduto;
    }

    public double getPrecoProduto() {
        return precoProduto;
    }

    // Sobreescrevendo o toString e o Comparable
    @Override
    public String toString() {
        return "Produto: " + nomeProduto + ", Preço: " + precoProduto;
    }

    @Override
    public int compareTo(Produto outraCompra) {
        return Double.valueOf(this.precoProduto).compareTo(Double.valueOf(outraCompra.precoProduto));
    }
}
