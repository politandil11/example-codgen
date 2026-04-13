package com.example.investment.controller;

import com.example.investment.dto.InvestmentDTO;
import com.example.investment.service.InvestmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/investments")
public class InvestmentController {

    @Autowired
    private InvestmentService investmentService;

    @PostMapping
    public ResponseEntity<InvestmentDTO> createInvestment(@RequestBody InvestmentDTO investmentDTO) {
        return ResponseEntity.ok(investmentService.createInvestment(investmentDTO));
    }

    @GetMapping("/person/{personId}")
    public ResponseEntity<List<InvestmentDTO>> getInvestmentsByPersonId(@PathVariable Long personId) {
        return ResponseEntity.ok(investmentService.getInvestmentsByPersonId(personId));
    }

    @GetMapping("/person/{personId}/total")
    public ResponseEntity<Double> calculateTotalInvestedByPerson(@PathVariable Long personId) {
        return ResponseEntity.ok(investmentService.calculateTotalInvestedByPerson(personId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InvestmentDTO> updateInvestment(@PathVariable Long id, @RequestBody InvestmentDTO investmentDTO) {
        return ResponseEntity.ok(investmentService.updateInvestment(id, investmentDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInvestment(@PathVariable Long id) {
        investmentService.deleteInvestment(id);
        return ResponseEntity.noContent().build();
    }
}
