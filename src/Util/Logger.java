
package Util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Logger {

    private static final String ARQUIVO = "log_execucao.txt";

    public static void registrar(String mensagem) {

        DateTimeFormatter formato =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        String dataHora = LocalDateTime.now().format(formato);

        String registro = "[" + dataHora + "] "
            + mensagem + System.lineSeparator();

        try {

            Files.writeString(
                Path.of(ARQUIVO),
                registro,
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND
            );

        } catch (IOException e) {

            System.err.println(
                "Erro ao registrar log: " + e.getMessage()
            );
        }
    }
}
