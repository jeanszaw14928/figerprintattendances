package com.arakkhapay.fingerprintattendances.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.arakkhapay.fingerprintattendances.dto.WorkDto;
import com.arakkhapay.fingerprintattendances.model.WorkModel;
import com.arakkhapay.fingerprintattendances.service.WorkService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping()
public class WorkController {//

	// work service
	private final WorkService workSer;
	
	// work create form
	@GetMapping("/createform")
	public String createForm(Model model) {
		model.addAttribute("dto", new WorkDto());
		return "work/workform";
	}
	
	// work create
	 @PostMapping("/create")
	    public String create(@ModelAttribute WorkDto dto,RedirectAttributes redirect) {

	        workSer.create(dto);
	        redirect.addFlashAttribute(
	                "successMessage",
	                "သိမ်းဆည်းခြင်း အောင်မြင်ပါသည်။"
	            );


	        return "redirect:/work";
	    }
	 
	 // work edit fomr
	 @GetMapping("/edit/{id}")
	 public String editform(@PathVariable Long id,Model model) {
		 WorkModel work = workSer.findById(id);
		 
		 WorkDto dto = new WorkDto();
		 dto.setId(work.getId());
		 dto.setRankname(work.getRankname());
		 dto.setWork(work.getWork());
		 dto.setWorkenum(work.getWorkenum());
		 
		 model.addAttribute("work",work);
		 model.addAttribute("dto",dto);
		 return "work/worklist";
	 }
	 
	 // work edit
	 @PostMapping("/edit/{id}")
	 public String edit(@PathVariable Long id,
			 @ModelAttribute WorkDto dto) {
		 
		 workSer.edit(id, dto);
		 return "redirect:/work";
	 }
	 
	 // Team edit form က team တစ်ခုနန့် သက်ဆိုင်တဲ့ အရာကိုပဲ လုပ်ချင်လို့
	 @GetMapping("/team-edit/{rankname}/{work}")
	 public String teamEditForm(
			 @PathVariable String rankname,
			 @PathVariable String work,
			 Model model) {
		 List<WorkModel> works = workSer.findByRanknameAndWork(rankname, work);
		 
		 if(works.isEmpty()) {
			 throw new RuntimeException("Team not found");
		 }
		 
		 WorkDto dto = new WorkDto();
		 dto.setRankname(rankname);
		 dto.setWork(work);
		 dto.setWorkenum(works.get(0).getWorkenum());
		 
		 model.addAttribute("works", works);
		 model.addAttribute("dto", dto);		 
		 model.addAttribute("isEdit", true);		 
		 model.addAttribute("formTitle", "Team ပြုပြင်ရန်");
		 // table data ပြန့်ထည့်ခြင်း
		 model.addAttribute("workercount", workSer.workercount());
		 model.addAttribute("teamCounts", workSer.countRankByTeam());
		 model.addAttribute("singleteams", workSer.countRankBySingle());
		// model.addAttribute("buttonText", "Update လုပ်ရန်");
		 model.addAttribute("formAction",
		            "/team-edit/" + rankname + "/" + work);
		 return "work/worklist";
	 }
	 
	 // team update
	 @PostMapping("/team-edit/{rankname}/{work}")
	 public String teamEdit(
			 @PathVariable String rankname,
			 @PathVariable String work,
			 @ModelAttribute WorkDto dto,
			 RedirectAttributes redirect) {
		 workSer.editTeam(rankname, work, dto);
		 
		 redirect.addFlashAttribute("successMessage","Team ပြုပြင်ခြင်း အောင်မြင်သည်။");
		 return "redirect:/work";
	 }
}
