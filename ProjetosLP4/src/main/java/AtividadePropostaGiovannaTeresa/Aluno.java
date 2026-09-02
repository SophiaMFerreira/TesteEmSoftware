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
        if(frequencia < 75){                                                    //1
            situacaoAluno = "Reprovado por Faltas";                             //2
        } else {                                                                //3
            if(frequencia < 85){                                                //4
                if(mediaFinal < 5){                                             //6
                    situacaoAluno = "Reprovado por Nota";                       //6
                } else {                                                        //7
                    if(mediaFinal < 7){                                         //8
                        situacaoAluno = "Em Recuperação";                       //8
                    } else {                                                    //9
                        situacaoAluno = "Aprovado";                             //9
                    }
                }
            } else {                                                            //5
                if(frequencia >= 85 && frequencia < 95){                        //10
                    if(mediaFinal < 4){                                         //12
                        situacaoAluno = "Reprovado por Nota";                   //12
                    } else {                                                    //13
                        if(mediaFinal < 6){                                     //14
                            situacaoAluno = "Em Recuperação";                   //14
                        } else {                                                //15
                            situacaoAluno = "Aprovado";                         //15
                        }
                    }

                } else {                                                        //11
                    if(mediaFinal < 3){                                         //16
                        situacaoAluno = "Reprovado por Nota";                   //16
                    } else {                                                    //17
                        situacaoAluno = "Aprovado com Destaque";                //17
                    }
                }
            }
        }

        return situacaoAluno;                                                    //18
    }
}
