package crawler;

import java.util.Arrays;
import java.util.List;

public class Main {

   public static void main(String[] args) {

        /*
         * TESTE 1 — Exemplo do enunciado
         * Sequência:
         *  x/   -> entra em subdiretório (depth = 1)
         *  ../  -> volta ao pai        (depth = 0)
         *  y/   -> entra em subdiretório (depth = 1)
         *  z/   -> entra em subdiretório (depth = 2)
         *
         * Resultado esperado: 2
         */
        List<String> test1 = Arrays.asList("x/", "../", "y/", "z/");
        System.out.println("Teste 1 (esperado 2): " +
                Result.minimumSteps(test1));

        /*
         * TESTE 2 — Apenas entradas em subdiretórios
         *
         * Sequência:
         *  a/ -> depth = 1
         *  b/ -> depth = 2
         *  c/ -> depth = 3
         *
         * Resultado esperado: 3
         */
        List<String> test2 = Arrays.asList("a/", "b/", "c/");
        System.out.println("Teste 2 (esperado 3): " +
                Result.minimumSteps(test2));

        /*
         * TESTE 3 — Uso de "./" (permanecer no mesmo diretório)
         *
         * Sequência:
         *  a/  -> depth = 1
         *  ./  -> depth = 1 (sem alteração)
         *  b/  -> depth = 2
         *  ../ -> depth = 1
         *
         * Resultado esperado: 1
         */
        List<String> test3 = Arrays.asList("a/", "./", "b/", "../");
        System.out.println("Teste 3 (esperado 1): " +
                Result.minimumSteps(test3));

        /*
         * TESTE 4 — Tentativas de subir acima do root
         *
         * Observação:
         * O enunciado garante que isso não acontece,
         * mas este teste prova que o código é defensivo.
         *
         * Sequência:
         *  ../ -> depth continua 0
         *  ../ -> depth continua 0
         *  a/  -> depth = 1
         *
         * Resultado esperado: 1
         */
        List<String> test4 = Arrays.asList("../", "../", "a/");
        System.out.println("Teste 4 (esperado 1): " +
                Result.minimumSteps(test4));
    }
}
