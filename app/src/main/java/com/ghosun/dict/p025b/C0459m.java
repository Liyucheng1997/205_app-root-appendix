package com.ghosun.dict.p025b;

import com.ghosun.dict.MyApplication;
import com.ghosun.dict.p031f.C0583w;
import com.tencent.p037mm.sdk.platformtools.FilePathGenerator;
import java.util.ArrayList;
import java.util.List;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import p000a.p001a.p005d.AbstractC0004a;

/* JADX INFO: renamed from: com.ghosun.dict.b.m */
/* JADX INFO: loaded from: classes.dex */
public class C0459m extends AbstractC0004a {

    /* JADX INFO: renamed from: a */
    public List f1896a;

    @Override // p000a.p001a.p005d.AbstractC0004a
    /* JADX INFO: renamed from: a */
    protected void mo3a(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayM1616d;
        if (jSONObject.m1620h("dicts") && (jSONArrayM1616d = jSONObject.m1616d("dicts")) != null && jSONArrayM1616d.m1599a() > 0) {
            this.f1896a = new ArrayList();
            for (int i = 0; i < jSONArrayM1616d.m1599a(); i++) {
                JSONObject jSONObjectM1604c = jSONArrayM1616d.m1604c(i);
                C0583w c0583w = new C0583w();
                m4a(jSONObjectM1604c, c0583w, "nd_id,nd_type,nd_size,nd_name,nd_code,nd_addr,nd_version,update_time");
                c0583w.filePath = String.valueOf(MyApplication.f547c) + FilePathGenerator.ANDROID_DIR_SEP + c0583w.nd_code + ".zip";
                this.f1896a.add(c0583w);
            }
        }
    }
}
