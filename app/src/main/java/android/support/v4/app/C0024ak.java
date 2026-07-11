package android.support.v4.app;

import android.os.Bundle;
import android.support.v4.content.C0066e;
import android.support.v4.content.InterfaceC0068g;
import android.support.v4.p011b.C0058a;
import android.util.Log;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;

/* JADX INFO: renamed from: android.support.v4.app.ak */
/* JADX INFO: loaded from: classes.dex */
final class C0024ak implements InterfaceC0068g {

    /* JADX INFO: renamed from: a */
     int f76a;

    /* JADX INFO: renamed from: b */
     Bundle f77b;

    /* JADX INFO: renamed from: c */
    InterfaceC0022ai f78c;

    /* JADX INFO: renamed from: d */
    C0066e f79d;

    /* JADX INFO: renamed from: e */
    boolean f80e;

    /* JADX INFO: renamed from: f */
    boolean f81f;

    /* JADX INFO: renamed from: g */
    Object f82g;

    /* JADX INFO: renamed from: h */
    boolean f83h;

    /* JADX INFO: renamed from: i */
    boolean f84i;

    /* JADX INFO: renamed from: j */
    boolean f85j;

    /* JADX INFO: renamed from: k */
    boolean f86k;

    /* JADX INFO: renamed from: l */
    boolean f87l;

    /* JADX INFO: renamed from: m */
    boolean f88m;

    /* JADX INFO: renamed from: n */
    C0024ak f89n;

    /* JADX INFO: renamed from: o */
     /* synthetic */ C0023aj f90o;

    /* JADX INFO: renamed from: a */
    void m65a() {
        if (this.f84i && this.f85j) {
            this.f83h = true;
            return;
        }
        if (this.f83h) {
            return;
        }
        this.f83h = true;
        if (C0023aj.f69a) {
            Log.v("LoaderManager", "  Starting: " + this);
        }
        if (this.f79d == null && this.f78c != null) {
            this.f79d = this.f78c.m52a(this.f76a, this.f77b);
        }
        if (this.f79d != null) {
            if (this.f79d.getClass().isMemberClass() && !Modifier.isStatic(this.f79d.getClass().getModifiers())) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + this.f79d);
            }
            if (!this.f88m) {
                this.f79d.m247a(this.f76a, this);
                this.f88m = true;
            }
            this.f79d.m254n();
        }
    }

    @Override // android.support.v4.content.InterfaceC0068g
    /* JADX INFO: renamed from: a */
    public void mo66a(C0066e c0066e, Object obj) {
        if (C0023aj.f69a) {
            Log.v("LoaderManager", "onLoadComplete: " + this);
        }
        if (this.f87l) {
            if (C0023aj.f69a) {
                Log.v("LoaderManager", "  Ignoring load complete -- destroyed");
                return;
            }
            return;
        }
        if (this.f90o.f70b.m204a(this.f76a) != this) {
            if (C0023aj.f69a) {
                Log.v("LoaderManager", "  Ignoring load complete -- not active");
                return;
            }
            return;
        }
        C0024ak c0024ak = this.f89n;
        if (c0024ak != null) {
            if (C0023aj.f69a) {
                Log.v("LoaderManager", "  Switching to pending loader: " + c0024ak);
            }
            this.f89n = null;
            this.f90o.f70b.m208b(this.f76a, null);
            m73f();
            this.f90o.m56a(c0024ak);
            return;
        }
        if (this.f82g != obj || !this.f80e) {
            this.f82g = obj;
            this.f80e = true;
            if (this.f83h) {
                m69b(c0066e, obj);
            }
        }
        C0024ak c0024ak2 = (C0024ak) this.f90o.f71c.m204a(this.f76a);
        if (c0024ak2 != null && c0024ak2 != this) {
            c0024ak2.f81f = false;
            c0024ak2.m73f();
            this.f90o.f71c.m209c(this.f76a);
        }
        if (this.f90o.f73e == null || this.f90o.mo51a()) {
            return;
        }
        this.f90o.f73e.f28b.m176d();
    }

    /* JADX INFO: renamed from: a */
    public void m67a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mId=");
        printWriter.print(this.f76a);
        printWriter.print(" mArgs=");
        printWriter.println(this.f77b);
        printWriter.print(str);
        printWriter.print("mCallbacks=");
        printWriter.println(this.f78c);
        printWriter.print(str);
        printWriter.print("mLoader=");
        printWriter.println(this.f79d);
        if (this.f79d != null) {
            this.f79d.mo221a(str + "  ", fileDescriptor, printWriter, strArr);
        }
        if (this.f80e || this.f81f) {
            printWriter.print(str);
            printWriter.print("mHaveData=");
            printWriter.print(this.f80e);
            printWriter.print("  mDeliveredData=");
            printWriter.println(this.f81f);
            printWriter.print(str);
            printWriter.print("mData=");
            printWriter.println(this.f82g);
        }
        printWriter.print(str);
        printWriter.print("mStarted=");
        printWriter.print(this.f83h);
        printWriter.print(" mReportNextStart=");
        printWriter.print(this.f86k);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f87l);
        printWriter.print(str);
        printWriter.print("mRetaining=");
        printWriter.print(this.f84i);
        printWriter.print(" mRetainingStarted=");
        printWriter.print(this.f85j);
        printWriter.print(" mListenerRegistered=");
        printWriter.println(this.f88m);
        if (this.f89n != null) {
            printWriter.print(str);
            printWriter.println("Pending Loader ");
            printWriter.print(this.f89n);
            printWriter.println(":");
            this.f89n.m67a(str + "  ", fileDescriptor, printWriter, strArr);
        }
    }

    /* JADX INFO: renamed from: b */
    void m68b() {
        if (C0023aj.f69a) {
            Log.v("LoaderManager", "  Retaining: " + this);
        }
        this.f84i = true;
        this.f85j = this.f83h;
        this.f83h = false;
        this.f78c = null;
    }

    /* JADX INFO: renamed from: b */
    void m69b(C0066e c0066e, Object obj) {
        String str;
        if (this.f78c != null) {
            if (this.f90o.f73e != null) {
                String str2 = this.f90o.f73e.f28b.f212u;
                this.f90o.f73e.f28b.f212u = "onLoadFinished";
                str = str2;
            } else {
                str = null;
            }
            try {
                if (C0023aj.f69a) {
                    Log.v("LoaderManager", "  onLoadFinished in " + c0066e + ": " + c0066e.m249c(obj));
                }
                this.f78c.m54a(c0066e, obj);
                if (this.f90o.f73e != null) {
                    this.f90o.f73e.f28b.f212u = str;
                }
                this.f81f = true;
            } catch (Throwable th) {
                if (this.f90o.f73e != null) {
                    this.f90o.f73e.f28b.f212u = str;
                }
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    void m70c() {
        if (this.f84i) {
            if (C0023aj.f69a) {
                Log.v("LoaderManager", "  Finished Retaining: " + this);
            }
            this.f84i = false;
            if (this.f83h != this.f85j && !this.f83h) {
                m72e();
            }
        }
        if (this.f83h && this.f80e && !this.f86k) {
            m69b(this.f79d, this.f82g);
        }
    }

    /* JADX INFO: renamed from: d */
    void m71d() {
        if (this.f83h && this.f86k) {
            this.f86k = false;
            if (this.f80e) {
                m69b(this.f79d, this.f82g);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    void m72e() {
        if (C0023aj.f69a) {
            Log.v("LoaderManager", "  Stopping: " + this);
        }
        this.f83h = false;
        if (this.f84i || this.f79d == null || !this.f88m) {
            return;
        }
        this.f88m = false;
        this.f79d.m248a(this);
        this.f79d.m256p();
    }

    /* JADX INFO: renamed from: f */
    void m73f() {
        String str;
        if (C0023aj.f69a) {
            Log.v("LoaderManager", "  Destroying: " + this);
        }
        this.f87l = true;
        boolean z = this.f81f;
        this.f81f = false;
        if (this.f78c != null && this.f79d != null && this.f80e && z) {
            if (C0023aj.f69a) {
                Log.v("LoaderManager", "  Reseting: " + this);
            }
            if (this.f90o.f73e != null) {
                String str2 = this.f90o.f73e.f28b.f212u;
                this.f90o.f73e.f28b.f212u = "onLoaderReset";
                str = str2;
            } else {
                str = null;
            }
            try {
                this.f78c.m53a(this.f79d);
                if (this.f90o.f73e != null) {
                    this.f90o.f73e.f28b.f212u = str;
                }
            } catch (Throwable th) {
                if (this.f90o.f73e != null) {
                    this.f90o.f73e.f28b.f212u = str;
                }
                throw th;
            }
        }
        this.f78c = null;
        this.f82g = null;
        this.f80e = false;
        if (this.f79d != null) {
            if (this.f88m) {
                this.f88m = false;
                this.f79d.m248a(this);
            }
            this.f79d.m257q();
        }
        if (this.f89n != null) {
            this.f89n.m73f();
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("LoaderInfo{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" #");
        sb.append(this.f76a);
        sb.append(" : ");
        C0058a.m197a(this.f79d, sb);
        sb.append("}}");
        return sb.toString();
    }
}
