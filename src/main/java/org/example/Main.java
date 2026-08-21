package org.example;

public class Main{

    public static void main(String[] args){
        Item item1 = new Item("Passaporte de carne bovina", 12.99, 1);
        Item item2 = new Item( "Passaporte de carne avina", 10.99, 2);
        Item item3 = new Item("Coca-Cola 1L", 12.00, 3);
        Item item4 = new Item("Guaraná", 8.00, 4);

        Carrinho c = new Carrinho();

        c.adicionarItem(item2);
        c.adicionarItem(item4);

        c.removerItem(4);
        c.calcularPreco();
    }
}