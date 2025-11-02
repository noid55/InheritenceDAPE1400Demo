import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        /*Prosessen:
        Employee -> Developer -> Main -> intern -> ArrayList -> Manager -> Ekstra
        Lager først Employee klassen, forklarer litt rundt arv hva det er hvorfor det er nyttig.
        Implementerer konstruktøren, forklarer at så langt er det ingen forskjell på denne klassen og en helt vanlig klasse
        Implementerer iDidWork() metoden, denne danner fundamentet for alle subklassene sine metoder.

        Nå kan vi starte med selve Arv biten, lager en Developer, legger til hvilket språk de koder i som en attributt.
        Lager konstruktøren, her blir ting annerledes og må forklare hvordan dette fungerer. Hva betyr super?
        Forandrer på iDidWork() metoden (viser polyformiseme og forklarer hva det effektivt sett betyr

        Trinnvis i mens de forskjellige klassene implementeres vises det hvordan de fungerer i main her.
        Og hva som blir annerledes med de (de utfører forskjellige arbeidsprosesser)

        Implementere intern og vise hvordan de forskjellige klassene (dev, intern, emp) kan bli lagret i en felles ArrayList
        Lage en manager som har ansvaret for teamet.
        Kanskje vise hvordan toString fungerer eller eventuelt lage en reportStatus metode,
        også printe ut alle Emps i arraylisten med en forloop og/eller foreach
        *
        */
        Employee employee1 = new Employee("Tom", 1, 100);
        System.out.println(employee1);

        System.out.println("Employee: ");
        employee1.iDidWork();
        System.out.println();
        Developer dev1 = new Developer("Hilde", 2, 150, "Java");
        System.out.println("Developer: ");
        dev1.iDidWork();
        dev1.submitCode();

        System.out.println();
        System.out.println("Intern: ");
        Intern intern1 = new Intern("Jens", 3, 50);
        intern1.iDidWork();

        //Vi kan lagre alle forskjellige subklasser av Employee i samme ArrayList, dette er nyttig :)
        ArrayList<Employee> team = new ArrayList<>();
        team.add(employee1);
        team.add(dev1);
        team.add(intern1);

        //Kan gå gjennom for løkke og foreach eventuelt, vise at de er ekvivalente
        for (int i = 0; i < team.size(); i++) {
            System.out.println(team.get(i));
        }

        //Denne er helt lik den over
//        for (Employee employee : team) {
//            System.out.println(employee);
//        }
    }
}
