package android.support.v4.content;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: android.support.v4.content.h */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0069h {

    /* JADX INFO: renamed from: a */
    private static final ThreadFactory f262a = new ThreadFactoryC0070i();

    /* JADX INFO: renamed from: b */
    private static final BlockingQueue f263b = new LinkedBlockingQueue(10);

    /* JADX INFO: renamed from: d */
    public static final Executor f265d = new ThreadPoolExecutor(5, 128, 1, TimeUnit.SECONDS, (BlockingQueue<Runnable>) f263b, f262a);

    /* JADX INFO: renamed from: c */
    private static final HandlerC0075n f264c = new HandlerC0075n(null);

    /* JADX INFO: renamed from: e */
    private static volatile Executor f266e = f265d;

    /* JADX INFO: renamed from: h */
    private volatile EnumC0076o f269h = EnumC0076o.PENDING;

    /* JADX INFO: renamed from: i */
    final AtomicBoolean f270i = new AtomicBoolean();

    /* JADX INFO: renamed from: f */
    private final AbstractCallableC0077p f267f = new C0071j(this);

    /* JADX INFO: renamed from: g */
    private final FutureTask f268g = new C0072k(this, this.f267f);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m264c(Object obj) {
        if (this.f270i.get()) {
            return;
        }
        m265d(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public Object m265d(Object obj) {
        f264c.obtainMessage(1, new C0074m(this, obj)).sendToTarget();
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m266e(Object obj) {
        if (m272c()) {
            m270b(obj);
        } else {
            mo244a(obj);
        }
        this.f269h = EnumC0076o.FINISHED;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC0069h m267a(Executor executor, Object... objArr) {
        if (this.f269h != EnumC0076o.PENDING) {
            switch (C0073l.f274a[this.f269h.ordinal()]) {
                case 1:
                    throw new IllegalStateException("Cannot execute task: the task is already running.");
                case 2:
                    throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
            }
        }
        this.f269h = EnumC0076o.RUNNING;
        m269b();
        this.f267f.f281b = objArr;
        executor.execute(this.f268g);
        return this;
    }

    /* JADX INFO: renamed from: a */
    protected abstract Object mo241a(Object... objArr);

    /* JADX INFO: renamed from: a */
    protected void mo243a() {
    }

    /* JADX INFO: renamed from: a */
    protected void mo244a(Object obj) {
    }

    /* JADX INFO: renamed from: a */
    public final boolean m268a(boolean z) {
        return this.f268g.cancel(z);
    }

    /* JADX INFO: renamed from: b */
    protected void m269b() {
    }

    /* JADX INFO: renamed from: b */
    protected void m270b(Object obj) {
        mo243a();
    }

    /* JADX INFO: renamed from: b */
    protected void m271b(Object... objArr) {
    }

    /* JADX INFO: renamed from: c */
    public final boolean m272c() {
        return this.f268g.isCancelled();
    }
}
