package com.utils.run;

import com.utils.manage.files.FileManager;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public class Test {
    public static void main(String[] args) throws IOException {
        System.out.println();

        if (args.length < 3) {
            System.out.print("Debes ingresar la siguiente información: \n" +
                    "1). Ruta Origen\n" +
                    "2). Ruta Destino\n" +
                    "3). Número de caso\n");
            return;
        }

        if (args[0].isEmpty() || args[1].isEmpty() || args[2].isEmpty()) {
            System.out.print("Debes ingresar la siguiente información: \n" +
                    "1). Ruta Origen\n" +
                    "2). Ruta Destino\n" +
                    "3). Número de caso\n");
            return;
        }

        File srcPath = new File(args[0]);
        File dscPath = new File(args[1]);
        FileManager fileManager = new FileManager();

        if (!srcPath.exists() || !dscPath.exists()) {
            System.out.print("Por favor, valida que las rutas indicadas existan.\n");
            return;
        }

        List<Path> listFilesCopied = fileManager.copyFiles(srcPath, dscPath, args[2]);

        System.out.print("\nLista de archivos copiados: [\n");

        for (Path fileCopied : listFilesCopied) {
            System.out.printf("%s\n", fileCopied);
        }

        System.out.print("]");
    }
}