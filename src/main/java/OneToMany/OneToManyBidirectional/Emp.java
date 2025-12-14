package OneToMany.OneToManyBidirectional;

import jakarta.persistence.*;

@Entity
public class Emp {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer empId;

    private String empName;

    @ManyToOne()
    @JoinColumn(name = "dept_id")   // FK column
    private Department department;


    public Emp() {
    }

    public Emp(Integer empId, String empName, Department department) {
        this.empId = empId;
        this.empName = empName;
        this.department = department;
    }


    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public Integer getEmpId() {
        return empId;
    }
}
