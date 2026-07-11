package com.ghosun.dict.activity;

import android.content.Context;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.ghosun.dict.p023a.C0228e;
import com.ghosun.dict.p023a.C0236m;
import com.ghosun.dict.p025b.C0448b;
import com.ghosun.dict.p025b.C0449c;
import com.ghosun.dict.p031f.C0559ap;
import com.p013a.C0201b;
import com.tencent.p037mm.sdk.ConstantsUI;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ghosun.dict.activity.ap */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0259ap extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ MainWordBookActivity f1607m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0259ap(MainWordBookActivity mainWordBookActivity, Context context, boolean z) {
        super(context, z);
        this.f1607m = mainWordBookActivity;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        int iIndexOf;
        C0449c c0449c = new C0449c();
        c0449c.m1a((String) this.f568l);
        if (c0449c.f2d != 1) {
            Toast.makeText(this.f1607m.f801d, c0449c.f3e, 0).show();
            return;
        }
        C0448b c0448b = new C0448b();
        try {
            c0448b.m1276a(c0449c.f1883a);
            if (c0448b.f1882a.size() <= 0) {
                Toast.makeText(this.f1607m.f801d, "服务器无备份", 0).show();
                return;
            }
            C0228e c0228e = new C0228e(this.f1607m.f801d);
            C0236m c0236m = new C0236m(this.f1607m.f801d);
            c0228e.m804b();
            c0236m.m869c();
            for (String str : (Iterable<String>) (Object) c0448b.f1882a.keySet()) {
                int iM802b = !str.equals("0") ? c0228e.m802b(str) : 0;
                ArrayList arrayList = new ArrayList();
                List list = (List) c0448b.f1882a.get(str);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    C0559ap c0559ap = new C0559ap();
                    c0559ap.group_id = iM802b;
                    c0559ap.word = (String) list.get(i);
                    int iM1308c = this.f1607m.f799b.m760d().m1308c(c0559ap.word.toLowerCase().getBytes());
                    if (iM1308c >= 0 && this.f1607m.f799b.m760d().m1314e(iM1308c) != null) {
                        byte[] bArrM1316f = this.f1607m.f799b.m760d().m1316f(iM1308c);
                        String str2 = ConstantsUI.PREF_FILE_PATH;
                        if (bArrM1316f != null && (iIndexOf = (str2 = new String(bArrM1316f)).indexOf("<hr>")) > 0) {
                            str2 = str2.substring(0, iIndexOf);
                        }
                        c0559ap.meaning = str2;
                        c0559ap.inDate = new C0201b().m658a("yyyy-MM-dd");
                        arrayList.add(c0559ap);
                    }
                }
                c0236m.m864a(arrayList);
            }
            this.f1607m.f799b.m758b().f2066e = c0236m.m863a();
            if (this.f1607m.f799b.m758b().f2064a == 0) {
                this.f1607m.f799b.m758b().m1411a(0, -1);
                this.f1607m.f809l.m672a();
                this.f1607m.m938c();
            }
            Toast.makeText(this.f1607m.f801d, "恢复成功", 0).show();
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this.f1607m.f801d, "恢复失败", 0).show();
        }
    }
}
