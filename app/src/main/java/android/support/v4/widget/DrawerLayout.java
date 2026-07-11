package android.support.v4.widget;
import android.content.Context;

import android.R;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.support.v4.view.C0109aq;
import android.support.v4.view.C0153n;
import android.support.v4.view.C0158s;
import android.support.v4.view.C0165z;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.p037mm.sdk.platformtools.BackwardSupportUtil;
import com.tencent.p037mm.sdk.platformtools.Util;

/* JADX INFO: loaded from: classes.dex */
public class DrawerLayout extends ViewGroup {
    public DrawerLayout(Context context) { super(context); }
    public DrawerLayout(Context context, AttributeSet attrs) { super(context, attrs); }


    /* JADX INFO: renamed from: a */
    static final int[] f425a = new int[]{android.R.attr.layout_gravity};

    /* JADX INFO: renamed from: b */
    private int f426b;

    /* JADX INFO: renamed from: c */
    private int f427c;

    /* JADX INFO: renamed from: d */
    private float f428d;

    /* JADX INFO: renamed from: e */
    private Paint f429e;

    /* JADX INFO: renamed from: f */
    private  C0172af f430f;

    /* JADX INFO: renamed from: g */
    private  C0172af f431g;

    /* JADX INFO: renamed from: h */
    private  C0181h f432h;

    /* JADX INFO: renamed from: i */
    private  C0181h f433i;

    /* JADX INFO: renamed from: j */
    private int f434j;

    /* JADX INFO: renamed from: k */
    private boolean f435k;

    /* JADX INFO: renamed from: l */
    private boolean f436l;

    /* JADX INFO: renamed from: m */
    private int f437m;

    /* JADX INFO: renamed from: n */
    private int f438n;

    /* JADX INFO: renamed from: o */
    private boolean f439o;

    /* JADX INFO: renamed from: p */
    private boolean f440p;

    /* JADX INFO: renamed from: q */
    private InterfaceC0177d f441q;

    /* JADX INFO: renamed from: r */
    private float f442r;

    /* JADX INFO: renamed from: s */
    private float f443s;

    /* JADX INFO: renamed from: t */
    private Drawable f444t;

    /* JADX INFO: renamed from: u */
    private Drawable f445u;

    public abstract class SimpleDrawerListener implements InterfaceC0177d {
    }

    /* JADX INFO: renamed from: b */
    static String m503b(int i) {
        if ((i & 3) == 3) {
            return "LEFT";
        }
        return (i & 5) == 5 ? "RIGHT" : Integer.toHexString(i);
    }

    /* JADX INFO: renamed from: d */
    private boolean m505d() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (((C0178e) getChildAt(i).getLayoutParams()).f504c) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    private boolean m506e() {
        return m507f() != null;
    }

    /* JADX INFO: renamed from: f */
    private View m507f() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (m524g(childAt) && m527j(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    private static boolean m508k(View view) {
        Drawable background = view.getBackground();
        return background != null && background.getOpacity() == -1;
    }

    /* JADX INFO: renamed from: a */
    public int m509a(View view) {
        int iM522e = m522e(view);
        if (iM522e == 3) {
            return this.f437m;
        }
        if (iM522e == 5) {
            return this.f438n;
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    View m510a() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (((C0178e) childAt.getLayoutParams()).f505d) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    View m511a(int i) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if ((m522e(childAt) & 7) == (i & 7)) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m512a(int i, int i2) {
        int iM472a = C0153n.m472a(i2, C0109aq.m398e(this));
        if (iM472a == 3) {
            this.f437m = i;
        } else if (iM472a == 5) {
            this.f438n = i;
        }
        if (i != 0) {
            (iM472a == 3 ? this.f430f : this.f431g).m588e();
        }
        switch (i) {
            case 1:
                View viewM511a = m511a(iM472a);
                if (viewM511a != null) {
                    m526i(viewM511a);
                }
                break;
            case 2:
                View viewM511a2 = m511a(iM472a);
                if (viewM511a2 != null) {
                    m525h(viewM511a2);
                }
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    void m513a(int i, int i2, View view) {
        int i3 = 1;
        int iM568a = this.f430f.m568a();
        int iM568a2 = this.f431g.m568a();
        if (iM568a != 1 && iM568a2 != 1) {
            i3 = (iM568a == 2 || iM568a2 == 2) ? 2 : 0;
        }
        if (view != null && i2 == 0) {
            C0178e c0178e = (C0178e) view.getLayoutParams();
            if (c0178e.f503b == 0.0f) {
                m518b(view);
            } else if (c0178e.f503b == 1.0f) {
                m520c(view);
            }
        }
        if (i3 != this.f434j) {
            this.f434j = i3;
            if (this.f441q != null) {
                this.f441q.mo11a(i3);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    void m514a(View view, float f) {
        if (this.f441q != null) {
            this.f441q.mo13a(view, f);
        }
    }

    /* JADX INFO: renamed from: a */
    void m515a(boolean z) {
        int childCount = getChildCount();
        boolean zM573a = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            C0178e c0178e = (C0178e) childAt.getLayoutParams();
            if (m524g(childAt) && (!z || c0178e.f504c)) {
                zM573a = m516a(childAt, 3) ? zM573a | this.f430f.m573a(childAt, -childAt.getWidth(), childAt.getTop()) : zM573a | this.f431g.m573a(childAt, getWidth(), childAt.getTop());
                c0178e.f504c = false;
            }
        }
        this.f432h.m606a();
        this.f433i.m606a();
        if (zM573a) {
            invalidate();
        }
    }

    /* JADX INFO: renamed from: a */
    boolean m516a(View view, int i) {
        return (m522e(view) & i) == i;
    }

    /* JADX INFO: renamed from: b */
    public void m517b() {
        m515a(false);
    }

    /* JADX INFO: renamed from: b */
    void m518b(View view) {
        C0178e c0178e = (C0178e) view.getLayoutParams();
        if (c0178e.f505d) {
            c0178e.f505d = false;
            if (this.f441q != null) {
                this.f441q.mo14b(view);
            }
            sendAccessibilityEvent(32);
        }
    }

    /* JADX INFO: renamed from: b */
    void m519b(View view, float f) {
        C0178e c0178e = (C0178e) view.getLayoutParams();
        if (f == c0178e.f503b) {
            return;
        }
        c0178e.f503b = f;
        m514a(view, f);
    }

    /* JADX INFO: renamed from: c */
    void m520c(View view) {
        C0178e c0178e = (C0178e) view.getLayoutParams();
        if (c0178e.f505d) {
            return;
        }
        c0178e.f505d = true;
        if (this.f441q != null) {
            this.f441q.mo12a(view);
        }
        view.sendAccessibilityEvent(32);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0178e) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i = 0; i < childCount; i++) {
            fMax = Math.max(fMax, ((C0178e) getChildAt(i).getLayoutParams()).f503b);
        }
        this.f428d = fMax;
        if (this.f430f.m574a(true) || this.f431g.m574a(true)) {
            C0109aq.m394b(this);
        }
    }

    /* JADX INFO: renamed from: d */
    float m521d(View view) {
        return ((C0178e) view.getLayoutParams()).f503b;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0055  */
    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        int left;
        int height = getHeight();
        boolean zM523f = m523f(view);
        int i = 0;
        int width = getWidth();
        int iSave = canvas.save();
        if (zM523f) {
            int childCount = getChildCount();
            int i2 = 0;
            while (i2 < childCount) {
                View childAt = getChildAt(i2);
                if (childAt == view || childAt.getVisibility() != 0 || !m508k(childAt) || !m524g(childAt)) {
                    left = width;
                } else if (childAt.getHeight() < height) {
                    left = width;
                } else if (m516a(childAt, 3)) {
                    int right = childAt.getRight();
                    if (right <= i) {
                        right = i;
                    }
                    i = right;
                    left = width;
                } else {
                    left = childAt.getLeft();
                    if (left >= width) {
                        left = width;
                    }
                }
                i2++;
                width = left;
            }
            canvas.clipRect(i, 0, width, getHeight());
        }
        int i3 = width;
        boolean zDrawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(iSave);
        if (this.f428d > 0.0f && zM523f) {
            this.f429e.setColor((((int) (((this.f427c & (-16777216)) >>> 24) * this.f428d)) << 24) | (this.f427c & 16777215));
            canvas.drawRect(i, 0.0f, i3, getHeight(), this.f429e);
        } else if (this.f444t != null && m516a(view, 3)) {
            int intrinsicWidth = this.f444t.getIntrinsicWidth();
            int right2 = view.getRight();
            float fMax = Math.max(0.0f, Math.min(right2 / this.f430f.m575b(), 1.0f));
            this.f444t.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
            this.f444t.setAlpha((int) (255.0f * fMax));
            this.f444t.draw(canvas);
        } else if (this.f445u != null && m516a(view, 5)) {
            int intrinsicWidth2 = this.f445u.getIntrinsicWidth();
            int left2 = view.getLeft();
            float fMax2 = Math.max(0.0f, Math.min((getWidth() - left2) / this.f431g.m575b(), 1.0f));
            this.f445u.setBounds(left2 - intrinsicWidth2, view.getTop(), left2, view.getBottom());
            this.f445u.setAlpha((int) (255.0f * fMax2));
            this.f445u.draw(canvas);
        }
        return zDrawChild;
    }

    /* JADX INFO: renamed from: e */
    int m522e(View view) {
        return C0153n.m472a(((C0178e) view.getLayoutParams()).f502a, C0109aq.m398e(view));
    }

    /* JADX INFO: renamed from: f */
    boolean m523f(View view) {
        return ((C0178e) view.getLayoutParams()).f502a == 0;
    }

    /* JADX INFO: renamed from: g */
    boolean m524g(View view) {
        return (C0153n.m472a(((C0178e) view.getLayoutParams()).f502a, C0109aq.m398e(view)) & 7) != 0;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0178e(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0178e(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C0178e) {
            return new C0178e((C0178e) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0178e((ViewGroup.MarginLayoutParams) layoutParams) : new C0178e(layoutParams);
    }

    /* JADX INFO: renamed from: h */
    public void m525h(View view) {
        if (!m524g(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        if (this.f436l) {
            C0178e c0178e = (C0178e) view.getLayoutParams();
            c0178e.f503b = 1.0f;
            c0178e.f505d = true;
        } else if (m516a(view, 3)) {
            this.f430f.m573a(view, 0, view.getTop());
        } else {
            this.f431g.m573a(view, getWidth() - view.getWidth(), view.getTop());
        }
        invalidate();
    }

    /* JADX INFO: renamed from: i */
    public void m526i(View view) {
        if (!m524g(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        if (this.f436l) {
            C0178e c0178e = (C0178e) view.getLayoutParams();
            c0178e.f503b = 0.0f;
            c0178e.f505d = false;
        } else if (m516a(view, 3)) {
            this.f430f.m573a(view, -view.getWidth(), view.getTop());
        } else {
            this.f431g.m573a(view, getWidth(), view.getTop());
        }
        invalidate();
    }

    /* JADX INFO: renamed from: j */
    public boolean m527j(View view) {
        if (m524g(view)) {
            return ((C0178e) view.getLayoutParams()).f503b > 0.0f;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f436l = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f436l = true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x0016  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int iM487a = C0165z.m487a(motionEvent);
        boolean zM572a = this.f430f.m572a(motionEvent) | this.f431g.m572a(motionEvent);
        switch (iM487a) {
            case 0:
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                this.f442r = x;
                this.f443s = y;
                z = this.f428d > 0.0f && m523f(this.f430f.m587e((int) x, (int) y));
                this.f439o = false;
                this.f440p = false;
                break;
            case 1:
            case 3:
                m515a(true);
                this.f439o = false;
                this.f440p = false;
                z = false;
                break;
            case 2:
                if (!this.f430f.m582c(3)) {
                    z = false;
                } else {
                    this.f432h.m606a();
                    this.f433i.m606a();
                    z = false;
                }
                break;
            default:
                z = false;
                break;
        }
        return zM572a || z || m505d() || this.f440p;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4 || !m506e()) {
            return super.onKeyDown(i, keyEvent);
        }
        C0158s.m477b(keyEvent);
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyUp(i, keyEvent);
        }
        View viewM507f = m507f();
        if (viewM507f != null && m509a(viewM507f) == 0) {
            m517b();
        }
        return viewM507f != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f435k = true;
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                C0178e c0178e = (C0178e) childAt.getLayoutParams();
                if (m523f(childAt)) {
                    childAt.layout(c0178e.leftMargin, c0178e.topMargin, c0178e.leftMargin + childAt.getMeasuredWidth(), c0178e.topMargin + childAt.getMeasuredHeight());
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    int i6 = m516a(childAt, 3) ? (-measuredWidth) + ((int) (measuredWidth * c0178e.f503b)) : (i3 - i) - ((int) (measuredWidth * c0178e.f503b));
                    switch (c0178e.f502a & 112) {
                        case BackwardSupportUtil.ANDROID_API_LEVEL_16 /* 16 */:
                            int i7 = i4 - i2;
                            int i8 = (i7 - measuredHeight) / 2;
                            if (i8 < c0178e.topMargin) {
                                i8 = c0178e.topMargin;
                            } else if (i8 + measuredHeight > i7 - c0178e.bottomMargin) {
                                i8 = (i7 - c0178e.bottomMargin) - measuredHeight;
                            }
                            childAt.layout(i6, i8, measuredWidth + i6, measuredHeight + i8);
                            break;
                        case 80:
                            int i9 = i4 - i2;
                            childAt.layout(i6, (i9 - c0178e.bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i6, i9 - c0178e.bottomMargin);
                            break;
                        default:
                            childAt.layout(i6, c0178e.topMargin, measuredWidth + i6, measuredHeight);
                            break;
                    }
                    if (c0178e.f503b == 0.0f) {
                        childAt.setVisibility(4);
                    }
                }
            }
        }
        this.f435k = false;
        this.f436l = false;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824 || mode2 != 1073741824) {
            throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
        }
        setMeasuredDimension(size, size2);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                C0178e c0178e = (C0178e) childAt.getLayoutParams();
                if (m523f(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - c0178e.leftMargin) - c0178e.rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - c0178e.topMargin) - c0178e.bottomMargin, 1073741824));
                } else {
                    if (!m524g(childAt)) {
                        throw new IllegalStateException("Child " + childAt + " at index " + i3 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                    }
                    int iM522e = m522e(childAt) & 7;
                    if ((0 & iM522e) != 0) {
                        throw new IllegalStateException("Child drawer has absolute gravity " + m503b(iM522e) + " but this DrawerLayout already has a drawer view along that edge");
                    }
                    childAt.measure(getChildMeasureSpec(i, this.f426b + c0178e.leftMargin + c0178e.rightMargin, c0178e.width), getChildMeasureSpec(i2, c0178e.topMargin + c0178e.bottomMargin, c0178e.height));
                }
            }
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        View viewM511a;
        C0179f c0179f = (C0179f) parcelable;
        super.onRestoreInstanceState(c0179f.getSuperState());
        if (c0179f.f506a != 0 && (viewM511a = m511a(c0179f.f506a)) != null) {
            m525h(viewM511a);
        }
        m512a(c0179f.f507b, 3);
        m512a(c0179f.f508c, 5);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C0179f c0179f = new C0179f(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (m524g(childAt)) {
                C0178e c0178e = (C0178e) childAt.getLayoutParams();
                if (c0178e.f505d) {
                    c0179f.f506a = c0178e.f502a;
                    break;
                }
            }
        }
        c0179f.f507b = this.f437m;
        c0179f.f508c = this.f438n;
        return c0179f;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View viewM510a;
        this.f430f.m577b(motionEvent);
        this.f431g.m577b(motionEvent);
        switch (motionEvent.getAction() & Util.MASK_8BIT) {
            case 0:
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                this.f442r = x;
                this.f443s = y;
                this.f439o = false;
                this.f440p = false;
                return true;
            case 1:
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                View viewM587e = this.f430f.m587e((int) x2, (int) y2);
                if (viewM587e == null || !m523f(viewM587e)) {
                    z = true;
                } else {
                    float f = x2 - this.f442r;
                    float f2 = y2 - this.f443s;
                    int iM584d = this.f430f.m584d();
                    z = (f * f) + (f2 * f2) >= ((float) (iM584d * iM584d)) || (viewM510a = m510a()) == null || m509a(viewM510a) == 2;
                }
                m515a(z);
                this.f439o = false;
                return true;
            case 2:
            default:
                return true;
            case 3:
                m515a(true);
                this.f439o = false;
                this.f440p = false;
                return true;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (!this.f430f.m585d(1) && !this.f431g.m585d(2)) {
            super.requestDisallowInterceptTouchEvent(z);
        }
        this.f439o = z;
        if (z) {
            m515a(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f435k) {
            return;
        }
        super.requestLayout();
    }

    public void setDrawerListener(InterfaceC0177d interfaceC0177d) {
        this.f441q = interfaceC0177d;
    }

    public void setDrawerLockMode(int i) {
        m512a(i, 3);
        m512a(i, 5);
    }

    public void setScrimColor(int i) {
        this.f427c = i;
        invalidate();
    }
}
