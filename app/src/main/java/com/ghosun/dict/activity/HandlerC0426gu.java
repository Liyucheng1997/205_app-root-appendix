package com.ghosun.dict.activity;

import android.os.Handler;
import android.os.Message;
import android.widget.Toast;
import com.ghosun.dict.p027d.p029b.C0496a;
import com.tencent.p037mm.sdk.ConstantsUI;
import java.util.List;

/* JADX INFO: renamed from: com.ghosun.dict.activity.gu */
/* JADX INFO: loaded from: classes.dex */
class HandlerC0426gu extends Handler {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordRememberActivity f1845a;

    HandlerC0426gu(WordRememberActivity wordRememberActivity) {
        this.f1845a = wordRememberActivity;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (this.f1845a.f1562j != null) {
            this.f1845a.f1562j.dismiss();
        }
        String string = message.getData().getString("xml");
        if (string == null || ConstantsUI.PREF_FILE_PATH.equals(string)) {
            Toast.makeText(this.f1845a, "网络不给力！", 0).show();
            return;
        }
        List listM1373a = C0496a.m1373a(string);
        if (listM1373a == null || listM1373a.size() == 0) {
            return;
        }
        this.f1845a.f1561i.m676a(listM1373a);
    }
}
