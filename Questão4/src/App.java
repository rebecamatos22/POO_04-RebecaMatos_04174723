public static void main(String[] args) {
    Produto p1 = new Produto("Copo", 15.0);
    System.out.println("Produto: " + p1.getNome() + " - Preço: " + p1.getPreco());

    p1.setPreco(-10.0);
    System.out.println("Produto: " + p1.getNome() + " - Preço: " + p1.getPreco());

    p1.setPreco(10.0);
    System.out.println("Produto: " + p1.getNome() + " - Preço: " + p1.getPreco());
}
