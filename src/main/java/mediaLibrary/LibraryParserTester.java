package mediaLibrary;

import javax.xml.parsers.SAXParserFactory;

public class LibraryParserTester {
    static void main() {
        SAXParserFactory spf = SAXParserFactory.newInstance();
        try {
            spf.newSAXParser().parse("mediaLibrary.xml", new LibraryParser());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
