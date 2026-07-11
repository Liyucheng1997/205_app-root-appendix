package com.ghosun.dict.p025b;

import com.ghosun.dict.p031f.C0563c;
import java.util.ArrayList;
import java.util.List;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import p000a.p001a.p005d.AbstractC0004a;

/* JADX INFO: renamed from: com.ghosun.dict.b.v */
/* JADX INFO: loaded from: classes.dex */
public class C0468v extends AbstractC0004a {

    /* JADX INFO: renamed from: a */
    public List f1907a;

    @Override // p000a.p001a.p005d.AbstractC0004a
    /* JADX INFO: renamed from: a */
    protected void mo3a(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayM1616d;
        if (jSONObject.m1620h("books") && (jSONArrayM1616d = jSONObject.m1616d("books")) != null && jSONArrayM1616d.m1599a() > 0) {
            this.f1907a = new ArrayList();
            for (int i = 0; i < jSONArrayM1616d.m1599a(); i++) {
                JSONObject jSONObjectM1604c = jSONArrayM1616d.m1604c(i);
                C0563c c0563c = new C0563c();
                m4a(jSONObjectM1604c, c0563c, "chapter,section,position,length,filename");
                this.f1907a.add(c0563c);
            }
        }
    }
}
