package com.ghosun.ecreader.p033b;

/* JADX INFO: renamed from: com.ghosun.ecreader.b.g */
/* JADX INFO: loaded from: classes.dex */
class RunnableC0609g implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ DialogC0607e f2443a;

    /* JADX INFO: renamed from: b */
    private final /* synthetic */ int f2444b;

    RunnableC0609g(DialogC0607e dialogC0607e, int i) {
        this.f2443a = dialogC0607e;
        this.f2444b = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f2443a.f2425h.scrollTo(0, this.f2444b * this.f2443a.f2428k.getLineHeight());
    }
}
