package com.parser_app.demo.parser.Ericsson;

import com.parser_app.demo.models.ericsson.Cell4G;
import com.parser_app.demo.models.ericsson.Technology;
import org.springframework.stereotype.Component;

@Component
public class Ericsson4GParser extends EricssonXMLBaseParser<Cell4G> {

    @Override
    protected Technology getTechnology() {
        return Technology._4G;
    }

    @Override
    protected Cell4G createNewCellInstance() {
        return new Cell4G();
    }

    @Override
    protected String getTechQualifiedName() {
        return "es:vsDataEUtranCellFDD";
    }

    @Override
    protected String getTechSpecificQualifiedName() {
        return "es:tac";
    }

    //to extract the tac from 4G, 5G
    @Override
    protected String extractTechSpecificQualifiedName(String tacValue) {

        return tacValue;
    }
}