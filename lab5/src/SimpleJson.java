import java.util.*;

public class SimpleJson {

    private final String s;
    private int i;

    private SimpleJson(String s) {
        this.s = s;
        this.i = 0;
    }

    public static Object parse(String s) {
        return new SimpleJson(s).parseValue();
    }

    private void skip() {
        while (i < s.length() && Character.isWhitespace(s.charAt(i))) i++;
    }

    private char peek() { return s.charAt(i); }

    private Object parseValue() {
        skip();
        if (i >= s.length()) throw new RuntimeException("Unexpected end");
        char c = peek();

        if (c == '{') return parseObject();
        if (c == '[') return parseArray();
        if (c == '"') return parseString();
        if (c == '-' || Character.isDigit(c)) return parseNumber();

        if (s.startsWith("true", i)) { i += 4; return Boolean.TRUE; }
        if (s.startsWith("false", i)) { i += 5; return Boolean.FALSE; }
        if (s.startsWith("null", i)) { i += 4; return null; }

        throw new RuntimeException("Bad JSON at index " + i);
    }

    private Map<String, Object> parseObject() {
        Map<String, Object> map = new LinkedHashMap<>();
        i++; // {
        skip();
        if (peek() == '}') { i++; return map; }

        while (true) {
            skip();
            String key = parseString();
            skip();
            i++; // :
            Object val = parseValue();
            map.put(key, val);
            skip();
            if (peek() == '}') { i++; break; }
            i++; // ,
        }
        return map;
    }

    private List<Object> parseArray() {
        List<Object> list = new ArrayList<>();
        i++; // [
        skip();
        if (peek() == ']') { i++; return list; }

        while (true) {
            Object val = parseValue();
            list.add(val);
            skip();
            if (peek() == ']') { i++; break; }
            i++; // ,
        }
        return list;
    }

    private String parseString() {
        StringBuilder sb = new StringBuilder();
        i++; // opening "
        while (i < s.length()) {
            char c = s.charAt(i++);
            if (c == '"') break;
            if (c == '\\') {
                char n = s.charAt(i++);
                if (n == '"' || n == '\\' || n == '/') sb.append(n);
                else if (n == 'n') sb.append('\n');
                else if (n == 't') sb.append('\t');
                else sb.append(n);
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    private Number parseNumber() {
        int start = i;
        if (peek() == '-') i++;
        while (i < s.length() && Character.isDigit(s.charAt(i))) i++;
        if (i < s.length() && s.charAt(i) == '.') {
            i++;
            while (i < s.length() && Character.isDigit(s.charAt(i))) i++;
            return Double.parseDouble(s.substring(start, i));
        }
        return Integer.parseInt(s.substring(start, i));
    }
}
