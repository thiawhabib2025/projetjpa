package com.milia.ventevelos.controller;

import com.milia.ventevelos.repository.StockRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StockController {

    private final StockRepository stockRepository;

    public StockController(StockRepository stockRepository) {
        this.stockRepository = stockRepository;
    }

    @GetMapping("/stocks")
    public String listerStocks(Model model) {
        model.addAttribute("stocks", stockRepository.findStockTotalParProduit());
        return "stocks";
    }
}
