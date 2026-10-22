package ComplexidadeIMC;

public class Pessoa implements ImcMock {
    private String sexo;
    private double peso;
    private double altura;

    public String getSexo() {
        return this.sexo;
    }
    public void setSexo(String sexo) {
        if(!"Feminino".equals(sexo) && !"Masculino".equals(sexo)){
            throw new IllegalArgumentException("Sexo desconhecido");
        }
        this.sexo = sexo;
    }

    public double getAltura() {
        return this.altura;
    }
    public void setAltura(double altura) {
        if(altura <= 0){
            throw new IllegalArgumentException("Altura deve ser maior que 0");
        }
        this.altura = altura;
    }

    public double getPeso() {
        return this.peso;
    }
    public void setPeso(double peso) {
        if(peso <= 0){
            throw new IllegalArgumentException("Peso deve ser maior que 0");
        }
        this.peso = peso;
    }

    public String calcularImc(){
        String situacaoImc = "";                                //1
        double imc = this.peso / Math.pow(this.altura, 2);      //1

        if("Feminino".equals(this.sexo)){                            //2
            if(imc < 19.1){                                     //3
                situacaoImc = "abaixo do peso";                 //6
            } else if(imc < 25.8){                              //7
                situacaoImc = "no peso normal";                 //8
            } else if(imc < 27.3){                              //9
                situacaoImc = "marginalmente acima do peso";    //10
            } else if(imc < 32.3){                              //11
                situacaoImc = "acima do peso ideal";            //12
            } else {
                situacaoImc = "obeso";                          //13
            }
        } else {                                                //4
            if(imc < 20.7){                                     //4
                situacaoImc = "abaixo do peso";                 //14
            } else if(imc < 26.4){                              //15
                situacaoImc = "no peso normal";                 //16
            } else if(imc < 27.8){                              //17
                situacaoImc = "marginalmente acima do peso";    //18
            } else if(imc < 31.1){                              //19
                situacaoImc = "acima do peso ideal";            //20
            } else {
                situacaoImc = "obeso";                          //21
            }
        }

        return situacaoImc;                                      //5
    }
}