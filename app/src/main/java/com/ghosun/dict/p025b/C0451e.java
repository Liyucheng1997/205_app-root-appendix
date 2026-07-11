package com.ghosun.dict.p025b;

import com.ghosun.dict.p031f.C0582v;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import p000a.p001a.p005d.AbstractC0004a;

/* JADX INFO: renamed from: com.ghosun.dict.b.e */
/* JADX INFO: loaded from: classes.dex */
public class C0451e extends AbstractC0004a {

    /* JADX INFO: renamed from: a */
    public C0582v f1886a;

    @Override // p000a.p001a.p005d.AbstractC0004a
    /* JADX INFO: renamed from: a */
    protected void mo3a(JSONObject jSONObject) throws JSONException {
        if (jSONObject.m1620h("book")) {
            JSONObject jSONObjectM1617e = jSONObject.m1617e("book");
            this.f1886a = new C0582v();
            m4a(jSONObjectM1617e, this.f1886a, "b_id,b_version,bt_id,auth_chname,auth_enname,has_translate,prize_count,b_code,b_chname,b_enname,b_image,b_addr,auth_id,b_desc");
        }
    }
}
