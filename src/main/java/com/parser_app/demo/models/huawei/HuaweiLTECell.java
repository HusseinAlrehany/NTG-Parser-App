package com.parser_app.demo.models.huawei;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "huawei_LTE_cell_data")
@Data
public class HuaweiLTECell {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;
    private String neName;
    private String neType;
    private String ipAddress1;
    private String ipAddress2;
    private String version;
    private String medPartition;
    private String subareaIp;
    private String timeZone;
    private String physicalLocation;
    private String vendor;
    @Column(columnDefinition = "TEXT")
    private String description;
    private String district;
    private String longitude;
    private String latitude;
    private String capacity;
    private String maintenanceRegion;
    private String neConnectionStatus;
    @Column(name = "base_station_rat")
    private String baseStationRat;
    @Column(name = "base_station_id")
    private String baseStationId;
    @Column(name = "base_station_rnc")
    private String baseStationRnc;
    private String homeSubnet;
    private String productType;
    private String neMaintenanceMode;
    private String creationTime;
    private String connectionTime;
    @Column(name = "password_modified_on")
    private String passwordModifiedOn;
    private String sctpLinkStatus;
    private String sctpLinkStatusReportingTime;
}
