package android.support.v4.content;

import android.os.Process;

/* JADX INFO: renamed from: android.support.v4.content.j */
/* JADX INFO: loaded from: classes.dex */
class C0071j extends AbstractCallableC0077p {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ AbstractC0069h f272a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0071j(AbstractC0069h abstractC0069h) {
        super(null);
        this.f272a = abstractC0069h;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        this.f272a.f270i.set(true);
        Process.setThreadPriority(10);
        return this.f272a.m265d(this.f272a.mo241a(this.f281b));
    }
}
