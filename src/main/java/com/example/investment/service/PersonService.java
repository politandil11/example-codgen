package com.example.investment.service;

import com.example.investment.dto.PersonDTO;
import com.example.investment.mapper.PersonMapper;
import com.example.investment.model.Person;
import com.example.investment.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class PersonService {

    @Autowired
    private PersonRepository personRepository;

    @Autowired
    private PersonMapper personMapper;

    public PersonDTO createPerson(PersonDTO personDTO) {
        Person person = personMapper.toEntity(personDTO);
        person = personRepository.save(person);
        return personMapper.toDto(person);
    }

    public List<PersonDTO> getAllPersons() {
        return personMapper.toDtoList(personRepository.findAll());
    }

    public PersonDTO getPersonById(Long id) {
        return personMapper.toDto(personRepository.findById(id).orElse(null));
    }

    public PersonDTO updatePerson(Long id, PersonDTO personDTO) {
        Person person = personMapper.toEntity(personDTO);
        person.setId(id);
        person = personRepository.save(person);
        return personMapper.toDto(person);
    }

    public void deletePerson(Long id) {
        personRepository.deleteById(id);
    }
}
