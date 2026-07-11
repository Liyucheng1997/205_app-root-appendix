package p000a.p001a.p005d;

import org.codehaus.jettison.json.JSONObject;
import p000a.p001a.p002a.C0000a;
import p000a.p001a.p003b.C0001a;
import p000a.p001a.p004c.C0003a;

/* JADX INFO: renamed from: a.a.d.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0004a {

    /* JADX INFO: renamed from: d */
    public int f2d = -1;

    /* JADX INFO: renamed from: e */
    public String f3e = "解析错误";

    /* JADX INFO: renamed from: a */
    public final int m1a(String str) {
        try {
            m2a(str, null);
        } catch (C0001a e) {
            e.printStackTrace();
        }
        return this.f2d;
    }

    /* JADX INFO: renamed from: a */
    public final int m2a(String str, C0003a c0003a) throws C0001a {
        if (str == null || str.length() <= 0) {
            this.f2d = -1;
            throw new C0001a("parsing get data error.", c0003a);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            m6b(jSONObject);
            if (1 != this.f2d) {
                return this.f2d;
            }
            mo3a(jSONObject);
            return this.f2d;
        } catch (Exception e) {
            this.f2d = -1;
            this.f3e = "解析错误";
            throw new C0001a("parsing get data error.", e, c0003a);
        }
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo3a(JSONObject jSONObject) throws org.codehaus.jettison.json.JSONException;

    /* JADX INFO: renamed from: a */
    protected void m4a(JSONObject jSONObject, C0000a c0000a, String str) {
        if (str == null || str.length() <= 0) {
            return;
        }
        m5a(jSONObject, c0000a, str.split(","));
    }

    /* JADX INFO: renamed from: a */
    protected void m5a(JSONObject jSONObject, C0000a c0000a, String[] strArr) {
        for (String str : strArr) {
            String strTrim = str.trim();
            try {
                if (jSONObject.m1620h(strTrim)) {
                    c0000a.setFieldValue(strTrim, jSONObject.m1610a(strTrim));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    protected void m6b(JSONObject jSONObject) throws org.codehaus.jettison.json.JSONException {
        this.f2d = jSONObject.m1615c("Code");
        if (jSONObject.m1621i("Message")) {
            return;
        }
        this.f3e = jSONObject.m1619g("Message");
    }
}
