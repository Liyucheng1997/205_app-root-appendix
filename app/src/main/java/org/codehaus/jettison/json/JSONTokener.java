package org.codehaus.jettison.json;

import com.tencent.p037mm.sdk.ConstantsUI;

/* JADX INFO: loaded from: classes.dex */
public class JSONTokener {

    /* JADX INFO: renamed from: a */
    private int f2677a = 0;

    /* JADX INFO: renamed from: b */
    private String f2678b;

    public JSONTokener(String str) {
        this.f2678b = str;
    }

    /* JADX INFO: renamed from: a */
    public String m1625a(char c) throws JSONException {
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            char cM1630c = m1630c();
            switch (cM1630c) {
                case 0:
                case '\n':
                case '\r':
                    throw m1627a("Unterminated string");
                case '\\':
                    char cM1630c2 = m1630c();
                    switch (cM1630c2) {
                        case 'b':
                            stringBuffer.append('\b');
                            break;
                        case 'f':
                            stringBuffer.append('\f');
                            break;
                        case 'n':
                            stringBuffer.append('\n');
                            break;
                        case 'r':
                            stringBuffer.append('\r');
                            break;
                        case 't':
                            stringBuffer.append('\t');
                            break;
                        case 'u':
                            stringBuffer.append((char) Integer.parseInt(m1626a(4), 16));
                            break;
                        case 'x':
                            stringBuffer.append((char) Integer.parseInt(m1626a(2), 16));
                            break;
                        default:
                            stringBuffer.append(cM1630c2);
                            break;
                    }
                    break;
                default:
                    if (cM1630c == c) {
                        return stringBuffer.toString();
                    }
                    stringBuffer.append(cM1630c);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public String m1626a(int i) throws JSONException {
        int i2 = this.f2677a;
        int i3 = i2 + i;
        if (i3 >= this.f2678b.length()) {
            throw m1627a("Substring bounds error");
        }
        this.f2677a += i;
        return this.f2678b.substring(i2, i3);
    }

    /* JADX INFO: renamed from: a */
    public JSONException m1627a(String str) {
        return new JSONException(new StringBuffer().append(str).append(toString()).toString());
    }

    /* JADX INFO: renamed from: a */
    public void m1628a() {
        if (this.f2677a > 0) {
            this.f2677a--;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m1629b() {
        return this.f2677a < this.f2678b.length();
    }

    /* JADX INFO: renamed from: c */
    public char m1630c() {
        if (!m1629b()) {
            return (char) 0;
        }
        char cCharAt = this.f2678b.charAt(this.f2677a);
        this.f2677a++;
        return cCharAt;
    }

    /* JADX INFO: renamed from: d */
    public char m1631d() throws JSONException {
        char cM1630c;
        char cM1630c2;
        while (true) {
            char cM1630c3 = m1630c();
            if (cM1630c3 == '/') {
                switch (m1630c()) {
                    case '*':
                        while (true) {
                            char cM1630c4 = m1630c();
                            if (cM1630c4 == 0) {
                                throw m1627a("Unclosed comment.");
                            }
                            if (cM1630c4 == '*') {
                                if (m1630c() == '/') {
                                }
                                m1628a();
                                break;
                            }
                        }
                        break;
                    case '/':
                        do {
                            cM1630c = m1630c();
                            if (cM1630c == '\n' || cM1630c == '\r') {
                            }
                            break;
                        } while (cM1630c != 0);
                        break;
                    default:
                        m1628a();
                        return '/';
                }
            } else if (cM1630c3 == '#') {
                do {
                    cM1630c2 = m1630c();
                    if (cM1630c2 == '\n' || cM1630c2 == '\r') {
                        break;
                    }
                } while (cM1630c2 != 0);
            } else if (cM1630c3 == 0 || cM1630c3 > ' ') {
                return cM1630c3;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public Object m1632e() throws JSONException {
        char cM1631d = m1631d();
        switch (cM1631d) {
            case '\"':
            case '\'':
                return m1625a(cM1631d);
            case '[':
                m1628a();
                return new JSONArray(this);
            case '{':
                m1628a();
                return new JSONObject(this);
            default:
                StringBuffer stringBuffer = new StringBuffer();
                char cM1630c = cM1631d;
                while (cM1630c >= ' ' && ",:]}/\\\"[{;=#".indexOf(cM1630c) < 0) {
                    stringBuffer.append(cM1630c);
                    cM1630c = m1630c();
                }
                m1628a();
                String strTrim = stringBuffer.toString().trim();
                if (strTrim.equals(ConstantsUI.PREF_FILE_PATH)) {
                    throw m1627a("Missing value.");
                }
                if (strTrim.equalsIgnoreCase("true")) {
                    return Boolean.TRUE;
                }
                if (strTrim.equalsIgnoreCase("false")) {
                    return Boolean.FALSE;
                }
                if (strTrim.equalsIgnoreCase("null")) {
                    return JSONObject.f2675a;
                }
                if ((cM1631d < '0' || cM1631d > '9') && cM1631d != '.' && cM1631d != '-' && cM1631d != '+') {
                    return strTrim;
                }
                if (cM1631d == '0') {
                    if (strTrim.length() <= 2 || !(strTrim.charAt(1) == 'x' || strTrim.charAt(1) == 'X')) {
                        try {
                            return new Integer(Integer.parseInt(strTrim, 8));
                        } catch (Exception e) {
                        }
                    } else {
                        try {
                            return new Integer(Integer.parseInt(strTrim.substring(2), 16));
                        } catch (Exception e2) {
                        }
                    }
                }
                try {
                    return new Integer(strTrim);
                } catch (Exception e3) {
                    try {
                        return new Long(strTrim);
                    } catch (Exception e4) {
                        try {
                            return new Double(strTrim);
                        } catch (Exception e5) {
                            return strTrim;
                        }
                    }
                }
        }
    }

    public String toString() {
        return new StringBuffer().append(" at character ").append(this.f2677a).append(" of ").append(this.f2678b).toString();
    }
}
