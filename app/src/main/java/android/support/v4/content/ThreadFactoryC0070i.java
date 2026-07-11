package android.support.v4.content;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: android.support.v4.content.i */
/* JADX INFO: loaded from: classes.dex */
final class ThreadFactoryC0070i implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    private final AtomicInteger f271a = new AtomicInteger(1);

    ThreadFactoryC0070i() {
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return new Thread(runnable, "ModernAsyncTask #" + this.f271a.getAndIncrement());
    }
}
