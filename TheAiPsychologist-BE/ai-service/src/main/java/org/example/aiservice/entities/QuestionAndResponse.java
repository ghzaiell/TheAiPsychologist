package org.example.aiservice.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class QuestionAndResponse {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    Integer id;

    String question;
    String response;
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "conversation_id")
    Conversation conversation;
}
