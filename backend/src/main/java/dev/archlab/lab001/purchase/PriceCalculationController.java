package dev.archlab.lab001.purchase;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/lab-001/purchases")
public class PriceCalculationController {

    private final PriceCalculationService priceCalculationService;

    public PriceCalculationController(PriceCalculationService priceCalculationService) {
        this.priceCalculationService = priceCalculationService;
    }

    @PostMapping("/price-calculation")
    public PriceCalculationResponse calculate(@Valid @RequestBody PriceCalculationRequest request) {
        return priceCalculationService.calculate(request);
    }
}
