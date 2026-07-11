package com.ghosun.dict.p025b;

import com.ghosun.dict.p031f.C0584x;
import java.util.ArrayList;
import java.util.List;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import p000a.p001a.p005d.AbstractC0004a;

/* JADX INFO: renamed from: com.ghosun.dict.b.o */
/* JADX INFO: loaded from: classes.dex */
public class C0461o extends AbstractC0004a {

    /* JADX INFO: renamed from: a */
    public List f1898a;

    @Override // p000a.p001a.p005d.AbstractC0004a
    /* JADX INFO: renamed from: a */
    protected void mo3a(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayM1616d;
        if (jSONObject.m1620h("newses") && (jSONArrayM1616d = jSONObject.m1616d("newses")) != null && jSONArrayM1616d.m1599a() > 0) {
            this.f1898a = new ArrayList();
            for (int i = 0; i < jSONArrayM1616d.m1599a(); i++) {
                JSONObject jSONObjectM1604c = jSONArrayM1616d.m1604c(i);
                C0584x c0584x = new C0584x();
                m4a(jSONObjectM1604c, c0584x, "gn_id,gn_title,gn_url,gnt_id,gn_update_time");
                this.f1898a.add(c0584x);
            }
        }
    }
}
