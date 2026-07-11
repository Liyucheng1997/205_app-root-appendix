package android.support.v4.app;

import android.app.Activity;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.p011b.C0058a;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: android.support.v4.app.m */
/* JADX INFO: loaded from: classes.dex */
public class ComponentCallbacksC0044m implements ComponentCallbacks, View.OnCreateContextMenuListener {

    /* JADX INFO: renamed from: a */
    private static final HashMap f137a = new HashMap();

    /* JADX INFO: renamed from: A */
    int f138A;

    /* JADX INFO: renamed from: B */
    C0054w f139B;

    /* JADX INFO: renamed from: C */
    FragmentActivity f140C;

    /* JADX INFO: renamed from: D */
    C0054w f141D;

    /* JADX INFO: renamed from: E */
    ComponentCallbacksC0044m f142E;

    /* JADX INFO: renamed from: F */
    int f143F;

    /* JADX INFO: renamed from: G */
    int f144G;

    /* JADX INFO: renamed from: H */
    String f145H;

    /* JADX INFO: renamed from: I */
    boolean f146I;

    /* JADX INFO: renamed from: J */
    boolean f147J;

    /* JADX INFO: renamed from: K */
    boolean f148K;

    /* JADX INFO: renamed from: L */
    boolean f149L;

    /* JADX INFO: renamed from: M */
    boolean f150M;

    /* JADX INFO: renamed from: O */
    boolean f152O;

    /* JADX INFO: renamed from: P */
    int f153P;

    /* JADX INFO: renamed from: Q */
    ViewGroup f154Q;

    /* JADX INFO: renamed from: R */
    View f155R;

    /* JADX INFO: renamed from: S */
    View f156S;

    /* JADX INFO: renamed from: T */
    boolean f157T;

    /* JADX INFO: renamed from: V */
    C0023aj f159V;

    /* JADX INFO: renamed from: W */
    boolean f160W;

    /* JADX INFO: renamed from: X */
    boolean f161X;

    /* JADX INFO: renamed from: k */
    View f163k;

    /* JADX INFO: renamed from: l */
    int f164l;

    /* JADX INFO: renamed from: m */
    Bundle f165m;

    /* JADX INFO: renamed from: n */
    SparseArray f166n;

    /* JADX INFO: renamed from: p */
    String f168p;

    /* JADX INFO: renamed from: q */
    Bundle f169q;

    /* JADX INFO: renamed from: r */
    ComponentCallbacksC0044m f170r;

    /* JADX INFO: renamed from: t */
    int f172t;

    /* JADX INFO: renamed from: u */
    boolean f173u;

    /* JADX INFO: renamed from: v */
    boolean f174v;

    /* JADX INFO: renamed from: w */
    boolean f175w;

    /* JADX INFO: renamed from: x */
    boolean f176x;

    /* JADX INFO: renamed from: y */
    boolean f177y;

    /* JADX INFO: renamed from: z */
    boolean f178z;

    /* JADX INFO: renamed from: j */
    int f162j = 0;

    /* JADX INFO: renamed from: o */
    int f167o = -1;

    /* JADX INFO: renamed from: s */
    int f171s = -1;

    /* JADX INFO: renamed from: N */
    boolean f151N = true;

    /* JADX INFO: renamed from: U */
    boolean f158U = true;

    /* JADX INFO: renamed from: a */
    public static ComponentCallbacksC0044m m90a(Context context, String str) {
        return m91a(context, str, (Bundle) null);
    }

    /* JADX INFO: renamed from: a */
    public static ComponentCallbacksC0044m m91a(Context context, String str, Bundle bundle) {
        try {
            Class<?> clsLoadClass = (Class) f137a.get(str);
            if (clsLoadClass == null) {
                clsLoadClass = context.getClassLoader().loadClass(str);
                f137a.put(str, clsLoadClass);
            }
            ComponentCallbacksC0044m componentCallbacksC0044m = (ComponentCallbacksC0044m) clsLoadClass.newInstance();
            if (bundle != null) {
                bundle.setClassLoader(componentCallbacksC0044m.getClass().getClassLoader());
                componentCallbacksC0044m.f169q = bundle;
            }
            return componentCallbacksC0044m;
        } catch (ClassNotFoundException e) {
            throw new C0046o("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e);
        } catch (IllegalAccessException e2) {
            throw new C0046o("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e2);
        } catch (InstantiationException e3) {
            throw new C0046o("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public View mo39a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return null;
    }

    /* JADX INFO: renamed from: a */
    public Animation m92a(int i, boolean z, int i2) {
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m93a(int i, int i2, Intent intent) {
    }

    /* JADX INFO: renamed from: a */
    final void m94a(int i, ComponentCallbacksC0044m componentCallbacksC0044m) {
        this.f167o = i;
        if (componentCallbacksC0044m != null) {
            this.f168p = componentCallbacksC0044m.f168p + ":" + this.f167o;
        } else {
            this.f168p = "android:fragment:" + this.f167o;
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo16a(Activity activity) {
        this.f152O = true;
    }

    /* JADX INFO: renamed from: a */
    public void m95a(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.f152O = true;
    }

    /* JADX INFO: renamed from: a */
    void m96a(Configuration configuration) {
        onConfigurationChanged(configuration);
        if (this.f141D != null) {
            this.f141D.m152a(configuration);
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo17a(Bundle bundle) {
        this.f152O = true;
    }

    /* JADX INFO: renamed from: a */
    public void m97a(Menu menu) {
    }

    /* JADX INFO: renamed from: a */
    public void m98a(Menu menu, MenuInflater menuInflater) {
    }

    /* JADX INFO: renamed from: a */
    public void mo40a(View view, Bundle bundle) {
    }

    /* JADX INFO: renamed from: a */
    public void m99a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.f143F));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.f144G));
        printWriter.print(" mTag=");
        printWriter.println(this.f145H);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.f162j);
        printWriter.print(" mIndex=");
        printWriter.print(this.f167o);
        printWriter.print(" mWho=");
        printWriter.print(this.f168p);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.f138A);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.f173u);
        printWriter.print(" mRemoving=");
        printWriter.print(this.f174v);
        printWriter.print(" mResumed=");
        printWriter.print(this.f175w);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.f176x);
        printWriter.print(" mInLayout=");
        printWriter.println(this.f177y);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.f146I);
        printWriter.print(" mDetached=");
        printWriter.print(this.f147J);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.f151N);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.f150M);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.f148K);
        printWriter.print(" mRetaining=");
        printWriter.print(this.f149L);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.f158U);
        if (this.f139B != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.f139B);
        }
        if (this.f140C != null) {
            printWriter.print(str);
            printWriter.print("mActivity=");
            printWriter.println(this.f140C);
        }
        if (this.f142E != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.f142E);
        }
        if (this.f169q != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f169q);
        }
        if (this.f165m != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.f165m);
        }
        if (this.f166n != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.f166n);
        }
        if (this.f170r != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(this.f170r);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.f172t);
        }
        if (this.f153P != 0) {
            printWriter.print(str);
            printWriter.print("mNextAnim=");
            printWriter.println(this.f153P);
        }
        if (this.f154Q != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.f154Q);
        }
        if (this.f155R != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.f155R);
        }
        if (this.f156S != null) {
            printWriter.print(str);
            printWriter.print("mInnerView=");
            printWriter.println(this.f155R);
        }
        if (this.f163k != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(this.f163k);
            printWriter.print(str);
            printWriter.print("mStateAfterAnimating=");
            printWriter.println(this.f164l);
        }
        if (this.f159V != null) {
            printWriter.print(str);
            printWriter.println("Loader Manager:");
            this.f159V.m57a(str + "  ", fileDescriptor, printWriter, strArr);
        }
        if (this.f141D != null) {
            printWriter.print(str);
            printWriter.println("Child " + this.f141D + ":");
            this.f141D.m161a(str + "  ", fileDescriptor, printWriter, strArr);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m100a(MenuItem menuItem) {
        return false;
    }

    /* JADX INFO: renamed from: b */
    public LayoutInflater mo19b(Bundle bundle) {
        return this.f140C.getLayoutInflater();
    }

    /* JADX INFO: renamed from: b */
    View m101b(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (this.f141D != null) {
            this.f141D.m186i();
        }
        return mo39a(layoutInflater, viewGroup, bundle);
    }

    /* JADX INFO: renamed from: b */
    public void mo20b() {
        this.f152O = true;
    }

    /* JADX INFO: renamed from: b */
    public void m102b(Menu menu) {
    }

    /* JADX INFO: renamed from: b */
    public void m103b(boolean z) {
    }

    /* JADX INFO: renamed from: b */
    boolean m104b(Menu menu, MenuInflater menuInflater) {
        boolean z = false;
        if (this.f146I) {
            return false;
        }
        if (this.f150M && this.f151N) {
            z = true;
            m98a(menu, menuInflater);
        }
        return this.f141D != null ? z | this.f141D.m164a(menu, menuInflater) : z;
    }

    /* JADX INFO: renamed from: b */
    public boolean m105b(MenuItem menuItem) {
        return false;
    }

    /* JADX INFO: renamed from: c */
    public void mo22c() {
        this.f152O = true;
        if (this.f160W) {
            return;
        }
        this.f160W = true;
        if (!this.f161X) {
            this.f161X = true;
            this.f159V = this.f140C.m29a(this.f168p, this.f160W, false);
        }
        if (this.f159V != null) {
            this.f159V.m58b();
        }
    }

    /* JADX INFO: renamed from: c */
    boolean m106c(Menu menu) {
        boolean z = false;
        if (this.f146I) {
            return false;
        }
        if (this.f150M && this.f151N) {
            z = true;
            m97a(menu);
        }
        return this.f141D != null ? z | this.f141D.m163a(menu) : z;
    }

    /* JADX INFO: renamed from: c */
    boolean m107c(MenuItem menuItem) {
        if (!this.f146I) {
            if (this.f150M && this.f151N && m100a(menuItem)) {
                return true;
            }
            if (this.f141D != null && this.f141D.m165a(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public void mo23d() {
        this.f152O = true;
    }

    /* JADX INFO: renamed from: d */
    public void mo24d(Bundle bundle) {
        this.f152O = true;
    }

    /* JADX INFO: renamed from: d */
    void m108d(Menu menu) {
        if (this.f146I) {
            return;
        }
        if (this.f150M && this.f151N) {
            m102b(menu);
        }
        if (this.f141D != null) {
            this.f141D.m170b(menu);
        }
    }

    /* JADX INFO: renamed from: d */
    boolean m109d(MenuItem menuItem) {
        if (!this.f146I) {
            if (m105b(menuItem)) {
                return true;
            }
            if (this.f141D != null && this.f141D.m172b(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public void mo25e() {
        this.f152O = true;
    }

    /* JADX INFO: renamed from: e */
    public void mo26e(Bundle bundle) {
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    /* JADX INFO: renamed from: f */
    final void m110f(Bundle bundle) {
        if (this.f166n != null) {
            this.f156S.restoreHierarchyState(this.f166n);
            this.f166n = null;
        }
        this.f152O = false;
        m113g(bundle);
        if (!this.f152O) {
            throw new C0032as("Fragment " + this + " did not call through to super.onViewStateRestored()");
        }
    }

    /* JADX INFO: renamed from: f */
    final boolean m111f() {
        return this.f138A > 0;
    }

    /* JADX INFO: renamed from: g */
    public final FragmentActivity m112g() {
        return this.f140C;
    }

    /* JADX INFO: renamed from: g */
    public void m113g(Bundle bundle) {
        this.f152O = true;
    }

    /* JADX INFO: renamed from: h */
    public final Resources m114h() {
        if (this.f140C == null) {
            throw new IllegalStateException("Fragment " + this + " not attached to Activity");
        }
        return this.f140C.getResources();
    }

    /* JADX INFO: renamed from: h */
    void m115h(Bundle bundle) {
        Parcelable parcelable;
        if (this.f141D != null) {
            this.f141D.m186i();
        }
        this.f152O = false;
        mo17a(bundle);
        if (!this.f152O) {
            throw new C0032as("Fragment " + this + " did not call through to super.onCreate()");
        }
        if (bundle == null || (parcelable = bundle.getParcelable("android:support:fragments")) == null) {
            return;
        }
        if (this.f141D == null) {
            m125p();
        }
        this.f141D.m154a(parcelable, (ArrayList) null);
        this.f141D.m187j();
    }

    public final int hashCode() {
        return super.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public final AbstractC0052u m116i() {
        return this.f139B;
    }

    /* JADX INFO: renamed from: i */
    void m117i(Bundle bundle) {
        if (this.f141D != null) {
            this.f141D.m186i();
        }
        this.f152O = false;
        mo24d(bundle);
        if (!this.f152O) {
            throw new C0032as("Fragment " + this + " did not call through to super.onActivityCreated()");
        }
        if (this.f141D != null) {
            this.f141D.m188k();
        }
    }

    /* JADX INFO: renamed from: j */
    public View m118j() {
        return this.f155R;
    }

    /* JADX INFO: renamed from: j */
    void m119j(Bundle bundle) {
        Parcelable parcelableM185h;
        mo26e(bundle);
        if (this.f141D == null || (parcelableM185h = this.f141D.m185h()) == null) {
            return;
        }
        bundle.putParcelable("android:support:fragments", parcelableM185h);
    }

    /* JADX INFO: renamed from: k */
    public void m120k() {
        this.f152O = true;
    }

    /* JADX INFO: renamed from: l */
    public void m121l() {
        this.f152O = true;
    }

    /* JADX INFO: renamed from: m */
    public void m122m() {
        this.f152O = true;
        if (!this.f161X) {
            this.f161X = true;
            this.f159V = this.f140C.m29a(this.f168p, this.f160W, false);
        }
        if (this.f159V != null) {
            this.f159V.m64h();
        }
    }

    /* JADX INFO: renamed from: n */
    void m123n() {
        this.f167o = -1;
        this.f168p = null;
        this.f173u = false;
        this.f174v = false;
        this.f175w = false;
        this.f176x = false;
        this.f177y = false;
        this.f178z = false;
        this.f138A = 0;
        this.f139B = null;
        this.f140C = null;
        this.f143F = 0;
        this.f144G = 0;
        this.f145H = null;
        this.f146I = false;
        this.f147J = false;
        this.f149L = false;
        this.f159V = null;
        this.f160W = false;
        this.f161X = false;
    }

    /* JADX INFO: renamed from: o */
    public void m124o() {
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.f152O = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        m112g().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.f152O = true;
    }

    /* JADX INFO: renamed from: p */
    void m125p() {
        this.f141D = new C0054w();
        this.f141D.m155a(this.f140C, new C0045n(this), this);
    }

    /* JADX INFO: renamed from: q */
    void m126q() {
        if (this.f141D != null) {
            this.f141D.m186i();
            this.f141D.m181e();
        }
        this.f152O = false;
        mo22c();
        if (!this.f152O) {
            throw new C0032as("Fragment " + this + " did not call through to super.onStart()");
        }
        if (this.f141D != null) {
            this.f141D.m189l();
        }
        if (this.f159V != null) {
            this.f159V.m63g();
        }
    }

    /* JADX INFO: renamed from: r */
    void m127r() {
        if (this.f141D != null) {
            this.f141D.m186i();
            this.f141D.m181e();
        }
        this.f152O = false;
        m120k();
        if (!this.f152O) {
            throw new C0032as("Fragment " + this + " did not call through to super.onResume()");
        }
        if (this.f141D != null) {
            this.f141D.m190m();
            this.f141D.m181e();
        }
    }

    /* JADX INFO: renamed from: s */
    void m128s() {
        onLowMemory();
        if (this.f141D != null) {
            this.f141D.m196s();
        }
    }

    /* JADX INFO: renamed from: t */
    void m129t() {
        if (this.f141D != null) {
            this.f141D.m191n();
        }
        this.f152O = false;
        m121l();
        if (!this.f152O) {
            throw new C0032as("Fragment " + this + " did not call through to super.onPause()");
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        C0058a.m197a(this, sb);
        if (this.f167o >= 0) {
            sb.append(" #");
            sb.append(this.f167o);
        }
        if (this.f143F != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f143F));
        }
        if (this.f145H != null) {
            sb.append(" ");
            sb.append(this.f145H);
        }
        sb.append('}');
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    void m130u() {
        if (this.f141D != null) {
            this.f141D.m192o();
        }
        this.f152O = false;
        mo23d();
        if (!this.f152O) {
            throw new C0032as("Fragment " + this + " did not call through to super.onStop()");
        }
    }

    /* JADX INFO: renamed from: v */
    void m131v() {
        if (this.f141D != null) {
            this.f141D.m193p();
        }
        if (this.f160W) {
            this.f160W = false;
            if (!this.f161X) {
                this.f161X = true;
                this.f159V = this.f140C.m29a(this.f168p, this.f160W, false);
            }
            if (this.f159V != null) {
                if (this.f140C.f34h) {
                    this.f159V.m60d();
                } else {
                    this.f159V.m59c();
                }
            }
        }
    }

    /* JADX INFO: renamed from: w */
    void m132w() {
        if (this.f141D != null) {
            this.f141D.m194q();
        }
        this.f152O = false;
        mo25e();
        if (!this.f152O) {
            throw new C0032as("Fragment " + this + " did not call through to super.onDestroyView()");
        }
        if (this.f159V != null) {
            this.f159V.m62f();
        }
    }

    /* JADX INFO: renamed from: x */
    void m133x() {
        if (this.f141D != null) {
            this.f141D.m195r();
        }
        this.f152O = false;
        m122m();
        if (!this.f152O) {
            throw new C0032as("Fragment " + this + " did not call through to super.onDestroy()");
        }
    }
}
