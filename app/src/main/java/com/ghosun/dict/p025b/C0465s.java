package com.ghosun.dict.p025b;

import com.ghosun.dict.p031f.C0545ab;
import com.ghosun.dict.p031f.C0547ad;
import com.ghosun.dict.p031f.C0586z;
import java.util.ArrayList;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import p000a.p001a.p005d.AbstractC0004a;

/* JADX INFO: renamed from: com.ghosun.dict.b.s */
/* JADX INFO: loaded from: classes.dex */
public class C0465s extends AbstractC0004a {

    /* JADX INFO: renamed from: a */
    public C0545ab f1903a;

    /* JADX INFO: renamed from: a */
    private void m1283a(JSONObject jSONObject, C0545ab c0545ab) throws JSONException {
        JSONArray jSONArrayM1616d;
        if (jSONObject.m1620h("questions") && (jSONArrayM1616d = jSONObject.m1616d("questions")) != null && jSONArrayM1616d.m1599a() > 0) {
            c0545ab.questions = new ArrayList();
            for (int i = 0; i < jSONArrayM1616d.m1599a(); i++) {
                JSONObject jSONObjectM1604c = jSONArrayM1616d.m1604c(i);
                C0547ad c0547ad = new C0547ad();
                m4a(jSONObjectM1604c, c0547ad, "q_id,q_title,q_analysis,q_answer");
                c0545ab.questions.add(c0547ad);
                m1284a(jSONObjectM1604c, c0547ad);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m1284a(JSONObject jSONObject, C0547ad c0547ad) throws JSONException {
        JSONArray jSONArrayM1616d;
        if (jSONObject.m1620h("options") && (jSONArrayM1616d = jSONObject.m1616d("options")) != null && jSONArrayM1616d.m1599a() > 0) {
            c0547ad.options = new ArrayList();
            for (int i = 0; i < jSONArrayM1616d.m1599a(); i++) {
                JSONObject jSONObjectM1604c = jSONArrayM1616d.m1604c(i);
                C0586z c0586z = new C0586z();
                m4a(jSONObjectM1604c, c0586z, "o_id,o_title");
                c0547ad.options.add(c0586z);
            }
        }
    }

    @Override // p000a.p001a.p005d.AbstractC0004a
    /* JADX INFO: renamed from: a */
    protected void mo3a(JSONObject jSONObject) throws JSONException {
        if (jSONObject.m1620h("passage")) {
            JSONObject jSONObjectM1617e = jSONObject.m1617e("passage");
            this.f1903a = new C0545ab();
            m4a(jSONObjectM1617e, this.f1903a, "p_id,p_title,p_type,p_content");
            m1283a(jSONObjectM1617e, this.f1903a);
        }
    }
}
