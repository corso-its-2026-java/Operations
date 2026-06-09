package com.its.operations;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("api/operations")
class OperationsController {

    Operazioni op = new Operazioni();

    @GetMapping("/choose/{scelta}")
    public String choose(@PathVariable String scelta, @RequestParam Double num1, @RequestParam Double num2) {
        switch (scelta) {
            case "somma":
                return String.valueOf(op.somma(num1, num2));
            case "sottrazione":
                return String.valueOf(op.sottrazione(num1, num2));
            case "moltiplicazione":
                return String.valueOf(op.moltiplicazione(num1, num2));
            case "divisione":
                return op.divisione(num1, num2);
            case "all":
                return op.allOperations(num1, num2);
            default:
                return "Errore! Scegli un'operazione valida.";
        }
    }
}
