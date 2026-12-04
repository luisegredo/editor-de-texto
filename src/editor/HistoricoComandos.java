package editor;

import editor.comando.Comando;
import java.util.ArrayDeque;
import java.util.Deque;

public class HistoricoComandos {
    private final Deque<Comando> pilhaDesfazer = new ArrayDeque<>();
    private final Deque<Comando> pilhaRefazer = new ArrayDeque<>();

    public void executar(Comando comando) {
        comando.executar();
        pilhaDesfazer.push(comando);
        pilhaRefazer.clear(); 
    }

    public boolean desfazer() {
        if (pilhaDesfazer.isEmpty()) return false;
        Comando comando = pilhaDesfazer.pop();
        comando.desfazer();
        pilhaRefazer.push(comando);
        return true;
    }

    public boolean refazer() {
        if (pilhaRefazer.isEmpty()) return false;
        Comando comando = pilhaRefazer.pop();
        comando.executar();
        pilhaDesfazer.push(comando);
        return true;
    }
}