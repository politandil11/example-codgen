package com.example.investment.mapper;

import com.example.investment.dto.InvestmentDTO;
import com.example.investment.model.Investment;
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
public class InvestmentMapperImpl implements InvestmentMapper {

    @Override
    public InvestmentDTO toDto(Investment investment) {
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

    @Override
    public Investment toEntity(InvestmentDTO investmentDTO) {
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

    @Override
    public List<InvestmentDTO> toDtoList(List<Investment> investments) {
        if ( investments == null ) {
            return null;
        }

        List<InvestmentDTO> list = new ArrayList<InvestmentDTO>( investments.size() );
        for ( Investment investment : investments ) {
            list.add( toDto( investment ) );
        }

        return list;
    }
}
