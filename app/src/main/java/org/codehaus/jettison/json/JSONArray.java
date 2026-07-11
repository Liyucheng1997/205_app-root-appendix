package org.codehaus.jettison.json;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class JSONArray {

    /* JADX INFO: renamed from: a */
    private ArrayList f2673a;

    public JSONArray() {
        this.f2673a = new ArrayList();
    }

    /* JADX WARN: Switch 'out' block B:10:0x001e for B:14:0x0033 already processed. Defaulting to fallback option. */
    public JSONArray(JSONTokener jSONTokener) throws JSONException {
        this();
        if (jSONTokener.m1631d() != '[') {
            throw jSONTokener.m1627a("A JSONArray text must start with '['");
        }
        if (jSONTokener.m1631d() == ']') {
            return;
        }
        jSONTokener.m1628a();
        while (true) {
            if (jSONTokener.m1631d() == ',') {
                jSONTokener.m1628a();
                this.f2673a.add(null);
            } else {
                jSONTokener.m1628a();
                this.f2673a.add(jSONTokener.m1632e());
            }
            switch (jSONTokener.m1631d()) {
                case ',':
                case ';':
                    if (jSONTokener.m1631d() == ']') {
                        return;
                    } else {
                        jSONTokener.m1628a();
                    }
                    break;
                case ']':
                    return;
                default:
                    throw jSONTokener.m1627a("Expected a ',' or ']'");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public int m1599a() {
        return this.f2673a.size();
    }

    /* JADX INFO: renamed from: a */
    public Object m1600a(int i) throws JSONException {
        Object objM1605d = m1605d(i);
        if (objM1605d == null) {
            throw new JSONException(new StringBuffer().append("JSONArray[").append(i).append("] not found.").toString());
        }
        return objM1605d;
    }

    /* JADX INFO: renamed from: a */
    public String m1601a(String str) throws JSONException {
        int iM1599a = m1599a();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < iM1599a; i++) {
            if (i > 0) {
                stringBuffer.append(str);
            }
            stringBuffer.append(JSONObject.m1608b(this.f2673a.get(i)));
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    public JSONArray m1602a(Object obj) {
        this.f2673a.add(obj);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public JSONArray m1603b(int i) throws JSONException {
        Object objM1600a = m1600a(i);
        if (objM1600a instanceof JSONArray) {
            return (JSONArray) objM1600a;
        }
        throw new JSONException(new StringBuffer().append("JSONArray[").append(i).append("] is not a JSONArray.").toString());
    }

    /* JADX INFO: renamed from: c */
    public JSONObject m1604c(int i) throws JSONException {
        Object objM1600a = m1600a(i);
        if (objM1600a instanceof JSONObject) {
            return (JSONObject) objM1600a;
        }
        throw new JSONException(new StringBuffer().append("JSONArray[").append(i).append("] is not a JSONObject.").toString());
    }

    /* JADX INFO: renamed from: d */
    public Object m1605d(int i) {
        if (i < 0 || i >= m1599a()) {
            return null;
        }
        return this.f2673a.get(i);
    }

    public String toString() {
        try {
            return new StringBuffer().append('[').append(m1601a(",")).append(']').toString();
        } catch (Exception e) {
            return null;
        }
    }
}
