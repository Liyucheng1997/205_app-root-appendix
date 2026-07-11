package com.ghosun.dict.p025b;

import com.ghosun.dict.p031f.C0544aa;
import java.util.ArrayList;
import java.util.List;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import p000a.p001a.p005d.AbstractC0004a;

/* JADX INFO: renamed from: com.ghosun.dict.b.i */
/* JADX INFO: loaded from: classes.dex */
public class C0455i extends AbstractC0004a {

    /* JADX INFO: renamed from: a */
    public List f1892a;

    @Override // p000a.p001a.p005d.AbstractC0004a
    /* JADX INFO: renamed from: a */
    protected void mo3a(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayM1616d;
        if (jSONObject.m1620h("passages") && (jSONArrayM1616d = jSONObject.m1616d("passages")) != null && jSONArrayM1616d.m1599a() > 0) {
            this.f1892a = new ArrayList();
            for (int i = 0; i < jSONArrayM1616d.m1599a(); i++) {
                JSONObject jSONObjectM1604c = jSONArrayM1616d.m1604c(i);
                C0544aa c0544aa = new C0544aa();
                m4a(jSONObjectM1604c, c0544aa, "passage_id,passage_title,passage_type,er_result,er_result_flag,over_time");
                this.f1892a.add(c0544aa);
            }
        }
    }
}
