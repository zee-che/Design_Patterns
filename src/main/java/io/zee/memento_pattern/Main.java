package io.zee.memento_pattern;

import io.zee.memento_pattern.components.CareTaker;
import io.zee.memento_pattern.components.Cart;
import io.zee.memento_pattern.components.Item;

public class Main {
    public static void main(String[] args) {

        CareTaker careTaker = new CareTaker();
        Cart cart = new Cart();

        cart.addItem(new Item("Pen"));
        cart.addItem(new Item("Pencil"));

        careTaker.save(cart);
        System.out.println(cart);

        cart.addItem(new Item("Book"));
        cart.addItem(new Item("Purse"));
        cart.addItem(new Item("Eraser"));

        careTaker.save(cart);
        System.out.println(cart);

        careTaker.restore(cart);
        System.out.println(cart);

        careTaker.restore(cart);
        System.out.println(cart);

        careTaker.restore(cart);
        System.out.println(cart);

        careTaker.restore(cart);
        System.out.println(cart);

        careTaker.restore(cart);
        System.out.println(cart);

        careTaker.restore(cart);
        System.out.println(cart);

        careTaker.restore(cart);
        System.out.println(cart);

    }
}