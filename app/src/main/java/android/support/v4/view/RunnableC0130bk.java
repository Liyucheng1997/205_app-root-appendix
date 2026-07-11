package android.support.v4.view;

/* JADX INFO: renamed from: android.support.v4.view.bk */
/* JADX INFO: loaded from: classes.dex */
class RunnableC0130bk implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ ViewPager f390a;

    RunnableC0130bk(ViewPager viewPager) {
        this.f390a = viewPager;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f390a.setScrollState(0);
        this.f390a.m312c();
    }
}
