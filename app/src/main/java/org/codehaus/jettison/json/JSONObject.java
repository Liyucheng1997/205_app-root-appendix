package org.codehaus.jettison.json;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public class JSONObject {

    /* JADX INFO: renamed from: a */
    public static final Object f2675a = new Null(null);

    /* JADX INFO: renamed from: b */
    private LinkedHashMap f2676b;

    /* JADX INFO: renamed from: org.codehaus.jettison.json.JSONObject$1 */
    class C06691 {
    }

    static class Null {
        private Null() {
        }

        Null(C06691 c06691) {
            this();
        }

        protected final Object clone() {
            return this;
        }

        public boolean equals(Object obj) {
            return obj == null || obj == this;
        }

        public String toString() {
            return "null";
        }
    }

    public JSONObject() {
        this.f2676b = new LinkedHashMap();
    }

    public JSONObject(String str) throws JSONException {
        this(new JSONTokener(str));
    }

    /* JADX WARN: Switch 'out' block B:7:0x0015 for B:15:0x0045 already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:7:0x0015 for B:8:0x0019 already processed. Defaulting to fallback option. */
    public JSONObject(JSONTokener jSONTokener) throws JSONException {
        this();
        if (jSONTokener.m1631d() != '{') {
            throw jSONTokener.m1627a("A JSONObject text must begin with '{'");
        }
        while (true) {
            switch (jSONTokener.m1631d()) {
                case 0:
                    throw jSONTokener.m1627a("A JSONObject text must end with '}'");
                case '}':
                    return;
                default:
                    jSONTokener.m1628a();
                    String string = jSONTokener.m1632e().toString();
                    char cM1631d = jSONTokener.m1631d();
                    if (cM1631d == '=') {
                        if (jSONTokener.m1630c() != '>') {
                            jSONTokener.m1628a();
                        }
                    } else if (cM1631d != ':') {
                        throw jSONTokener.m1627a("Expected a ':' after a key");
                    }
                    m1613a(string, jSONTokener.m1632e());
                    switch (jSONTokener.m1631d()) {
                        case ',':
                        case ';':
                            if (jSONTokener.m1631d() == '}') {
                                return;
                            } else {
                                jSONTokener.m1628a();
                            }
                            break;
                        case '}':
                            return;
                        default:
                            throw jSONTokener.m1627a("Expected a ',' or '}'");
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m1606a(Number number) throws JSONException {
        if (number == null) {
            throw new JSONException("Null pointer");
        }
        m1607a((Object) number);
        String string = number.toString();
        if (string.indexOf(46) <= 0 || string.indexOf(101) >= 0 || string.indexOf(69) >= 0) {
            return string;
        }
        while (string.endsWith("0")) {
            string = string.substring(0, string.length() - 1);
        }
        return string.endsWith(".") ? string.substring(0, string.length() - 1) : string;
    }

    /* JADX INFO: renamed from: a */
    static void m1607a(Object obj) throws JSONException {
        if (obj != null) {
            if (obj instanceof Double) {
                if (((Double) obj).isInfinite() || ((Double) obj).isNaN()) {
                    throw new JSONException("JSON does not allow non-finite numbers");
                }
            } else if (obj instanceof Float) {
                if (((Float) obj).isInfinite() || ((Float) obj).isNaN()) {
                    throw new JSONException("JSON does not allow non-finite numbers.");
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    static String m1608b(Object obj) throws JSONException {
        if (obj == null || obj.equals(null)) {
            return "null";
        }
        if (!(obj instanceof JSONString)) {
            if (obj instanceof Number) {
                return m1606a((Number) obj);
            }
            return ((obj instanceof Boolean) || (obj instanceof JSONObject) || (obj instanceof JSONArray)) ? obj.toString() : m1609k(obj.toString());
        }
        try {
            String strM1624a = ((JSONString) obj).m1624a();
            if (strM1624a instanceof String) {
                return strM1624a;
            }
            throw new JSONException(new StringBuffer().append("Bad value from toJSONString: ").append((Object) strM1624a).toString());
        } catch (Exception e) {
            throw new JSONException(e);
        }
    }

    /* JADX INFO: renamed from: k */
    public static String m1609k(String str) {
        if (str == null || str.length() == 0) {
            return "\"\"";
        }
        int length = str.length();
        StringBuffer stringBuffer = new StringBuffer(length + 4);
        stringBuffer.append('\"');
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            switch (cCharAt) {
                case '\b':
                    stringBuffer.append("\\b");
                    break;
                case '\t':
                    stringBuffer.append("\\t");
                    break;
                case '\n':
                    stringBuffer.append("\\n");
                    break;
                case '\f':
                    stringBuffer.append("\\f");
                    break;
                case '\r':
                    stringBuffer.append("\\r");
                    break;
                case '\"':
                case '\\':
                    stringBuffer.append('\\');
                    stringBuffer.append(cCharAt);
                    break;
                case '/':
                    stringBuffer.append('\\');
                    stringBuffer.append(cCharAt);
                    break;
                default:
                    if (cCharAt < ' ') {
                        String string = new StringBuffer().append("000").append(Integer.toHexString(cCharAt)).toString();
                        stringBuffer.append(new StringBuffer().append("\\u").append(string.substring(string.length() - 4)).toString());
                    } else {
                        stringBuffer.append(cCharAt);
                    }
                    break;
            }
        }
        stringBuffer.append('\"');
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    public Object m1610a(String str) throws JSONException {
        Object objM1622j = m1622j(str);
        if (objM1622j == null) {
            throw new JSONException(new StringBuffer().append("JSONObject[").append(m1609k(str)).append("] not found.").toString());
        }
        return objM1622j;
    }

    /* JADX INFO: renamed from: a */
    public Iterator m1611a() {
        return this.f2676b.keySet().iterator();
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m1612a(String str, int i) throws JSONException {
        m1613a(str, new Integer(i));
        return this;
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m1613a(String str, Object obj) throws JSONException {
        if (str == null) {
            throw new JSONException("Null key.");
        }
        if (obj != null) {
            m1607a(obj);
            this.f2676b.put(str, obj);
        } else {
            m1623l(str);
        }
        return this;
    }

    /* JADX INFO: renamed from: b */
    public double m1614b(String str) throws JSONException {
        Object objM1610a = m1610a(str);
        try {
            return objM1610a instanceof Number ? ((Number) objM1610a).doubleValue() : Double.valueOf((String) objM1610a).doubleValue();
        } catch (Exception e) {
            throw new JSONException(new StringBuffer().append("JSONObject[").append(m1609k(str)).append("] is not a number.").toString());
        }
    }

    /* JADX INFO: renamed from: c */
    public int m1615c(String str) throws JSONException {
        Object objM1610a = m1610a(str);
        return objM1610a instanceof Number ? ((Number) objM1610a).intValue() : (int) m1614b(str);
    }

    /* JADX INFO: renamed from: d */
    public JSONArray m1616d(String str) throws JSONException {
        Object objM1610a = m1610a(str);
        if (objM1610a instanceof JSONArray) {
            return (JSONArray) objM1610a;
        }
        throw new JSONException(new StringBuffer().append("JSONObject[").append(m1609k(str)).append("] is not a JSONArray.").toString());
    }

    /* JADX INFO: renamed from: e */
    public JSONObject m1617e(String str) throws JSONException {
        Object objM1610a = m1610a(str);
        if (objM1610a instanceof JSONObject) {
            return (JSONObject) objM1610a;
        }
        throw new JSONException(new StringBuffer().append("JSONObject[").append(m1609k(str)).append("] is not a JSONObject.").toString());
    }

    /* JADX INFO: renamed from: f */
    public long m1618f(String str) throws JSONException {
        Object objM1610a = m1610a(str);
        return objM1610a instanceof Number ? ((Number) objM1610a).longValue() : (long) m1614b(str);
    }

    /* JADX INFO: renamed from: g */
    public String m1619g(String str) throws JSONException {
        return m1610a(str).toString();
    }

    /* JADX INFO: renamed from: h */
    public boolean m1620h(String str) {
        return this.f2676b.containsKey(str);
    }

    /* JADX INFO: renamed from: i */
    public boolean m1621i(String str) {
        return f2675a.equals(m1622j(str));
    }

    /* JADX INFO: renamed from: j */
    public Object m1622j(String str) {
        if (str == null) {
            return null;
        }
        return this.f2676b.get(str);
    }

    /* JADX INFO: renamed from: l */
    public Object m1623l(String str) {
        return this.f2676b.remove(str);
    }

    public String toString() {
        try {
            Iterator itM1611a = m1611a();
            StringBuffer stringBuffer = new StringBuffer("{");
            while (itM1611a.hasNext()) {
                if (stringBuffer.length() > 1) {
                    stringBuffer.append(',');
                }
                Object next = itM1611a.next();
                stringBuffer.append(m1609k(next.toString()));
                stringBuffer.append(':');
                stringBuffer.append(m1608b(this.f2676b.get(next)));
            }
            stringBuffer.append('}');
            return stringBuffer.toString();
        } catch (Exception e) {
            return null;
        }
    }
}
