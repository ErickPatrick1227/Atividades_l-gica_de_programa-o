public class Animal {
    protected String nome;
    protected int idade;
    protected Familia familia;
    protected Classe classe;
    protected boolean vivo;
    protected int calorias;
    protected int forca;
    private int contador = 0;

    public void nascer(String nome, Classe classe, Familia familia) {
        this.nome = nome;
        this.classe = classe;
        this.familia = familia;
        this.idade = 0;
        this.vivo = true;
        this.calorias = 10;
        this.forca = 10;
        System.out.println("\n" + this.nome + " nasceu!");
    }

    public void morrer() {
        if (this.forca == 0 && this.calorias == 0) {
            this.vivo = false;
        }
        System.out.println(this.nome + " morreu!" + "Fim de jogo.");
    }

    public void comer() {
        if (this.vivo) {
            if (calorias < 100){
                calorias += 10;
            }
            if (calorias > 100) {
                calorias = 100;
            }
            forca -= 2;
            if (forca < 0) {
                forca = 0;
            }

            verificarEstado();
            if(calorias >= 100) {
                System.out.println(nome + " está cheio e não pode comer mais.");
            }
            if (calorias < 100) {
                System.out.println(nome + "comeu");
            }
        } else {
            System.out.println("O animal esta morto.");
        }
    }

    public void correr() {
        if (this.vivo) {
            if (this.calorias <= 0) {
                System.out.println(this.nome + " está exausto e não pode correr.");
                return;
            }

            if (this.forca - 5 < 0) {
                this.forca = 0;
            } else {
                this.forca = this.forca - 5;
            }
            if (this.calorias - 5 < 0) {
                this.calorias = 0;
            } else {
                this.calorias = this.calorias - 5;
            }
            verificarEstado();
            if (this.vivo) {
                System.out.println(this.nome + " correu.");
            }
        } else {
            System.out.println("O animal esta morto.");
        }
    }

    public void dormir() {
        if (this.vivo) {
            if (this.forca +10 > 100) {
                this.forca = 100;
            } else {
                this.forca = this.forca +10;
            }
            if (this.calorias -2 < 0) {
                this.calorias = 0;
            } else {
                this.calorias = this.calorias -2;
            }
            verificarEstado();
            if (forca < 100) {
                System.out.println(this.nome + " dormiu e recuperou 10 de forca.");
            }
            if (forca>=100) {
                System.out.println(this.nome + " Nao esta cansado e nao precisa dormir." );
            }
            if (this.vivo) {
                contador++;
                if (contador == 4) {
                    this.idade += 1;
                    contador = 0;
                    System.out.println("\n" + this.nome + " envelheceu!");
                }
            }
        } else {
            System.out.println("O animal esta morto.");
        }
    }

    public void verificarEstado() {
        if (this.calorias <= 0 || this.forca <= 0) {
            morrer();
        }
    }

    public void mostrarEstado() {
        System.out.println("\nEstado do animal:");
        System.out.println("Nome: " + this.nome);
        System.out.println("Classe: " + this.classe.getNome());
        System.out.println("Familia: " + this.familia.getNome());
        System.out.println("Idade: " + this.idade);
        System.out.println("Vivo: " + this.vivo);
        System.out.println("Calorias: " + this.calorias);
        System.out.println("Forca: " + this.forca);
        System.out.println("-----------------------");
    }

    public boolean estaVivo() {
        if (this.vivo) {
            return true;
        } else {
            System.out.println(this.nome + " esta morto.");
        }
        return false;
    }

}
