package com.ghosun.dict.p025b;

import com.tencent.p037mm.sdk.platformtools.LocaleUtil;
import org.codehaus.jettison.json.JSONObject;
import p000a.p001a.p005d.AbstractC0004a;

/* JADX INFO: renamed from: com.ghosun.dict.b.y */
/* JADX INFO: loaded from: classes.dex */
public class C0471y extends AbstractC0004a {

    /* JADX INFO: renamed from: a */
    public int f1910a;

    @Override // p000a.p001a.p005d.AbstractC0004a
    /* JADX INFO: renamed from: a */
    protected void mo3a(JSONObject jSONObject) throws org.codehaus.jettison.json.JSONException {
        if (jSONObject.m1620h(LocaleUtil.INDONESIAN)) {
            this.f1910a = jSONObject.m1615c(LocaleUtil.INDONESIAN);
        } else {
            this.f1910a = -1;
        }
    }
}
