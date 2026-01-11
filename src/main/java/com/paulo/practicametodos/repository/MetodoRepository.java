package com.paulo.practicametodos.repository;

import com.paulo.practicametodos.entity.MetodoEntity;
import org.springframework.data.repository.CrudRepository;

public interface MetodoRepository extends CrudRepository<MetodoEntity, Long> {
}
