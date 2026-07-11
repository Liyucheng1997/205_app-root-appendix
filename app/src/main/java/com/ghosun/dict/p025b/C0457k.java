package com.ghosun.dict.p025b;

import com.ghosun.dict.p031f.C0578r;
import java.util.ArrayList;
import java.util.List;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import p000a.p001a.p005d.AbstractC0004a;

/* JADX INFO: renamed from: com.ghosun.dict.b.k */
/* JADX INFO: loaded from: classes.dex */
public class C0457k extends AbstractC0004a {

    /* JADX INFO: renamed from: a */
    public List f1894a;

    @Override // p000a.p001a.p005d.AbstractC0004a
    /* JADX INFO: renamed from: a */
    protected void mo3a(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayM1616d;
        if (jSONObject.m1620h("feedbacks") && (jSONArrayM1616d = jSONObject.m1616d("feedbacks")) != null && jSONArrayM1616d.m1599a() > 0) {
            this.f1894a = new ArrayList();
            for (int i = 0; i < jSONArrayM1616d.m1599a(); i++) {
                JSONObject jSONObjectM1604c = jSONArrayM1616d.m1604c(i);
                C0578r c0578r = new C0578r();
                m4a(jSONObjectM1604c, c0578r, "fb_id,fb_type,fb_title,sound_length,user_id,user_name,update_time,fb_result");
                this.f1894a.add(c0578r);
            }
        }
    }
}
