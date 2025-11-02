public class Intern extends Employee{

    //Hvordan fungerer denne konstruktøren annerledes fra den vanlige? Hva gjør super og hvorfor er det der?
    public Intern(String name, int idNumber, double salary) {
        super(name, idNumber, salary);
    }

    //Autogenerert med intellij så vil den bruke @Override, hva er dette og hva gjør den
    //Polyformisme - stort ord men ikke så skummelt.
    @Override
    public void iDidWork() {
        System.out.println(getName() + " helped the devs by bringing them some coffee");
    }
}
