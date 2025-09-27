package com.throw_ex.Examples;

public class Geeks {
    static void Fun() {
        try{
            throw new NullPointerException("exemple");
        } catch (ArithmeticException ex) {
            System.out.println("Caught inside Fun() -> ArithmeticException catch.");
            throw ex;
        } catch (NullPointerException ex) {
            System.out.println("Caught inside Fun() -> NullPointerException catch.");
            throw ex;
        }
    }

    public static void main(String[] args) {
        try {
            Fun();
        } catch (RuntimeException e) {
            System.out.println("Caught in main.");
        }
    }
}
