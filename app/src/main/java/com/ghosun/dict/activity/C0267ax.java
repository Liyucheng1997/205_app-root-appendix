package com.ghosun.dict.activity;

import java.util.TimerTask;

/* JADX INFO: renamed from: com.ghosun.dict.activity.ax */
/* JADX INFO: loaded from: classes.dex */
class C0267ax extends TimerTask {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ MainWordDictActivity f1617a;

    C0267ax(MainWordDictActivity mainWordDictActivity) {
        this.f1617a = mainWordDictActivity;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        this.f1617a.m952b();
    }
}
