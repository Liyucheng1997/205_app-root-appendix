package com.ghosun.dict.activity;

import android.content.DialogInterface;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.p023a.C0235l;
import com.tencent.p037mm.sdk.ConstantsUI;

/* JADX INFO: renamed from: com.ghosun.dict.activity.de */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0329de implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordCardLibChooseActivity f1711a;

    DialogInterfaceOnClickListenerC0329de(WordCardLibChooseActivity wordCardLibChooseActivity) {
        this.f1711a = wordCardLibChooseActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        new C0235l(this.f1711a.f1206b).m843b(MyApplication.f617n.gu_id);
        MyApplication.f546b.edit().putString("update_wordcard", ConstantsUI.PREF_FILE_PATH).putString("WordCardLibChoose_Name", ConstantsUI.PREF_FILE_PATH).putInt("last_choose", -1).commit();
    }
}
