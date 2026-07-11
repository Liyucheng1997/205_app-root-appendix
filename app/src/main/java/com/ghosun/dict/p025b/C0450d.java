package com.ghosun.dict.p025b;

import com.ghosun.dict.p031f.C0573m;
import java.util.ArrayList;
import java.util.List;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;

/* JADX INFO: renamed from: com.ghosun.dict.b.d */
/* JADX INFO: loaded from: classes.dex */
public class C0450d {

    /* JADX INFO: renamed from: a */
    public String f1884a;

    /* JADX INFO: renamed from: b */
    public List f1885b;

    /* JADX INFO: renamed from: a */
    public final int m1278a(String str) throws JSONException {
        m1279a(new JSONObject(str));
        return 0;
    }

    /* JADX INFO: renamed from: a */
    protected void m1279a(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayM1616d;
        JSONArray jSONArrayM1603b;
        if (jSONObject.m1620h("title")) {
            this.f1884a = jSONObject.m1619g("title");
        }
        if (jSONObject.m1620h("contents") && (jSONArrayM1616d = jSONObject.m1616d("contents")) != null && jSONArrayM1616d.m1599a() > 0) {
            this.f1885b = new ArrayList();
            for (int i = 0; i < jSONArrayM1616d.m1599a() && (jSONArrayM1603b = jSONArrayM1616d.m1603b(i)) != null && jSONArrayM1603b.m1599a() > 0; i++) {
                JSONObject jSONObjectM1604c = jSONArrayM1603b.m1604c(0);
                JSONObject jSONObjectM1604c2 = jSONArrayM1603b.m1604c(1);
                C0573m c0573m = new C0573m();
                c0573m.english_section = jSONObjectM1604c.m1619g("english");
                c0573m.chinese_section = jSONObjectM1604c2.m1619g("chinese");
                this.f1885b.add(c0573m);
            }
        }
    }
}
