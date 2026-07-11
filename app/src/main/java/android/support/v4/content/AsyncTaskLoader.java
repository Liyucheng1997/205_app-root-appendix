package android.support.v4.content;

import android.os.Handler;
import android.os.SystemClock;
import android.support.v4.p011b.C0061d;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public abstract class AsyncTaskLoader extends C0066e {

    /* JADX INFO: renamed from: a */
    volatile RunnableC0062a f232a;

    /* JADX INFO: renamed from: b */
    volatile RunnableC0062a f233b;

    /* JADX INFO: renamed from: c */
    long f234c;

    /* JADX INFO: renamed from: d */
    long f235d;

    /* JADX INFO: renamed from: e */
    Handler f236e;

    @Override // android.support.v4.content.C0066e
    /* JADX INFO: renamed from: a */
    protected void mo218a() {
        super.mo218a();
        m223b();
        this.f232a = new RunnableC0062a(this);
        m224c();
    }

    /* JADX INFO: renamed from: a */
    void m219a(RunnableC0062a runnableC0062a, Object obj) {
        mo220a(obj);
        if (this.f233b == runnableC0062a) {
            this.f235d = SystemClock.uptimeMillis();
            this.f233b = null;
            m224c();
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo220a(Object obj) {
    }

    @Override // android.support.v4.content.C0066e
    /* JADX INFO: renamed from: a */
    public void mo221a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.mo221a(str, fileDescriptor, printWriter, strArr);
        if (this.f232a != null) {
            printWriter.print(str);
            printWriter.print("mTask=");
            printWriter.print(this.f232a);
            printWriter.print(" waiting=");
            printWriter.println(this.f232a.f249b);
        }
        if (this.f233b != null) {
            printWriter.print(str);
            printWriter.print("mCancellingTask=");
            printWriter.print(this.f233b);
            printWriter.print(" waiting=");
            printWriter.println(this.f233b.f249b);
        }
        if (this.f234c != 0) {
            printWriter.print(str);
            printWriter.print("mUpdateThrottle=");
            C0061d.m216a(this.f234c, printWriter);
            printWriter.print(" mLastLoadCompleteTime=");
            C0061d.m215a(this.f235d, SystemClock.uptimeMillis(), printWriter);
            printWriter.println();
        }
    }

    /* JADX INFO: renamed from: b */
    void m222b(RunnableC0062a runnableC0062a, Object obj) {
        if (this.f232a != runnableC0062a) {
            m219a(runnableC0062a, obj);
        } else {
            if (m252l()) {
                mo220a(obj);
                return;
            }
            this.f235d = SystemClock.uptimeMillis();
            this.f232a = null;
            mo230b(obj);
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m223b() {
        boolean zA = false;
        if (this.f232a != null) {
            if (this.f233b != null) {
                if (this.f232a.f249b) {
                    this.f232a.f249b = false;
                    this.f236e.removeCallbacks(this.f232a);
                }
                this.f232a = null;
            } else if (this.f232a.f249b) {
                this.f232a.f249b = false;
                this.f236e.removeCallbacks(this.f232a);
                this.f232a = null;
            } else {
                zA = this.f232a.m268a(false);
                if (zA) {
                    this.f233b = this.f232a;
                }
                this.f232a = null;
            }
        }
        return zA;
    }

    /* JADX INFO: renamed from: c */
    void m224c() {
        if (this.f233b != null || this.f232a == null) {
            return;
        }
        if (this.f232a.f249b) {
            this.f232a.f249b = false;
            this.f236e.removeCallbacks(this.f232a);
        }
        if (this.f234c <= 0 || SystemClock.uptimeMillis() >= this.f235d + this.f234c) {
            this.f232a.m267a(AbstractC0069h.f265d, (Void[]) null);
        } else {
            this.f232a.f249b = true;
            this.f236e.postAtTime(this.f232a, this.f235d + this.f234c);
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract Object mo225d();

    /* JADX INFO: renamed from: e */
    protected Object m226e() {
        return mo225d();
    }
}
