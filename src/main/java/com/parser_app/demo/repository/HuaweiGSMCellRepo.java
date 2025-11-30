package com.parser_app.demo.repository;

import com.parser_app.demo.models.huawei.HuaweiGSMCell;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HuaweiGSMCellRepo extends JpaRepository<HuaweiGSMCell, Long> {
}
