package pacoteprojeto;

public class Aluno extends Pessoa {

    private String curso; //ADS, CCP, ARQ, DIR...
    private float media; //média histórica das notas do aluno

    public Aluno(String cpf, String nome, int idade, char sexo, String curso, float media) {
        super(cpf, nome, idade, sexo);
        this.curso = curso;
        this.media = media;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public float getMedia() {
        return media;
    }

    public void setMedia(float media) {
        this.media = media;
    }

    @Override
    public String toString() {
        return super.toString()
                + " | Curso: " + curso
                + " | Média: " + media;
    }

}
