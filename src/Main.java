import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        Aluno aluno = new Aluno();
        aluno.nome="Nome: Fernando";
        aluno.cpf="123.123.123-11";
        aluno.Matricula="123456";



        Plano plano = new Plano();
        plano.duracao = "1h.30min";
        plano.nomePlano = "Plano de Treino: Musculacao e Massa muscular";
        plano.valorMensal= 150;


        Treino treino = new Treino();
        treino.codigoTreino = "123";
        treino.nomeTreino = "Nome de treino: Sprint";
        treino.objetivo = "Massa muscular";


        Exercios exercios = new Exercios();
        exercios.nome = "Musculação";
        exercios.carga = "120kg";
        exercios.numRep = "15";
        exercios.series = "Num de series: 3";

        System.out.println(aluno.nome);
        System.out.println(plano.nomePlano);
        System.out.println(treino.nomeTreino);
        System.out.println(exercios.series);



    }
}
