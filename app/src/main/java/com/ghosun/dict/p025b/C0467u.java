package com.ghosun.dict.p025b;

import com.ghosun.dict.p031f.C0550ag;
import java.util.ArrayList;
import java.util.List;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import p000a.p001a.p005d.AbstractC0004a;

/* JADX INFO: renamed from: com.ghosun.dict.b.u */
/* JADX INFO: loaded from: classes.dex */
public class C0467u extends AbstractC0004a {

    /* JADX INFO: renamed from: a */
    public List f1906a;

    @Override // p000a.p001a.p005d.AbstractC0004a
    /* JADX INFO: renamed from: a */
    protected void mo3a(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayM1616d;
        if (jSONObject.m1620h("sentences") && (jSONArrayM1616d = jSONObject.m1616d("sentences")) != null && jSONArrayM1616d.m1599a() > 0) {
            this.f1906a = new ArrayList();
            for (int i = 0; i < jSONArrayM1616d.m1599a(); i++) {
                JSONObject jSONObjectM1604c = jSONArrayM1616d.m1604c(i);
                C0550ag c0550ag = new C0550ag();
                m4a(jSONObjectM1604c, c0550ag, "e_id,e_english,e_chinese,e_reference,e_index,e_length,e_flag,c_index,c_length");
                this.f1906a.add(c0550ag);
            }
        }
    }
}
