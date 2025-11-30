package com.parser_app.demo.parser.Ericsson;

import com.parser_app.demo.models.ericsson.Cell2G;
import com.parser_app.demo.models.ericsson.Technology;
import org.springframework.stereotype.Component;

@Component
public class Ericsson2GParser extends EricssonXMLBaseParser<Cell2G> {
    @Override
    protected Technology getTechnology() {
        return Technology._2G;
    }

    @Override
    protected Cell2G createNewCellInstance() {
        return new Cell2G();
    }

    @Override
    protected String getTechQualifiedName() {
        return "es:vsDataGeranCell";
    }

    @Override
    protected String getTechSpecificQualifiedName() {
        return "es:cgi";
    }

    //to extract the lac in 2g
    @Override
    protected String extractTechSpecificQualifiedName(String cgiString) {
        if (cgiString == null) return null;
        try {
            String[] parts = cgiString.split("-");
            // the lac is the third part of the cgi
            return parts.length > 2 ? parts[2] : null;
        } catch (Exception e) {
            return null;
        }
    }
}
