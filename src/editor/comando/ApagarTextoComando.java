package editor.comando;

import editor.Documento;

public class ApagarTextoComando implements Comando {
    private final Documento documento;
    private final int inicio;
    private final int fim;
    private String textoRemovido; 

    public ApagarTextoComando(Documento documento, int inicio, int fim) {
        this.documento = documento;
        this.inicio = inicio;
        this.fim = fim;
    }

    @Override
    public void executar() {
        textoRemovido = documento.apagar(inicio, fim);
    }

    @Override
    public void desfazer() {
        documento.inserir(inicio, textoRemovido);
    }

    @Override
    public String descricao() {
        return "Apagar de " + inicio + " até " + fim;
    }
}