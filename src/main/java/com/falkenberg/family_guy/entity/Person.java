package com.falkenberg.family_guy.entity;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Entity
@Table(name = "PERSON")
@Getter
@Setter
@NoArgsConstructor
@JsonDeserialize
public class Person implements Serializable {

        @Id
        @GeneratedValue(strategy= GenerationType.AUTO)
        @Column(name = "ID")
        private Long id;

        @Column(name = "FAMILY_NAME")
        private String familyName;

        @Column(name = "LAST_NAME")
        private String lastName;

        @Column(name = "STATUS")
        private String status;


}
