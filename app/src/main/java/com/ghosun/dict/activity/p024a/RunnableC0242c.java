package com.ghosun.dict.activity.p024a;

/* JADX INFO: renamed from: com.ghosun.dict.activity.a.c */
/* JADX INFO: loaded from: classes.dex */
class RunnableC0242c implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ DialogC0240a f1588a;

    /* JADX INFO: renamed from: b */
    private final /* synthetic */ int f1589b;

    RunnableC0242c(DialogC0240a dialogC0240a, int i) {
        this.f1588a = dialogC0240a;
        this.f1589b = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f1588a.f1578l.scrollTo(0, this.f1589b * this.f1588a.f1581o.getLineHeight());
    }
}
