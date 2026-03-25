package com.istad.springdataJpa.repository;

import com.istad.springdataJpa.domain.OrderLine;
import org.springframework.data.repository.CrudRepository;

public interface OrderLineRepository extends CrudRepository<OrderLine, Integer> {

}
