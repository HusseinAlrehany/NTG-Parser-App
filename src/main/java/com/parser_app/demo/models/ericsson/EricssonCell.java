package com.parser_app.demo.models.ericsson;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;


@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "technology", discriminatorType = DiscriminatorType.STRING)
@Data
@SuperBuilder
@NoArgsConstructor
public abstract class EricssonCell {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String cellName;
    private String longitude;
    private String latitude;

    private String cellId;
    private String siteName;

    @Enumerated(EnumType.STRING)
    @Column(insertable = false, updatable = false, columnDefinition = "VARCHAR(20)")
    private Technology technology;

    //area code is LAC for 2G, TAC for 4g, 5G
    public abstract void setAreaCode(String areaCode);
}
