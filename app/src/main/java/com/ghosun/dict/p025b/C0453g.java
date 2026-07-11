package com.ghosun.dict.p025b;

import com.ghosun.dict.p031f.C0558ao;
import com.tencent.p037mm.sdk.platformtools.LocaleUtil;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import p000a.p001a.p005d.AbstractC0004a;

/* JADX INFO: renamed from: com.ghosun.dict.b.g */
/* JADX INFO: loaded from: classes.dex */
public class C0453g extends AbstractC0004a {

    /* JADX INFO: renamed from: a */
    public int f1888a;

    /* JADX INFO: renamed from: b */
    public int f1889b;

    /* JADX INFO: renamed from: c */
    public C0558ao f1890c;

    @Override // p000a.p001a.p005d.AbstractC0004a
    /* JADX INFO: renamed from: a */
    protected void mo3a(JSONObject jSONObject) throws JSONException {
        this.f1888a = jSONObject.m1615c(LocaleUtil.INDONESIAN);
        this.f1889b = jSONObject.m1615c("id1");
        if (jSONObject.m1620h("note")) {
            JSONObject jSONObjectM1617e = jSONObject.m1617e("note");
            this.f1890c = new C0558ao();
            m4a(jSONObjectM1617e, this.f1890c, "nb_id,nb_title,nb_url,nb_type");
        }
    }
}
