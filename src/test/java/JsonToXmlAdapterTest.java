import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class JsonToXmlAdapterTest {

    @Test
    public void test() {
        LegacyXmlParser xmlParser = new LegacyXmlParser();
        JsonParser parser = new JsonToXmlAdapter(xmlParser);
        String result = parser.parse("{ \"name\": \"Igor\" }");
        assertEquals("XML Parsed: <json>{ \"name\": \"Igor\" }</json>", result);
    }
}
