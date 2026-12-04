package editor.comando;

import java.util.ArrayList;
import java.util.List;

public class MacroComando implements Comando {
    private final List<Comando> filhos = new ArrayList<>();
    private final String nome;

    public MacroComando(String nome) {
        this.nome = nome;
    }

    public void adicionar(Comando comando) {
        filhos.add(comando);
    }

    @Override
    public void executar() {
        for (Comando c : filhos) c.executar();
    }

    @Override
    public void desfazer() {
        for (int i = filhos.size() - 1; i >= 0; i--) {
            filhos.get(i).desfazer(); 
        }
    }

    @Override
    public String descricao() {
        return nome + " (" + filhos.size() + " ações)";
    }
}