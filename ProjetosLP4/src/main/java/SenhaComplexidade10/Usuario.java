package SenhaComplexidade10;

public class Usuario {
    private String nome;
    private String nickname;
    private String email;
    private String senha;

    public String getNome() {
        return this.nome;
    }
    public void setNome(String nome) {
        if(nome.trim().length() <= 0 && nome.trim().contains(" ")){
            throw new IllegalArgumentException("Inisra o nome completo");
        }
        this.nome = nome;
    }

    public String getNickname() {
        return this.nickname;
    }
    public void setNickname(String nickname) {
        if(nickname.trim().length() <= 0){
            throw new IllegalArgumentException("Inisra um nickname");
        }
        this.nickname = nickname;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        if(email.trim().length() <= 0 && email.contains("mail") &&
                email.contains(".") && email.contains("@")){
            throw new IllegalArgumentException("Inisra um email válido");
        }
        this.email = email;
    }

    public String getSenha() {
        return this.senha;
    }

    public void setSenha(String senha) {
        if(senha.trim().length() < 8 || senha.length() > 255  ) {
            throw new IllegalArgumentException("A senha deve ter entre 8 e 255 caracteres.");
        }
        if(!senha.matches(".*[A-Z].*")){
            throw new IllegalArgumentException("A senha deve ao menos uma letra maúscula.");
        }
        if(!senha.matches(".*[a-z].*")){
            throw new IllegalArgumentException("A senha deve ao menos uma letra minúscula.");
        }
        if(!senha.matches(".*\\d.*")){
            throw new IllegalArgumentException("A senha deve ao menos um número.");
        }
        if(!senha.matches(".*[1-9].*")){
            throw new IllegalArgumentException("A senha deve ao menos um caractere especial.");
        }
        if(!senha.matches(".*[!@#$%^&*].*")){
            throw new IllegalArgumentException("A senha deve ao menos um caractere especial.");
        }
        if(!senha.contains(this.nome)){
            throw new IllegalArgumentException("A senha não pode conter seu nome.");
        }
        if(!senha.contains(this.nickname)){
            throw new IllegalArgumentException("A senha não pode conter seu nickname.");
        }
        for (int i = 0; i < senha.length() - 2; i++) {
            char a = senha.charAt(i);
            char b = senha.charAt(i + 1);
            char c = senha.charAt(i + 2);

            if (Character.isDigit(a) &&
                    Character.isDigit(b) &&
                    Character.isDigit(c)) {

                if (b == a + 1 && c == b + 1) {
                    throw new IllegalArgumentException("A senha não pode conter sequencias numéricas (ex.: 123).");
                }

                if (b == a - 1 && c == b - 1) {
                    throw new IllegalArgumentException("A senha não pode conter sequencias numéricas (ex.: 123).");
                }
            }
        }

        this.senha = senha;
    }
}
