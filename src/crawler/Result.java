package crawler;

import java.util.List;

class Result {

    /**
     * Retorna o número mínimo de passos necessários para voltar ao diretório raiz (root "/")
     * após executar todos os movimentos registrados em loggedMoves.
     *
     * Interpretação dos movimentos:
     *  - "../"  : sobe um nível (vai para o diretório pai), se não estiver no root
     *  - "./"   : permanece no mesmo diretório (não altera nada)
     *  - "x/"   : entra em um diretório filho chamado x (aumenta a profundidade)
     *
     * Ideia principal:
     *  - Em vez de simular nomes de pastas, basta acompanhar a "profundidade" atual.
     *  - A profundidade representa quantos níveis abaixo do root o crawler está.
     *
     * Exemplo:
     *  loggedMoves = ["x/", "../", "y/", "z/"]
     *
     *  depth começa em 0 (root)
     *   - "x/"   -> entra em subpasta -> depth = 1
     *   - "../"  -> volta para pai     -> depth = 0
     *   - "y/"   -> entra em subpasta -> depth = 1
     *   - "z/"   -> entra em subpasta -> depth = 2
     *
     *  Ao final, depth = 2, ou seja, são necessários 2 movimentos "../" para voltar ao root.
     *
     * Complexidade:
     *  - Tempo: O(n), percorre a lista uma única vez
     *  - Memória: O(1), usa apenas um contador
     *
     * Observação do enunciado:
     *  - "o crawler nunca tenta ir para o pai do root"
     *    Mesmo assim, protegemos com `if (depth > 0)` para evitar ficar negativo.
     */
    public static int minimumSteps(List<String> loggedMoves) {
        // depth = profundidade atual em relação ao root.
        // depth == 0 significa que estamos no root.
        int depth = 0;

        // Processa cada operação registrada no log
        for (String move : loggedMoves) {

            // Caso 1: "../" -> sobe um diretório, se possível
            if (move.equals("../")) {
                // Só decrementa se não estiver no root (depth > 0)
                if (depth > 0) {
                    depth--;
                }

                // Caso 2: "./" -> permanece no mesmo diretório (não faz nada)
            } else if (move.equals("./")) {
                // intencionalmente vazio

                // Caso 3: "x/" -> entra em algum diretório filho (qualquer nome terminado com "/")
            } else {
                depth++;
            }
        }

        // Ao final, depth é exatamente o número mínimo de passos para retornar ao root
        return depth;
    }
}
