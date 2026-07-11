package android.support.v4.app;

/* JADX INFO: renamed from: android.support.v4.app.y */
/* JADX INFO: loaded from: classes.dex */
class RunnableC0056y implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ int f218a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ int f219b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ C0054w f220c;

    RunnableC0056y(C0054w c0054w, int i, int i2) {
        this.f220c = c0054w;
        this.f218a = i;
        this.f219b = i2;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f220c.m162a(this.f220c.f206o.f27a, (String) null, this.f218a, this.f219b);
    }
}
