package com.RestApi.StudMgmtRestApi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.yaml.snakeyaml.events.Event.ID;

import com.RestApi.StudMgmtRestApi.entity.Student;

//JpaRepository already gives you save(), findById(), findAll(), deleteById() etc.
public interface StudentRepository extends JpaRepository<Student,Integer>{

}
