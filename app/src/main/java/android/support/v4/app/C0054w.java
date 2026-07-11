package android.support.v4.app;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.support.v4.p011b.C0058a;
import android.support.v4.p011b.C0059b;
import android.util.Log;
import android.util.SparseArray;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.ScaleAnimation;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: android.support.v4.app.w */
/* JADX INFO: loaded from: classes.dex */
final class C0054w extends AbstractC0052u {

    /* JADX INFO: renamed from: A */
    static final Interpolator f188A;

    /* JADX INFO: renamed from: B */
    static final Interpolator f189B;

    /* JADX INFO: renamed from: C */
    static final Interpolator f190C;

    /* JADX INFO: renamed from: a */
    static boolean f191a = false;

    /* JADX INFO: renamed from: b */
    static final boolean f192b;

    /* JADX INFO: renamed from: z */
    static final Interpolator f193z;

    /* JADX INFO: renamed from: c */
    ArrayList f194c;

    /* JADX INFO: renamed from: d */
    Runnable[] f195d;

    /* JADX INFO: renamed from: e */
    boolean f196e;

    /* JADX INFO: renamed from: f */
    ArrayList f197f;

    /* JADX INFO: renamed from: g */
    ArrayList f198g;

    /* JADX INFO: renamed from: h */
    ArrayList f199h;

    /* JADX INFO: renamed from: i */
    ArrayList f200i;

    /* JADX INFO: renamed from: j */
    ArrayList f201j;

    /* JADX INFO: renamed from: k */
    ArrayList f202k;

    /* JADX INFO: renamed from: l */
    ArrayList f203l;

    /* JADX INFO: renamed from: m */
    ArrayList f204m;

    /* JADX INFO: renamed from: o */
    FragmentActivity f206o;

    /* JADX INFO: renamed from: p */
    InterfaceC0051t f207p;

    /* JADX INFO: renamed from: q */
    ComponentCallbacksC0044m f208q;

    /* JADX INFO: renamed from: r */
    boolean f209r;

    /* JADX INFO: renamed from: s */
    boolean f210s;

    /* JADX INFO: renamed from: t */
    boolean f211t;

    /* JADX INFO: renamed from: u */
    String f212u;

    /* JADX INFO: renamed from: v */
    boolean f213v;

    /* JADX INFO: renamed from: n */
    int f205n = 0;

    /* JADX INFO: renamed from: w */
    Bundle f214w = null;

    /* JADX INFO: renamed from: x */
    SparseArray f215x = null;

    /* JADX INFO: renamed from: y */
    Runnable f216y = new RunnableC0055x(this);

    static {
        f192b = Build.VERSION.SDK_INT >= 11;
        f193z = new DecelerateInterpolator(2.5f);
        f188A = new DecelerateInterpolator(1.5f);
        f189B = new AccelerateInterpolator(2.5f);
        f190C = new AccelerateInterpolator(1.5f);
    }

    C0054w() {
    }

    /* JADX INFO: renamed from: a */
    static Animation m138a(Context context, float f, float f2) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(f, f2);
        alphaAnimation.setInterpolator(f188A);
        alphaAnimation.setDuration(220L);
        return alphaAnimation;
    }

    /* JADX INFO: renamed from: a */
    static Animation m139a(Context context, float f, float f2, float f3, float f4) {
        AnimationSet animationSet = new AnimationSet(false);
        ScaleAnimation scaleAnimation = new ScaleAnimation(f, f2, f, f2, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setInterpolator(f193z);
        scaleAnimation.setDuration(220L);
        animationSet.addAnimation(scaleAnimation);
        AlphaAnimation alphaAnimation = new AlphaAnimation(f3, f4);
        alphaAnimation.setInterpolator(f188A);
        alphaAnimation.setDuration(220L);
        animationSet.addAnimation(alphaAnimation);
        return animationSet;
    }

    /* JADX INFO: renamed from: a */
    private void m140a(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new C0059b("FragmentManager"));
        if (this.f206o != null) {
            try {
                this.f206o.dump("  ", null, printWriter, new String[0]);
                throw runtimeException;
            } catch (Exception e) {
                Log.e("FragmentManager", "Failed dumping state", e);
                throw runtimeException;
            }
        }
        try {
            m161a("  ", (FileDescriptor) null, printWriter, new String[0]);
            throw runtimeException;
        } catch (Exception e2) {
            Log.e("FragmentManager", "Failed dumping state", e2);
            throw runtimeException;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m141b(int i, boolean z) {
        switch (i) {
            case 4097:
                return z ? 1 : 2;
            case 4099:
                return z ? 5 : 6;
            case 8194:
                return z ? 3 : 4;
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m142c(int i) {
        switch (i) {
            case 4097:
                return 8194;
            case 4099:
                return 4099;
            case 8194:
                return 4097;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: t */
    private void m143t() {
        if (this.f210s) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.f212u != null) {
            throw new IllegalStateException("Can not perform this action inside of " + this.f212u);
        }
    }

    /* JADX INFO: renamed from: a */
    public int m144a(RunnableC0040i runnableC0040i) {
        int size;
        synchronized (this) {
            if (this.f203l == null || this.f203l.size() <= 0) {
                if (this.f202k == null) {
                    this.f202k = new ArrayList();
                }
                size = this.f202k.size();
                if (f191a) {
                    Log.v("FragmentManager", "Setting back stack index " + size + " to " + runnableC0040i);
                }
                this.f202k.add(runnableC0040i);
            } else {
                size = ((Integer) this.f203l.remove(this.f203l.size() - 1)).intValue();
                if (f191a) {
                    Log.v("FragmentManager", "Adding back stack index " + size + " with " + runnableC0040i);
                }
                this.f202k.set(size, runnableC0040i);
            }
        }
        return size;
    }

    @Override // android.support.v4.app.AbstractC0052u
    /* JADX INFO: renamed from: a */
    public AbstractC0018ae mo135a() {
        return new RunnableC0040i(this);
    }

    /* JADX INFO: renamed from: a */
    public ComponentCallbacksC0044m m145a(int i) {
        if (this.f198g != null) {
            for (int size = this.f198g.size() - 1; size >= 0; size--) {
                ComponentCallbacksC0044m componentCallbacksC0044m = (ComponentCallbacksC0044m) this.f198g.get(size);
                if (componentCallbacksC0044m != null && componentCallbacksC0044m.f143F == i) {
                    return componentCallbacksC0044m;
                }
            }
        }
        if (this.f197f != null) {
            for (int size2 = this.f197f.size() - 1; size2 >= 0; size2--) {
                ComponentCallbacksC0044m componentCallbacksC0044m2 = (ComponentCallbacksC0044m) this.f197f.get(size2);
                if (componentCallbacksC0044m2 != null && componentCallbacksC0044m2.f143F == i) {
                    return componentCallbacksC0044m2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public ComponentCallbacksC0044m m146a(Bundle bundle, String str) {
        int i = bundle.getInt(str, -1);
        if (i == -1) {
            return null;
        }
        if (i >= this.f197f.size()) {
            m140a(new IllegalStateException("Fragement no longer exists for key " + str + ": index " + i));
        }
        ComponentCallbacksC0044m componentCallbacksC0044m = (ComponentCallbacksC0044m) this.f197f.get(i);
        if (componentCallbacksC0044m != null) {
            return componentCallbacksC0044m;
        }
        m140a(new IllegalStateException("Fragement no longer exists for key " + str + ": index " + i));
        return componentCallbacksC0044m;
    }

    /* JADX INFO: renamed from: a */
    public ComponentCallbacksC0044m m147a(String str) {
        if (this.f198g != null && str != null) {
            for (int size = this.f198g.size() - 1; size >= 0; size--) {
                ComponentCallbacksC0044m componentCallbacksC0044m = (ComponentCallbacksC0044m) this.f198g.get(size);
                if (componentCallbacksC0044m != null && str.equals(componentCallbacksC0044m.f145H)) {
                    return componentCallbacksC0044m;
                }
            }
        }
        if (this.f197f != null && str != null) {
            for (int size2 = this.f197f.size() - 1; size2 >= 0; size2--) {
                ComponentCallbacksC0044m componentCallbacksC0044m2 = (ComponentCallbacksC0044m) this.f197f.get(size2);
                if (componentCallbacksC0044m2 != null && str.equals(componentCallbacksC0044m2.f145H)) {
                    return componentCallbacksC0044m2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    Animation m148a(ComponentCallbacksC0044m componentCallbacksC0044m, int i, boolean z, int i2) {
        int iM141b;
        Animation animationLoadAnimation;
        Animation animationM92a = componentCallbacksC0044m.m92a(i, z, componentCallbacksC0044m.f153P);
        if (animationM92a != null) {
            return animationM92a;
        }
        if (componentCallbacksC0044m.f153P != 0 && (animationLoadAnimation = AnimationUtils.loadAnimation(this.f206o, componentCallbacksC0044m.f153P)) != null) {
            return animationLoadAnimation;
        }
        if (i != 0 && (iM141b = m141b(i, z)) >= 0) {
            switch (iM141b) {
                case 1:
                    return m139a(this.f206o, 1.125f, 1.0f, 0.0f, 1.0f);
                case 2:
                    return m139a(this.f206o, 1.0f, 0.975f, 1.0f, 0.0f);
                case 3:
                    return m139a(this.f206o, 0.975f, 1.0f, 0.0f, 1.0f);
                case 4:
                    return m139a(this.f206o, 1.0f, 1.075f, 1.0f, 0.0f);
                case 5:
                    return m138a(this.f206o, 0.0f, 1.0f);
                case 6:
                    return m138a(this.f206o, 1.0f, 0.0f);
                default:
                    if (i2 == 0 && this.f206o.getWindow() != null) {
                        i2 = this.f206o.getWindow().getAttributes().windowAnimations;
                    }
                    return i2 == 0 ? null : null;
            }
        }
        return null;
    }

    @Override // android.support.v4.app.AbstractC0052u
    /* JADX INFO: renamed from: a */
    public void mo136a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException("Bad id: " + i);
        }
        m160a((Runnable) new RunnableC0056y(this, i, i2), false);
    }

    /* JADX INFO: renamed from: a */
    void m149a(int i, int i2, int i3, boolean z) {
        if (this.f206o == null && i != 0) {
            throw new IllegalStateException("No activity");
        }
        if (z || this.f205n != i) {
            this.f205n = i;
            if (this.f197f != null) {
                int i4 = 0;
                boolean zMo51a = false;
                while (i4 < this.f197f.size()) {
                    ComponentCallbacksC0044m componentCallbacksC0044m = (ComponentCallbacksC0044m) this.f197f.get(i4);
                    if (componentCallbacksC0044m != null) {
                        m158a(componentCallbacksC0044m, i, i2, i3, false);
                        if (componentCallbacksC0044m.f159V != null) {
                            zMo51a |= componentCallbacksC0044m.f159V.mo51a();
                        }
                    }
                    i4++;
                    zMo51a = zMo51a;
                }
                if (!zMo51a) {
                    m176d();
                }
                if (this.f209r && this.f206o != null && this.f205n == 5) {
                    this.f206o.m35c();
                    this.f209r = false;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m150a(int i, RunnableC0040i runnableC0040i) {
        synchronized (this) {
            if (this.f202k == null) {
                this.f202k = new ArrayList();
            }
            int size = this.f202k.size();
            if (i < size) {
                if (f191a) {
                    Log.v("FragmentManager", "Setting back stack index " + i + " to " + runnableC0040i);
                }
                this.f202k.set(i, runnableC0040i);
            } else {
                while (size < i) {
                    this.f202k.add(null);
                    if (this.f203l == null) {
                        this.f203l = new ArrayList();
                    }
                    if (f191a) {
                        Log.v("FragmentManager", "Adding available back stack index " + size);
                    }
                    this.f203l.add(Integer.valueOf(size));
                    size++;
                }
                if (f191a) {
                    Log.v("FragmentManager", "Adding back stack index " + i + " with " + runnableC0040i);
                }
                this.f202k.add(runnableC0040i);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    void m151a(int i, boolean z) {
        m149a(i, 0, 0, z);
    }

    /* JADX INFO: renamed from: a */
    public void m152a(Configuration configuration) {
        if (this.f198g == null) {
            return;
        }
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= this.f198g.size()) {
                return;
            }
            ComponentCallbacksC0044m componentCallbacksC0044m = (ComponentCallbacksC0044m) this.f198g.get(i2);
            if (componentCallbacksC0044m != null) {
                componentCallbacksC0044m.m96a(configuration);
            }
            i = i2 + 1;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m153a(Bundle bundle, String str, ComponentCallbacksC0044m componentCallbacksC0044m) {
        if (componentCallbacksC0044m.f167o < 0) {
            m140a(new IllegalStateException("Fragment " + componentCallbacksC0044m + " is not currently in the FragmentManager"));
        }
        bundle.putInt(str, componentCallbacksC0044m.f167o);
    }

    /* JADX INFO: renamed from: a */
    void m154a(Parcelable parcelable, ArrayList arrayList) {
        if (parcelable == null) {
            return;
        }
        C0014aa c0014aa = (C0014aa) parcelable;
        if (c0014aa.f53a != null) {
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    ComponentCallbacksC0044m componentCallbacksC0044m = (ComponentCallbacksC0044m) arrayList.get(i);
                    if (f191a) {
                        Log.v("FragmentManager", "restoreAllState: re-attaching retained " + componentCallbacksC0044m);
                    }
                    C0016ac c0016ac = c0014aa.f53a[componentCallbacksC0044m.f167o];
                    c0016ac.f66k = componentCallbacksC0044m;
                    componentCallbacksC0044m.f166n = null;
                    componentCallbacksC0044m.f138A = 0;
                    componentCallbacksC0044m.f177y = false;
                    componentCallbacksC0044m.f173u = false;
                    componentCallbacksC0044m.f170r = null;
                    if (c0016ac.f65j != null) {
                        c0016ac.f65j.setClassLoader(this.f206o.getClassLoader());
                        componentCallbacksC0044m.f166n = c0016ac.f65j.getSparseParcelableArray("android:view_state");
                    }
                }
            }
            this.f197f = new ArrayList(c0014aa.f53a.length);
            if (this.f199h != null) {
                this.f199h.clear();
            }
            for (int i2 = 0; i2 < c0014aa.f53a.length; i2++) {
                C0016ac c0016ac2 = c0014aa.f53a[i2];
                if (c0016ac2 != null) {
                    ComponentCallbacksC0044m componentCallbacksC0044mM45a = c0016ac2.m45a(this.f206o, this.f208q);
                    if (f191a) {
                        Log.v("FragmentManager", "restoreAllState: active #" + i2 + ": " + componentCallbacksC0044mM45a);
                    }
                    this.f197f.add(componentCallbacksC0044mM45a);
                    c0016ac2.f66k = null;
                } else {
                    this.f197f.add(null);
                    if (this.f199h == null) {
                        this.f199h = new ArrayList();
                    }
                    if (f191a) {
                        Log.v("FragmentManager", "restoreAllState: avail #" + i2);
                    }
                    this.f199h.add(Integer.valueOf(i2));
                }
            }
            if (arrayList != null) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ComponentCallbacksC0044m componentCallbacksC0044m2 = (ComponentCallbacksC0044m) arrayList.get(i3);
                    if (componentCallbacksC0044m2.f171s >= 0) {
                        if (componentCallbacksC0044m2.f171s < this.f197f.size()) {
                            componentCallbacksC0044m2.f170r = (ComponentCallbacksC0044m) this.f197f.get(componentCallbacksC0044m2.f171s);
                        } else {
                            Log.w("FragmentManager", "Re-attaching retained fragment " + componentCallbacksC0044m2 + " target no longer exists: " + componentCallbacksC0044m2.f171s);
                            componentCallbacksC0044m2.f170r = null;
                        }
                    }
                }
            }
            if (c0014aa.f54b != null) {
                this.f198g = new ArrayList(c0014aa.f54b.length);
                for (int i4 = 0; i4 < c0014aa.f54b.length; i4++) {
                    ComponentCallbacksC0044m componentCallbacksC0044m3 = (ComponentCallbacksC0044m) this.f197f.get(c0014aa.f54b[i4]);
                    if (componentCallbacksC0044m3 == null) {
                        m140a(new IllegalStateException("No instantiated fragment for index #" + c0014aa.f54b[i4]));
                    }
                    componentCallbacksC0044m3.f173u = true;
                    if (f191a) {
                        Log.v("FragmentManager", "restoreAllState: added #" + i4 + ": " + componentCallbacksC0044m3);
                    }
                    if (this.f198g.contains(componentCallbacksC0044m3)) {
                        throw new IllegalStateException("Already added!");
                    }
                    this.f198g.add(componentCallbacksC0044m3);
                }
            } else {
                this.f198g = null;
            }
            if (c0014aa.f55c == null) {
                this.f200i = null;
                return;
            }
            this.f200i = new ArrayList(c0014aa.f55c.length);
            for (int i5 = 0; i5 < c0014aa.f55c.length; i5++) {
                RunnableC0040i runnableC0040iM87a = c0014aa.f55c[i5].m87a(this);
                if (f191a) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i5 + " (index " + runnableC0040iM87a.f114o + "): " + runnableC0040iM87a);
                    runnableC0040iM87a.m84a("  ", new PrintWriter(new C0059b("FragmentManager")), false);
                }
                this.f200i.add(runnableC0040iM87a);
                if (runnableC0040iM87a.f114o >= 0) {
                    m150a(runnableC0040iM87a.f114o, runnableC0040iM87a);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m155a(FragmentActivity fragmentActivity, InterfaceC0051t interfaceC0051t, ComponentCallbacksC0044m componentCallbacksC0044m) {
        if (this.f206o != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f206o = fragmentActivity;
        this.f207p = interfaceC0051t;
        this.f208q = componentCallbacksC0044m;
    }

    /* JADX INFO: renamed from: a */
    public void m156a(ComponentCallbacksC0044m componentCallbacksC0044m) {
        if (componentCallbacksC0044m.f157T) {
            if (this.f196e) {
                this.f213v = true;
            } else {
                componentCallbacksC0044m.f157T = false;
                m158a(componentCallbacksC0044m, this.f205n, 0, 0, false);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m157a(ComponentCallbacksC0044m componentCallbacksC0044m, int i, int i2) {
        if (f191a) {
            Log.v("FragmentManager", "remove: " + componentCallbacksC0044m + " nesting=" + componentCallbacksC0044m.f138A);
        }
        boolean z = !componentCallbacksC0044m.m111f();
        if (!componentCallbacksC0044m.f147J || z) {
            if (this.f198g != null) {
                this.f198g.remove(componentCallbacksC0044m);
            }
            if (componentCallbacksC0044m.f150M && componentCallbacksC0044m.f151N) {
                this.f209r = true;
            }
            componentCallbacksC0044m.f173u = false;
            componentCallbacksC0044m.f174v = true;
            m158a(componentCallbacksC0044m, z ? 0 : 1, i, i2, false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0045 A[FALL_THROUGH, PHI: r11
  0x0045: PHI (r11v6 int) = 
  (r11v4 int)
  (r11v4 int)
  (r11v4 int)
  (r11v4 int)
  (r11v4 int)
  (r11v4 int)
  (r11v5 int)
  (r11v4 int)
  (r11v7 int)
  (r11v7 int)
 binds: [B:109:0x0242, B:111:0x0246, B:113:0x024b, B:173:0x0383, B:177:0x038e, B:176:0x0389, B:121:0x0260, B:30:0x0042, B:101:0x0210, B:105:0x022e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    void m158a(ComponentCallbacksC0044m componentCallbacksC0044m, int i, int i2, int i3, boolean z) {
        ViewGroup viewGroup;
        if ((!componentCallbacksC0044m.f173u || componentCallbacksC0044m.f147J) && i > 1) {
            i = 1;
        }
        if (componentCallbacksC0044m.f174v && i > componentCallbacksC0044m.f162j) {
            i = componentCallbacksC0044m.f162j;
        }
        if (componentCallbacksC0044m.f157T && componentCallbacksC0044m.f162j < 4 && i > 3) {
            i = 3;
        }
        if (componentCallbacksC0044m.f162j < i) {
            if (componentCallbacksC0044m.f176x && !componentCallbacksC0044m.f177y) {
                return;
            }
            if (componentCallbacksC0044m.f163k != null) {
                componentCallbacksC0044m.f163k = null;
                m158a(componentCallbacksC0044m, componentCallbacksC0044m.f164l, 0, 0, true);
            }
            switch (componentCallbacksC0044m.f162j) {
                case 0:
                    if (f191a) {
                        Log.v("FragmentManager", "moveto CREATED: " + componentCallbacksC0044m);
                    }
                    if (componentCallbacksC0044m.f165m != null) {
                        componentCallbacksC0044m.f166n = componentCallbacksC0044m.f165m.getSparseParcelableArray("android:view_state");
                        componentCallbacksC0044m.f170r = m146a(componentCallbacksC0044m.f165m, "android:target_state");
                        if (componentCallbacksC0044m.f170r != null) {
                            componentCallbacksC0044m.f172t = componentCallbacksC0044m.f165m.getInt("android:target_req_state", 0);
                        }
                        componentCallbacksC0044m.f158U = componentCallbacksC0044m.f165m.getBoolean("android:user_visible_hint", true);
                        if (!componentCallbacksC0044m.f158U) {
                            componentCallbacksC0044m.f157T = true;
                            if (i > 3) {
                                i = 3;
                            }
                        }
                    }
                    componentCallbacksC0044m.f140C = this.f206o;
                    componentCallbacksC0044m.f142E = this.f208q;
                    componentCallbacksC0044m.f139B = this.f208q != null ? this.f208q.f141D : this.f206o.f28b;
                    componentCallbacksC0044m.f152O = false;
                    componentCallbacksC0044m.mo16a(this.f206o);
                    if (!componentCallbacksC0044m.f152O) {
                        throw new C0032as("Fragment " + componentCallbacksC0044m + " did not call through to super.onAttach()");
                    }
                    if (componentCallbacksC0044m.f142E == null) {
                        this.f206o.m31a(componentCallbacksC0044m);
                    }
                    if (!componentCallbacksC0044m.f149L) {
                        componentCallbacksC0044m.m115h(componentCallbacksC0044m.f165m);
                    }
                    componentCallbacksC0044m.f149L = false;
                    if (componentCallbacksC0044m.f176x) {
                        componentCallbacksC0044m.f155R = componentCallbacksC0044m.m101b(componentCallbacksC0044m.mo19b(componentCallbacksC0044m.f165m), null, componentCallbacksC0044m.f165m);
                        if (componentCallbacksC0044m.f155R == null) {
                            componentCallbacksC0044m.f156S = null;
                        } else {
                            componentCallbacksC0044m.f156S = componentCallbacksC0044m.f155R;
                            componentCallbacksC0044m.f155R = C0025al.m74a(componentCallbacksC0044m.f155R);
                            if (componentCallbacksC0044m.f146I) {
                                componentCallbacksC0044m.f155R.setVisibility(8);
                            }
                            componentCallbacksC0044m.mo40a(componentCallbacksC0044m.f155R, componentCallbacksC0044m.f165m);
                        }
                    }
                    break;
                case 1:
                    if (i > 1) {
                        if (f191a) {
                            Log.v("FragmentManager", "moveto ACTIVITY_CREATED: " + componentCallbacksC0044m);
                        }
                        if (!componentCallbacksC0044m.f176x) {
                            if (componentCallbacksC0044m.f144G != 0) {
                                viewGroup = (ViewGroup) this.f207p.mo134a(componentCallbacksC0044m.f144G);
                                if (viewGroup == null && !componentCallbacksC0044m.f178z) {
                                    m140a(new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(componentCallbacksC0044m.f144G) + " (" + componentCallbacksC0044m.m114h().getResourceName(componentCallbacksC0044m.f144G) + ") for fragment " + componentCallbacksC0044m));
                                }
                            } else {
                                viewGroup = null;
                            }
                            componentCallbacksC0044m.f154Q = viewGroup;
                            componentCallbacksC0044m.f155R = componentCallbacksC0044m.m101b(componentCallbacksC0044m.mo19b(componentCallbacksC0044m.f165m), viewGroup, componentCallbacksC0044m.f165m);
                            if (componentCallbacksC0044m.f155R != null) {
                                componentCallbacksC0044m.f156S = componentCallbacksC0044m.f155R;
                                componentCallbacksC0044m.f155R = C0025al.m74a(componentCallbacksC0044m.f155R);
                                if (viewGroup != null) {
                                    Animation animationM148a = m148a(componentCallbacksC0044m, i2, true, i3);
                                    if (animationM148a != null) {
                                        componentCallbacksC0044m.f155R.startAnimation(animationM148a);
                                    }
                                    viewGroup.addView(componentCallbacksC0044m.f155R);
                                }
                                if (componentCallbacksC0044m.f146I) {
                                    componentCallbacksC0044m.f155R.setVisibility(8);
                                }
                                componentCallbacksC0044m.mo40a(componentCallbacksC0044m.f155R, componentCallbacksC0044m.f165m);
                            } else {
                                componentCallbacksC0044m.f156S = null;
                            }
                        }
                        componentCallbacksC0044m.m117i(componentCallbacksC0044m.f165m);
                        if (componentCallbacksC0044m.f155R != null) {
                            componentCallbacksC0044m.m110f(componentCallbacksC0044m.f165m);
                        }
                        componentCallbacksC0044m.f165m = null;
                        break;
                    }
                case 2:
                case 3:
                    if (i > 3) {
                        if (f191a) {
                            Log.v("FragmentManager", "moveto STARTED: " + componentCallbacksC0044m);
                        }
                        componentCallbacksC0044m.m126q();
                        break;
                    }
                case 4:
                    if (i > 4) {
                        if (f191a) {
                            Log.v("FragmentManager", "moveto RESUMED: " + componentCallbacksC0044m);
                        }
                        componentCallbacksC0044m.f175w = true;
                        componentCallbacksC0044m.m127r();
                        componentCallbacksC0044m.f165m = null;
                        componentCallbacksC0044m.f166n = null;
                        break;
                    }
                default:
                    componentCallbacksC0044m.f162j = i;
            }
        } else if (componentCallbacksC0044m.f162j > i) {
            switch (componentCallbacksC0044m.f162j) {
                case 5:
                    if (i < 5) {
                        if (f191a) {
                            Log.v("FragmentManager", "movefrom RESUMED: " + componentCallbacksC0044m);
                        }
                        componentCallbacksC0044m.m129t();
                        componentCallbacksC0044m.f175w = false;
                        break;
                    }
                case 4:
                    if (i < 4) {
                        if (f191a) {
                            Log.v("FragmentManager", "movefrom STARTED: " + componentCallbacksC0044m);
                        }
                        componentCallbacksC0044m.m130u();
                        break;
                    }
                case 3:
                    if (i < 3) {
                        if (f191a) {
                            Log.v("FragmentManager", "movefrom STOPPED: " + componentCallbacksC0044m);
                        }
                        componentCallbacksC0044m.m131v();
                        break;
                    }
                case 2:
                    if (i < 2) {
                        if (f191a) {
                            Log.v("FragmentManager", "movefrom ACTIVITY_CREATED: " + componentCallbacksC0044m);
                        }
                        if (componentCallbacksC0044m.f155R != null && !this.f206o.isFinishing() && componentCallbacksC0044m.f166n == null) {
                            m179e(componentCallbacksC0044m);
                        }
                        componentCallbacksC0044m.m132w();
                        if (componentCallbacksC0044m.f155R != null && componentCallbacksC0044m.f154Q != null) {
                            Animation animationM148a2 = (this.f205n <= 0 || this.f211t) ? null : m148a(componentCallbacksC0044m, i2, false, i3);
                            if (animationM148a2 != null) {
                                componentCallbacksC0044m.f163k = componentCallbacksC0044m.f155R;
                                componentCallbacksC0044m.f164l = i;
                                animationM148a2.setAnimationListener(new AnimationAnimationListenerC0057z(this, componentCallbacksC0044m));
                                componentCallbacksC0044m.f155R.startAnimation(animationM148a2);
                            }
                            componentCallbacksC0044m.f154Q.removeView(componentCallbacksC0044m.f155R);
                        }
                        componentCallbacksC0044m.f154Q = null;
                        componentCallbacksC0044m.f155R = null;
                        componentCallbacksC0044m.f156S = null;
                        break;
                    }
                case 1:
                    if (i < 1) {
                        if (this.f211t && componentCallbacksC0044m.f163k != null) {
                            View view = componentCallbacksC0044m.f163k;
                            componentCallbacksC0044m.f163k = null;
                            view.clearAnimation();
                        }
                        if (componentCallbacksC0044m.f163k == null) {
                            if (f191a) {
                                Log.v("FragmentManager", "movefrom CREATED: " + componentCallbacksC0044m);
                            }
                            if (!componentCallbacksC0044m.f149L) {
                                componentCallbacksC0044m.m133x();
                            }
                            componentCallbacksC0044m.f152O = false;
                            componentCallbacksC0044m.mo20b();
                            if (!componentCallbacksC0044m.f152O) {
                                throw new C0032as("Fragment " + componentCallbacksC0044m + " did not call through to super.onDetach()");
                            }
                            if (!z) {
                                if (!componentCallbacksC0044m.f149L) {
                                    m177d(componentCallbacksC0044m);
                                } else {
                                    componentCallbacksC0044m.f140C = null;
                                    componentCallbacksC0044m.f139B = null;
                                }
                            }
                        } else {
                            componentCallbacksC0044m.f164l = i;
                            i = 1;
                        }
                        break;
                    }
                default:
                    componentCallbacksC0044m.f162j = i;
            }
        }
        componentCallbacksC0044m.f162j = i;
    }

    /* JADX INFO: renamed from: a */
    public void m159a(ComponentCallbacksC0044m componentCallbacksC0044m, boolean z) {
        if (this.f198g == null) {
            this.f198g = new ArrayList();
        }
        if (f191a) {
            Log.v("FragmentManager", "add: " + componentCallbacksC0044m);
        }
        m173c(componentCallbacksC0044m);
        if (componentCallbacksC0044m.f147J) {
            return;
        }
        if (this.f198g.contains(componentCallbacksC0044m)) {
            throw new IllegalStateException("Fragment already added: " + componentCallbacksC0044m);
        }
        this.f198g.add(componentCallbacksC0044m);
        componentCallbacksC0044m.f173u = true;
        componentCallbacksC0044m.f174v = false;
        if (componentCallbacksC0044m.f150M && componentCallbacksC0044m.f151N) {
            this.f209r = true;
        }
        if (z) {
            m168b(componentCallbacksC0044m);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m160a(Runnable runnable, boolean z) {
        if (!z) {
            m143t();
        }
        synchronized (this) {
            if (this.f206o == null) {
                throw new IllegalStateException("Activity has been destroyed");
            }
            if (this.f194c == null) {
                this.f194c = new ArrayList();
            }
            this.f194c.add(runnable);
            if (this.f194c.size() == 1) {
                this.f206o.f27a.removeCallbacks(this.f216y);
                this.f206o.f27a.post(this.f216y);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m161a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        int size3;
        int size4;
        int size5;
        int size6;
        String str2 = str + "    ";
        if (this.f197f != null && (size6 = this.f197f.size()) > 0) {
            printWriter.print(str);
            printWriter.print("Active Fragments in ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(":");
            for (int i = 0; i < size6; i++) {
                ComponentCallbacksC0044m componentCallbacksC0044m = (ComponentCallbacksC0044m) this.f197f.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(componentCallbacksC0044m);
                if (componentCallbacksC0044m != null) {
                    componentCallbacksC0044m.m99a(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }
        if (this.f198g != null && (size5 = this.f198g.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i2 = 0; i2 < size5; i2++) {
                ComponentCallbacksC0044m componentCallbacksC0044m2 = (ComponentCallbacksC0044m) this.f198g.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(componentCallbacksC0044m2.toString());
            }
        }
        if (this.f201j != null && (size4 = this.f201j.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i3 = 0; i3 < size4; i3++) {
                ComponentCallbacksC0044m componentCallbacksC0044m3 = (ComponentCallbacksC0044m) this.f201j.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(componentCallbacksC0044m3.toString());
            }
        }
        if (this.f200i != null && (size3 = this.f200i.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i4 = 0; i4 < size3; i4++) {
                RunnableC0040i runnableC0040i = (RunnableC0040i) this.f200i.get(i4);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i4);
                printWriter.print(": ");
                printWriter.println(runnableC0040i.toString());
                runnableC0040i.m83a(str2, fileDescriptor, printWriter, strArr);
            }
        }
        synchronized (this) {
            if (this.f202k != null && (size2 = this.f202k.size()) > 0) {
                printWriter.print(str);
                printWriter.println("Back Stack Indices:");
                for (int i5 = 0; i5 < size2; i5++) {
                    Object obj = (RunnableC0040i) this.f202k.get(i5);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i5);
                    printWriter.print(": ");
                    printWriter.println(obj);
                }
            }
            if (this.f203l != null && this.f203l.size() > 0) {
                printWriter.print(str);
                printWriter.print("mAvailBackStackIndices: ");
                printWriter.println(Arrays.toString(this.f203l.toArray()));
            }
        }
        if (this.f194c != null && (size = this.f194c.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Pending Actions:");
            for (int i6 = 0; i6 < size; i6++) {
                Object obj2 = (Runnable) this.f194c.get(i6);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i6);
                printWriter.print(": ");
                printWriter.println(obj2);
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mActivity=");
        printWriter.println(this.f206o);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f207p);
        if (this.f208q != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f208q);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f205n);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f210s);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f211t);
        if (this.f209r) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f209r);
        }
        if (this.f212u != null) {
            printWriter.print(str);
            printWriter.print("  mNoTransactionsBecause=");
            printWriter.println(this.f212u);
        }
        if (this.f199h == null || this.f199h.size() <= 0) {
            return;
        }
        printWriter.print(str);
        printWriter.print("  mAvailIndices: ");
        printWriter.println(Arrays.toString(this.f199h.toArray()));
    }

    /* JADX INFO: renamed from: a */
    boolean m162a(Handler handler, String str, int i, int i2) {
        if (this.f200i == null) {
            return false;
        }
        if (str == null && i < 0 && (i2 & 1) == 0) {
            int size = this.f200i.size() - 1;
            if (size < 0) {
                return false;
            }
            ((RunnableC0040i) this.f200i.remove(size)).m85b(true);
            m183f();
        } else {
            int i3 = -1;
            if (str != null || i >= 0) {
                int size2 = this.f200i.size() - 1;
                while (size2 >= 0) {
                    RunnableC0040i runnableC0040i = (RunnableC0040i) this.f200i.get(size2);
                    if ((str != null && str.equals(runnableC0040i.m86c())) || (i >= 0 && i == runnableC0040i.f114o)) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    return false;
                }
                if ((i2 & 1) != 0) {
                    size2--;
                    while (size2 >= 0) {
                        RunnableC0040i runnableC0040i2 = (RunnableC0040i) this.f200i.get(size2);
                        if ((str == null || !str.equals(runnableC0040i2.m86c())) && (i < 0 || i != runnableC0040i2.f114o)) {
                            break;
                        }
                        size2--;
                    }
                }
                i3 = size2;
            }
            if (i3 == this.f200i.size() - 1) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            for (int size3 = this.f200i.size() - 1; size3 > i3; size3--) {
                arrayList.add(this.f200i.remove(size3));
            }
            int size4 = arrayList.size() - 1;
            int i4 = 0;
            while (i4 <= size4) {
                if (f191a) {
                    Log.v("FragmentManager", "Popping back stack state: " + arrayList.get(i4));
                }
                ((RunnableC0040i) arrayList.get(i4)).m85b(i4 == size4);
                i4++;
            }
            m183f();
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m163a(Menu menu) {
        if (this.f198g == null) {
            return false;
        }
        boolean z = false;
        for (int i = 0; i < this.f198g.size(); i++) {
            ComponentCallbacksC0044m componentCallbacksC0044m = (ComponentCallbacksC0044m) this.f198g.get(i);
            if (componentCallbacksC0044m != null && componentCallbacksC0044m.m106c(menu)) {
                z = true;
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: a */
    public boolean m164a(Menu menu, MenuInflater menuInflater) {
        boolean z;
        ArrayList arrayList = null;
        if (this.f198g != null) {
            int i = 0;
            z = false;
            while (i < this.f198g.size()) {
                ComponentCallbacksC0044m componentCallbacksC0044m = (ComponentCallbacksC0044m) this.f198g.get(i);
                if (componentCallbacksC0044m != null && componentCallbacksC0044m.m104b(menu, menuInflater)) {
                    z = true;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(componentCallbacksC0044m);
                }
                i++;
                z = z;
            }
        } else {
            z = false;
        }
        if (this.f201j != null) {
            for (int i2 = 0; i2 < this.f201j.size(); i2++) {
                ComponentCallbacksC0044m componentCallbacksC0044m2 = (ComponentCallbacksC0044m) this.f201j.get(i2);
                if (arrayList == null || !arrayList.contains(componentCallbacksC0044m2)) {
                    componentCallbacksC0044m2.m124o();
                }
            }
        }
        this.f201j = arrayList;
        return z;
    }

    /* JADX INFO: renamed from: a */
    public boolean m165a(MenuItem menuItem) {
        if (this.f198g == null) {
            return false;
        }
        for (int i = 0; i < this.f198g.size(); i++) {
            ComponentCallbacksC0044m componentCallbacksC0044m = (ComponentCallbacksC0044m) this.f198g.get(i);
            if (componentCallbacksC0044m != null && componentCallbacksC0044m.m107c(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public void m166b(int i) {
        synchronized (this) {
            this.f202k.set(i, null);
            if (this.f203l == null) {
                this.f203l = new ArrayList();
            }
            if (f191a) {
                Log.v("FragmentManager", "Freeing back stack index " + i);
            }
            this.f203l.add(Integer.valueOf(i));
        }
    }

    /* JADX INFO: renamed from: b */
    void m167b(RunnableC0040i runnableC0040i) {
        if (this.f200i == null) {
            this.f200i = new ArrayList();
        }
        this.f200i.add(runnableC0040i);
        m183f();
    }

    /* JADX INFO: renamed from: b */
    void m168b(ComponentCallbacksC0044m componentCallbacksC0044m) {
        m158a(componentCallbacksC0044m, this.f205n, 0, 0, false);
    }

    /* JADX INFO: renamed from: b */
    public void m169b(ComponentCallbacksC0044m componentCallbacksC0044m, int i, int i2) {
        if (f191a) {
            Log.v("FragmentManager", "hide: " + componentCallbacksC0044m);
        }
        if (componentCallbacksC0044m.f146I) {
            return;
        }
        componentCallbacksC0044m.f146I = true;
        if (componentCallbacksC0044m.f155R != null) {
            Animation animationM148a = m148a(componentCallbacksC0044m, i, true, i2);
            if (animationM148a != null) {
                componentCallbacksC0044m.f155R.startAnimation(animationM148a);
            }
            componentCallbacksC0044m.f155R.setVisibility(8);
        }
        if (componentCallbacksC0044m.f173u && componentCallbacksC0044m.f150M && componentCallbacksC0044m.f151N) {
            this.f209r = true;
        }
        componentCallbacksC0044m.m103b(true);
    }

    /* JADX INFO: renamed from: b */
    public void m170b(Menu menu) {
        if (this.f198g == null) {
            return;
        }
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= this.f198g.size()) {
                return;
            }
            ComponentCallbacksC0044m componentCallbacksC0044m = (ComponentCallbacksC0044m) this.f198g.get(i2);
            if (componentCallbacksC0044m != null) {
                componentCallbacksC0044m.m108d(menu);
            }
            i = i2 + 1;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m171b() {
        return m181e();
    }

    /* JADX INFO: renamed from: b */
    public boolean m172b(MenuItem menuItem) {
        if (this.f198g == null) {
            return false;
        }
        for (int i = 0; i < this.f198g.size(); i++) {
            ComponentCallbacksC0044m componentCallbacksC0044m = (ComponentCallbacksC0044m) this.f198g.get(i);
            if (componentCallbacksC0044m != null && componentCallbacksC0044m.m109d(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    void m173c(ComponentCallbacksC0044m componentCallbacksC0044m) {
        if (componentCallbacksC0044m.f167o >= 0) {
            return;
        }
        if (this.f199h == null || this.f199h.size() <= 0) {
            if (this.f197f == null) {
                this.f197f = new ArrayList();
            }
            componentCallbacksC0044m.m94a(this.f197f.size(), this.f208q);
            this.f197f.add(componentCallbacksC0044m);
        } else {
            componentCallbacksC0044m.m94a(((Integer) this.f199h.remove(this.f199h.size() - 1)).intValue(), this.f208q);
            this.f197f.set(componentCallbacksC0044m.f167o, componentCallbacksC0044m);
        }
        if (f191a) {
            Log.v("FragmentManager", "Allocated fragment index " + componentCallbacksC0044m);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m174c(ComponentCallbacksC0044m componentCallbacksC0044m, int i, int i2) {
        if (f191a) {
            Log.v("FragmentManager", "show: " + componentCallbacksC0044m);
        }
        if (componentCallbacksC0044m.f146I) {
            componentCallbacksC0044m.f146I = false;
            if (componentCallbacksC0044m.f155R != null) {
                Animation animationM148a = m148a(componentCallbacksC0044m, i, true, i2);
                if (animationM148a != null) {
                    componentCallbacksC0044m.f155R.startAnimation(animationM148a);
                }
                componentCallbacksC0044m.f155R.setVisibility(0);
            }
            if (componentCallbacksC0044m.f173u && componentCallbacksC0044m.f150M && componentCallbacksC0044m.f151N) {
                this.f209r = true;
            }
            componentCallbacksC0044m.m103b(false);
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m175c() {
        m143t();
        m171b();
        return m162a(this.f206o.f27a, (String) null, -1, 0);
    }

    /* JADX INFO: renamed from: d */
    void m176d() {
        if (this.f197f == null) {
            return;
        }
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= this.f197f.size()) {
                return;
            }
            ComponentCallbacksC0044m componentCallbacksC0044m = (ComponentCallbacksC0044m) this.f197f.get(i2);
            if (componentCallbacksC0044m != null) {
                m156a(componentCallbacksC0044m);
            }
            i = i2 + 1;
        }
    }

    /* JADX INFO: renamed from: d */
    void m177d(ComponentCallbacksC0044m componentCallbacksC0044m) {
        if (componentCallbacksC0044m.f167o < 0) {
            return;
        }
        if (f191a) {
            Log.v("FragmentManager", "Freeing fragment index " + componentCallbacksC0044m);
        }
        this.f197f.set(componentCallbacksC0044m.f167o, null);
        if (this.f199h == null) {
            this.f199h = new ArrayList();
        }
        this.f199h.add(Integer.valueOf(componentCallbacksC0044m.f167o));
        this.f206o.m32a(componentCallbacksC0044m.f168p);
        componentCallbacksC0044m.m123n();
    }

    /* JADX INFO: renamed from: d */
    public void m178d(ComponentCallbacksC0044m componentCallbacksC0044m, int i, int i2) {
        if (f191a) {
            Log.v("FragmentManager", "detach: " + componentCallbacksC0044m);
        }
        if (componentCallbacksC0044m.f147J) {
            return;
        }
        componentCallbacksC0044m.f147J = true;
        if (componentCallbacksC0044m.f173u) {
            if (this.f198g != null) {
                if (f191a) {
                    Log.v("FragmentManager", "remove from detach: " + componentCallbacksC0044m);
                }
                this.f198g.remove(componentCallbacksC0044m);
            }
            if (componentCallbacksC0044m.f150M && componentCallbacksC0044m.f151N) {
                this.f209r = true;
            }
            componentCallbacksC0044m.f173u = false;
            m158a(componentCallbacksC0044m, 1, i, i2, false);
        }
    }

    /* JADX INFO: renamed from: e */
    void m179e(ComponentCallbacksC0044m componentCallbacksC0044m) {
        if (componentCallbacksC0044m.f156S == null) {
            return;
        }
        if (this.f215x == null) {
            this.f215x = new SparseArray();
        } else {
            this.f215x.clear();
        }
        componentCallbacksC0044m.f156S.saveHierarchyState(this.f215x);
        if (this.f215x.size() > 0) {
            componentCallbacksC0044m.f166n = this.f215x;
            this.f215x = null;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m180e(ComponentCallbacksC0044m componentCallbacksC0044m, int i, int i2) {
        if (f191a) {
            Log.v("FragmentManager", "attach: " + componentCallbacksC0044m);
        }
        if (componentCallbacksC0044m.f147J) {
            componentCallbacksC0044m.f147J = false;
            if (componentCallbacksC0044m.f173u) {
                return;
            }
            if (this.f198g == null) {
                this.f198g = new ArrayList();
            }
            if (this.f198g.contains(componentCallbacksC0044m)) {
                throw new IllegalStateException("Fragment already added: " + componentCallbacksC0044m);
            }
            if (f191a) {
                Log.v("FragmentManager", "add from attach: " + componentCallbacksC0044m);
            }
            this.f198g.add(componentCallbacksC0044m);
            componentCallbacksC0044m.f173u = true;
            if (componentCallbacksC0044m.f150M && componentCallbacksC0044m.f151N) {
                this.f209r = true;
            }
            m158a(componentCallbacksC0044m, this.f205n, i, i2, false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0083, code lost:
    
        r6.f196e = true;
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0086, code lost:
    
        if (r1 >= r3) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0088, code lost:
    
        r6.f195d[r1].run();
        r6.f195d[r1] = null;
        r1 = r1 + 1;
     */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m181e() {
        if (this.f196e) {
            throw new IllegalStateException("Recursive entry to executePendingTransactions");
        }
        if (Looper.myLooper() != this.f206o.f27a.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of process");
        }
        boolean z = false;
        while (true) {
            synchronized (this) {
                if (this.f194c == null || this.f194c.size() == 0) {
                    break;
                }
                int size = this.f194c.size();
                if (this.f195d == null || this.f195d.length < size) {
                    this.f195d = new Runnable[size];
                }
                this.f194c.toArray(this.f195d);
                this.f194c.clear();
                this.f206o.f27a.removeCallbacks(this.f216y);
            }
            this.f196e = false;
            z = true;
        }
        if (this.f213v) {
            boolean zMo51a = false;
            for (int i = 0; i < this.f197f.size(); i++) {
                ComponentCallbacksC0044m componentCallbacksC0044m = (ComponentCallbacksC0044m) this.f197f.get(i);
                if (componentCallbacksC0044m != null && componentCallbacksC0044m.f159V != null) {
                    zMo51a |= componentCallbacksC0044m.f159V.mo51a();
                }
            }
            if (!zMo51a) {
                this.f213v = false;
                m176d();
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: f */
    Bundle m182f(ComponentCallbacksC0044m componentCallbacksC0044m) {
        Bundle bundle;
        if (this.f214w == null) {
            this.f214w = new Bundle();
        }
        componentCallbacksC0044m.m119j(this.f214w);
        if (this.f214w.isEmpty()) {
            bundle = null;
        } else {
            bundle = this.f214w;
            this.f214w = null;
        }
        if (componentCallbacksC0044m.f155R != null) {
            m179e(componentCallbacksC0044m);
        }
        if (componentCallbacksC0044m.f166n != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray("android:view_state", componentCallbacksC0044m.f166n);
        }
        if (!componentCallbacksC0044m.f158U) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android:user_visible_hint", componentCallbacksC0044m.f158U);
        }
        return bundle;
    }

    /* JADX INFO: renamed from: f */
    void m183f() {
        if (this.f204m == null) {
            return;
        }
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= this.f204m.size()) {
                return;
            }
            ((InterfaceC0053v) this.f204m.get(i2)).m137a();
            i = i2 + 1;
        }
    }

    /* JADX INFO: renamed from: g */
    ArrayList m184g() {
        ArrayList arrayList = null;
        if (this.f197f != null) {
            int i = 0;
            while (true) {
                int i2 = i;
                if (i2 >= this.f197f.size()) {
                    break;
                }
                ComponentCallbacksC0044m componentCallbacksC0044m = (ComponentCallbacksC0044m) this.f197f.get(i2);
                if (componentCallbacksC0044m != null && componentCallbacksC0044m.f148K) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(componentCallbacksC0044m);
                    componentCallbacksC0044m.f149L = true;
                    componentCallbacksC0044m.f171s = componentCallbacksC0044m.f170r != null ? componentCallbacksC0044m.f170r.f167o : -1;
                    if (f191a) {
                        Log.v("FragmentManager", "retainNonConfig: keeping retained " + componentCallbacksC0044m);
                    }
                }
                i = i2 + 1;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    Parcelable m185h() {
        int[] iArr;
        int size;
        int size2;
        boolean z;
        C0042k[] c0042kArr = null;
        m181e();
        if (f192b) {
            this.f210s = true;
        }
        if (this.f197f == null || this.f197f.size() <= 0) {
            return null;
        }
        int size3 = this.f197f.size();
        C0016ac[] c0016acArr = new C0016ac[size3];
        int i = 0;
        boolean z2 = false;
        while (i < size3) {
            ComponentCallbacksC0044m componentCallbacksC0044m = (ComponentCallbacksC0044m) this.f197f.get(i);
            if (componentCallbacksC0044m != null) {
                if (componentCallbacksC0044m.f167o < 0) {
                    m140a(new IllegalStateException("Failure saving state: active " + componentCallbacksC0044m + " has cleared index: " + componentCallbacksC0044m.f167o));
                }
                C0016ac c0016ac = new C0016ac(componentCallbacksC0044m);
                c0016acArr[i] = c0016ac;
                if (componentCallbacksC0044m.f162j <= 0 || c0016ac.f65j != null) {
                    c0016ac.f65j = componentCallbacksC0044m.f165m;
                } else {
                    c0016ac.f65j = m182f(componentCallbacksC0044m);
                    if (componentCallbacksC0044m.f170r != null) {
                        if (componentCallbacksC0044m.f170r.f167o < 0) {
                            m140a(new IllegalStateException("Failure saving state: " + componentCallbacksC0044m + " has target not in fragment manager: " + componentCallbacksC0044m.f170r));
                        }
                        if (c0016ac.f65j == null) {
                            c0016ac.f65j = new Bundle();
                        }
                        m153a(c0016ac.f65j, "android:target_state", componentCallbacksC0044m.f170r);
                        if (componentCallbacksC0044m.f172t != 0) {
                            c0016ac.f65j.putInt("android:target_req_state", componentCallbacksC0044m.f172t);
                        }
                    }
                }
                if (f191a) {
                    Log.v("FragmentManager", "Saved state of " + componentCallbacksC0044m + ": " + c0016ac.f65j);
                }
                z = true;
            } else {
                z = z2;
            }
            i++;
            z2 = z;
        }
        if (!z2) {
            if (!f191a) {
                return null;
            }
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return null;
        }
        if (this.f198g == null || (size2 = this.f198g.size()) <= 0) {
            iArr = null;
        } else {
            iArr = new int[size2];
            for (int i2 = 0; i2 < size2; i2++) {
                iArr[i2] = ((ComponentCallbacksC0044m) this.f198g.get(i2)).f167o;
                if (iArr[i2] < 0) {
                    m140a(new IllegalStateException("Failure saving state: active " + this.f198g.get(i2) + " has cleared index: " + iArr[i2]));
                }
                if (f191a) {
                    Log.v("FragmentManager", "saveAllState: adding fragment #" + i2 + ": " + this.f198g.get(i2));
                }
            }
        }
        if (this.f200i != null && (size = this.f200i.size()) > 0) {
            c0042kArr = new C0042k[size];
            for (int i3 = 0; i3 < size; i3++) {
                c0042kArr[i3] = new C0042k(this, (RunnableC0040i) this.f200i.get(i3));
                if (f191a) {
                    Log.v("FragmentManager", "saveAllState: adding back stack #" + i3 + ": " + this.f200i.get(i3));
                }
            }
        }
        C0014aa c0014aa = new C0014aa();
        c0014aa.f53a = c0016acArr;
        c0014aa.f54b = iArr;
        c0014aa.f55c = c0042kArr;
        return c0014aa;
    }

    /* JADX INFO: renamed from: i */
    public void m186i() {
        this.f210s = false;
    }

    /* JADX INFO: renamed from: j */
    public void m187j() {
        this.f210s = false;
        m151a(1, false);
    }

    /* JADX INFO: renamed from: k */
    public void m188k() {
        this.f210s = false;
        m151a(2, false);
    }

    /* JADX INFO: renamed from: l */
    public void m189l() {
        this.f210s = false;
        m151a(4, false);
    }

    /* JADX INFO: renamed from: m */
    public void m190m() {
        this.f210s = false;
        m151a(5, false);
    }

    /* JADX INFO: renamed from: n */
    public void m191n() {
        m151a(4, false);
    }

    /* JADX INFO: renamed from: o */
    public void m192o() {
        this.f210s = true;
        m151a(3, false);
    }

    /* JADX INFO: renamed from: p */
    public void m193p() {
        m151a(2, false);
    }

    /* JADX INFO: renamed from: q */
    public void m194q() {
        m151a(1, false);
    }

    /* JADX INFO: renamed from: r */
    public void m195r() {
        this.f211t = true;
        m181e();
        m151a(0, false);
        this.f206o = null;
        this.f207p = null;
        this.f208q = null;
    }

    /* JADX INFO: renamed from: s */
    public void m196s() {
        if (this.f198g == null) {
            return;
        }
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= this.f198g.size()) {
                return;
            }
            ComponentCallbacksC0044m componentCallbacksC0044m = (ComponentCallbacksC0044m) this.f198g.get(i2);
            if (componentCallbacksC0044m != null) {
                componentCallbacksC0044m.m128s();
            }
            i = i2 + 1;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        if (this.f208q != null) {
            C0058a.m197a(this.f208q, sb);
        } else {
            C0058a.m197a(this.f206o, sb);
        }
        sb.append("}}");
        return sb.toString();
    }
}
