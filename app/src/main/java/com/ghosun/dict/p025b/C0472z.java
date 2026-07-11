package com.ghosun.dict.p025b;

import com.ghosun.dict.p031f.C0551ah;
import java.util.ArrayList;
import java.util.List;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;

/* JADX INFO: renamed from: com.ghosun.dict.b.z */
/* JADX INFO: loaded from: classes.dex */
public class C0472z {

    /* JADX INFO: renamed from: a */
    public String f1911a;

    /* JADX INFO: renamed from: b */
    public String f1912b;

    /* JADX INFO: renamed from: c */
    public List f1913c;

    /* JADX INFO: renamed from: a */
    public final int m1285a(String str) {
        try {
            m1286a(new JSONObject(str));
            return 0;
        } catch (JSONException e) {
            e.printStackTrace();
            return -1;
        }
    }

    /* JADX INFO: renamed from: a */
    protected void m1286a(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayM1616d;
        if (jSONObject.m1620h("wr")) {
            this.f1911a = jSONObject.m1619g("wr");
        }
        if (jSONObject.m1620h("rw")) {
            this.f1912b = jSONObject.m1619g("rw");
        }
        if (jSONObject.m1620h("sentences") && (jSONArrayM1616d = jSONObject.m1616d("sentences")) != null && jSONArrayM1616d.m1599a() > 0) {
            this.f1913c = new ArrayList();
            for (int i = 0; i < jSONArrayM1616d.m1599a(); i++) {
                JSONObject jSONObjectM1604c = jSONArrayM1616d.m1604c(i);
                C0551ah c0551ah = new C0551ah();
                c0551ah.f2188e = jSONObjectM1604c.m1619g("e");
                c0551ah.f2187c = jSONObjectM1604c.m1619g("c");
                c0551ah.f2191s = jSONObjectM1604c.m1615c("s");
                c0551ah.f2189l = jSONObjectM1604c.m1615c("l");
                if (jSONObjectM1604c.m1620h("sc")) {
                    c0551ah.f2192sc = jSONObjectM1604c.m1615c("sc");
                }
                if (jSONObjectM1604c.m1620h("lc")) {
                    c0551ah.f2190lc = jSONObjectM1604c.m1615c("lc");
                }
                this.f1913c.add(c0551ah);
            }
        }
    }
}
