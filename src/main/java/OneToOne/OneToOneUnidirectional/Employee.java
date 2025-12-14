package OneToOne.OneToOneUnidirectional;

import jakarta.persistence.*;


@Entity
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer empId;
    private String empName;


    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "adhar_id")   // FK here → Employee owns relation
    private Adhar adhar;

    public Employee() {}

    public Employee(String empName) {
        this.empName = empName;
    }

    public Integer getEmpId() {
        return empId;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public Adhar getAdhar() {
        return adhar;
    }

    public void setAdhar(Adhar adhar) {
        this.adhar = adhar;
    }
}

