package com.google.dev_project.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.google.dev_project.Developer.developer_mgt;

public interface Dev_Repository extends JpaRepository<developer_mgt, Integer> {

}
