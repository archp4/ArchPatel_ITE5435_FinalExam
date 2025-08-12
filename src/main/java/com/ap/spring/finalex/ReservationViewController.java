package com.ap.spring.finalex;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.ap.spring.finalex.model.ReservationForm;
import com.ap.spring.finalex.service.ReservationService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

@Controller
public class ReservationViewController {
	@Autowired
	private ReservationService service;
	
	@GetMapping("/")
    public String showForm(Model model) {
        model.addAttribute("reservationForm", new ReservationForm());
        return "reservation-form";
    }

    @PostMapping("/")
    @ResponseBody
    public String createReservation(@ModelAttribute ReservationForm form, Model model) {
    	ObjectMapper mapper = new ObjectMapper();
    	mapper.registerModule(new JavaTimeModule());
		try {
			String json = mapper.writeValueAsString(form);
			service.save(form);
			return json;
		} catch (JsonProcessingException e) {
			e.printStackTrace();
		}
        return "Error validating date";
    }
}
