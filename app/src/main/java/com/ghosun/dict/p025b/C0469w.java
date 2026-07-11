package com.ghosun.dict.p025b;

import com.ghosun.dict.p031f.C0560aq;
import java.util.ArrayList;
import java.util.List;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import p000a.p001a.p005d.AbstractC0004a;

/* JADX INFO: renamed from: com.ghosun.dict.b.w */
/* JADX INFO: loaded from: classes.dex */
public class C0469w extends AbstractC0004a {

    /* JADX INFO: renamed from: a */
    public List f1908a;

    @Override // p000a.p001a.p005d.AbstractC0004a
    /* JADX INFO: renamed from: a */
    protected void mo3a(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayM1616d;
        if (jSONObject.m1620h("accounts") && (jSONArrayM1616d = jSONObject.m1616d("accounts")) != null && jSONArrayM1616d.m1599a() > 0) {
            this.f1908a = new ArrayList();
            for (int i = 0; i < jSONArrayM1616d.m1599a(); i++) {
                JSONObject jSONObjectM1604c = jSONArrayM1616d.m1604c(i);
                C0560aq c0560aq = new C0560aq();
                m4a(jSONObjectM1604c, c0560aq, "ac_id,ac_title,ac_code,ac_desc,ac_bcode");
                this.f1908a.add(c0560aq);
            }
        }
    }
}
