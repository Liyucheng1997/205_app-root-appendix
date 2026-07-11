package android.support.v4.content;

import android.content.Context;
import android.support.v4.p011b.C0058a;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: renamed from: android.support.v4.content.e */
/* JADX INFO: loaded from: classes.dex */
public class C0066e {

    /* JADX INFO: renamed from: m */
    int f254m;

    /* JADX INFO: renamed from: n */
    InterfaceC0068g f255n;

    /* JADX INFO: renamed from: o */
    Context f256o;

    /* JADX INFO: renamed from: p */
    boolean f257p;

    /* JADX INFO: renamed from: q */
    boolean f258q;

    /* JADX INFO: renamed from: r */
    boolean f259r;

    /* JADX INFO: renamed from: s */
    boolean f260s;

    /* JADX INFO: renamed from: a */
    protected void mo218a() {
    }

    /* JADX INFO: renamed from: a */
    public void m247a(int i, InterfaceC0068g interfaceC0068g) {
        if (this.f255n != null) {
            throw new IllegalStateException("There is already a listener registered");
        }
        this.f255n = interfaceC0068g;
        this.f254m = i;
    }

    /* JADX INFO: renamed from: a */
    public void m248a(InterfaceC0068g interfaceC0068g) {
        if (this.f255n == null) {
            throw new IllegalStateException("No listener register");
        }
        if (this.f255n != interfaceC0068g) {
            throw new IllegalArgumentException("Attempting to unregister the wrong listener");
        }
        this.f255n = null;
    }

    /* JADX INFO: renamed from: a */
    public void mo221a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mId=");
        printWriter.print(this.f254m);
        printWriter.print(" mListener=");
        printWriter.println(this.f255n);
        printWriter.print(str);
        printWriter.print("mStarted=");
        printWriter.print(this.f257p);
        printWriter.print(" mContentChanged=");
        printWriter.print(this.f260s);
        printWriter.print(" mAbandoned=");
        printWriter.print(this.f258q);
        printWriter.print(" mReset=");
        printWriter.println(this.f259r);
    }

    /* JADX INFO: renamed from: b */
    public void mo230b(Object obj) {
        if (this.f255n != null) {
            this.f255n.mo66a(this, obj);
        }
    }

    /* JADX INFO: renamed from: c */
    public String m249c(Object obj) {
        StringBuilder sb = new StringBuilder(64);
        C0058a.m197a(obj, sb);
        sb.append("}");
        return sb.toString();
    }

    /* JADX INFO: renamed from: g */
    protected void mo232g() {
    }

    /* JADX INFO: renamed from: h */
    protected void mo233h() {
    }

    /* JADX INFO: renamed from: i */
    protected void mo234i() {
    }

    /* JADX INFO: renamed from: j */
    public Context m250j() {
        return this.f256o;
    }

    /* JADX INFO: renamed from: k */
    public boolean m251k() {
        return this.f257p;
    }

    /* JADX INFO: renamed from: l */
    public boolean m252l() {
        return this.f258q;
    }

    /* JADX INFO: renamed from: m */
    public boolean m253m() {
        return this.f259r;
    }

    /* JADX INFO: renamed from: n */
    public final void m254n() {
        this.f257p = true;
        this.f259r = false;
        this.f258q = false;
        mo232g();
    }

    /* JADX INFO: renamed from: o */
    public void m255o() {
        mo218a();
    }

    /* JADX INFO: renamed from: p */
    public void m256p() {
        this.f257p = false;
        mo233h();
    }

    /* JADX INFO: renamed from: q */
    public void m257q() {
        mo234i();
        this.f259r = true;
        this.f257p = false;
        this.f258q = false;
        this.f260s = false;
    }

    /* JADX INFO: renamed from: r */
    public boolean m258r() {
        boolean z = this.f260s;
        this.f260s = false;
        return z;
    }

    /* JADX INFO: renamed from: s */
    public void m259s() {
        if (this.f257p) {
            m255o();
        } else {
            this.f260s = true;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        C0058a.m197a(this, sb);
        sb.append(" id=");
        sb.append(this.f254m);
        sb.append("}");
        return sb.toString();
    }
}
