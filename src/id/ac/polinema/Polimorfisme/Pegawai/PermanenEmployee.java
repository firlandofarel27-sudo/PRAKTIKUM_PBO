package id.ac.polinema.Polimorfisme.Pegawai;

public class PermanenEmployee extends Employee implements Payable {
    private int salary;

    public PermanenEmployee(String name, int salary) {
        super(name);
        this.salary = salary;
    }

    public int getsalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    @Override 
    public int getPaymentAmount() {
        return (int) (salary + 0.05 * salary);
    }

    @Override 
    public String getEmployeeInfo() {
        String info = super.getEmployeeInfo() + "\n";
        info += "Registered as permanen employee with salary " + salary + "\n";
        return info;
    }
}
