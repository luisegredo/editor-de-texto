package editor.comando;

import editor.Documento;

public class InserirTextoComando implements Comando {
    private final Documento documento;
    private final int posicao;
    private final String texto;

    public InserirTextoComando(Documento documento, int posicao, String texto) {
        this.documento = documento;
        this.posicao = posicao;
        this.texto = texto;
    }

    @Override
    public void executar() {
        documento.inserir(posicao, texto);
    }

    @Override
    public void desfazer() {
        documento.apagar(posicao, posicao + texto.length());
    }

    @Override
    public String descricao() {
        return "Inserir \"" + texto + "\" na posição " + posicao;
    }
}