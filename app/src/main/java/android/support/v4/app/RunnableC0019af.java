package android.support.v4.app;

/* JADX INFO: renamed from: android.support.v4.app.af */
/* JADX INFO: loaded from: classes.dex */
class RunnableC0019af implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ ListFragment f67a;

    RunnableC0019af(ListFragment listFragment) {
        this.f67a = listFragment;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f67a.f43b.focusableViewAvailable(this.f67a.f43b);
    }
}
