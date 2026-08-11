package com.klef.soa.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.klef.soa.entity.Magazine;

@Repository
//without this annotation project will not run
public interface MagazineRepository extends JpaRepository<Magazine, Long>
{
	List<Magazine> findByName(String name);

  List<Magazine> findByType(String type);
}