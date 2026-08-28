package ComplexidadeIMC;

public class Pessoa {
    private String sexo;
    private float peso;
    private float altura;

    public String getSexo() {
        return this.sexo;
    }
    public void setSexo(string sexo) {
        this.sexo = sexo;
    }

    public float getAltura() {
        return this.altura;
    }
    public void setAltura(float altura) {
        this.altura = altura;
    }

    public float getPeso() {
        return this.peso;
    }
    public void setPeso(float peso) {
        this.peso = peso;
    }

    public String calcularImc(){
        String situacaoImc = "";                                //1
        float imc = this.peso / (Math.pow(altura, 2));          //1

        if(this.sexo == "Feminino"){                            //2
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