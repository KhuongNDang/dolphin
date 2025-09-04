package app.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
@Builder


public class PersonEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @ManyToOne()
    private Person person;
    @ManyToOne()
    private Event event;
    private LocalDate signupDate;
    private int eventFee;

    public PersonEvent(Person person, Event event, LocalDate signupDate, int eventFee) {
        this.person = person;
        this.event = event;
        this.signupDate = signupDate;
        this.eventFee = eventFee;
    }
}
