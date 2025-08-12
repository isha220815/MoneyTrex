package com.acro.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.acro.entity.ExpenseLimiters;

@Repository
public interface ExpenseLimitersRepository extends JpaRepository<ExpenseLimiters, Integer> {

}
