package com.ghosun.dict.activity;

import android.content.DialogInterface;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.p023a.C0235l;
import com.tencent.p037mm.sdk.ConstantsUI;

/* JADX INFO: renamed from: com.ghosun.dict.activity.au */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0264au implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ MainWordCardActivity f1614a;

    DialogInterfaceOnClickListenerC0264au(MainWordCardActivity mainWordCardActivity) {
        this.f1614a = mainWordCardActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        C0235l c0235l = new C0235l(this.f1614a.f812c);
        if (c0235l.m851e(MyApplication.f617n.gu_id) > 0) {
            c0235l.m847c(MyApplication.f617n.gu_id);
        }
        MyApplication.f546b.edit().putString("update_wordcard", ConstantsUI.PREF_FILE_PATH).commit();
        this.f1614a.m949b();
    }
}
