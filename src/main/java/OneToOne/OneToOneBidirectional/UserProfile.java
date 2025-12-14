package OneToOne.OneToOneBidirectional;

import jakarta.persistence.*;

@Entity
public class UserProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer profileId;

    private String address;
    private Long phone;

    @OneToOne(mappedBy = "userProfile")
    User user;

    public UserProfile() {
    }

    public UserProfile(Integer profileId, String address, Long phone, User user) {
        this.profileId = profileId;
        this.address = address;
        this.phone = phone;
        this.user = user;
    }


    public Integer getProfileId() {
        return profileId;
    }

    public void setProfileId(Integer profileId) {
        this.profileId = profileId;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Long getPhone() {
        return phone;
    }

    public void setPhone(Long phone) {
        this.phone = phone;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
