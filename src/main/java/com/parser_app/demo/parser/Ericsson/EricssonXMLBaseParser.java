package com.parser_app.demo.parser.Ericsson;

import com.parser_app.demo.models.ericsson.EricssonCell;
import com.parser_app.demo.models.ericsson.Technology;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public abstract class EricssonXMLBaseParser<T extends EricssonCell> {


    protected abstract Technology getTechnology();
    protected abstract T createNewCellInstance();
    protected abstract String getTechQualifiedName(); //like "es:vsDataGeranCell"
    protected abstract String getTechSpecificQualifiedName(); //like tac,lac
    protected abstract String extractTechSpecificQualifiedName(String cgiString); //extracting the lac from cgi in 2G


    public List<T> parse(File xmlFile) throws Exception {
        List<T> cells = new ArrayList<>();

        SAXParserFactory factory = SAXParserFactory.newInstance();
        factory.setNamespaceAware(true);
        SAXParser saxParser = factory.newSAXParser();

        DefaultHandler handler = new DefaultHandler() {
            T tempCell = null;
            StringBuilder currentValue = new StringBuilder();
            boolean inTechData = false; //if we inside inGeranCell,inUTranCell, inNRCellDU tags
            boolean inPhysicalData = false;

            @Override
            public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException {
                currentValue.setLength(0);

                if ("xn:VsDataContainer".equals(qName)) {
                    String id = attributes.getValue("id");
                    if (id != null && !id.equals("1")) {
                        // Start of a new cell container
                        tempCell = createNewCellInstance();
                        tempCell.setCellName(id);
                        tempCell.setTechnology(getTechnology());
                    } else if ("1".equals(id) && tempCell != null) {
                        // Start of the physical data container for the current cell
                        inPhysicalData = true;
                    }
                } else if (getTechQualifiedName().equals(qName) && tempCell != null) {
                    // Start of the technology-specific data block (2G, 4G, or 5G)
                    inTechData = true;
                }
            }

            @Override
            public void characters(char[] ch, int start, int length) throws SAXException {
                currentValue.append(ch, start, length);
            }

            @Override
            public void endElement(String uri, String localName, String qName) throws SAXException {
                String value = currentValue.toString().trim();
                if (tempCell == null) return;

                if (inTechData) {
                    if (getTechSpecificQualifiedName().equals(qName)) {
                        String extractedId = extractTechSpecificQualifiedName(value);
                        tempCell.setAreaCode(extractedId);
                    } else if (getTechQualifiedName().equals(qName)) {
                        inTechData = false;
                    }
                } else if (inPhysicalData) {
                    switch (qName) {
                        case "es:latitude":
                            tempCell.setLatitude(value);
                            break;
                        case "es:longitude":
                            tempCell.setLongitude(value);
                            break;
                        case "xn:VsDataContainer":
                            // Physical block ends here (cell is complete)
                            cells.add(tempCell);
                            tempCell = null;
                            inPhysicalData = false;
                            break;
                    }
                }
            }
        };

        saxParser.parse(xmlFile, handler);
        return cells;
    }

}