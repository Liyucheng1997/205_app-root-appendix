package com.ghosun.dict.p025b;

import com.ghosun.dict.p031f.C0582v;
import java.util.ArrayList;
import java.util.List;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import p000a.p001a.p005d.AbstractC0004a;

/* JADX INFO: renamed from: com.ghosun.dict.b.h */
/* JADX INFO: loaded from: classes.dex */
public class C0454h extends AbstractC0004a {

    /* JADX INFO: renamed from: a */
    public List f1891a;

    @Override // p000a.p001a.p005d.AbstractC0004a
    /* JADX INFO: renamed from: a */
    protected void mo3a(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayM1616d;
        if (jSONObject.m1620h("books") && (jSONArrayM1616d = jSONObject.m1616d("books")) != null && jSONArrayM1616d.m1599a() > 0) {
            this.f1891a = new ArrayList();
            for (int i = 0; i < jSONArrayM1616d.m1599a(); i++) {
                JSONObject jSONObjectM1604c = jSONArrayM1616d.m1604c(i);
                C0582v c0582v = new C0582v();
                m4a(jSONObjectM1604c, c0582v, "b_id,b_version,bt_id,auth_chname,auth_enname,has_translate,prize_count,b_code,b_chname,b_enname,b_image,b_addr");
                this.f1891a.add(c0582v);
            }
        }
    }
}
