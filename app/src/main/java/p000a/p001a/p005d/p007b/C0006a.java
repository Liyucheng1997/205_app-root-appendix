package p000a.p001a.p005d.p007b;

import java.util.Date;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import p000a.p001a.p005d.AbstractC0004a;
import p000a.p001a.p008e.p009a.C0007a;

/* JADX INFO: renamed from: a.a.d.b.a */
/* JADX INFO: loaded from: classes.dex */
public class C0006a extends AbstractC0004a {

    /* JADX INFO: renamed from: a */
    public String f6a;

    /* JADX INFO: renamed from: b */
    public Date f7b;

    /* JADX INFO: renamed from: c */
    public C0007a f8c;

    @Override // p000a.p001a.p005d.AbstractC0004a
    /* JADX INFO: renamed from: a */
    protected void mo3a(JSONObject jSONObject) throws JSONException {
        this.f6a = jSONObject.m1619g("Session");
        this.f7b = new Date(jSONObject.m1618f("Expired"));
        if (jSONObject.m1620h("UserInfo")) {
            JSONObject jSONObjectM1617e = jSONObject.m1617e("UserInfo");
            this.f8c = new C0007a();
            m4a(jSONObjectM1617e, this.f8c, "gu_id,gu_type,gu_avatar,gu_login_name,gu_real_name,gu_bcode,gu_mobile,gu_gender");
        }
    }
}
