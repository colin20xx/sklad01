package net.nco.sklad.controller;

import jakarta.validation.Valid;
import net.nco.sklad.entity.MeasurementUnit;
import net.nco.sklad.services.MeasureService;
import org.hibernate.query.SortDirection;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/measure")
public class MeasureController {

    private final MeasureService measureService;

    public MeasureController(MeasureService measureService) {
        this.measureService = measureService;
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("measureObj") MeasurementUnit measurementUnit, BindingResult bindingResult, Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("activeMenu", "measures");

            model.addAttribute("measures", measureService.getMeasurementUnits("fullName", Sort.Direction.ASC));
            return "/settings_measures";
        }
        measureService.save(measurementUnit);
        return "redirect:/settings/measures";
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable int id) {
        measureService.delete(id);
        return ResponseEntity.ok("ok");
    }
}
