package com.ghosun.dict.p025b;

import com.ghosun.dict.p031f.C0545ab;
import com.ghosun.dict.p031f.C0577q;
import java.util.ArrayList;
import java.util.List;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import p000a.p001a.p005d.AbstractC0004a;

/* JADX INFO: renamed from: com.ghosun.dict.b.j */
/* JADX INFO: loaded from: classes.dex */
public class C0456j extends AbstractC0004a {

    /* JADX INFO: renamed from: a */
    public List f1893a;

    /* JADX INFO: renamed from: a */
    private void m1280a(JSONObject jSONObject, C0577q c0577q) throws JSONException {
        JSONArray jSONArrayM1616d;
        if (jSONObject.m1620h("passages") && (jSONArrayM1616d = jSONObject.m1616d("passages")) != null && jSONArrayM1616d.m1599a() > 0) {
            c0577q.passages = new ArrayList();
            for (int i = 0; i < jSONArrayM1616d.m1599a(); i++) {
                JSONObject jSONObjectM1604c = jSONArrayM1616d.m1604c(i);
                C0545ab c0545ab = new C0545ab();
                m4a(jSONObjectM1604c, c0545ab, "p_id,p_title,p_type");
                c0577q.passages.add(c0545ab);
            }
        }
    }

    @Override // p000a.p001a.p005d.AbstractC0004a
    /* JADX INFO: renamed from: a */
    protected void mo3a(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayM1616d;
        if (jSONObject.m1620h("exams") && (jSONArrayM1616d = jSONObject.m1616d("exams")) != null && jSONArrayM1616d.m1599a() > 0) {
            this.f1893a = new ArrayList();
            for (int i = 0; i < jSONArrayM1616d.m1599a(); i++) {
                JSONObject jSONObjectM1604c = jSONArrayM1616d.m1604c(i);
                C0577q c0577q = new C0577q();
                m4a(jSONObjectM1604c, c0577q, "e_id,e_title");
                this.f1893a.add(c0577q);
                m1280a(jSONObjectM1604c, c0577q);
            }
        }
    }
}
