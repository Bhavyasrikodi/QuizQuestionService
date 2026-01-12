package com.personal.questionService.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.personal.questionService.model.Question;



@Repository
public interface QuestionRepository extends JpaRepository<Question,Integer>{

	public List<Question> findByCategory(String category);
	
	@Query(value="SELECT q.id FROM question q where q.category=? order by RANDOM() LIMIT ?",nativeQuery=true)
	List<Integer> findRandomQuestionsByCategory(String category,int numQ);

}
