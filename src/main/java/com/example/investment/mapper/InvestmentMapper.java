package com.example.investment.mapper;

import com.example.investment.dto.InvestmentDTO;
import com.example.investment.model.Investment;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import java.util.List;

@Mapper(componentModel = "spring")
public interface InvestmentMapper {

    InvestmentMapper INSTANCE = Mappers.getMapper(InvestmentMapper.class);

    InvestmentDTO toDto(Investment investment);

    Investment toEntity(InvestmentDTO investmentDTO);

    List<InvestmentDTO> toDtoList(List<Investment> investments);
}
