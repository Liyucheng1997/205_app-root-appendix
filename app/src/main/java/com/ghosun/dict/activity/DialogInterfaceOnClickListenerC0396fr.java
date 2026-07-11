package com.ghosun.dict.activity;

import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.p037mm.sdk.ConstantsUI;

/* JADX INFO: renamed from: com.ghosun.dict.activity.fr */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0396fr implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordMeaning f1810a;

    DialogInterfaceOnClickListenerC0396fr(WordMeaning wordMeaning) {
        this.f1810a = wordMeaning;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        Intent intent = new Intent(this.f1810a.f1472h, (Class<?>) Browser.class);
        intent.putExtra("url", "file:///android_asset/aboutauthor.html");
        intent.putExtra("title", "来自作者的一封信");
        intent.putExtra("wx_share_title", ConstantsUI.PREF_FILE_PATH);
        this.f1810a.startActivity(intent);
    }
}
