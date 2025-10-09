package com.falkenberg.family_guy.repository;

import com.falkenberg.family_guy.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IPeopleRepository extends JpaRepository<Person,Long> {


}
