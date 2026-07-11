package com.ghosun.dict.activity;

import android.content.DialogInterface;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.p023a.C0235l;
import com.tencent.p037mm.sdk.ConstantsUI;

/* JADX INFO: renamed from: com.ghosun.dict.activity.av */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0265av implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ MainWordCardActivity f1615a;

    DialogInterfaceOnClickListenerC0265av(MainWordCardActivity mainWordCardActivity) {
        this.f1615a = mainWordCardActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        C0235l c0235l = new C0235l(this.f1615a.f812c);
        if (c0235l.m851e(MyApplication.f617n.gu_id) > 0) {
            c0235l.m847c(MyApplication.f617n.gu_id);
        }
        MyApplication.f546b.edit().putString("update_wordcard", ConstantsUI.PREF_FILE_PATH).commit();
        this.f1615a.m949b();
    }
}
