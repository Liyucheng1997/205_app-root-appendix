package com.ghosun.dict.activity;

import com.ghosun.dict.MyApplication;
import java.io.File;

/* JADX INFO: renamed from: com.ghosun.dict.activity.ad */
/* JADX INFO: loaded from: classes.dex */
class C0247ad extends Thread {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ DialogInterfaceOnClickListenerC0246ac f1594a;

    C0247ad(DialogInterfaceOnClickListenerC0246ac dialogInterfaceOnClickListenerC0246ac) {
        this.f1594a = dialogInterfaceOnClickListenerC0246ac;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        new File(MyApplication.f551g).delete();
    }
}
