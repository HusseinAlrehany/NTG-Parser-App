package com.parser_app.demo.models.huawei;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "huawei_GSM_cell_data")
@Data
public class HuaweiGSMCell {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id")
    private Long id;
    @Column(name = "ne_name")
    private String neName;
    @Column(name = "site_index")
    private String siteIndex;
    @Column(name = "site_name")
    private String siteName;
    @Column(name = "cell_index")
    private String cellIndex;
    @Column(name = "cell_name")
    private String cellName;

    @Enumerated(EnumType.STRING)
    @Column(name = "activity_status")
    private ActivityStatus activityStatus;
    @Column(name = "CI")
    private Integer CI;
    @Column(name = "BASEI")
    private Integer baseI;
    @Column(name = "NI")
    private Integer nI;
    @Column(name = "BCCHNO")
    private Integer bcchno;
    @Column(name = "freq_seg")
    private String frqSeg;
    @Enumerated(EnumType.STRING)
    @Column(name = "bulk_status")
    private BulkStatus bulkStatus;
    @Column(name = "hop_hsn")
    private Integer hopHSN;
    @Column(name = "hop_tsc")
    private Integer hopTSC;
    @Column(name = "hop_index")
    private Integer hopIndex;
    @Column(name = "lac")
    private Integer lac;

}
