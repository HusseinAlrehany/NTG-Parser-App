package com.parser_app.demo.repository;

import com.parser_app.demo.models.huawei.HuaweiLTECell;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HuaweiLTECellRepo extends JpaRepository<HuaweiLTECell, Long> {
}
