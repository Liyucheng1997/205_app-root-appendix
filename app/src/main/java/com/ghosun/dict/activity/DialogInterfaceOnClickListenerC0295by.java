package com.ghosun.dict.activity;

import android.content.DialogInterface;
import com.ghosun.dict.p023a.C0228e;
import com.ghosun.dict.p023a.C0236m;
import com.ghosun.dict.p031f.C0580t;

/* JADX INFO: renamed from: com.ghosun.dict.activity.by */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0295by implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordBookGroupActivity f1660a;

    /* JADX INFO: renamed from: b */
    private final /* synthetic */ C0580t f1661b;

    DialogInterfaceOnClickListenerC0295by(WordBookGroupActivity wordBookGroupActivity, C0580t c0580t) {
        this.f1660a = wordBookGroupActivity;
        this.f1661b = c0580t;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        new C0228e(this.f1660a.f1034c).m805c(this.f1661b.f2251id);
        new C0236m(this.f1660a.f1034c).m871d(this.f1661b.f2251id);
        this.f1660a.f1043l.notifyDataSetChanged();
    }
}
