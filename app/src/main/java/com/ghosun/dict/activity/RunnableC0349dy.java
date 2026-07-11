package com.ghosun.dict.activity;

/* JADX INFO: renamed from: com.ghosun.dict.activity.dy */
/* JADX INFO: loaded from: classes.dex */
class RunnableC0349dy implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordCardRememberActivity f1747a;

    RunnableC0349dy(WordCardRememberActivity wordCardRememberActivity) {
        this.f1747a = wordCardRememberActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f1747a.f1312y.fullScroll(130);
    }
}
