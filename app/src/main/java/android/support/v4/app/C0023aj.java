package android.support.v4.app;

import android.support.v4.p011b.C0058a;
import android.support.v4.p011b.C0060c;
import android.util.Log;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: renamed from: android.support.v4.app.aj */
/* JADX INFO: loaded from: classes.dex */
class C0023aj extends AbstractC0021ah {

    /* JADX INFO: renamed from: a */
    static boolean f69a = false;

    /* JADX INFO: renamed from: b */
    final C0060c f70b = new C0060c();

    /* JADX INFO: renamed from: c */
    final C0060c f71c = new C0060c();

    /* JADX INFO: renamed from: d */
    final String f72d;

    /* JADX INFO: renamed from: e */
    FragmentActivity f73e;

    /* JADX INFO: renamed from: f */
    boolean f74f;

    /* JADX INFO: renamed from: g */
    boolean f75g;

    C0023aj(String str, FragmentActivity fragmentActivity, boolean z) {
        this.f72d = str;
        this.f73e = fragmentActivity;
        this.f74f = z;
    }

    /* JADX INFO: renamed from: a */
    void m55a(FragmentActivity fragmentActivity) {
        this.f73e = fragmentActivity;
    }

    /* JADX INFO: renamed from: a */
    void m56a(C0024ak c0024ak) {
        this.f70b.m208b(c0024ak.f76a, c0024ak);
        if (this.f74f) {
            c0024ak.m65a();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m57a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if (this.f70b.m203a() > 0) {
            printWriter.print(str);
            printWriter.println("Active Loaders:");
            String str2 = str + "    ";
            for (int i = 0; i < this.f70b.m203a(); i++) {
                C0024ak c0024ak = (C0024ak) this.f70b.m211e(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(this.f70b.m210d(i));
                printWriter.print(": ");
                printWriter.println(c0024ak.toString());
                c0024ak.m67a(str2, fileDescriptor, printWriter, strArr);
            }
        }
        if (this.f71c.m203a() > 0) {
            printWriter.print(str);
            printWriter.println("Inactive Loaders:");
            String str3 = str + "    ";
            for (int i2 = 0; i2 < this.f71c.m203a(); i2++) {
                C0024ak c0024ak2 = (C0024ak) this.f71c.m211e(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(this.f71c.m210d(i2));
                printWriter.print(": ");
                printWriter.println(c0024ak2.toString());
                c0024ak2.m67a(str3, fileDescriptor, printWriter, strArr);
            }
        }
    }

    @Override // android.support.v4.app.AbstractC0021ah
    /* JADX INFO: renamed from: a */
    public boolean mo51a() {
        int iM203a = this.f70b.m203a();
        boolean z = false;
        for (int i = 0; i < iM203a; i++) {
            C0024ak c0024ak = (C0024ak) this.f70b.m211e(i);
            z |= c0024ak.f83h && !c0024ak.f81f;
        }
        return z;
    }

    /* JADX INFO: renamed from: b */
    void m58b() {
        if (f69a) {
            Log.v("LoaderManager", "Starting in " + this);
        }
        if (this.f74f) {
            RuntimeException runtimeException = new RuntimeException("here");
            runtimeException.fillInStackTrace();
            Log.w("LoaderManager", "Called doStart when already started: " + this, runtimeException);
        } else {
            this.f74f = true;
            for (int iM203a = this.f70b.m203a() - 1; iM203a >= 0; iM203a--) {
                ((C0024ak) this.f70b.m211e(iM203a)).m65a();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    void m59c() {
        if (f69a) {
            Log.v("LoaderManager", "Stopping in " + this);
        }
        if (!this.f74f) {
            RuntimeException runtimeException = new RuntimeException("here");
            runtimeException.fillInStackTrace();
            Log.w("LoaderManager", "Called doStop when not started: " + this, runtimeException);
        } else {
            for (int iM203a = this.f70b.m203a() - 1; iM203a >= 0; iM203a--) {
                ((C0024ak) this.f70b.m211e(iM203a)).m72e();
            }
            this.f74f = false;
        }
    }

    /* JADX INFO: renamed from: d */
    void m60d() {
        if (f69a) {
            Log.v("LoaderManager", "Retaining in " + this);
        }
        if (!this.f74f) {
            RuntimeException runtimeException = new RuntimeException("here");
            runtimeException.fillInStackTrace();
            Log.w("LoaderManager", "Called doRetain when not started: " + this, runtimeException);
        } else {
            this.f75g = true;
            this.f74f = false;
            for (int iM203a = this.f70b.m203a() - 1; iM203a >= 0; iM203a--) {
                ((C0024ak) this.f70b.m211e(iM203a)).m68b();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    void m61e() {
        if (this.f75g) {
            if (f69a) {
                Log.v("LoaderManager", "Finished Retaining in " + this);
            }
            this.f75g = false;
            for (int iM203a = this.f70b.m203a() - 1; iM203a >= 0; iM203a--) {
                ((C0024ak) this.f70b.m211e(iM203a)).m70c();
            }
        }
    }

    /* JADX INFO: renamed from: f */
    void m62f() {
        for (int iM203a = this.f70b.m203a() - 1; iM203a >= 0; iM203a--) {
            ((C0024ak) this.f70b.m211e(iM203a)).f86k = true;
        }
    }

    /* JADX INFO: renamed from: g */
    void m63g() {
        for (int iM203a = this.f70b.m203a() - 1; iM203a >= 0; iM203a--) {
            ((C0024ak) this.f70b.m211e(iM203a)).m71d();
        }
    }

    /* JADX INFO: renamed from: h */
    void m64h() {
        if (!this.f75g) {
            if (f69a) {
                Log.v("LoaderManager", "Destroying Active in " + this);
            }
            for (int iM203a = this.f70b.m203a() - 1; iM203a >= 0; iM203a--) {
                ((C0024ak) this.f70b.m211e(iM203a)).m73f();
            }
        }
        if (f69a) {
            Log.v("LoaderManager", "Destroying Inactive in " + this);
        }
        for (int iM203a2 = this.f71c.m203a() - 1; iM203a2 >= 0; iM203a2--) {
            ((C0024ak) this.f71c.m211e(iM203a2)).m73f();
        }
        this.f71c.m206b();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        C0058a.m197a(this.f73e, sb);
        sb.append("}}");
        return sb.toString();
    }
}
