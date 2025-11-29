public class Atleta {
    private String nome;
    private int medalhaOuro;
    private int medalhaPrata;
    private int medalhaBronze;

    public Atleta(String nome, int medalhaOuro, int medalhaPrata, int medalhaBronze){
        this.nome = nome;
        this.medalhaOuro = medalhaOuro;
        this.medalhaPrata = medalhaPrata;
        this.medalhaBronze = medalhaBronze;
    }

    public String getNome(){return this.nome;}
    public void setNome(String nome){this.nome = nome;}

    public int getMedalhaOuro(){return this.medalhaOuro;}
    public void setMedalhaOuro(int medalhaOuro){this.medalhaOuro = medalhaOuro;}

    public int getMedalhaPrata(){return this.medalhaPrata;}
    public void setMedalhaPrata(int medalhaPrata){this.medalhaPrata = medalhaPrata;}

    public int getMedalhaBronze(){return this.medalhaBronze;}
    public void setMedalhaBronze(int medalhaBronze){this.medalhaBronze = medalhaBronze;}
}
