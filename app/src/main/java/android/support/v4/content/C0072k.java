package android.support.v4.content;

import android.util.Log;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* JADX INFO: renamed from: android.support.v4.content.k */
/* JADX INFO: loaded from: classes.dex */
class C0072k extends FutureTask {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ AbstractC0069h f273a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0072k(AbstractC0069h abstractC0069h, Callable callable) {
        super(callable);
        this.f273a = abstractC0069h;
    }

    @Override // java.util.concurrent.FutureTask
    protected void done() {
        try {
            this.f273a.m264c(get());
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (CancellationException e2) {
            this.f273a.m264c(null);
        } catch (ExecutionException e3) {
            throw new RuntimeException("An error occured while executing doInBackground()", e3.getCause());
        } catch (Throwable th) {
            throw new RuntimeException("An error occured while executing doInBackground()", th);
        }
    }
}
