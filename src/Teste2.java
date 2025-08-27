import java.util.HashSet;
import java.util.Set;

public class Teste2 {
    public static void main(String[] args) {
        Set<Aluno> lista = new HashSet<>();
        lista.add(new Aluno(50000, "Renato Nivaldex", "Engenharia"));
        lista.add(new Aluno(90000, "Patricia Árvore Binária", "SI"));
        lista.add(new Aluno(20000, "Ismael Ligeirinho", "ADM"));
        lista.add(new Aluno(10000, "Ana Maria Silva", "SI"));
        lista.add(new Aluno(10000, "Ana Beatriz", "Engenharia"));

        // impressão da lista usando lambda
        lista.forEach(aluno -> {
            System.out.println(aluno);
        });
    }
}
