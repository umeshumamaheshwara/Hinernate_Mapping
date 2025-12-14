package OneToOne.OneToOneUnidirectional;


import jakarta.persistence.*;

@Entity
public class Adhar {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;   // Primary key only

    private Long adharNo;


    public Adhar() {
    }

    public Adhar(Integer id, Long adharNo) {
        this.id = id;
        this.adharNo = adharNo;
    }

    public Long getAdharNo() {
        return adharNo;
    }

    public void setAdharNo(Long adharNo) {
        this.adharNo = adharNo;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }
}