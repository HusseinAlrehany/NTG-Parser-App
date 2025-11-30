package com.parser_app.demo.repository;

import com.parser_app.demo.models.ericsson.EricssonCell;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EricssonRepository extends JpaRepository<EricssonCell, Long> {
}
