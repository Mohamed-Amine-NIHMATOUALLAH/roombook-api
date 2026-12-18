package com.roombook;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    @GetMapping("/health")
    public String health() {
        return "OK";
    }
}
