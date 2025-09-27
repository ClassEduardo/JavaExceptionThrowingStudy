package com.throw_ex.Examples;

public class NullPointerEx {
    public static void main(String[] args) {
        String texto = null;
        
        try {
            System.out.println(texto);    
        } catch (NullPointerException e) {
            System.out.println("Tentou acessar algo em uma referêcia nula.");
        }
    }
}  
