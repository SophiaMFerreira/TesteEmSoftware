package AtividadePropostaGiovannaTeresa;

public class Aluno {
    private double frequencia;
    private double mediaFinal;

    public double getFrequencia() {
        return this.frequencia;
    }

    public void setFrequencia(double frequencia) {
        if(frequencia < 0){
            throw new IllegalArgumentException("A freqência deve ser maior ou igual a 0");
        }
        if(frequencia > 100){
            throw new IllegalArgumentException("A freqência deve ser menor que 100");
        }
        if(frequencia < 1){
            this.frequencia = frequencia * 100;
        } else {
            this.frequencia = frequencia;
        }
    }

    public double getMediaFinal() {
        return this.mediaFinal;
    }

    public void setMediaFinal(double mediaFinal) {
        if(mediaFinal < 0){
            throw new IllegalArgumentException("A mediaFinal deve ser maior ou igual a 0");
        }
        this.mediaFinal = mediaFinal;
    }

    public String situacaoAluno(){
        String situacaoAluno;
        if(frequencia < 75){
            situacaoAluno = "Reprovado por Faltas";
        } else {
            if(frequencia < 85){
                if(mediaFinal < 5){
                    situacaoAluno = "Reprovado por Nota";
                } else {
                    if(mediaFinal < 7){
                        situacaoAluno = "Em Recuperação";
                    } else {
                        situacaoAluno = "Aprovado";
                    }
                }

            } else {
                if(frequencia >= 85 && frequencia < 95){
                    if(mediaFinal < 4){
                        situacaoAluno = "Reprovado por Nota";
                    } else {
                        if(mediaFinal < 6){
                            situacaoAluno = "Em Recuperação";
                        } else {
                            situacaoAluno = "Aprovado";
                        }
                    }

                } else {
                    if(mediaFinal < 3){
                        situacaoAluno = "Reprovado por Nota";
                    } else {
                        situacaoAluno = "Aprovado com Destaque";
                    }
                }
            }
        }

        return situacaoAluno;
    }
}
