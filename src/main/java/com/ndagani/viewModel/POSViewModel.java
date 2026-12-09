package com.ndagani.viewModel;

import com.ndagani.model.CartItem;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.ListChangeListener;

import javafx.beans.InvalidationListener;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.ReadOnlyObjectWrapper;

import java.math.BigDecimal;

public class POSViewModel {

    private final ObservableList<CartItem> cartItems =
            FXCollections.observableArrayList();

    private final ReadOnlyObjectWrapper<BigDecimal> total =
            new ReadOnlyObjectWrapper<>(BigDecimal.ZERO);

    private final InvalidationListener quantityListener =
            observable -> calculateTotal();

    public POSViewModel() {

        cartItems.addListener(
                (ListChangeListener<CartItem>) change -> {

                    while (change.next()) {

                        // Listen to newly added cart items
                        for (CartItem item : change.getAddedSubList()) {
                            item.quantityProperty().addListener(quantityListener);
                        }

                        // Stop listening to removed cart items
                        for (CartItem item : change.getRemoved()) {
                            item.quantityProperty().removeListener(quantityListener);
                        }
                    }

                    calculateTotal();
                }
        );
    }

    public ObservableList<CartItem> getCartItems() {
        return cartItems;
    }

    public BigDecimal getTotal() {
        return total.get();
    }

    public ReadOnlyObjectProperty<BigDecimal> totalProperty() {
        return total.getReadOnlyProperty();
    }

    private void calculateTotal() {

        BigDecimal sum = BigDecimal.ZERO;

        for (CartItem item : cartItems) {
            sum = sum.add(item.getSubtotal());
        }

        total.set(sum);
    }
}