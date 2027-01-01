package com.arakkhapay.fingerprintattendances.controller;

import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.arakkhapay.fingerprintattendances.dto.WorkDto;
import com.arakkhapay.fingerprintattendances.model.EmployeeDeviceModel;
import com.arakkhapay.fingerprintattendances.model.EmployeeModel;
import com.arakkhapay.fingerprintattendances.model.WorkModel;
import com.arakkhapay.fingerprintattendances.repository.EmployeeRepository;
import com.arakkhapay.fingerprintattendances.service.EmployeeDeviceService;
import com.arakkhapay.fingerprintattendances.service.WorkService;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
@Controller
@RequestMapping("")
@RequiredArgsConstructor
public class FingerprintController {
	private final WorkService workSer;
	private final EmployeeRepository repo;
	private final EmployeeDeviceService ser;
	
	@GetMapping("/login")
	public String index(Authentication authentication, Model model,HttpServletRequest request) {
		
		// Browser က Request ပို့လာတဲ့ Ip ကိုယူမယ်
		String requestIp = request.getRemoteAddr();
		
		System.out.println("Browser IP:" + requestIp);
		
		// IP နဲ့ Registered Device ကိုရှာမယ်
		EmployeeDeviceModel device = ser.findEmployeeByIp(requestIp);
		
		if(device !=null) {
			
		}
		
		boolean loggedIn = authentication != null
				&&  authentication.isAuthenticated()
				&& !(authentication instanceof AnonymousAuthenticationToken);
		
		model.addAttribute("loggedIn", loggedIn);
		
		if(loggedIn) {
			String pin = authentication.getName();
			EmployeeModel employee = repo.findByPin(pin).orElseThrow(
					() -> new RuntimeException("Employee not found"));
		model.addAttribute("employeeName", employee.getName());
		}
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