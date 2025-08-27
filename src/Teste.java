import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Teste {
    public static void main(String[] args) {
        List<Aluno> lista = new ArrayList<>();
        lista.add(new Aluno(50000, "Renato Nivaldex", "Engenharia"));
        lista.add(new Aluno(90000, "Patricia Árvore Binária", "SI"));
        lista.add(new Aluno(20000, "Ismael Ligeirinho", "ADM"));
        lista.add(new Aluno(10000, "Ana Maria Silva", "SI"));
        lista.add(new Aluno(85000, "Ana Maria Silva", "Engenharia"));

        // impressão da lista usando lambda
        lista.forEach(aluno -> {
            System.out.println(aluno);
        });

        // ordenando os alunos
        lista.sort(Comparator.comparing(Aluno::getNome)
                .thenComparing(Aluno::getCurso));

        // impressão da lista usando lambda
        System.out.println();
        lista.forEach(aluno -> {
            System.out.println(aluno);
        });
    }
}
