package editor;

import editor.comando.*;

public class Editor {
    private final Documento documento = new Documento();
    private final HistoricoComandos historico = new HistoricoComandos();

    public void inserir(int posicao, String texto) {
        historico.executar(new InserirTextoComando(documento, posicao, texto));
    }

    public void apagar(int inicio, int fim) {
        historico.executar(new ApagarTextoComando(documento, inicio, fim));
    }

    public boolean desfazer() { return historico.desfazer(); }
    public boolean refazer()  { return historico.refazer(); }


    public void colarComEspaco(int posicao, String texto) {
        MacroComando macro = new MacroComando("Colar com espaço");
        macro.adicionar(new InserirTextoComando(documento, posicao, texto));
        macro.adicionar(new InserirTextoComando(documento, posicao + texto.length(), " "));
        historico.executar(macro);
    }

    public Documento getDocumento() { return documento; }
}