package app.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
@Builder

public class Person
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;

    // Relationer 1:1

    @OneToOne(mappedBy="person", cascade = CascadeType.ALL)
    private PersonDetail personDetail;

    // Relationer 1:m

    @OneToMany(mappedBy = "person", cascade = CascadeType.ALL)
    @Builder.Default  // <---- This one is necessary with @Builder
    private Set<Fee> fees = new HashSet<>();

    @OneToMany(mappedBy = "person", cascade = CascadeType.PERSIST)
    @Builder.Default
    private Set<PersonEvent> events = new HashSet<>();


    // Uni-directional add

    public void addEvent(Person person, Event event, LocalDate signupDate, int eventFee){

        PersonEvent personEvent = new PersonEvent(person, event, signupDate, eventFee);
        this.events.add(personEvent);
    }


    // Bi-directional update

    public void addPersonDetail(PersonDetail personDetail)
    {
        this.personDetail = personDetail;
        if (personDetail != null)
        {
            personDetail.setPerson(this);
        }
    }

    public void addFee(Fee fee)
    {
        this.fees.add(fee);
        if (fee != null)
        {
            fee.setPerson(this);
        }
    }

}
