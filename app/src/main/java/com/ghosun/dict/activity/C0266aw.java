package com.ghosun.dict.activity;

import java.util.TimerTask;

/* JADX INFO: renamed from: com.ghosun.dict.activity.aw */
/* JADX INFO: loaded from: classes.dex */
class C0266aw extends TimerTask {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ MainWordDictActivity f1616a;

    C0266aw(MainWordDictActivity mainWordDictActivity) {
        this.f1616a = mainWordDictActivity;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        this.f1616a.m952b();
    }
}
