package com.arakkhapay.fingerprintattendances.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.arakkhapay.fingerprintattendances.dto.SingleTeamDto;
import com.arakkhapay.fingerprintattendances.dto.TeamCountDto;
import com.arakkhapay.fingerprintattendances.model.WorkModel;

public interface WorkRepository extends JpaRepository<WorkModel, Long> {

	// count rankname by work
	// group by w.workက team တစ်ခုချင်းစီကို အုပ်စုခွဲပီးရေ
	// count(w.id) က team တစ်ခုစီမှာ ရှိရေ rank အရီအတွက်ကို ရီတွက်
	@Query("""
			SELECT new com.arakkhapay.fingerprintattendances.dto.TeamCountDto(
			w.rankname,
			w.work,
			COUNT(w.id))
			FROM WorkModel w
			GROUP BY w.rankname, w.work
			""")
	List<TeamCountDto> countRankByTeam();
	
	// work table for single team
	@Query("""
			SELECT new com.arakkhapay.fingerprintattendances.dto.SingleTeamDto(
			w.work,
			COUNT(w.id)
			)
			FROM WorkModel w
			GROUP BY w.work
			""")
			List<SingleTeamDto> countRankBySingleTeam();
	
	// work model update
	List<WorkModel> findByRanknameAndWork(
			String rankname,
			String work);
}
