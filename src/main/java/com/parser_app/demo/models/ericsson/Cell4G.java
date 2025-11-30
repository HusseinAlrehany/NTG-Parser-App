package com.parser_app.demo.models.ericsson;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
@Entity
@DiscriminatorValue("_4G")
@Data
@SuperBuilder
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Cell4G extends EricssonCell{

    private String tac;

    @Override
    public void setAreaCode(String areaCode) {
        this.tac = areaCode;
    }
}
