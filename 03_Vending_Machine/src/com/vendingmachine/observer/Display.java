package com.vendingmachine.observer;

public class Display implements DisplayListener {

    @Override
    public void showMessage(String message) {
        System.out.println("[DISPLAY] " + message);
    }
}
