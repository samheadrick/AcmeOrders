package com.acme.orders;

public class OrderJson {

    public static String toJson(String orderId) {
        return "{\"orderId\":\"" + orderId + "\"}";
    }

    public static void main(String[] args) {
        System.out.println(toJson("ORD-1001"));
    }
}
