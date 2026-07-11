package com.ghosun.dict.activity;

import com.android.p015b.AbstractC0208a;
import com.android.p015b.InterfaceC0209b;
import com.ghosun.dict.p023a.C0235l;
import com.ghosun.dict.p031f.C0556am;

/* JADX INFO: renamed from: com.ghosun.dict.activity.aq */
/* JADX INFO: loaded from: classes.dex */
class C0260aq implements InterfaceC0209b {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ MainWordCardActivity f1608a;

    C0260aq(MainWordCardActivity mainWordCardActivity) {
        this.f1608a = mainWordCardActivity;
    }

    @Override // com.android.p015b.InterfaceC0209b
    /* JADX INFO: renamed from: a */
    public boolean mo701a(AbstractC0208a abstractC0208a) {
        C0235l c0235l = (C0235l) abstractC0208a;
        for (C0556am c0556am : (Iterable<C0556am>) (Object) c0235l.m836a()) {
            String[] strArrM946a = this.f1608a.m946a(c0556am.word_pos);
            c0556am.wc_word = strArrM946a[0];
            c0556am.wc_meaning = strArrM946a[2];
            c0556am.wc_phone = strArrM946a[1];
            c0235l.m848c(c0556am);
        }
        return true;
    }
}
