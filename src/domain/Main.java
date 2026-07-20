package domain;

import sobrecarga.Employee;
import sobrecarga.Manager;
import sobrecarga.Salesman;

public class Main {

    public static void main(String[] args) {

      // instance of olha para hierarquia e verifica se objeto é da instância

        Employee employee = new Employee();
        Manager manager = new Manager();
        Salesman salesman = new Salesman();

        System.out.println(employee instanceof Employee);

    }

}