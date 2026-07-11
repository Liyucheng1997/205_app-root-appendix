package com.ghosun.dict.p025b;

import com.p013a.C0204e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;

/* JADX INFO: renamed from: com.ghosun.dict.b.b */
/* JADX INFO: loaded from: classes.dex */
public class C0448b {

    /* JADX INFO: renamed from: a */
    public Map f1882a = new HashMap();

    /* JADX INFO: renamed from: a */
    public final int m1276a(String str) throws JSONException {
        m1277a(new JSONObject(str));
        return 0;
    }

    /* JADX INFO: renamed from: a */
    protected void m1277a(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayM1616d;
        if (jSONObject.m1620h("types") && (jSONArrayM1616d = jSONObject.m1616d("types")) != null && jSONArrayM1616d.m1599a() > 0) {
            for (int i = 0; i < jSONArrayM1616d.m1599a(); i++) {
                JSONObject jSONObjectM1604c = jSONArrayM1616d.m1604c(i);
                int iM1615c = jSONObjectM1604c.m1615c("wb_type_type");
                String strM1619g = jSONObjectM1604c.m1619g("wb_type_name");
                ArrayList arrayList = new ArrayList();
                if (iM1615c == 0) {
                    this.f1882a.put("0", arrayList);
                } else {
                    this.f1882a.put(strM1619g, arrayList);
                }
                String strM1619g2 = jSONObjectM1604c.m1619g("wb_words");
                if (!C0204e.m666a(strM1619g2)) {
                    String[] strArrSplit = strM1619g2.split(",");
                    for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                        if (!C0204e.m666a(strArrSplit[i2])) {
                            arrayList.add(strArrSplit[i2]);
                        }
                    }
                }
            }
        }
    }
}
