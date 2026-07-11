package android.support.v4.view;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.support.v4.widget.C0182i;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import com.tencent.p037mm.sdk.platformtools.BackwardSupportUtil;
import com.tencent.p037mm.sdk.platformtools.Util;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public class ViewPager extends ViewGroup {

    /* JADX INFO: renamed from: A */
    private boolean f319A;

    /* JADX INFO: renamed from: B */
    private boolean f320B;

    /* JADX INFO: renamed from: C */
    private int f321C;

    /* JADX INFO: renamed from: D */
    private int f322D;

    /* JADX INFO: renamed from: E */
    private int f323E;

    /* JADX INFO: renamed from: F */
    private float f324F;

    /* JADX INFO: renamed from: G */
    private float f325G;

    /* JADX INFO: renamed from: H */
    private float f326H;

    /* JADX INFO: renamed from: I */
    private float f327I;

    /* JADX INFO: renamed from: J */
    private int f328J;

    /* JADX INFO: renamed from: K */
    private VelocityTracker f329K;

    /* JADX INFO: renamed from: L */
    private int f330L;

    /* JADX INFO: renamed from: M */
    private int f331M;

    /* JADX INFO: renamed from: N */
    private int f332N;

    /* JADX INFO: renamed from: O */
    private int f333O;

    /* JADX INFO: renamed from: P */
    private boolean f334P;

    /* JADX INFO: renamed from: Q */
    private C0182i f335Q;

    /* JADX INFO: renamed from: R */
    private C0182i f336R;

    /* JADX INFO: renamed from: S */
    private boolean f337S;

    /* JADX INFO: renamed from: T */
    private boolean f338T;

    /* JADX INFO: renamed from: U */
    private boolean f339U;

    /* JADX INFO: renamed from: V */
    private int f340V;

    /* JADX INFO: renamed from: W */
    private InterfaceC0136bq f341W;

    /* JADX INFO: renamed from: Z */
    private InterfaceC0136bq f342Z;

    /* JADX INFO: renamed from: aa */
    private InterfaceC0135bp f343aa;

    /* JADX INFO: renamed from: ab */
    private InterfaceC0137br f344ab;

    /* JADX INFO: renamed from: ac */
    private Method f345ac;

    /* JADX INFO: renamed from: ad */
    private int f346ad;

    /* JADX INFO: renamed from: ae */
    private ArrayList f347ae;

    /* JADX INFO: renamed from: ag */
    private final Runnable f348ag;

    /* JADX INFO: renamed from: ah */
    private int f349ah;

    /* JADX INFO: renamed from: b */
    private int f350b;

    /* JADX INFO: renamed from: e */
    private final ArrayList f351e;

    /* JADX INFO: renamed from: f */
    private final C0132bm f352f;

    /* JADX INFO: renamed from: g */
    private final Rect f353g;

    /* JADX INFO: renamed from: h */
    AbstractC0097ae f354h;

    /* JADX INFO: renamed from: i */
    int f355i;

    /* JADX INFO: renamed from: j */
    private int f356j;

    /* JADX INFO: renamed from: k */
    private Parcelable f357k;

    /* JADX INFO: renamed from: l */
    private ClassLoader f358l;

    /* JADX INFO: renamed from: m */
    private Scroller f359m;

    /* JADX INFO: renamed from: n */
    private C0138bs f360n;

    /* JADX INFO: renamed from: o */
    private int f361o;

    /* JADX INFO: renamed from: p */
    private Drawable f362p;

    /* JADX INFO: renamed from: q */
    private int f363q;

    /* JADX INFO: renamed from: r */
    private int f364r;

    /* JADX INFO: renamed from: s */
    private float f365s;

    /* JADX INFO: renamed from: t */
    private float f366t;

    /* JADX INFO: renamed from: u */
    private int f367u;

    /* JADX INFO: renamed from: v */
    private int f368v;

    /* JADX INFO: renamed from: w */
    private boolean f369w;

    /* JADX INFO: renamed from: x */
    private boolean f370x;

    /* JADX INFO: renamed from: y */
    private boolean f371y;

    /* JADX INFO: renamed from: z */
    private int f372z;

    /* JADX INFO: renamed from: a */
    static final int[] f315a = new int[]{android.R.attr.layout_gravity};

    /* JADX INFO: renamed from: c */
    private static final Comparator f317c = new C0128bi();

    /* JADX INFO: renamed from: d */
    private static final Interpolator f318d = new InterpolatorC0129bj();

    /* JADX INFO: renamed from: af */
    private static final C0141bv f316af = new C0141bv();

    public class SimpleOnPageChangeListener implements InterfaceC0136bq {
        @Override // android.support.v4.view.InterfaceC0136bq
        /* JADX INFO: renamed from: a */
        public void mo316a(int i) {
        }

        @Override // android.support.v4.view.InterfaceC0136bq
        /* JADX INFO: renamed from: a */
        public void mo317a(int i, float f, int i2) {
        }

        @Override // android.support.v4.view.InterfaceC0136bq
        /* JADX INFO: renamed from: b */
        public void mo318b(int i) {
        }
    }

    public ViewPager(Context context) {
        super(context);
        this.f351e = new ArrayList();
        this.f352f = new C0132bm();
        this.f353g = new Rect();
        this.f356j = -1;
        this.f357k = null;
        this.f358l = null;
        this.f365s = -3.4028235E38f;
        this.f366t = Float.MAX_VALUE;
        this.f372z = 1;
        this.f328J = -1;
        this.f337S = true;
        this.f338T = false;
        this.f348ag = new RunnableC0130bk(this);
        this.f349ah = 0;
        m300a();
    }

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f351e = new ArrayList();
        this.f352f = new C0132bm();
        this.f353g = new Rect();
        this.f356j = -1;
        this.f357k = null;
        this.f358l = null;
        this.f365s = -3.4028235E38f;
        this.f366t = Float.MAX_VALUE;
        this.f372z = 1;
        this.f328J = -1;
        this.f337S = true;
        this.f338T = false;
        this.f348ag = new RunnableC0130bk(this);
        this.f349ah = 0;
        m300a();
    }

    /* JADX INFO: renamed from: a */
    private int m277a(int i, float f, int i2, int i3) {
        if (Math.abs(i3) <= this.f332N || Math.abs(i2) <= this.f330L) {
            i = (int) ((i >= this.f355i ? 0.4f : 0.6f) + i + f);
        } else if (i2 <= 0) {
            i++;
        }
        if (this.f351e.size() > 0) {
            return Math.max(((C0132bm) this.f351e.get(0)).f392b, Math.min(i, ((C0132bm) this.f351e.get(this.f351e.size() - 1)).f392b));
        }
        return i;
    }

    /* JADX INFO: renamed from: a */
    private Rect m278a(Rect rect, View view) {
        Rect rect2 = rect == null ? new Rect() : rect;
        if (view == null) {
            rect2.set(0, 0, 0, 0);
            return rect2;
        }
        rect2.left = view.getLeft();
        rect2.right = view.getRight();
        rect2.top = view.getTop();
        rect2.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect2.left += viewGroup.getLeft();
            rect2.right += viewGroup.getRight();
            rect2.top += viewGroup.getTop();
            rect2.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect2;
    }

    /* JADX INFO: renamed from: a */
    private void m280a(int i, int i2, int i3, int i4) {
        if (i2 <= 0 || this.f351e.isEmpty()) {
            C0132bm c0132bmM309b = m309b(this.f355i);
            int iMin = (int) ((c0132bmM309b != null ? Math.min(c0132bmM309b.f395e, this.f366t) : 0.0f) * ((i - getPaddingLeft()) - getPaddingRight()));
            if (iMin != getScrollX()) {
                m285a(false);
                scrollTo(iMin, getScrollY());
                return;
            }
            return;
        }
        int paddingLeft = (int) ((((i - getPaddingLeft()) - getPaddingRight()) + i3) * (getScrollX() / (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)));
        scrollTo(paddingLeft, getScrollY());
        if (this.f359m.isFinished()) {
            return;
        }
        this.f359m.startScroll(paddingLeft, 0, (int) (m309b(this.f355i).f395e * i), 0, this.f359m.getDuration() - this.f359m.timePassed());
    }

    /* JADX INFO: renamed from: a */
    private void m281a(int i, boolean z, int i2, boolean z2) {
        int iMax;
        C0132bm c0132bmM309b = m309b(i);
        if (c0132bmM309b != null) {
            iMax = (int) (Math.max(this.f365s, Math.min(c0132bmM309b.f395e, this.f366t)) * getClientWidth());
        } else {
            iMax = 0;
        }
        if (z) {
            m303a(iMax, 0, i2);
            if (z2 && this.f341W != null) {
                this.f341W.mo316a(i);
            }
            if (!z2 || this.f342Z == null) {
                return;
            }
            this.f342Z.mo316a(i);
            return;
        }
        if (z2 && this.f341W != null) {
            this.f341W.mo316a(i);
        }
        if (z2 && this.f342Z != null) {
            this.f342Z.mo316a(i);
        }
        m285a(false);
        scrollTo(iMax, 0);
    }

    /* JADX INFO: renamed from: a */
    private void m283a(C0132bm c0132bm, int i, C0132bm c0132bm2) {
        C0132bm c0132bm3;
        C0132bm c0132bm4;
        int iMo358a = this.f354h.mo358a();
        int clientWidth = getClientWidth();
        float f = clientWidth > 0 ? this.f361o / clientWidth : 0.0f;
        if (c0132bm2 != null) {
            int i2 = c0132bm2.f392b;
            if (i2 < c0132bm.f392b) {
                float fM370b = c0132bm2.f395e + c0132bm2.f394d + f;
                int i3 = i2 + 1;
                int i4 = 0;
                while (i3 <= c0132bm.f392b && i4 < this.f351e.size()) {
                    Object obj = this.f351e.get(i4);
                    while (true) {
                        c0132bm4 = (C0132bm) obj;
                        if (i3 <= c0132bm4.f392b || i4 >= this.f351e.size() - 1) {
                            break;
                        }
                        i4++;
                        obj = this.f351e.get(i4);
                    }
                    while (i3 < c0132bm4.f392b) {
                        fM370b += this.f354h.m370b(i3) + f;
                        i3++;
                    }
                    c0132bm4.f395e = fM370b;
                    fM370b += c0132bm4.f394d + f;
                    i3++;
                }
            } else if (i2 > c0132bm.f392b) {
                int size = this.f351e.size() - 1;
                float fM370b2 = c0132bm2.f395e;
                int i5 = i2 - 1;
                while (i5 >= c0132bm.f392b && size >= 0) {
                    Object obj2 = this.f351e.get(size);
                    while (true) {
                        c0132bm3 = (C0132bm) obj2;
                        if (i5 >= c0132bm3.f392b || size <= 0) {
                            break;
                        }
                        size--;
                        obj2 = this.f351e.get(size);
                    }
                    while (i5 > c0132bm3.f392b) {
                        fM370b2 -= this.f354h.m370b(i5) + f;
                        i5--;
                    }
                    fM370b2 -= c0132bm3.f394d + f;
                    c0132bm3.f395e = fM370b2;
                    i5--;
                }
            }
        }
        int size2 = this.f351e.size();
        float f2 = c0132bm.f395e;
        int i6 = c0132bm.f392b - 1;
        this.f365s = c0132bm.f392b == 0 ? c0132bm.f395e : -3.4028235E38f;
        this.f366t = c0132bm.f392b == iMo358a + (-1) ? (c0132bm.f395e + c0132bm.f394d) - 1.0f : Float.MAX_VALUE;
        for (int i7 = i - 1; i7 >= 0; i7--) {
            C0132bm c0132bm5 = (C0132bm) this.f351e.get(i7);
            float fM370b3 = f2;
            while (i6 > c0132bm5.f392b) {
                fM370b3 -= this.f354h.m370b(i6) + f;
                i6--;
            }
            f2 = fM370b3 - (c0132bm5.f394d + f);
            c0132bm5.f395e = f2;
            if (c0132bm5.f392b == 0) {
                this.f365s = f2;
            }
            i6--;
        }
        float f3 = c0132bm.f395e + c0132bm.f394d + f;
        int i8 = c0132bm.f392b + 1;
        for (int i9 = i + 1; i9 < size2; i9++) {
            C0132bm c0132bm6 = (C0132bm) this.f351e.get(i9);
            float fM370b4 = f3;
            while (i8 < c0132bm6.f392b) {
                fM370b4 = this.f354h.m370b(i8) + f + fM370b4;
                i8++;
            }
            if (c0132bm6.f392b == iMo358a - 1) {
                this.f366t = (c0132bm6.f394d + fM370b4) - 1.0f;
            }
            c0132bm6.f395e = fM370b4;
            f3 = fM370b4 + c0132bm6.f394d + f;
            i8++;
        }
        this.f338T = false;
    }

    /* JADX INFO: renamed from: a */
    private void m284a(MotionEvent motionEvent) {
        int iM489b = C0165z.m489b(motionEvent);
        if (C0165z.m490b(motionEvent, iM489b) == this.f328J) {
            int i = iM489b == 0 ? 1 : 0;
            this.f324F = C0165z.m491c(motionEvent, i);
            this.f328J = C0165z.m490b(motionEvent, i);
            if (this.f329K != null) {
                this.f329K.clear();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m285a(boolean z) {
        boolean z2 = this.f349ah == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            this.f359m.abortAnimation();
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.f359m.getCurrX();
            int currY = this.f359m.getCurrY();
            if (scrollX != currX || scrollY != currY) {
                scrollTo(currX, currY);
            }
        }
        this.f371y = false;
        boolean z3 = z2;
        for (int i = 0; i < this.f351e.size(); i++) {
            C0132bm c0132bm = (C0132bm) this.f351e.get(i);
            if (c0132bm.f393c) {
                c0132bm.f393c = false;
                z3 = true;
            }
        }
        if (z3) {
            if (z) {
                C0109aq.m392a(this, this.f348ag);
            } else {
                this.f348ag.run();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m286a(float f, float f2) {
        return (f < ((float) this.f322D) && f2 > 0.0f) || (f > ((float) (getWidth() - this.f322D)) && f2 < 0.0f);
    }

    /* JADX INFO: renamed from: b */
    private void m288b(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            C0109aq.m389a(getChildAt(i), z ? 2 : 0, null);
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m289b(float f) {
        boolean z;
        float f2;
        boolean z2 = true;
        boolean zM609a = false;
        float f3 = this.f324F - f;
        this.f324F = f;
        float scrollX = getScrollX() + f3;
        int clientWidth = getClientWidth();
        float f4 = clientWidth * this.f365s;
        float f5 = clientWidth * this.f366t;
        C0132bm c0132bm = (C0132bm) this.f351e.get(0);
        C0132bm c0132bm2 = (C0132bm) this.f351e.get(this.f351e.size() - 1);
        if (c0132bm.f392b != 0) {
            f4 = c0132bm.f395e * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (c0132bm2.f392b != this.f354h.mo358a() - 1) {
            f2 = c0132bm2.f395e * clientWidth;
            z2 = false;
        } else {
            f2 = f5;
        }
        if (scrollX < f4) {
            if (z) {
                zM609a = this.f335Q.m609a(Math.abs(f4 - scrollX) / clientWidth);
            }
        } else if (scrollX > f2) {
            zM609a = z2 ? this.f336R.m609a(Math.abs(scrollX - f2) / clientWidth) : false;
            f4 = f2;
        } else {
            f4 = scrollX;
        }
        this.f324F += f4 - ((int) f4);
        scrollTo((int) f4, getScrollY());
        m290d((int) f4);
        return zM609a;
    }

    /* JADX INFO: renamed from: d */
    private boolean m290d(int i) {
        if (this.f351e.size() == 0) {
            this.f339U = false;
            m302a(0, 0.0f, 0);
            if (this.f339U) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        C0132bm c0132bmM294i = m294i();
        int clientWidth = getClientWidth();
        int i2 = this.f361o + clientWidth;
        float f = this.f361o / clientWidth;
        int i3 = c0132bmM294i.f392b;
        float f2 = ((i / clientWidth) - c0132bmM294i.f395e) / (c0132bmM294i.f394d + f);
        this.f339U = false;
        m302a(i3, f2, (int) (i2 * f2));
        if (this.f339U) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    /* JADX INFO: renamed from: g */
    private void m292g() {
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= getChildCount()) {
                return;
            }
            if (!((C0133bn) getChildAt(i2).getLayoutParams()).f396a) {
                removeViewAt(i2);
                i2--;
            }
            i = i2 + 1;
        }
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    /* JADX INFO: renamed from: h */
    private void m293h() {
        if (this.f346ad != 0) {
            if (this.f347ae == null) {
                this.f347ae = new ArrayList();
            } else {
                this.f347ae.clear();
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.f347ae.add(getChildAt(i));
            }
            Collections.sort(this.f347ae, f316af);
        }
    }

    /* JADX INFO: renamed from: i */
    private C0132bm m294i() {
        int i;
        C0132bm c0132bm;
        int clientWidth = getClientWidth();
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f = clientWidth > 0 ? this.f361o / clientWidth : 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        int i2 = -1;
        int i3 = 0;
        boolean z = true;
        C0132bm c0132bm2 = null;
        while (i3 < this.f351e.size()) {
            C0132bm c0132bm3 = (C0132bm) this.f351e.get(i3);
            if (z || c0132bm3.f392b == i2 + 1) {
                i = i3;
                c0132bm = c0132bm3;
            } else {
                C0132bm c0132bm4 = this.f352f;
                c0132bm4.f395e = f2 + f3 + f;
                c0132bm4.f392b = i2 + 1;
                c0132bm4.f394d = this.f354h.m370b(c0132bm4.f392b);
                i = i3 - 1;
                c0132bm = c0132bm4;
            }
            float f4 = c0132bm.f395e;
            float f5 = c0132bm.f394d + f4 + f;
            if (!z && scrollX < f4) {
                return c0132bm2;
            }
            if (scrollX < f5 || i == this.f351e.size() - 1) {
                return c0132bm;
            }
            f3 = f4;
            i2 = c0132bm.f392b;
            z = false;
            f2 = c0132bm.f394d;
            c0132bm2 = c0132bm;
            i3 = i + 1;
        }
        return c0132bm2;
    }

    /* JADX INFO: renamed from: j */
    private void m295j() {
        this.f319A = false;
        this.f320B = false;
        if (this.f329K != null) {
            this.f329K.recycle();
            this.f329K = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScrollState(int i) {
        if (this.f349ah == i) {
            return;
        }
        this.f349ah = i;
        if (this.f344ab != null) {
            m288b(i != 0);
        }
        if (this.f341W != null) {
            this.f341W.mo318b(i);
        }
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.f370x != z) {
            this.f370x = z;
        }
    }

    /* JADX INFO: renamed from: a */
    float m296a(float f) {
        return (float) Math.sin((float) (((double) (f - 0.5f)) * 0.4712389167638204d));
    }

    /* JADX INFO: renamed from: a */
    C0132bm m297a(int i, int i2) {
        C0132bm c0132bm = new C0132bm();
        c0132bm.f392b = i;
        c0132bm.f391a = this.f354h.m362a((ViewGroup) this, i);
        c0132bm.f394d = this.f354h.m370b(i);
        if (i2 < 0 || i2 >= this.f351e.size()) {
            this.f351e.add(c0132bm);
        } else {
            this.f351e.add(i2, c0132bm);
        }
        return c0132bm;
    }

    /* JADX INFO: renamed from: a */
    C0132bm m298a(View view) {
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= this.f351e.size()) {
                return null;
            }
            C0132bm c0132bm = (C0132bm) this.f351e.get(i2);
            if (this.f354h.mo369a(view, c0132bm.f391a)) {
                return c0132bm;
            }
            i = i2 + 1;
        }
    }

    /* JADX INFO: renamed from: a */
    InterfaceC0136bq m299a(InterfaceC0136bq interfaceC0136bq) {
        InterfaceC0136bq interfaceC0136bq2 = this.f342Z;
        this.f342Z = interfaceC0136bq;
        return interfaceC0136bq2;
    }

    /* JADX INFO: renamed from: a */
    void m300a() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f359m = new Scroller(context, f318d);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.f323E = C0123bd.m434a(viewConfiguration);
        this.f330L = (int) (400.0f * f);
        this.f331M = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f335Q = new C0182i(context);
        this.f336R = new C0182i(context);
        this.f332N = (int) (25.0f * f);
        this.f333O = (int) (2.0f * f);
        this.f321C = (int) (16.0f * f);
        C0109aq.m391a(this, new C0134bo(this));
        if (C0109aq.m396c(this) == 0) {
            C0109aq.m395b(this, 1);
        }
    }

    /* JADX INFO: renamed from: a */
    void m301a(int i) {
        C0132bm c0132bm;
        int i2;
        String hexString;
        int i3;
        C0132bm c0132bm2;
        C0132bm c0132bmM298a;
        if (this.f355i != i) {
            int i4 = this.f355i < i ? 66 : 17;
            C0132bm c0132bmM309b = m309b(this.f355i);
            this.f355i = i;
            c0132bm = c0132bmM309b;
            i2 = i4;
        } else {
            c0132bm = null;
            i2 = 2;
        }
        if (this.f354h == null) {
            m293h();
            return;
        }
        if (this.f371y) {
            m293h();
            return;
        }
        if (getWindowToken() != null) {
            this.f354h.m367a((ViewGroup) this);
            int i5 = this.f372z;
            int iMax = Math.max(0, this.f355i - i5);
            int iMo358a = this.f354h.mo358a();
            int iMin = Math.min(iMo358a - 1, i5 + this.f355i);
            if (iMo358a != this.f350b) {
                try {
                    hexString = getResources().getResourceName(getId());
                } catch (Resources.NotFoundException e) {
                    hexString = Integer.toHexString(getId());
                }
                throw new IllegalStateException("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: " + this.f350b + ", found: " + iMo358a + " Pager id: " + hexString + " Pager class: " + getClass() + " Problematic adapter: " + this.f354h.getClass());
            }
            int i6 = 0;
            while (true) {
                i3 = i6;
                if (i3 < this.f351e.size()) {
                    c0132bm2 = (C0132bm) this.f351e.get(i3);
                    if (c0132bm2.f392b >= this.f355i) {
                        if (c0132bm2.f392b != this.f355i) {
                            break;
                        } else {
                            break;
                        }
                    }
                    i6 = i3 + 1;
                }
                c0132bm2 = null;
                break;
            }
            C0132bm c0132bmM297a = (c0132bm2 != null || iMo358a <= 0) ? c0132bm2 : m297a(this.f355i, i3);
            if (c0132bmM297a != null) {
                int i7 = i3 - 1;
                C0132bm c0132bm3 = i7 >= 0 ? (C0132bm) this.f351e.get(i7) : null;
                float paddingLeft = (getPaddingLeft() / getClientWidth()) + (2.0f - c0132bmM297a.f394d);
                float f = 0.0f;
                int i8 = i3;
                int i9 = i7;
                for (int i10 = this.f355i - 1; i10 >= 0; i10--) {
                    if (f >= paddingLeft && i10 < iMax) {
                        if (c0132bm3 == null) {
                            break;
                        }
                        if (i10 == c0132bm3.f392b && !c0132bm3.f393c) {
                            this.f351e.remove(i9);
                            this.f354h.mo368a((ViewGroup) this, i10, c0132bm3.f391a);
                            i9--;
                            i8--;
                            c0132bm3 = i9 >= 0 ? (C0132bm) this.f351e.get(i9) : null;
                        }
                    } else if (c0132bm3 == null || i10 != c0132bm3.f392b) {
                        f += m297a(i10, i9 + 1).f394d;
                        i8++;
                        c0132bm3 = i9 >= 0 ? (C0132bm) this.f351e.get(i9) : null;
                    } else {
                        f += c0132bm3.f394d;
                        i9--;
                        c0132bm3 = i9 >= 0 ? (C0132bm) this.f351e.get(i9) : null;
                    }
                }
                float f2 = c0132bmM297a.f394d;
                int i11 = i8 + 1;
                if (f2 < 2.0f) {
                    C0132bm c0132bm4 = i11 < this.f351e.size() ? (C0132bm) this.f351e.get(i11) : null;
                    float paddingRight = 2.0f + (getPaddingRight() / getClientWidth());
                    float f3 = f2;
                    int i12 = i11;
                    int i13 = this.f355i + 1;
                    while (i13 < iMo358a) {
                        if (f3 >= paddingRight && i13 > iMin) {
                            if (c0132bm4 == null) {
                                break;
                            }
                            if (i13 == c0132bm4.f392b && !c0132bm4.f393c) {
                                this.f351e.remove(i12);
                                this.f354h.mo368a((ViewGroup) this, i13, c0132bm4.f391a);
                                c0132bm4 = i12 < this.f351e.size() ? (C0132bm) this.f351e.get(i12) : null;
                            }
                        } else if (c0132bm4 == null || i13 != c0132bm4.f392b) {
                            C0132bm c0132bmM297a2 = m297a(i13, i12);
                            i12++;
                            f3 += c0132bmM297a2.f394d;
                            c0132bm4 = i12 < this.f351e.size() ? (C0132bm) this.f351e.get(i12) : null;
                        } else {
                            f3 += c0132bm4.f394d;
                            i12++;
                            c0132bm4 = i12 < this.f351e.size() ? (C0132bm) this.f351e.get(i12) : null;
                        }
                        i13++;
                        c0132bm4 = c0132bm4;
                        f3 = f3;
                    }
                }
                m283a(c0132bmM297a, i8, c0132bm);
            }
            this.f354h.m376b((ViewGroup) this, this.f355i, c0132bmM297a != null ? c0132bmM297a.f391a : null);
            this.f354h.m375b((ViewGroup) this);
            int childCount = getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt = getChildAt(i14);
                C0133bn c0133bn = (C0133bn) childAt.getLayoutParams();
                c0133bn.f401f = i14;
                if (!c0133bn.f396a && c0133bn.f398c == 0.0f && (c0132bmM298a = m298a(childAt)) != null) {
                    c0133bn.f398c = c0132bmM298a.f394d;
                    c0133bn.f400e = c0132bmM298a.f392b;
                }
            }
            m293h();
            if (hasFocus()) {
                View viewFindFocus = findFocus();
                C0132bm c0132bmM310b = viewFindFocus != null ? m310b(viewFindFocus) : null;
                if (c0132bmM310b == null || c0132bmM310b.f392b != this.f355i) {
                    for (int i15 = 0; i15 < getChildCount(); i15++) {
                        View childAt2 = getChildAt(i15);
                        C0132bm c0132bmM298a2 = m298a(childAt2);
                        if (c0132bmM298a2 != null && c0132bmM298a2.f392b == this.f355i && childAt2.requestFocus(i2)) {
                            return;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    protected void m302a(int i, float f, int i2) {
        int measuredWidth;
        int i3;
        int i4;
        if (this.f340V > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width = getWidth();
            int childCount = getChildCount();
            int i5 = 0;
            while (i5 < childCount) {
                View childAt = getChildAt(i5);
                C0133bn c0133bn = (C0133bn) childAt.getLayoutParams();
                if (c0133bn.f396a) {
                    switch (c0133bn.f397b & 7) {
                        case 1:
                            measuredWidth = Math.max((width - childAt.getMeasuredWidth()) / 2, paddingLeft);
                            int i6 = paddingRight;
                            i3 = paddingLeft;
                            i4 = i6;
                            break;
                        case 2:
                        case 4:
                        default:
                            measuredWidth = paddingLeft;
                            int i7 = paddingRight;
                            i3 = paddingLeft;
                            i4 = i7;
                            break;
                        case 3:
                            int width2 = childAt.getWidth() + paddingLeft;
                            int i8 = paddingLeft;
                            i4 = paddingRight;
                            i3 = width2;
                            measuredWidth = i8;
                            break;
                        case 5:
                            measuredWidth = (width - paddingRight) - childAt.getMeasuredWidth();
                            int measuredWidth2 = paddingRight + childAt.getMeasuredWidth();
                            i3 = paddingLeft;
                            i4 = measuredWidth2;
                            break;
                    }
                    int left = (measuredWidth + scrollX) - childAt.getLeft();
                    if (left != 0) {
                        childAt.offsetLeftAndRight(left);
                    }
                } else {
                    int i9 = paddingRight;
                    i3 = paddingLeft;
                    i4 = i9;
                }
                i5++;
                int i10 = i4;
                paddingLeft = i3;
                paddingRight = i10;
            }
        }
        if (this.f341W != null) {
            this.f341W.mo317a(i, f, i2);
        }
        if (this.f342Z != null) {
            this.f342Z.mo317a(i, f, i2);
        }
        if (this.f344ab != null) {
            int scrollX2 = getScrollX();
            int childCount2 = getChildCount();
            for (int i11 = 0; i11 < childCount2; i11++) {
                View childAt2 = getChildAt(i11);
                if (!((C0133bn) childAt2.getLayoutParams()).f396a) {
                    this.f344ab.m438a(childAt2, (childAt2.getLeft() - scrollX2) / getClientWidth());
                }
            }
        }
        this.f339U = true;
    }

    /* JADX INFO: renamed from: a */
    void m303a(int i, int i2, int i3) {
        int iAbs;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int i4 = i - scrollX;
        int i5 = i2 - scrollY;
        if (i4 == 0 && i5 == 0) {
            m285a(false);
            m312c();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i6 = clientWidth / 2;
        float fM296a = (i6 * m296a(Math.min(1.0f, (Math.abs(i4) * 1.0f) / clientWidth))) + i6;
        int iAbs2 = Math.abs(i3);
        if (iAbs2 > 0) {
            iAbs = Math.round(1000.0f * Math.abs(fM296a / iAbs2)) * 4;
        } else {
            iAbs = (int) (((Math.abs(i4) / ((clientWidth * this.f354h.m370b(this.f355i)) + this.f361o)) + 1.0f) * 100.0f);
        }
        this.f359m.startScroll(scrollX, scrollY, i4, i5, Math.min(iAbs, 600));
        C0109aq.m394b(this);
    }

    /* JADX INFO: renamed from: a */
    public void m304a(int i, boolean z) {
        this.f371y = false;
        m305a(i, z, false);
    }

    /* JADX INFO: renamed from: a */
    void m305a(int i, boolean z, boolean z2) {
        m306a(i, z, z2, 0);
    }

    /* JADX INFO: renamed from: a */
    void m306a(int i, boolean z, boolean z2, int i2) {
        if (this.f354h == null || this.f354h.mo358a() <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (!z2 && this.f355i == i && this.f351e.size() != 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i < 0) {
            i = 0;
        } else if (i >= this.f354h.mo358a()) {
            i = this.f354h.mo358a() - 1;
        }
        int i3 = this.f372z;
        if (i > this.f355i + i3 || i < this.f355i - i3) {
            for (int i4 = 0; i4 < this.f351e.size(); i4++) {
                ((C0132bm) this.f351e.get(i4)).f393c = true;
            }
        }
        boolean z3 = this.f355i != i;
        if (!this.f337S) {
            m301a(i);
            m281a(i, z, i2, z3);
            return;
        }
        this.f355i = i;
        if (z3 && this.f341W != null) {
            this.f341W.mo316a(i);
        }
        if (z3 && this.f342Z != null) {
            this.f342Z.mo316a(i);
        }
        requestLayout();
    }

    /* JADX INFO: renamed from: a */
    public boolean m307a(KeyEvent keyEvent) {
        if (keyEvent.getAction() != 0) {
            return false;
        }
        switch (keyEvent.getKeyCode()) {
            case 21:
                return m313c(17);
            case Util.BEGIN_TIME /* 22 */:
                return m313c(66);
            case 61:
                if (Build.VERSION.SDK_INT < 11) {
                    return false;
                }
                if (C0158s.m475a(keyEvent)) {
                    return m313c(2);
                }
                if (C0158s.m476a(keyEvent, 1)) {
                    return m313c(1);
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: a */
    protected boolean m308a(View view, boolean z, int i, int i2, int i3) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (i2 + scrollX >= childAt.getLeft() && i2 + scrollX < childAt.getRight() && i3 + scrollY >= childAt.getTop() && i3 + scrollY < childAt.getBottom() && m308a(childAt, true, i, (i2 + scrollX) - childAt.getLeft(), (i3 + scrollY) - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && C0109aq.m393a(view, -i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i, int i2) {
        C0132bm c0132bmM298a;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (c0132bmM298a = m298a(childAt)) != null && c0132bmM298a.f392b == this.f355i) {
                    childAt.addFocusables(arrayList, i, i2);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if (((i2 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) || arrayList == null) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList arrayList) {
        C0132bm c0132bmM298a;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (c0132bmM298a = m298a(childAt)) != null && c0132bmM298a.f392b == this.f355i) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        ViewGroup.LayoutParams layoutParamsGenerateLayoutParams = !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : layoutParams;
        C0133bn c0133bn = (C0133bn) layoutParamsGenerateLayoutParams;
        c0133bn.f396a |= view instanceof InterfaceC0131bl;
        if (!this.f369w) {
            super.addView(view, i, layoutParamsGenerateLayoutParams);
        } else {
            if (c0133bn != null && c0133bn.f396a) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            c0133bn.f399d = true;
            addViewInLayout(view, i, layoutParamsGenerateLayoutParams);
        }
    }

    /* JADX INFO: renamed from: b */
    C0132bm m309b(int i) {
        int i2 = 0;
        while (true) {
            int i3 = i2;
            if (i3 >= this.f351e.size()) {
                return null;
            }
            C0132bm c0132bm = (C0132bm) this.f351e.get(i3);
            if (c0132bm.f392b == i) {
                return c0132bm;
            }
            i2 = i3 + 1;
        }
    }

    /* JADX INFO: renamed from: b */
    C0132bm m310b(View view) {
        while (true) {
            Object parent = view.getParent();
            if (parent == this) {
                return m298a(view);
            }
            if (parent == null || !(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
    }

    /* JADX INFO: renamed from: b */
    void m311b() {
        int i;
        boolean z;
        int iMax;
        boolean z2;
        int iMo358a = this.f354h.mo358a();
        this.f350b = iMo358a;
        boolean z3 = this.f351e.size() < (this.f372z * 2) + 1 && this.f351e.size() < iMo358a;
        boolean z4 = false;
        int i2 = this.f355i;
        boolean z5 = z3;
        int i3 = 0;
        while (i3 < this.f351e.size()) {
            C0132bm c0132bm = (C0132bm) this.f351e.get(i3);
            int iMo359a = this.f354h.mo359a(c0132bm.f391a);
            if (iMo359a == -1) {
                i = i3;
                z = z4;
                iMax = i2;
                z2 = z5;
            } else if (iMo359a == -2) {
                this.f351e.remove(i3);
                int i4 = i3 - 1;
                if (!z4) {
                    this.f354h.m367a((ViewGroup) this);
                    z4 = true;
                }
                this.f354h.mo368a((ViewGroup) this, c0132bm.f392b, c0132bm.f391a);
                if (this.f355i == c0132bm.f392b) {
                    i = i4;
                    z = z4;
                    iMax = Math.max(0, Math.min(this.f355i, iMo358a - 1));
                    z2 = true;
                } else {
                    i = i4;
                    z = z4;
                    iMax = i2;
                    z2 = true;
                }
            } else if (c0132bm.f392b != iMo359a) {
                if (c0132bm.f392b == this.f355i) {
                    i2 = iMo359a;
                }
                c0132bm.f392b = iMo359a;
                i = i3;
                z = z4;
                iMax = i2;
                z2 = true;
            } else {
                i = i3;
                z = z4;
                iMax = i2;
                z2 = z5;
            }
            z5 = z2;
            i2 = iMax;
            z4 = z;
            i3 = i + 1;
        }
        if (z4) {
            this.f354h.m375b((ViewGroup) this);
        }
        Collections.sort(this.f351e, f317c);
        if (z5) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                C0133bn c0133bn = (C0133bn) getChildAt(i5).getLayoutParams();
                if (!c0133bn.f396a) {
                    c0133bn.f398c = 0.0f;
                }
            }
            m305a(i2, false, true);
            requestLayout();
        }
    }

    /* JADX INFO: renamed from: c */
    void m312c() {
        m301a(this.f355i);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00db  */
    /* JADX WARN: Code duplicated, block: B:44:0x00de  */
    /* JADX INFO: renamed from: c */
    public boolean m313c(int i) {
        View view;
        boolean z;
        boolean zM314d;
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            view = null;
        } else if (viewFindFocus != null) {
            ViewParent parent = viewFindFocus.getParent();
            while (true) {
                if (!(parent instanceof ViewGroup)) {
                    z = false;
                    break;
                }
                if (parent == this) {
                    z = true;
                    break;
                }
                parent = parent.getParent();
            }
            if (z) {
                view = viewFindFocus;
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append(viewFindFocus.getClass().getSimpleName());
                for (ViewParent parent2 = viewFindFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                    sb.append(" => ").append(parent2.getClass().getSimpleName());
                }
                Log.e("ViewPager", "arrowScroll tried to find focus based on non-child current focused view " + sb.toString());
                view = null;
            }
        } else {
            view = viewFindFocus;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, view, i);
        if (viewFindNextFocus == null || viewFindNextFocus == view) {
            if (i == 17 || i == 1) {
                zM314d = m314d();
            } else if (i == 66 || i == 2) {
                zM314d = m315e();
            } else {
                zM314d = false;
            }
        } else if (i == 17) {
            zM314d = (view == null || m278a(this.f353g, viewFindNextFocus).left < m278a(this.f353g, view).left) ? viewFindNextFocus.requestFocus() : m314d();
        } else if (i == 66) {
            zM314d = (view == null || m278a(this.f353g, viewFindNextFocus).left > m278a(this.f353g, view).left) ? viewFindNextFocus.requestFocus() : m315e();
        } else {
            zM314d = false;
        }
        if (zM314d) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i));
        }
        return zM314d;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0133bn) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f359m.isFinished() || !this.f359m.computeScrollOffset()) {
            m285a(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f359m.getCurrX();
        int currY = this.f359m.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!m290d(currX)) {
                this.f359m.abortAnimation();
                scrollTo(0, currY);
            }
        }
        C0109aq.m394b(this);
    }

    /* JADX INFO: renamed from: d */
    boolean m314d() {
        if (this.f355i <= 0) {
            return false;
        }
        m304a(this.f355i - 1, true);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || m307a(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C0132bm c0132bmM298a;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (c0132bmM298a = m298a(childAt)) != null && c0132bmM298a.f392b == this.f355i && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        boolean zM610a = false;
        int iM387a = C0109aq.m387a(this);
        if (iM387a == 0 || (iM387a == 1 && this.f354h != null && this.f354h.mo358a() > 1)) {
            if (!this.f335Q.m608a()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.f365s * width);
                this.f335Q.m607a(height, width);
                zM610a = false | this.f335Q.m610a(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.f336R.m608a()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.f366t + 1.0f)) * width2);
                this.f336R.m607a(height2, width2);
                zM610a |= this.f336R.m610a(canvas);
                canvas.restoreToCount(iSave2);
            }
        } else {
            this.f335Q.m611b();
            this.f336R.m611b();
        }
        if (zM610a) {
            C0109aq.m394b(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f362p;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    /* JADX INFO: renamed from: e */
    boolean m315e() {
        if (this.f354h == null || this.f355i >= this.f354h.mo358a() - 1) {
            return false;
        }
        m304a(this.f355i + 1, true);
        return true;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0133bn();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0133bn(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public AbstractC0097ae getAdapter() {
        return this.f354h;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        if (this.f346ad == 2) {
            i2 = (i - 1) - i2;
        }
        return ((C0133bn) ((View) this.f347ae.get(i2)).getLayoutParams()).f401f;
    }

    public int getCurrentItem() {
        return this.f355i;
    }

    public int getOffscreenPageLimit() {
        return this.f372z;
    }

    public int getPageMargin() {
        return this.f361o;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f337S = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f348ag);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.f361o <= 0 || this.f362p == null || this.f351e.size() <= 0 || this.f354h == null) {
            return;
        }
        int scrollX = getScrollX();
        int width = getWidth();
        float f2 = this.f361o / width;
        C0132bm c0132bm = (C0132bm) this.f351e.get(0);
        float f3 = c0132bm.f395e;
        int size = this.f351e.size();
        int i = c0132bm.f392b;
        int i2 = ((C0132bm) this.f351e.get(size - 1)).f392b;
        int i3 = 0;
        for (int i4 = i; i4 < i2; i4++) {
            while (i4 > c0132bm.f392b && i3 < size) {
                i3++;
                c0132bm = (C0132bm) this.f351e.get(i3);
            }
            if (i4 == c0132bm.f392b) {
                f = (c0132bm.f395e + c0132bm.f394d) * width;
                f3 = c0132bm.f395e + c0132bm.f394d + f2;
            } else {
                float fM370b = this.f354h.m370b(i4);
                f = (f3 + fM370b) * width;
                f3 += fM370b + f2;
            }
            if (this.f361o + f > scrollX) {
                this.f362p.setBounds((int) f, this.f363q, (int) (this.f361o + f + 0.5f), this.f364r);
                this.f362p.draw(canvas);
            }
            if (f > scrollX + width) {
                return;
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & Util.MASK_8BIT;
        if (action == 3 || action == 1) {
            this.f319A = false;
            this.f320B = false;
            this.f328J = -1;
            if (this.f329K == null) {
                return false;
            }
            this.f329K.recycle();
            this.f329K = null;
            return false;
        }
        if (action != 0) {
            if (this.f319A) {
                return true;
            }
            if (this.f320B) {
                return false;
            }
        }
        switch (action) {
            case 0:
                float x = motionEvent.getX();
                this.f326H = x;
                this.f324F = x;
                float y = motionEvent.getY();
                this.f327I = y;
                this.f325G = y;
                this.f328J = C0165z.m490b(motionEvent, 0);
                this.f320B = false;
                this.f359m.computeScrollOffset();
                if (this.f349ah == 2 && Math.abs(this.f359m.getFinalX() - this.f359m.getCurrX()) > this.f333O) {
                    this.f359m.abortAnimation();
                    this.f371y = false;
                    m312c();
                    this.f319A = true;
                    setScrollState(1);
                } else {
                    m285a(false);
                    this.f319A = false;
                }
                break;
            case 2:
                int i = this.f328J;
                if (i != -1) {
                    int iM488a = C0165z.m488a(motionEvent, i);
                    float fM491c = C0165z.m491c(motionEvent, iM488a);
                    float f = fM491c - this.f324F;
                    float fAbs = Math.abs(f);
                    float fM493d = C0165z.m493d(motionEvent, iM488a);
                    float fAbs2 = Math.abs(fM493d - this.f327I);
                    if (f != 0.0f && !m286a(this.f324F, f) && m308a(this, false, (int) f, (int) fM491c, (int) fM493d)) {
                        this.f324F = fM491c;
                        this.f325G = fM493d;
                        this.f320B = true;
                        return false;
                    }
                    if (fAbs > this.f323E && 0.5f * fAbs > fAbs2) {
                        this.f319A = true;
                        setScrollState(1);
                        this.f324F = f > 0.0f ? this.f326H + this.f323E : this.f326H - this.f323E;
                        this.f325G = fM493d;
                        setScrollingCacheEnabled(true);
                    } else if (fAbs2 > this.f323E) {
                        this.f320B = true;
                    }
                    if (this.f319A && m289b(fM491c)) {
                        C0109aq.m394b(this);
                    }
                }
                break;
            case 6:
                m284a(motionEvent);
                break;
        }
        if (this.f329K == null) {
            this.f329K = VelocityTracker.obtain();
        }
        this.f329K.addMovement(motionEvent);
        return this.f319A;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0141  */
    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        C0132bm c0132bmM298a;
        int i5;
        int i6;
        int iMax;
        int measuredHeight;
        int i7;
        int i8;
        int childCount = getChildCount();
        int i9 = i3 - i;
        int i10 = i4 - i2;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i11 = 0;
        int i12 = 0;
        while (i12 < childCount) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                C0133bn c0133bn = (C0133bn) childAt.getLayoutParams();
                if (c0133bn.f396a) {
                    int i13 = c0133bn.f397b & 7;
                    int i14 = c0133bn.f397b & 112;
                    switch (i13) {
                        case 1:
                            iMax = Math.max((i9 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                            break;
                        case 2:
                        case 4:
                        default:
                            iMax = paddingLeft;
                            break;
                        case 3:
                            iMax = paddingLeft;
                            paddingLeft = childAt.getMeasuredWidth() + paddingLeft;
                            break;
                        case 5:
                            int measuredWidth = (i9 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                            iMax = measuredWidth;
                            break;
                    }
                    switch (i14) {
                        case BackwardSupportUtil.ANDROID_API_LEVEL_16 /* 16 */:
                            measuredHeight = Math.max((i10 - childAt.getMeasuredHeight()) / 2, paddingTop);
                            int i15 = paddingBottom;
                            i7 = paddingTop;
                            i8 = i15;
                            break;
                        case 48:
                            int measuredHeight2 = childAt.getMeasuredHeight() + paddingTop;
                            int i16 = paddingTop;
                            i8 = paddingBottom;
                            i7 = measuredHeight2;
                            measuredHeight = i16;
                            break;
                        case 80:
                            measuredHeight = (i10 - paddingBottom) - childAt.getMeasuredHeight();
                            int measuredHeight3 = paddingBottom + childAt.getMeasuredHeight();
                            i7 = paddingTop;
                            i8 = measuredHeight3;
                            break;
                        default:
                            measuredHeight = paddingTop;
                            int i17 = paddingBottom;
                            i7 = paddingTop;
                            i8 = i17;
                            break;
                    }
                    int i18 = iMax + scrollX;
                    childAt.layout(i18, measuredHeight, childAt.getMeasuredWidth() + i18, childAt.getMeasuredHeight() + measuredHeight);
                    i5 = i11 + 1;
                    i6 = i7;
                    paddingBottom = i8;
                } else {
                    i5 = i11;
                    i6 = paddingTop;
                }
            } else {
                i5 = i11;
                i6 = paddingTop;
            }
            i12++;
            paddingLeft = paddingLeft;
            paddingRight = paddingRight;
            paddingTop = i6;
            i11 = i5;
        }
        int i19 = (i9 - paddingLeft) - paddingRight;
        for (int i20 = 0; i20 < childCount; i20++) {
            View childAt2 = getChildAt(i20);
            if (childAt2.getVisibility() != 8) {
                C0133bn c0133bn2 = (C0133bn) childAt2.getLayoutParams();
                if (!c0133bn2.f396a && (c0132bmM298a = m298a(childAt2)) != null) {
                    int i21 = ((int) (c0132bmM298a.f395e * i19)) + paddingLeft;
                    if (c0133bn2.f399d) {
                        c0133bn2.f399d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (c0133bn2.f398c * i19), 1073741824), View.MeasureSpec.makeMeasureSpec((i10 - paddingTop) - paddingBottom, 1073741824));
                    }
                    childAt2.layout(i21, paddingTop, childAt2.getMeasuredWidth() + i21, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.f363q = paddingTop;
        this.f364r = i10 - paddingBottom;
        this.f340V = i11;
        if (this.f337S) {
            m281a(this.f355i, false, 0, false);
        }
        this.f337S = false;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x010a A[PHI: r1
  0x010a: PHI (r1v18 int) = (r1v17 int), (r1v20 int) binds: [B:28:0x0088, B:30:0x008f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        C0133bn c0133bn;
        C0133bn c0133bn2;
        int i3;
        int i4;
        int i5;
        setMeasuredDimension(getDefaultSize(0, i), getDefaultSize(0, i2));
        int measuredWidth = getMeasuredWidth();
        this.f322D = Math.min(measuredWidth / 10, this.f321C);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8 && (c0133bn2 = (C0133bn) childAt.getLayoutParams()) != null && c0133bn2.f396a) {
                int i7 = c0133bn2.f397b & 7;
                int i8 = c0133bn2.f397b & 112;
                int i9 = Integer.MIN_VALUE;
                int i10 = Integer.MIN_VALUE;
                boolean z = i8 == 48 || i8 == 80;
                boolean z2 = i7 == 3 || i7 == 5;
                if (z) {
                    i9 = 1073741824;
                } else if (z2) {
                    i10 = 1073741824;
                }
                if (c0133bn2.width != -2) {
                    i3 = 1073741824;
                    i4 = c0133bn2.width != -1 ? c0133bn2.width : paddingLeft;
                } else {
                    i3 = i9;
                    i4 = paddingLeft;
                }
                if (c0133bn2.height != -2) {
                    i10 = 1073741824;
                    if (c0133bn2.height != -1) {
                        i5 = c0133bn2.height;
                    } else {
                        i5 = measuredHeight;
                    }
                } else {
                    i5 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i4, i3), View.MeasureSpec.makeMeasureSpec(i5, i10));
                if (z) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z2) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
        }
        this.f367u = View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.f368v = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.f369w = true;
        m312c();
        this.f369w = false;
        int childCount2 = getChildCount();
        for (int i11 = 0; i11 < childCount2; i11++) {
            View childAt2 = getChildAt(i11);
            if (childAt2.getVisibility() != 8 && ((c0133bn = (C0133bn) childAt2.getLayoutParams()) == null || !c0133bn.f396a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (c0133bn.f398c * paddingLeft), 1073741824), this.f368v);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        C0132bm c0132bmM298a;
        int i3 = -1;
        int childCount = getChildCount();
        if ((i & 2) != 0) {
            i3 = 1;
            i2 = 0;
        } else {
            i2 = childCount - 1;
            childCount = -1;
        }
        while (i2 != childCount) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (c0132bmM298a = m298a(childAt)) != null && c0132bmM298a.f392b == this.f355i && childAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i3;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0139bt)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0139bt c0139bt = (C0139bt) parcelable;
        super.onRestoreInstanceState(c0139bt.getSuperState());
        if (this.f354h != null) {
            this.f354h.m364a(c0139bt.f405b, c0139bt.f406c);
            m305a(c0139bt.f404a, false, true);
        } else {
            this.f356j = c0139bt.f404a;
            this.f357k = c0139bt.f405b;
            this.f358l = c0139bt.f406c;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C0139bt c0139bt = new C0139bt(super.onSaveInstanceState());
        c0139bt.f404a = this.f355i;
        if (this.f354h != null) {
            c0139bt.f405b = this.f354h.m371b();
        }
        return c0139bt;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            m280a(i, i3, this.f361o, this.f361o);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zM612c = false;
        if (this.f334P) {
            return true;
        }
        if (motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) {
            return false;
        }
        if (this.f354h == null || this.f354h.mo358a() == 0) {
            return false;
        }
        if (this.f329K == null) {
            this.f329K = VelocityTracker.obtain();
        }
        this.f329K.addMovement(motionEvent);
        switch (motionEvent.getAction() & Util.MASK_8BIT) {
            case 0:
                this.f359m.abortAnimation();
                this.f371y = false;
                m312c();
                this.f319A = true;
                setScrollState(1);
                float x = motionEvent.getX();
                this.f326H = x;
                this.f324F = x;
                float y = motionEvent.getY();
                this.f327I = y;
                this.f325G = y;
                this.f328J = C0165z.m490b(motionEvent, 0);
                break;
            case 1:
                if (this.f319A) {
                    VelocityTracker velocityTracker = this.f329K;
                    velocityTracker.computeCurrentVelocity(1000, this.f331M);
                    int iM381a = (int) C0104al.m381a(velocityTracker, this.f328J);
                    this.f371y = true;
                    int clientWidth = getClientWidth();
                    int scrollX = getScrollX();
                    C0132bm c0132bmM294i = m294i();
                    m306a(m277a(c0132bmM294i.f392b, ((scrollX / clientWidth) - c0132bmM294i.f395e) / c0132bmM294i.f394d, iM381a, (int) (C0165z.m491c(motionEvent, C0165z.m488a(motionEvent, this.f328J)) - this.f326H)), true, true, iM381a);
                    this.f328J = -1;
                    m295j();
                    zM612c = this.f336R.m612c() | this.f335Q.m612c();
                }
                break;
            case 2:
                if (!this.f319A) {
                    int iM488a = C0165z.m488a(motionEvent, this.f328J);
                    float fM491c = C0165z.m491c(motionEvent, iM488a);
                    float fAbs = Math.abs(fM491c - this.f324F);
                    float fM493d = C0165z.m493d(motionEvent, iM488a);
                    float fAbs2 = Math.abs(fM493d - this.f325G);
                    if (fAbs > this.f323E && fAbs > fAbs2) {
                        this.f319A = true;
                        this.f324F = fM491c - this.f326H > 0.0f ? this.f326H + this.f323E : this.f326H - this.f323E;
                        this.f325G = fM493d;
                        setScrollState(1);
                        setScrollingCacheEnabled(true);
                    }
                }
                if (this.f319A) {
                    zM612c = false | m289b(C0165z.m491c(motionEvent, C0165z.m488a(motionEvent, this.f328J)));
                }
                break;
            case 3:
                if (this.f319A) {
                    m281a(this.f355i, true, 0, false);
                    this.f328J = -1;
                    m295j();
                    zM612c = this.f336R.m612c() | this.f335Q.m612c();
                }
                break;
            case 5:
                int iM489b = C0165z.m489b(motionEvent);
                this.f324F = C0165z.m491c(motionEvent, iM489b);
                this.f328J = C0165z.m490b(motionEvent, iM489b);
                break;
            case 6:
                m284a(motionEvent);
                this.f324F = C0165z.m491c(motionEvent, C0165z.m488a(motionEvent, this.f328J));
                break;
        }
        if (zM612c) {
            C0109aq.m394b(this);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.f369w) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(AbstractC0097ae abstractC0097ae) {
        if (this.f354h != null) {
            this.f354h.m372b(this.f360n);
            this.f354h.m367a((ViewGroup) this);
            for (int i = 0; i < this.f351e.size(); i++) {
                C0132bm c0132bm = (C0132bm) this.f351e.get(i);
                this.f354h.mo368a((ViewGroup) this, c0132bm.f392b, c0132bm.f391a);
            }
            this.f354h.m375b((ViewGroup) this);
            this.f351e.clear();
            m292g();
            this.f355i = 0;
            scrollTo(0, 0);
        }
        AbstractC0097ae abstractC0097ae2 = this.f354h;
        this.f354h = abstractC0097ae;
        this.f350b = 0;
        if (this.f354h != null) {
            if (this.f360n == null) {
                this.f360n = new C0138bs(this, null);
            }
            this.f354h.m363a((DataSetObserver) this.f360n);
            this.f371y = false;
            boolean z = this.f337S;
            this.f337S = true;
            this.f350b = this.f354h.mo358a();
            if (this.f356j >= 0) {
                this.f354h.m364a(this.f357k, this.f358l);
                m305a(this.f356j, false, true);
                this.f356j = -1;
                this.f357k = null;
                this.f358l = null;
            } else if (z) {
                requestLayout();
            } else {
                m312c();
            }
        }
        if (this.f343aa == null || abstractC0097ae2 == abstractC0097ae) {
            return;
        }
        this.f343aa.mo378a(abstractC0097ae2, abstractC0097ae);
    }

    void setChildrenDrawingOrderEnabledCompat(boolean z) {
        if (Build.VERSION.SDK_INT >= 7) {
            if (this.f345ac == null) {
                try {
                    this.f345ac = ViewGroup.class.getDeclaredMethod("setChildrenDrawingOrderEnabled", Boolean.TYPE);
                } catch (NoSuchMethodException e) {
                    Log.e("ViewPager", "Can't find setChildrenDrawingOrderEnabled", e);
                }
            }
            try {
                this.f345ac.invoke(this, Boolean.valueOf(z));
            } catch (Exception e2) {
                Log.e("ViewPager", "Error changing children drawing order", e2);
            }
        }
    }

    public void setCurrentItem(int i) {
        this.f371y = false;
        m305a(i, !this.f337S, false);
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i + " too small; defaulting to 1");
            i = 1;
        }
        if (i != this.f372z) {
            this.f372z = i;
            m312c();
        }
    }

    void setOnAdapterChangeListener(InterfaceC0135bp interfaceC0135bp) {
        this.f343aa = interfaceC0135bp;
    }

    public void setOnPageChangeListener(InterfaceC0136bq interfaceC0136bq) {
        this.f341W = interfaceC0136bq;
    }

    public void setPageMargin(int i) {
        int i2 = this.f361o;
        this.f361o = i;
        int width = getWidth();
        m280a(width, width, i, i2);
        requestLayout();
    }

    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(getContext().getResources().getDrawable(i));
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.f362p = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f362p;
    }
}
