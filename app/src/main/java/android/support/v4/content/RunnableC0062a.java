package android.support.v4.content;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: renamed from: android.support.v4.content.a */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0062a extends AbstractC0069h implements Runnable {

    /* JADX INFO: renamed from: a */
    Object f248a;

    /* JADX INFO: renamed from: b */
    boolean f249b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ AsyncTaskLoader f250c;

    /* JADX INFO: renamed from: e */
    private CountDownLatch f251e = new CountDownLatch(1);

    RunnableC0062a(AsyncTaskLoader asyncTaskLoader) {
        this.f250c = asyncTaskLoader;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v4.content.AbstractC0069h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Object mo241a(Object... voidArr) {
        this.f248a = this.f250c.m226e();
        return this.f248a;
    }

    @Override // android.support.v4.content.AbstractC0069h
    /* JADX INFO: renamed from: a */
    protected void mo243a() {
        try {
            this.f250c.m219a(this, this.f248a);
        } finally {
            this.f251e.countDown();
        }
    }

    @Override // android.support.v4.content.AbstractC0069h
    /* JADX INFO: renamed from: a */
    protected void mo244a(Object obj) {
        try {
            this.f250c.m222b(this, obj);
        } finally {
            this.f251e.countDown();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f249b = false;
        this.f250c.m224c();
    }
}
