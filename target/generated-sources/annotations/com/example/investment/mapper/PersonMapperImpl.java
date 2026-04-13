package com.example.investment.mapper;

import com.example.investment.dto.InvestmentDTO;
import com.example.investment.dto.PersonDTO;
import com.example.investment.model.Investment;
import com.example.investment.model.Person;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-19T14:42:11-0300",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.38.0.v20240524-2033, environment: Java 22.0.1 (Eclipse Adoptium)"
)
@Component
public class PersonMapperImpl implements PersonMapper {

    @Override
    public PersonDTO toDto(Person person) {
        if ( person == null ) {
            return null;
        }

        PersonDTO personDTO = new PersonDTO();

        personDTO.setId( person.getId() );
        personDTO.setFullName( person.getFullName() );
        personDTO.setEmail( person.getEmail() );
        personDTO.setTaxId( person.getTaxId() );
        personDTO.setInvestments( investmentListToInvestmentDTOList( person.getInvestments() ) );

        return personDTO;
    }

    @Override
    public Person toEntity(PersonDTO personDTO) {
        if ( personDTO == null ) {
            return null;
        }

        Person person = new Person();

        person.setId( personDTO.getId() );
        person.setFullName( personDTO.getFullName() );
        person.setEmail( personDTO.getEmail() );
        person.setTaxId( personDTO.getTaxId() );
        person.setInvestments( investmentDTOListToInvestmentList( personDTO.getInvestments() ) );

        return person;
    }

    @Override
    public List<PersonDTO> toDtoList(List<Person> persons) {
        if ( persons == null ) {
            return null;
        }

        List<PersonDTO> list = new ArrayList<PersonDTO>( persons.size() );
        for ( Person person : persons ) {
            list.add( toDto( person ) );
        }

        return list;
    }

    protected InvestmentDTO investmentToInvestmentDTO(Investment investment) {
        if ( investment == null ) {
            return null;
        }

        InvestmentDTO investmentDTO = new InvestmentDTO();

        investmentDTO.setId( investment.getId() );
        investmentDTO.setType( investment.getType() );
        investmentDTO.setAmountUSD( investment.getAmountUSD() );
        investmentDTO.setInvestmentDate( investment.getInvestmentDate() );

        return investmentDTO;
    }

    protected List<InvestmentDTO> investmentListToInvestmentDTOList(List<Investment> list) {
        if ( list == null ) {
            return null;
        }

        List<InvestmentDTO> list1 = new ArrayList<InvestmentDTO>( list.size() );
        for ( Investment investment : list ) {
            list1.add( investmentToInvestmentDTO( investment ) );
        }

        return list1;
    }

    protected Investment investmentDTOToInvestment(InvestmentDTO investmentDTO) {
        if ( investmentDTO == null ) {
            return null;
        }

        Investment investment = new Investment();

        investment.setId( investmentDTO.getId() );
        investment.setType( investmentDTO.getType() );
        investment.setAmountUSD( investmentDTO.getAmountUSD() );
        investment.setInvestmentDate( investmentDTO.getInvestmentDate() );

        return investment;
    }

    protected List<Investment> investmentDTOListToInvestmentList(List<InvestmentDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<Investment> list1 = new ArrayList<Investment>( list.size() );
        for ( InvestmentDTO investmentDTO : list ) {
            list1.add( investmentDTOToInvestment( investmentDTO ) );
        }

        return list1;
    }
}
