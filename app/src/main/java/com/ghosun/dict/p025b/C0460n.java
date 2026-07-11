package com.ghosun.dict.p025b;

import com.ghosun.dict.p031f.C0585y;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import p000a.p001a.p005d.AbstractC0004a;

/* JADX INFO: renamed from: com.ghosun.dict.b.n */
/* JADX INFO: loaded from: classes.dex */
public class C0460n extends AbstractC0004a {

    /* JADX INFO: renamed from: a */
    public C0585y f1897a;

    @Override // p000a.p001a.p005d.AbstractC0004a
    /* JADX INFO: renamed from: a */
    protected void mo3a(JSONObject jSONObject) throws JSONException {
        if (jSONObject.m1620h("notice")) {
            JSONObject jSONObjectM1617e = jSONObject.m1617e("notice");
            this.f1897a = new C0585y();
            m4a(jSONObjectM1617e, this.f1897a, "nt_id,nt_type,nt_sound_length,nt_title,nt_content,update_date");
        }
    }
}
