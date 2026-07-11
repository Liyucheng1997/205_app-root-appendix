package com.ghosun.ecreader.p034c;

import com.ghosun.dict.p031f.C0570j;
import org.codehaus.jettison.json.JSONObject;
import p000a.p001a.p005d.AbstractC0004a;

/* JADX INFO: renamed from: com.ghosun.ecreader.c.a */
/* JADX INFO: loaded from: classes.dex */
public class C0612a extends AbstractC0004a {

    /* JADX INFO: renamed from: a */
    public C0570j f2447a;

    @Override // p000a.p001a.p005d.AbstractC0004a
    /* JADX INFO: renamed from: a */
    protected void mo3a(JSONObject jSONObject) throws org.codehaus.jettison.json.JSONException {
        this.f2447a = new C0570j();
        if (jSONObject.m1620h("character_id")) {
            this.f2447a.character_id = jSONObject.m1615c("character_id");
        }
        if (jSONObject.m1620h("character_name")) {
            this.f2447a.character_name = jSONObject.m1619g("character_name");
        }
        if (jSONObject.m1620h("character_chname")) {
            this.f2447a.character_chname = jSONObject.m1619g("character_chname");
        }
        if (jSONObject.m1620h("character_meaning")) {
            this.f2447a.character_meaning = jSONObject.m1619g("character_meaning");
        }
    }
}
