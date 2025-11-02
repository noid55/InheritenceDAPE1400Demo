import java.util.ArrayList;

public class Manager extends Employee {
    //En manager har ansvaret for et team, vi lager en liste som lagrer Employee objekter
    // (men mer riktig at det lagres referanser til employee objekter)
    private ArrayList<Employee> team;

    public Manager(String name, int idNumber, double salary, ArrayList<Employee> team) {
        super(name, idNumber, salary);
        this.team = team;
    }


}
