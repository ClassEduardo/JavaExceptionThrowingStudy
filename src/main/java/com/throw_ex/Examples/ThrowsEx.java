package com.throw_ex.Examples;

import java.io.FileReader;
import java.io.IOException;

public class ThrowsEx {
    public static void AbrirArquivo() throws IOException {
        FileReader reader = new FileReader("arquivo_inexistente.txt");
        reader.close();
    }

    public static void main(String[] args) {
        try {
            AbrirArquivo();
        } catch (IOException e) {
            System.out.println("Tratando IOException no main: " + e.getMessage());
        }
    }
}
