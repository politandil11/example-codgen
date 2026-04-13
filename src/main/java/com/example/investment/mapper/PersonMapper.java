package com.example.investment.mapper;

import com.example.investment.dto.PersonDTO;
import com.example.investment.model.Person;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import java.util.List;

@Mapper(componentModel = "spring")
public interface PersonMapper {

    PersonMapper INSTANCE = Mappers.getMapper(PersonMapper.class);

    PersonDTO toDto(Person person);

    Person toEntity(PersonDTO personDTO);

    List<PersonDTO> toDtoList(List<Person> persons);
}
