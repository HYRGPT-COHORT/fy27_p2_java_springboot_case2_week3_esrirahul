package com.its.projectservice.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.its.projectservice.entity.Project;

public interface ProjectRepository  extends JpaRepository<Project,Long>{
	List<Project> findByProjectOwner(Long projectOwner);
	Optional<Project> findByProjectName(String projectName);
	
}
