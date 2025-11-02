public class Developer extends Employee{
    private String programmingLanguage;
    //Hva skjer om vi legger inn denne attributten i Employee istede?
    //Det som er bakdelen med arv,
    //Hvis man tukler med superklassen (Employee) så må man forandre på alle sub klassene også
    public Developer(String name, int idNumber, double salary, String programmingLanguage){
        super(name, idNumber, salary);
        this.programmingLanguage = programmingLanguage;
    }



    //Vektlegg når du har forandret på denne at det er akkurat den samme metoden som i Employee, men vi har forandret på hva den gjør
    @Override
    public void iDidWork() {
        System.out.println(getName() + " skrev kode og så litt på youtube");
    }
    //"Jeg" er ikke en veldig beskrivede tilbakemelding, implementer get/set og skriv ut <navn> variabel istede.
    public void submitCode(){
        iDidWork();
        System.out.println("Så pushed "+ getName() + " koden opp til github dev branch");
    }
}
