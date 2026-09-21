package mediaLibrary;

import javax.xml.parsers.SAXParserFactory;

public class ParserTester {
    static void main() {
        SAXParserFactory spf = SAXParserFactory.newInstance();
        try {
            spf.newSAXParser().parse("mediaLibrary.xml", new TestParser());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
