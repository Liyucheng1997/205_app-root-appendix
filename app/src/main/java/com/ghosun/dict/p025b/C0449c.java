package com.ghosun.dict.p025b;

import org.codehaus.jettison.json.JSONObject;
import p000a.p001a.p005d.AbstractC0004a;

/* JADX INFO: renamed from: com.ghosun.dict.b.c */
/* JADX INFO: loaded from: classes.dex */
public class C0449c extends AbstractC0004a {

    /* JADX INFO: renamed from: a */
    public String f1883a;

    @Override // p000a.p001a.p005d.AbstractC0004a
    /* JADX INFO: renamed from: a */
    protected void mo3a(JSONObject jSONObject) throws org.codehaus.jettison.json.JSONException {
        if (jSONObject.m1620h("datas")) {
            this.f1883a = jSONObject.m1619g("datas");
        }
    }
}
