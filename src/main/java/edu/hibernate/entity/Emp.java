package edu.hibernate.entity;
import jakarta.persistence.*;
import lombok.*;

//persistence class to be be managed by hibernate
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Entity
@Table(name="binitoracle")
public class Emp {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="myid")
    private int id;
    @Column(name="myname",unique = true,length = 10)
    private String name;
    @Column(name="myaddres",length = 400)
    private String address;

    public Emp(String name, String address) {
        this.name = name;
        this.address = address;
    }
}
