/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package mypack;

import java.util.ArrayList;

public class cartmanager {

    public static ArrayList<cartitem> cart = new ArrayList<>();

  public static void addToCart(cartitem item) {

    for (cartitem existingItem : cart) {

        if (existingItem.getFoodName().equals(item.getFoodName())
                && existingItem.getCanteenName().equals(item.getCanteenName())
                && existingItem.getStudentId().equals(item.getStudentId())
                && Double.compare(existingItem.getPrice(), item.getPrice()) == 0) {

            existingItem.setQuantity(existingItem.getQuantity() + 1);
            return;
        }
    }

    cart.add(item);
}

    public static void removeFromCart(int index) {
        if (index >= 0 && index < cart.size()) {
            cart.remove(index);
        }
    }

    public static double getTotal() {
        double total = 0;

        for (cartitem item : cart) {
            total += item.getSubtotal();
        }

        return total;
    }
}

