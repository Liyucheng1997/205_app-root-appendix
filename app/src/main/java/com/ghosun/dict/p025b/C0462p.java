package com.ghosun.dict.p025b;

import com.ghosun.dict.p031f.C0558ao;
import com.tencent.p037mm.sdk.platformtools.SpecilApiUtil;
import java.util.ArrayList;
import java.util.List;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import p000a.p001a.p005d.AbstractC0004a;

/* JADX INFO: renamed from: com.ghosun.dict.b.p */
/* JADX INFO: loaded from: classes.dex */
public class C0462p extends AbstractC0004a {

    /* JADX INFO: renamed from: a */
    public List f1899a;

    @Override // p000a.p001a.p005d.AbstractC0004a
    /* JADX INFO: renamed from: a */
    protected void mo3a(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayM1616d;
        if (jSONObject.m1620h("notes") && (jSONArrayM1616d = jSONObject.m1616d("notes")) != null && jSONArrayM1616d.m1599a() > 0) {
            this.f1899a = new ArrayList();
            for (int i = 0; i < jSONArrayM1616d.m1599a(); i++) {
                JSONObject jSONObjectM1604c = jSONArrayM1616d.m1604c(i);
                C0558ao c0558ao = new C0558ao();
                m4a(jSONObjectM1604c, c0558ao, "nb_id,nb_title,nb_url,nb_type,user_id,user_name,user_avatar");
                if (c0558ao.nb_title != null) {
                    c0558ao.nb_title = c0558ao.nb_title.replaceAll("\r", SpecilApiUtil.LINE_SEP);
                }
                this.f1899a.add(c0558ao);
            }
        }
    }
}
