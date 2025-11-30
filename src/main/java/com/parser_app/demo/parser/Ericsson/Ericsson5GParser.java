package com.parser_app.demo.parser.Ericsson;

import com.parser_app.demo.models.ericsson.Cell5G;
import com.parser_app.demo.models.ericsson.Technology;
import org.springframework.stereotype.Component;

@Component
public class Ericsson5GParser extends EricssonXMLBaseParser<Cell5G> {
    @Override
    protected Technology getTechnology() {
        return Technology._5G;
    }

    @Override
    protected Cell5G createNewCellInstance() {
        return new Cell5G();
    }

    @Override
    protected String getTechQualifiedName() {
        return "es:vsDataNRCellDU";
    }

    @Override
    protected String getTechSpecificQualifiedName() {
        return "es:nRTAC";
    }

    @Override
    protected String extractTechSpecificQualifiedName(String nRTACValue) {
        return nRTACValue;
    }
}
