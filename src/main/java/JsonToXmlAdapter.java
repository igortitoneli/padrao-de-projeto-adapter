public class JsonToXmlAdapter implements JsonParser {

    private final LegacyXmlParser legacy;

    public JsonToXmlAdapter(LegacyXmlParser legacy) {
        this.legacy = legacy;
    }

    @Override
    public String parse(String json) {
        // conversão fake só para exemplo
        String xml = "<json>" + json + "</json>";
        return legacy.parseXml(xml);
    }
}