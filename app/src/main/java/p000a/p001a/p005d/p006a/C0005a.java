package p000a.p001a.p005d.p006a;

import org.codehaus.jettison.json.JSONObject;
import p000a.p001a.p005d.AbstractC0004a;

/* JADX INFO: renamed from: a.a.d.a.a */
/* JADX INFO: loaded from: classes.dex */
public class C0005a extends AbstractC0004a {

    /* JADX INFO: renamed from: a */
    public String f4a;

    /* JADX INFO: renamed from: b */
    public String f5b;

    @Override // p000a.p001a.p005d.AbstractC0004a
    /* JADX INFO: renamed from: a */
    protected void mo3a(JSONObject jSONObject) throws org.codehaus.jettison.json.JSONException {
        this.f4a = (String) jSONObject.m1610a("http");
        if (this.f4a == null || this.f4a.length() <= 0) {
            return;
        }
        this.f5b = (String) jSONObject.m1610a("file");
        if (this.f5b == null || this.f5b.length() <= 0) {
        }
    }
}
