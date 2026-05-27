package io.zee.memento_pattern.components;

import java.util.Stack;

public class CareTaker {

    Stack<Cart.CartMemento> history = new Stack<>();

    public void save(Cart cart) {
        history.push(cart.save());
    }

    public void restore(Cart cart) {
        if (!history.isEmpty()) {
            cart.restore(history.pop());
        } else {
            System.out.println("Cant revert empty history");
        }
    }
}
