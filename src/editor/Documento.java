package editor;

public class Documento {
    private final StringBuilder conteudo = new StringBuilder();

    public void inserir(int posicao, String texto) {
        conteudo.insert(posicao, texto);
    }

    public String apagar(int inicio, int fim) {
        String removido = conteudo.substring(inicio, fim);
        conteudo.delete(inicio, fim);
        return removido;
    }

    public int tamanho() {
        return conteudo.length();
    }

    public String getConteudo() {
        return conteudo.toString();
    }
}
