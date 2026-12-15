package com.arakkhapay.fingerprintattendances.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.arakkhapay.fingerprintattendances.dto.SingleTeamDto;
import com.arakkhapay.fingerprintattendances.dto.TeamCountDto;
import com.arakkhapay.fingerprintattendances.dto.WorkDto;
import com.arakkhapay.fingerprintattendances.model.WorkModel;
import com.arakkhapay.fingerprintattendances.repository.WorkRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class WorkService {
	// work repo
	private final WorkRepository workrepo;
	
	// work list
	public List<WorkModel> workList(){
		return workrepo.findAll();
	}
	
	// work create
	public WorkModel create(WorkDto dto) {
		WorkModel work = new WorkModel();
		
		work.setRankname(dto.getRankname());
		work.setWork(dto.getWork());
		work.setWorkenum(dto.getWorkenum());
		
		return workrepo.save(work);
	}
	
	// find by id
	public WorkModel findById(Long id) {
		return workrepo.findById(id).orElseThrow(() -> new RuntimeException("work id not found"));
	}
	
	// edit
	public WorkModel edit(Long id,WorkDto dto) {
		
		WorkModel work = findById(id);
		work.setRankname(dto.getRankname());
		work.setWork(dto.getWork());
		work.setWorkenum(dto.getWorkenum());
		return workrepo.save(work);
		
	}
	
	// work rank and work update
	public void editTeam(
			String oldRankname,
			String oldWork,
			WorkDto dto) {
		List<WorkModel> works = workrepo.findByRanknameAndWork(oldRankname, oldWork);
		
		if(works.isEmpty()) {
			throw new RuntimeException("Team not found");
		}
		
		for(WorkModel work : works) {
			work.setRankname(dto.getRankname());
			work.setWork(dto.getWork());
			work.setWorkenum(dto.getWorkenum());
		}
		workrepo.saveAll(works);
	}
	
	// work update list
	public List<WorkModel> findByRanknameAndWork(String rankname, String work){
		return workrepo.findByRanknameAndWork(rankname, work);
	}
	
	// delete
	public void delete(Long id) {
		WorkModel work = findById(id);
		workrepo.delete(work);
	}
	
	// worker count
	public Long workercount() {
		return workrepo.count();
	}
	
	// work rankname and work count
	public List<TeamCountDto> countRankByTeam(){
		return workrepo.countRankByTeam();
	}
	
	// work table for single team
	public List<SingleTeamDto> countRankBySingle(){
		return workrepo.countRankBySingleTeam();
	}
	
}
