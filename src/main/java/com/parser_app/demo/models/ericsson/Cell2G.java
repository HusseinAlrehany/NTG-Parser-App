package com.parser_app.demo.models.ericsson;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
@Entity
@DiscriminatorValue("_2G")
@Data
@SuperBuilder
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Cell2G extends EricssonCell{

    private String lac;


    @Override
    public void setAreaCode(String areaCode) {
        this.lac = areaCode;
    }
}


