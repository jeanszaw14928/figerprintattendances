package com.arakkhapay.fingerprintattendances.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.arakkhapay.fingerprintattendances.dto.EmployeeDto;
import com.arakkhapay.fingerprintattendances.model.EmployeeModel;
import com.arakkhapay.fingerprintattendances.service.EmployeeService;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/employee")
@RequiredArgsConstructor
public class EmployeeController {

	// employee service
	private final EmployeeService employeeSer;
	@GetMapping({"","/","/list"})
    public String employeePage(Model model) {
		model.addAttribute("employees",employeeSer.employeeList());
		// Form အတွက်
	    model.addAttribute("dto", new EmployeeDto());
	    model.addAttribute("works", employeeSer.worklist());
	    model.addAttribute("formTitle", "Employee အသစ်ထည့်ရန်");
	    model.addAttribute("isEdit", false);
        return "employee/employeelist";
    }
	
	// employee create form
	@GetMapping("/createform")
	public String createForm(Model model) {
		
		model.addAttribute("dto", new EmployeeDto());
		model.addAttribute("works",employeeSer.worklist());
		model.addAttribute("formTitle","Employee အသစ်ထည့်ရန်");
		model.addAttribute("isEdit", false);
		return "employee/employeeform";
	}
	
	// Employee create
	@PostMapping("/create")
	public String create(
			@ModelAttribute EmployeeDto dto,
			RedirectAttributes redirect) {
		employeeSer.create(dto);
		redirect.addFlashAttribute("successMessage","Employee သိမ်းဆည်းခြင်း အောင်မြင်ပါသည်။");
		return "redirect:/employee/list";
	}
	// Employee edit form
	@GetMapping("/edit/{id}")
	public String editForm(
			@PathVariable Long id,
			Model model) {
		EmployeeModel employee = employeeSer.findById(id);
		EmployeeDto dto = new EmployeeDto();
		
		dto.setId(employee.getId());
		dto.setPin(employee.getPin());
		dto.setName(employee.getName());
		dto.setWorkId(employee.getWork().getId());
		dto.setStatus(employee.getStatus());
		
		model.addAttribute("dto", dto);
		model.addAttribute("employees", employeeSer.employeeList());
		model.addAttribute("works", employeeSer.worklist());
		model.addAttribute("formTitle", "Employee ပြုပြင်ရန်");
		model.addAttribute("buttonText", "ပြုပြင်ရန် နှိပ်ပါ");
		model.addAttribute("isEdit", true);
		return "employee/employeeform";
	}
	
	// employee update
	@PostMapping("/edit/{id}")
	public String edit(
			@PathVariable Long id,
			@ModelAttribute EmployeeDto dto,
			RedirectAttributes redirect) {
		dto.setId(id);
		employeeSer.update(dto);
		redirect.addFlashAttribute("successMessage", "Employee ပြုပြင်ခြင်း အောင်မြင်သည်။");
		return "redirect:/employee/list";
	}
	
	//employee delete
	@PostMapping("/delete/{id}")
	public String delete(
			@PathVariable Long id,
			RedirectAttributes redirect) {
		employeeSer.delete(id);
		redirect.addFlashAttribute("successMessage","Employee ဖျက်ခြင်း အောင်မြင်သည်။");
		return "redirect:/employee/list";
	}
}
