package com.throw_ex.Examples;

import java.io.FileReader;

class IOExceptionEx {
    public static void mainS(String[] args) {
        try {
            FileReader reader = new FileReader("arquivo_inexistente.txt");
            reader.close();
        } catch (Exception e) {
            System.out.println("Erro ao abrir arquivo:" + e.getMessage());
        }
    }
}
