package com.ghosun.dict;

import android.content.DialogInterface;
import android.content.Intent;
import com.ghosun.dict.activity.Browser;
import com.tencent.p037mm.sdk.ConstantsUI;

/* JADX INFO: renamed from: com.ghosun.dict.b */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0446b implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ AsyncTaskC0223a f1881a;

    DialogInterfaceOnClickListenerC0446b(AsyncTaskC0223a asyncTaskC0223a) {
        this.f1881a = asyncTaskC0223a;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        Intent intent = new Intent(this.f1881a.f645a.f644c, (Class<?>) Browser.class);
        intent.putExtra("url", "https://mp.weixin.qq.com/s/h7F3LaPzzf6nBCAX9Vg86w");
        intent.putExtra("title", "说明");
        intent.putExtra("wx_share_title", ConstantsUI.PREF_FILE_PATH);
        this.f1881a.f645a.startActivity(intent);
    }
}
