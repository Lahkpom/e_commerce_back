package com.blackanvil.ecommerce.color.controller;

import com.blackanvil.ecommerce.color.dto.ColorResponse;
import com.blackanvil.ecommerce.color.service.ColorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/colors")
@RequiredArgsConstructor
public class ColorController {

    private final ColorService colorService;

    @GetMapping
    public ResponseEntity<List<ColorResponse>> getAllColors(
            @RequestParam(defaultValue = "false")
            boolean includeInactive
    ) {
        return ResponseEntity.ok(colorService.getColors(includeInactive));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ColorResponse> getColorById(@PathVariable Long id) {
        return ResponseEntity.ok(colorService.getColorById(id));
    }
}