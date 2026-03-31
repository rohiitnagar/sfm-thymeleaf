package com.technerd.sfm_thymeleaf.repo;
import org.springframework.data.jpa.repository.JpaRepository;

import com.technerd.sfm_thymeleaf.entity.Application;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
}