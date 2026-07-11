package com.ghosun.dict.p025b;

import com.ghosun.dict.p031f.C0561ar;
import java.util.ArrayList;
import java.util.List;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import p000a.p001a.p005d.AbstractC0004a;

/* JADX INFO: renamed from: com.ghosun.dict.b.x */
/* JADX INFO: loaded from: classes.dex */
public class C0470x extends AbstractC0004a {

    /* JADX INFO: renamed from: a */
    public List f1909a;

    @Override // p000a.p001a.p005d.AbstractC0004a
    /* JADX INFO: renamed from: a */
    protected void mo3a(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayM1616d;
        if (jSONObject.m1620h("articles") && (jSONArrayM1616d = jSONObject.m1616d("articles")) != null && jSONArrayM1616d.m1599a() > 0) {
            this.f1909a = new ArrayList();
            for (int i = 0; i < jSONArrayM1616d.m1599a(); i++) {
                JSONObject jSONObjectM1604c = jSONArrayM1616d.m1604c(i);
                C0561ar c0561ar = new C0561ar();
                m4a(jSONObjectM1604c, c0561ar, "a_id,ac_id,a_url,a_title,a_jpg,a_desc,a_words,a_date");
                this.f1909a.add(c0561ar);
            }
        }
    }
}
