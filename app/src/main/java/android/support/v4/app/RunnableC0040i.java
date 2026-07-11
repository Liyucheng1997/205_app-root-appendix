package android.support.v4.app;

import android.support.v4.p011b.C0059b;
import android.util.Log;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;

/* JADX INFO: renamed from: android.support.v4.app.i */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0040i extends AbstractC0018ae implements Runnable {

    /* JADX INFO: renamed from: a */
    final C0054w f100a;

    /* JADX INFO: renamed from: b */
    C0041j f101b;

    /* JADX INFO: renamed from: c */
    C0041j f102c;

    /* JADX INFO: renamed from: d */
    int f103d;

    /* JADX INFO: renamed from: e */
    int f104e;

    /* JADX INFO: renamed from: f */
    int f105f;

    /* JADX INFO: renamed from: g */
    int f106g;

    /* JADX INFO: renamed from: h */
    int f107h;

    /* JADX INFO: renamed from: i */
    int f108i;

    /* JADX INFO: renamed from: j */
    int f109j;

    /* JADX INFO: renamed from: k */
    boolean f110k;

    /* JADX INFO: renamed from: m */
    String f112m;

    /* JADX INFO: renamed from: n */
    boolean f113n;

    /* JADX INFO: renamed from: p */
    int f115p;

    /* JADX INFO: renamed from: q */
    CharSequence f116q;

    /* JADX INFO: renamed from: r */
    int f117r;

    /* JADX INFO: renamed from: s */
    CharSequence f118s;

    /* JADX INFO: renamed from: l */
    boolean f111l = true;

    /* JADX INFO: renamed from: o */
    int f114o = -1;

    public RunnableC0040i(C0054w c0054w) {
        this.f100a = c0054w;
    }

    @Override // android.support.v4.app.AbstractC0018ae
    /* JADX INFO: renamed from: a */
    public int mo48a() {
        return m80a(false);
    }

    /* JADX INFO: renamed from: a */
    int m80a(boolean z) {
        if (this.f113n) {
            throw new IllegalStateException("commit already called");
        }
        if (C0054w.f191a) {
            Log.v("FragmentManager", "Commit: " + this);
            m83a("  ", null, new PrintWriter(new C0059b("FragmentManager")), null);
        }
        this.f113n = true;
        if (this.f110k) {
            this.f114o = this.f100a.m144a(this);
        } else {
            this.f114o = -1;
        }
        this.f100a.m160a(this, z);
        return this.f114o;
    }

    @Override // android.support.v4.app.AbstractC0018ae
    /* JADX INFO: renamed from: a */
    public AbstractC0018ae mo49a(ComponentCallbacksC0044m componentCallbacksC0044m) {
        C0041j c0041j = new C0041j();
        c0041j.f121c = 3;
        c0041j.f122d = componentCallbacksC0044m;
        m82a(c0041j);
        return this;
    }

    /* JADX INFO: renamed from: a */
    void m81a(int i) {
        if (this.f110k) {
            if (C0054w.f191a) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            for (C0041j c0041j = this.f101b; c0041j != null; c0041j = c0041j.f119a) {
                if (c0041j.f122d != null) {
                    c0041j.f122d.f138A += i;
                    if (C0054w.f191a) {
                        Log.v("FragmentManager", "Bump nesting of " + c0041j.f122d + " to " + c0041j.f122d.f138A);
                    }
                }
                if (c0041j.f127i != null) {
                    for (int size = c0041j.f127i.size() - 1; size >= 0; size--) {
                        ComponentCallbacksC0044m componentCallbacksC0044m = (ComponentCallbacksC0044m) c0041j.f127i.get(size);
                        componentCallbacksC0044m.f138A += i;
                        if (C0054w.f191a) {
                            Log.v("FragmentManager", "Bump nesting of " + componentCallbacksC0044m + " to " + componentCallbacksC0044m.f138A);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    void m82a(C0041j c0041j) {
        if (this.f101b == null) {
            this.f102c = c0041j;
            this.f101b = c0041j;
        } else {
            c0041j.f120b = this.f102c;
            this.f102c.f119a = c0041j;
            this.f102c = c0041j;
        }
        c0041j.f123e = this.f104e;
        c0041j.f124f = this.f105f;
        c0041j.f125g = this.f106g;
        c0041j.f126h = this.f107h;
        this.f103d++;
    }

    /* JADX INFO: renamed from: a */
    public void m83a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        m84a(str, printWriter, true);
    }

    /* JADX INFO: renamed from: a */
    public void m84a(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f112m);
            printWriter.print(" mIndex=");
            printWriter.print(this.f114o);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f113n);
            if (this.f108i != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f108i));
                printWriter.print(" mTransitionStyle=#");
                printWriter.println(Integer.toHexString(this.f109j));
            }
            if (this.f104e != 0 || this.f105f != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f104e));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f105f));
            }
            if (this.f106g != 0 || this.f107h != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f106g));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f107h));
            }
            if (this.f115p != 0 || this.f116q != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f115p));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f116q);
            }
            if (this.f117r != 0 || this.f118s != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f117r));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f118s);
            }
        }
        if (this.f101b != null) {
            printWriter.print(str);
            printWriter.println("Operations:");
            String str3 = str + "    ";
            int i = 0;
            C0041j c0041j = this.f101b;
            while (c0041j != null) {
                switch (c0041j.f121c) {
                    case 0:
                        str2 = "NULL";
                        break;
                    case 1:
                        str2 = "ADD";
                        break;
                    case 2:
                        str2 = "REPLACE";
                        break;
                    case 3:
                        str2 = "REMOVE";
                        break;
                    case 4:
                        str2 = "HIDE";
                        break;
                    case 5:
                        str2 = "SHOW";
                        break;
                    case 6:
                        str2 = "DETACH";
                        break;
                    case 7:
                        str2 = "ATTACH";
                        break;
                    default:
                        str2 = "cmd=" + c0041j.f121c;
                        break;
                }
                printWriter.print(str);
                printWriter.print("  Op #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.print(str2);
                printWriter.print(" ");
                printWriter.println(c0041j.f122d);
                if (z) {
                    if (c0041j.f123e != 0 || c0041j.f124f != 0) {
                        printWriter.print(str);
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(c0041j.f123e));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(c0041j.f124f));
                    }
                    if (c0041j.f125g != 0 || c0041j.f126h != 0) {
                        printWriter.print(str);
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(c0041j.f125g));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(c0041j.f126h));
                    }
                }
                if (c0041j.f127i != null && c0041j.f127i.size() > 0) {
                    for (int i2 = 0; i2 < c0041j.f127i.size(); i2++) {
                        printWriter.print(str3);
                        if (c0041j.f127i.size() == 1) {
                            printWriter.print("Removed: ");
                        } else {
                            if (i2 == 0) {
                                printWriter.println("Removed:");
                            }
                            printWriter.print(str3);
                            printWriter.print("  #");
                            printWriter.print(i2);
                            printWriter.print(": ");
                        }
                        printWriter.println(c0041j.f127i.get(i2));
                    }
                }
                c0041j = c0041j.f119a;
                i++;
            }
        }
    }

    @Override // android.support.v4.app.AbstractC0018ae
    /* JADX INFO: renamed from: b */
    public int mo50b() {
        return m80a(true);
    }

    /* JADX INFO: renamed from: b */
    public void m85b(boolean z) {
        if (C0054w.f191a) {
            Log.v("FragmentManager", "popFromBackStack: " + this);
            m83a("  ", null, new PrintWriter(new C0059b("FragmentManager")), null);
        }
        m81a(-1);
        for (C0041j c0041j = this.f102c; c0041j != null; c0041j = c0041j.f120b) {
            switch (c0041j.f121c) {
                case 1:
                    ComponentCallbacksC0044m componentCallbacksC0044m = c0041j.f122d;
                    componentCallbacksC0044m.f153P = c0041j.f126h;
                    this.f100a.m157a(componentCallbacksC0044m, C0054w.m142c(this.f108i), this.f109j);
                    break;
                case 2:
                    ComponentCallbacksC0044m componentCallbacksC0044m2 = c0041j.f122d;
                    if (componentCallbacksC0044m2 != null) {
                        componentCallbacksC0044m2.f153P = c0041j.f126h;
                        this.f100a.m157a(componentCallbacksC0044m2, C0054w.m142c(this.f108i), this.f109j);
                    }
                    if (c0041j.f127i != null) {
                        for (int i = 0; i < c0041j.f127i.size(); i++) {
                            ComponentCallbacksC0044m componentCallbacksC0044m3 = (ComponentCallbacksC0044m) c0041j.f127i.get(i);
                            componentCallbacksC0044m3.f153P = c0041j.f125g;
                            this.f100a.m159a(componentCallbacksC0044m3, false);
                        }
                    }
                    break;
                case 3:
                    ComponentCallbacksC0044m componentCallbacksC0044m4 = c0041j.f122d;
                    componentCallbacksC0044m4.f153P = c0041j.f125g;
                    this.f100a.m159a(componentCallbacksC0044m4, false);
                    break;
                case 4:
                    ComponentCallbacksC0044m componentCallbacksC0044m5 = c0041j.f122d;
                    componentCallbacksC0044m5.f153P = c0041j.f125g;
                    this.f100a.m174c(componentCallbacksC0044m5, C0054w.m142c(this.f108i), this.f109j);
                    break;
                case 5:
                    ComponentCallbacksC0044m componentCallbacksC0044m6 = c0041j.f122d;
                    componentCallbacksC0044m6.f153P = c0041j.f126h;
                    this.f100a.m169b(componentCallbacksC0044m6, C0054w.m142c(this.f108i), this.f109j);
                    break;
                case 6:
                    ComponentCallbacksC0044m componentCallbacksC0044m7 = c0041j.f122d;
                    componentCallbacksC0044m7.f153P = c0041j.f125g;
                    this.f100a.m180e(componentCallbacksC0044m7, C0054w.m142c(this.f108i), this.f109j);
                    break;
                case 7:
                    ComponentCallbacksC0044m componentCallbacksC0044m8 = c0041j.f122d;
                    componentCallbacksC0044m8.f153P = c0041j.f125g;
                    this.f100a.m178d(componentCallbacksC0044m8, C0054w.m142c(this.f108i), this.f109j);
                    break;
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + c0041j.f121c);
            }
        }
        if (z) {
            this.f100a.m149a(this.f100a.f205n, C0054w.m142c(this.f108i), this.f109j, true);
        }
        if (this.f114o >= 0) {
            this.f100a.m166b(this.f114o);
            this.f114o = -1;
        }
    }

    /* JADX INFO: renamed from: c */
    public String m86c() {
        return this.f112m;
    }

    @Override // java.lang.Runnable
    public void run() {
        ComponentCallbacksC0044m componentCallbacksC0044m;
        if (C0054w.f191a) {
            Log.v("FragmentManager", "Run: " + this);
        }
        if (this.f110k && this.f114o < 0) {
            throw new IllegalStateException("addToBackStack() called after commit()");
        }
        m81a(1);
        for (C0041j c0041j = this.f101b; c0041j != null; c0041j = c0041j.f119a) {
            switch (c0041j.f121c) {
                case 1:
                    ComponentCallbacksC0044m componentCallbacksC0044m2 = c0041j.f122d;
                    componentCallbacksC0044m2.f153P = c0041j.f123e;
                    this.f100a.m159a(componentCallbacksC0044m2, false);
                    break;
                case 2:
                    ComponentCallbacksC0044m componentCallbacksC0044m3 = c0041j.f122d;
                    if (this.f100a.f198g != null) {
                        componentCallbacksC0044m = componentCallbacksC0044m3;
                        for (int i = 0; i < this.f100a.f198g.size(); i++) {
                            ComponentCallbacksC0044m componentCallbacksC0044m4 = (ComponentCallbacksC0044m) this.f100a.f198g.get(i);
                            if (C0054w.f191a) {
                                Log.v("FragmentManager", "OP_REPLACE: adding=" + componentCallbacksC0044m + " old=" + componentCallbacksC0044m4);
                            }
                            if (componentCallbacksC0044m == null || componentCallbacksC0044m4.f144G == componentCallbacksC0044m.f144G) {
                                if (componentCallbacksC0044m4 == componentCallbacksC0044m) {
                                    componentCallbacksC0044m = null;
                                    c0041j.f122d = null;
                                } else {
                                    if (c0041j.f127i == null) {
                                        c0041j.f127i = new ArrayList();
                                    }
                                    c0041j.f127i.add(componentCallbacksC0044m4);
                                    componentCallbacksC0044m4.f153P = c0041j.f124f;
                                    if (this.f110k) {
                                        componentCallbacksC0044m4.f138A++;
                                        if (C0054w.f191a) {
                                            Log.v("FragmentManager", "Bump nesting of " + componentCallbacksC0044m4 + " to " + componentCallbacksC0044m4.f138A);
                                        }
                                    }
                                    this.f100a.m157a(componentCallbacksC0044m4, this.f108i, this.f109j);
                                }
                            }
                        }
                    } else {
                        componentCallbacksC0044m = componentCallbacksC0044m3;
                    }
                    if (componentCallbacksC0044m != null) {
                        componentCallbacksC0044m.f153P = c0041j.f123e;
                        this.f100a.m159a(componentCallbacksC0044m, false);
                    }
                    break;
                case 3:
                    ComponentCallbacksC0044m componentCallbacksC0044m5 = c0041j.f122d;
                    componentCallbacksC0044m5.f153P = c0041j.f124f;
                    this.f100a.m157a(componentCallbacksC0044m5, this.f108i, this.f109j);
                    break;
                case 4:
                    ComponentCallbacksC0044m componentCallbacksC0044m6 = c0041j.f122d;
                    componentCallbacksC0044m6.f153P = c0041j.f124f;
                    this.f100a.m169b(componentCallbacksC0044m6, this.f108i, this.f109j);
                    break;
                case 5:
                    ComponentCallbacksC0044m componentCallbacksC0044m7 = c0041j.f122d;
                    componentCallbacksC0044m7.f153P = c0041j.f123e;
                    this.f100a.m174c(componentCallbacksC0044m7, this.f108i, this.f109j);
                    break;
                case 6:
                    ComponentCallbacksC0044m componentCallbacksC0044m8 = c0041j.f122d;
                    componentCallbacksC0044m8.f153P = c0041j.f124f;
                    this.f100a.m178d(componentCallbacksC0044m8, this.f108i, this.f109j);
                    break;
                case 7:
                    ComponentCallbacksC0044m componentCallbacksC0044m9 = c0041j.f122d;
                    componentCallbacksC0044m9.f153P = c0041j.f123e;
                    this.f100a.m180e(componentCallbacksC0044m9, this.f108i, this.f109j);
                    break;
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + c0041j.f121c);
            }
        }
        this.f100a.m149a(this.f100a.f205n, this.f108i, this.f109j, true);
        if (this.f110k) {
            this.f100a.m167b(this);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f114o >= 0) {
            sb.append(" #");
            sb.append(this.f114o);
        }
        if (this.f112m != null) {
            sb.append(" ");
            sb.append(this.f112m);
        }
        sb.append("}");
        return sb.toString();
    }
}
