package com.ghosun.dict.activity;

import com.ghosun.dict.p031f.C0579s;
import java.util.ArrayList;
import java.util.List;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import p000a.p001a.p005d.AbstractC0004a;

/* JADX INFO: renamed from: com.ghosun.dict.activity.m */
/* JADX INFO: loaded from: classes.dex */
public class C0432m extends AbstractC0004a {

    /* JADX INFO: renamed from: a */
    public int f1855a;

    /* JADX INFO: renamed from: b */
    public List f1856b;

    @Override // p000a.p001a.p005d.AbstractC0004a
    /* JADX INFO: renamed from: a */
    protected void mo3a(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayM1616d;
        if (jSONObject.m1620h("grammers")) {
            this.f1855a = jSONObject.m1615c("grammer_version");
            JSONArray jSONArrayM1616d2 = jSONObject.m1616d("grammers");
            if (jSONArrayM1616d2 == null || jSONArrayM1616d2.m1599a() <= 0) {
                return;
            }
            this.f1856b = new ArrayList();
            for (int i = 0; i < jSONArrayM1616d2.m1599a(); i++) {
                JSONObject jSONObjectM1604c = jSONArrayM1616d2.m1604c(i);
                C0579s c0579s = new C0579s();
                m4a(jSONObjectM1604c, c0579s, "g_id,parent_id,g_title,g_html");
                this.f1856b.add(c0579s);
                if (jSONObjectM1604c.m1620h("subgrammers") && (jSONArrayM1616d = jSONObjectM1604c.m1616d("subgrammers")) != null && jSONArrayM1616d.m1599a() > 0) {
                    c0579s.subMenus = new ArrayList();
                    for (int i2 = 0; i2 < jSONArrayM1616d.m1599a(); i2++) {
                        JSONObject jSONObjectM1604c2 = jSONArrayM1616d.m1604c(i2);
                        C0579s c0579s2 = new C0579s();
                        m4a(jSONObjectM1604c2, c0579s2, "g_id,parent_id,g_title,g_html");
                        c0579s.subMenus.add(c0579s2);
                    }
                }
            }
        }
    }
}
