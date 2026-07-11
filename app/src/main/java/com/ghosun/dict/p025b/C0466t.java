package com.ghosun.dict.p025b;

import com.ghosun.dict.p031f.C0546ac;
import java.util.ArrayList;
import java.util.List;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import p000a.p001a.p005d.AbstractC0004a;

/* JADX INFO: renamed from: com.ghosun.dict.b.t */
/* JADX INFO: loaded from: classes.dex */
public class C0466t extends AbstractC0004a {

    /* JADX INFO: renamed from: a */
    public int f1904a = 0;

    /* JADX INFO: renamed from: b */
    public List f1905b;

    @Override // p000a.p001a.p005d.AbstractC0004a
    /* JADX INFO: renamed from: a */
    protected void mo3a(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayM1616d;
        this.f1904a = jSONObject.m1615c("sums");
        if (jSONObject.m1620h("prizes") && (jSONArrayM1616d = jSONObject.m1616d("prizes")) != null && jSONArrayM1616d.m1599a() > 0) {
            this.f1905b = new ArrayList();
            for (int i = 0; i < jSONArrayM1616d.m1599a(); i++) {
                JSONObject jSONObjectM1604c = jSONArrayM1616d.m1604c(i);
                C0546ac c0546ac = new C0546ac();
                m4a(jSONObjectM1604c, c0546ac, "pd_title,pd_type,u_prize,update_time");
                this.f1905b.add(c0546ac);
            }
        }
    }
}
