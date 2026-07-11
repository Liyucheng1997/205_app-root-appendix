package com.ghosun.dict.p025b;

import com.ghosun.dict.p031f.C0585y;
import java.util.ArrayList;
import java.util.List;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import p000a.p001a.p005d.AbstractC0004a;

/* JADX INFO: renamed from: com.ghosun.dict.b.q */
/* JADX INFO: loaded from: classes.dex */
public class C0463q extends AbstractC0004a {

    /* JADX INFO: renamed from: a */
    public List f1900a;

    @Override // p000a.p001a.p005d.AbstractC0004a
    /* JADX INFO: renamed from: a */
    protected void mo3a(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayM1616d;
        if (jSONObject.m1620h("notices") && (jSONArrayM1616d = jSONObject.m1616d("notices")) != null && jSONArrayM1616d.m1599a() > 0) {
            this.f1900a = new ArrayList();
            for (int i = 0; i < jSONArrayM1616d.m1599a(); i++) {
                JSONObject jSONObjectM1604c = jSONArrayM1616d.m1604c(i);
                C0585y c0585y = new C0585y();
                m4a(jSONObjectM1604c, c0585y, "nt_id,nt_type,nt_sound_length,nt_title,nt_content,update_date");
                this.f1900a.add(c0585y);
            }
        }
    }
}
