package com.ghosun.dict.p025b;

import com.ghosun.dict.p031f.C0562b;
import java.util.ArrayList;
import java.util.List;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import p000a.p001a.p005d.AbstractC0004a;

/* JADX INFO: renamed from: com.ghosun.dict.b.l */
/* JADX INFO: loaded from: classes.dex */
public class C0458l extends AbstractC0004a {

    /* JADX INFO: renamed from: a */
    public List f1895a;

    @Override // p000a.p001a.p005d.AbstractC0004a
    /* JADX INFO: renamed from: a */
    protected void mo3a(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayM1616d;
        if (jSONObject.m1620h("modules") && (jSONArrayM1616d = jSONObject.m1616d("modules")) != null && jSONArrayM1616d.m1599a() > 0) {
            this.f1895a = new ArrayList();
            for (int i = 0; i < jSONArrayM1616d.m1599a(); i++) {
                JSONObject jSONObjectM1604c = jSONArrayM1616d.m1604c(i);
                C0562b c0562b = new C0562b();
                m4a(jSONObjectM1604c, c0562b, "wwb_id,wwb_name,wwb_total");
                this.f1895a.add(c0562b);
            }
        }
    }
}
