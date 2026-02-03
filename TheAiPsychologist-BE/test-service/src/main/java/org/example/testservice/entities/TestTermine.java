package org.example.testservice.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;
@ToString
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class TestTermine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;
    Integer userId ;
    String testName ;
    String result ;
    String categorie ;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(name = "testtermine_question", joinColumns = @JoinColumn(name = "testtermine_id"), inverseJoinColumns = @JoinColumn(name = "question_id"))
    List<Question> answers ;
    public String toString() {
        return "TestTermine [ testName=" + testName +" / question and answers=" + answers + "]";
    }

}
