package com.example.investment.service;

import com.example.investment.dto.InvestmentDTO;
import com.example.investment.mapper.InvestmentMapper;
import com.example.investment.model.Investment;
import com.example.investment.repository.InvestmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class InvestmentService {

    @Autowired
    private InvestmentRepository investmentRepository;

    @Autowired
    private InvestmentMapper investmentMapper;

    public InvestmentDTO createInvestment(InvestmentDTO investmentDTO) {
        Investment investment = investmentMapper.toEntity(investmentDTO);
        investment = investmentRepository.save(investment);
        return investmentMapper.toDto(investment);
    }

    public List<InvestmentDTO> getInvestmentsByPersonId(Long personId) {
        return investmentMapper.toDtoList(investmentRepository.findByPersonId(personId));
    }

    public Double calculateTotalInvestedByPerson(Long personId) {
        return investmentRepository.findByPersonId(personId).stream().mapToDouble(Investment::getAmountUSD).sum();
    }

    public InvestmentDTO updateInvestment(Long id, InvestmentDTO investmentDTO) {
        Investment investment = investmentMapper.toEntity(investmentDTO);
        investment.setId(id);
        investment = investmentRepository.save(investment);
        return investmentMapper.toDto(investment);
    }

    public void deleteInvestment(Long id) {
        investmentRepository.deleteById(id);
    }
}
