package OneToMany.OneToManyBidirectional;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer deptId;

    private String deptName;


    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL)
    List<Emp> emp = new ArrayList<>();


    public Department() {
    }

    public Department(String deptName, List<Emp> emp) {
        this.deptName = deptName;
        this.emp = emp;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public List<Emp>  getEmp() {
        return emp;
    }

    public void setEmp(List<Emp> emp) {
        this.emp = emp;
    }

    public Integer getDeptId() {
        return deptId;
    }


    public void addEmp(Emp e) {
        emp.add(e);          // set OneToMany side
        e.setDepartment(this); // set ManyToOne side
    }
}
