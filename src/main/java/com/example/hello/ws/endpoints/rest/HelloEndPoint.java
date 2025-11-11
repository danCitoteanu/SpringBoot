package com.example.hello.ws.endpoints.rest;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;

@RestController
public class HelloEndPoint {

	@RequestMapping("/")
	public String home() {
		LocalDate date = LocalDate.now();
		LocalTime time = LocalTime.now();
		return "Bine ati venit\n" + "Current Date: " + date + "\nCurrent Time: " + time;
	}

	@GetMapping(path = "/echo") // Compliant
	public String echo(@RequestBody String body) {
		return body;
	}
}
