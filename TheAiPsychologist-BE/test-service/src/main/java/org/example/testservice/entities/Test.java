package org.example.testservice.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Test {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;
    String name ;
    String description;
    String category ;
    Integer useNumber ;

    @OneToMany(mappedBy = "test",cascade = CascadeType.ALL)
    List<Question> questions ;

}
