package com.arakkhapay.fingerprintattendances.controller;

import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.arakkhapay.fingerprintattendances.dto.WorkDto;
import com.arakkhapay.fingerprintattendances.model.WorkModel;
import com.arakkhapay.fingerprintattendances.service.WorkService;

import lombok.RequiredArgsConstructor;
@Controller
@RequestMapping("")
@RequiredArgsConstructor
public class FingerprintController {
	private final WorkService workSer;
	@GetMapping("/login")
	public String index(Authentication authentication, Model model) {

	    System.out.println("========== LOGIN DEBUG ==========");

	    System.out.println("Authentication: " + authentication);

	    System.out.println("Is Authenticated: "
	            + (authentication != null && authentication.isAuthenticated()));

	    System.out.println("Principal: "
	            + (authentication != null ? authentication.getPrincipal() : "NULL"));

	    boolean loggedIn = authentication != null
	            && authentication.isAuthenticated()
	            && !(authentication instanceof AnonymousAuthenticationToken);

	    System.out.println("LOGIN STATUS: " + loggedIn);

	    model.addAttribute("loggedIn", loggedIn);

	    return "index";
	}
	@GetMapping( "/dashboard")
    public String dashboard(Model model) {
		model.addAttribute("dto", new WorkDto());
        return "dashboard";
    }  

    @GetMapping("/work")
    public String workPage(Model model) {
    	
    		model.addAttribute("dto", new WorkDto());
    		model.addAttribute("workercount",workSer.workercount());
    		// team card
    		model.addAttribute("teamCounts", workSer.countRankByTeam());
    		// single team
    		model.addAttribute("singleteams", workSer.countRankBySingle());
    		
    		 model.addAttribute("formTitle", "Work အသစ်ထည့်ရန်");
    		    model.addAttribute("buttonText", "သိမ်းဆည်းရန်");
    		    model.addAttribute("formAction", "/create");
    		    
    		    model.addAttribute("isEdit", false);
        return "work/worklist";
    }
}