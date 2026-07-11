package com.ghosun.dict.activity;

import android.content.DialogInterface;
import android.content.Intent;
import com.ghosun.dict.p031f.C0562b;

/* JADX INFO: renamed from: com.ghosun.dict.activity.cz */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0323cz implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordCardJiaoCaiActivity f1697a;

    /* JADX INFO: renamed from: b */
    private final /* synthetic */ C0562b f1698b;

    DialogInterfaceOnClickListenerC0323cz(WordCardJiaoCaiActivity wordCardJiaoCaiActivity, C0562b c0562b) {
        this.f1697a = wordCardJiaoCaiActivity;
        this.f1698b = c0562b;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        Intent intent = new Intent(this.f1697a.f1185b, (Class<?>) WordCardWebActivity.class);
        switch (i) {
            case 0:
                intent.putExtra("url_type", "en");
                break;
            case 1:
                intent.putExtra("url_type", "ch");
                break;
            case 2:
                intent.putExtra("url_type", "wr");
                break;
        }
        intent.putExtra("book", this.f1698b.wwb_id);
        intent.putExtra("bookName", this.f1698b.wwb_name);
        intent.putExtra("lesson", this.f1698b.now_lesson);
        this.f1697a.startActivity(intent);
        dialogInterface.dismiss();
    }
}
