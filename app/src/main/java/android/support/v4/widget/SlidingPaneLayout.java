package android.support.v4.widget;
import android.content.Context;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.support.v4.view.C0109aq;
import android.support.v4.view.C0165z;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.p037mm.sdk.platformtools.Util;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class SlidingPaneLayout extends ViewGroup {
    public SlidingPaneLayout(Context context) { super(context); }
    public SlidingPaneLayout(Context context, AttributeSet attrs) { super(context, attrs); }


    /* JADX INFO: renamed from: a */
    static final InterfaceC0168ab f455a;

    /* JADX INFO: renamed from: b */
    private int f456b;

    /* JADX INFO: renamed from: c */
    private int f457c;

    /* JADX INFO: renamed from: d */
    private Drawable f458d;

    /* JADX INFO: renamed from: e */
    private  int f459e;

    /* JADX INFO: renamed from: f */
    private boolean f460f;

    /* JADX INFO: renamed from: g */
    private View f461g;

    /* JADX INFO: renamed from: h */
    private float f462h;

    /* JADX INFO: renamed from: i */
    private float f463i;

    /* JADX INFO: renamed from: j */
    private int f464j;

    /* JADX INFO: renamed from: k */
    private boolean f465k;

    /* JADX INFO: renamed from: l */
    private int f466l;

    /* JADX INFO: renamed from: m */
    private float f467m;

    /* JADX INFO: renamed from: n */
    private float f468n;

    /* JADX INFO: renamed from: o */
    private InterfaceC0198y f469o;

    /* JADX INFO: renamed from: p */
    private  C0172af f470p;

    /* JADX INFO: renamed from: q */
    private boolean f471q;

    /* JADX INFO: renamed from: r */
    private boolean f472r;

    /* JADX INFO: renamed from: s */
    private  Rect f473s;

    /* JADX INFO: renamed from: t */
     ArrayList f474t;

    public class SimplePanelSlideListener implements InterfaceC0198y {
    }

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 17) {
            f455a = new C0171ae();
        } else if (i >= 16) {
            f455a = new C0170ad();
        } else {
            f455a = new C0169ac();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m532a(float f) {
        C0197x c0197x = (C0197x) this.f461g.getLayoutParams();
        boolean z = c0197x.f522c && c0197x.leftMargin <= 0;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != this.f461g) {
                int i2 = (int) ((1.0f - this.f463i) * this.f466l);
                this.f463i = f;
                childAt.offsetLeftAndRight(i2 - ((int) ((1.0f - f) * this.f466l)));
                if (z) {
                    m534a(childAt, 1.0f - this.f463i, this.f457c);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m534a(View view, float f, int i) {
        C0197x c0197x = (C0197x) view.getLayoutParams();
        if (f <= 0.0f || i == 0) {
            if (C0109aq.m397d(view) != 0) {
                if (c0197x.f523d != null) {
                    c0197x.f523d.setColorFilter(null);
                }
                RunnableC0196w runnableC0196w = new RunnableC0196w(this, view);
                this.f474t.add(runnableC0196w);
                C0109aq.m392a(this, runnableC0196w);
                return;
            }
            return;
        }
        int i2 = (((int) ((((-16777216) & i) >>> 24) * f)) << 24) | (16777215 & i);
        if (c0197x.f523d == null) {
            c0197x.f523d = new Paint();
        }
        c0197x.f523d.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_OVER));
        if (C0109aq.m397d(view) != 2) {
            C0109aq.m389a(view, 2, c0197x.f523d);
        }
        m538d(view);
    }

    /* JADX INFO: renamed from: a */
    private boolean m535a(View view, int i) {
        if (!this.f472r && !m541a(0.0f, i)) {
            return false;
        }
        this.f471q = false;
        return true;
    }

    /* JADX INFO: renamed from: b */
    private boolean m536b(View view, int i) {
        if (!this.f472r && !m541a(1.0f, i)) {
            return false;
        }
        this.f471q = true;
        return true;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m537c(View view) {
        Drawable background = view.getBackground();
        return background != null && background.getOpacity() == -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m538d(View view) {
        f455a.mo549a(this, view);
    }

    /* JADX INFO: renamed from: a */
    void m539a() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 4) {
                childAt.setVisibility(0);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    void m540a(View view) {
        int bottom;
        int top;
        int right;
        int left;
        int paddingLeft = getPaddingLeft();
        int width = getWidth() - getPaddingRight();
        int paddingTop = getPaddingTop();
        int height = getHeight() - getPaddingBottom();
        if (view == null || !m537c(view)) {
            bottom = 0;
            top = 0;
            right = 0;
            left = 0;
        } else {
            left = view.getLeft();
            right = view.getRight();
            top = view.getTop();
            bottom = view.getBottom();
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt == view) {
                return;
            }
            childAt.setVisibility((Math.max(paddingLeft, childAt.getLeft()) < left || Math.max(paddingTop, childAt.getTop()) < top || Math.min(width, childAt.getRight()) > right || Math.min(height, childAt.getBottom()) > bottom) ? 0 : 4);
        }
    }

    /* JADX INFO: renamed from: a */
    boolean m541a(float f, int i) {
        if (!this.f460f) {
            return false;
        }
        if (!this.f470p.m573a(this.f461g, (int) (((C0197x) this.f461g.getLayoutParams()).leftMargin + getPaddingLeft() + (this.f464j * f)), this.f461g.getTop())) {
            return false;
        }
        m539a();
        C0109aq.m394b(this);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public boolean m542b() {
        return m536b(this.f461g, 0);
    }

    /* JADX INFO: renamed from: b */
    boolean m543b(View view) {
        if (view == null) {
            return false;
        }
        return this.f460f && ((C0197x) view.getLayoutParams()).f522c && this.f462h > 0.0f;
    }

    /* JADX INFO: renamed from: c */
    public boolean m544c() {
        return m535a(this.f461g, 0);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0197x) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f470p.m574a(true)) {
            if (this.f460f) {
                C0109aq.m394b(this);
            } else {
                this.f470p.m589f();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m545d() {
        return !this.f460f || this.f462h == 1.0f;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        View childAt = getChildCount() > 1 ? getChildAt(1) : null;
        if (childAt == null || this.f458d == null) {
            return;
        }
        int intrinsicWidth = this.f458d.getIntrinsicWidth();
        int left = childAt.getLeft();
        this.f458d.setBounds(left - intrinsicWidth, childAt.getTop(), left, childAt.getBottom());
        this.f458d.draw(canvas);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        boolean zDrawChild;
        C0197x c0197x = (C0197x) view.getLayoutParams();
        int iSave = canvas.save();
        if (this.f460f && !c0197x.f521b && this.f461g != null) {
            canvas.getClipBounds(this.f473s);
            this.f473s.right = Math.min(this.f473s.right, this.f461g.getLeft());
            canvas.clipRect(this.f473s);
        }
        if (Build.VERSION.SDK_INT >= 11) {
            zDrawChild = super.drawChild(canvas, view, j);
        } else if (!c0197x.f522c || this.f462h <= 0.0f) {
            if (view.isDrawingCacheEnabled()) {
                view.setDrawingCacheEnabled(false);
            }
            zDrawChild = super.drawChild(canvas, view, j);
        } else {
            if (!view.isDrawingCacheEnabled()) {
                view.setDrawingCacheEnabled(true);
            }
            Bitmap drawingCache = view.getDrawingCache();
            if (drawingCache != null) {
                canvas.drawBitmap(drawingCache, view.getLeft(), view.getTop(), c0197x.f523d);
                zDrawChild = false;
            } else {
                Log.e("SlidingPaneLayout", "drawChild: child view " + view + " returned null drawing cache");
                zDrawChild = super.drawChild(canvas, view, j);
            }
        }
        canvas.restoreToCount(iSave);
        return zDrawChild;
    }

    /* JADX INFO: renamed from: e */
    public boolean m546e() {
        return this.f460f;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0197x();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0197x(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0197x((ViewGroup.MarginLayoutParams) layoutParams) : new C0197x(layoutParams);
    }

    public int getCoveredFadeColor() {
        return this.f457c;
    }

    public int getParallaxDistance() {
        return this.f466l;
    }

    public int getSliderFadeColor() {
        return this.f456b;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f472r = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f472r = true;
        int size = this.f474t.size();
        for (int i = 0; i < size; i++) {
            ((RunnableC0196w) this.f474t.get(i)).run();
        }
        this.f474t.clear();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View childAt;
        int iM487a = C0165z.m487a(motionEvent);
        if (!this.f460f && iM487a == 0 && getChildCount() > 1 && (childAt = getChildAt(1)) != null) {
            this.f471q = !this.f470p.m580b(childAt, (int) motionEvent.getX(), (int) motionEvent.getY());
        }
        if (!this.f460f || (this.f465k && iM487a != 0)) {
            this.f470p.m588e();
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (iM487a == 3 || iM487a == 1) {
            this.f470p.m588e();
            return false;
        }
        switch (iM487a) {
            case 0:
                this.f465k = false;
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                this.f467m = x;
                this.f468n = y;
                z = this.f470p.m580b(this.f461g, (int) x, (int) y) && m543b(this.f461g);
                break;
            case 1:
            default:
                z = false;
                break;
            case 2:
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                float fAbs = Math.abs(x2 - this.f467m);
                float fAbs2 = Math.abs(y2 - this.f468n);
                if (fAbs > this.f470p.m584d() && fAbs2 > fAbs) {
                    this.f470p.m588e();
                    this.f465k = true;
                    return false;
                }
                z = false;
                break;
        }
        return this.f470p.m572a(motionEvent) || z;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7 = i3 - i;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        if (this.f472r) {
            this.f462h = (this.f460f && this.f471q) ? 1.0f : 0.0f;
        }
        int i8 = 0;
        int i9 = paddingLeft;
        while (i8 < childCount) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() == 8) {
                i6 = i9;
            } else {
                C0197x c0197x = (C0197x) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                if (c0197x.f521b) {
                    int iMin = (Math.min(paddingLeft, (i7 - paddingRight) - this.f459e) - i9) - (c0197x.leftMargin + c0197x.rightMargin);
                    this.f464j = iMin;
                    c0197x.f522c = ((c0197x.leftMargin + i9) + iMin) + (measuredWidth / 2) > i7 - paddingRight;
                    i6 = c0197x.leftMargin + ((int) (iMin * this.f462h)) + i9;
                    i5 = 0;
                } else if (!this.f460f || this.f466l == 0) {
                    i5 = 0;
                    i6 = paddingLeft;
                } else {
                    i5 = (int) ((1.0f - this.f462h) * this.f466l);
                    i6 = paddingLeft;
                }
                int i10 = i6 - i5;
                childAt.layout(i10, paddingTop, i10 + measuredWidth, childAt.getMeasuredHeight() + paddingTop);
                paddingLeft += childAt.getWidth();
            }
            i8++;
            i9 = i6;
        }
        if (this.f472r) {
            if (this.f460f) {
                if (this.f466l != 0) {
                    m532a(this.f462h);
                }
                if (((C0197x) this.f461g.getLayoutParams()).f522c) {
                    m534a(this.f461g, this.f462h, this.f456b);
                }
            } else {
                for (int i11 = 0; i11 < childCount; i11++) {
                    m534a(getChildAt(i11), 0.0f, this.f456b);
                }
            }
            m540a(this.f461g);
        }
        this.f472r = false;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a3 A[PHI: r2
  0x00a3: PHI (r2v9 float) = (r2v8 float), (r2v11 float) binds: [B:24:0x0095, B:26:0x009c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:49:0x0100  */
    /* JADX WARN: Code duplicated, block: B:51:0x0105  */
    /* JADX WARN: Code duplicated, block: B:52:0x010c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0115  */
    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int paddingTop;
        int paddingTop2;
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        int i3;
        int iMakeMeasureSpec3;
        int iMakeMeasureSpec4;
        int measuredHeight;
        int i4;
        boolean z;
        int i5;
        int i6;
        boolean z2;
        float f;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824) {
            throw new IllegalStateException("Width must have an exact value or MATCH_PARENT");
        }
        if (mode2 == 0) {
            throw new IllegalStateException("Height must not be UNSPECIFIED");
        }
        switch (mode2) {
            case Integer.MIN_VALUE:
                paddingTop = 0;
                paddingTop2 = (size2 - getPaddingTop()) - getPaddingBottom();
                break;
            case 1073741824:
                paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
                paddingTop2 = paddingTop;
                break;
            default:
                paddingTop = 0;
                paddingTop2 = -1;
                break;
        }
        boolean z3 = false;
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int childCount = getChildCount();
        if (childCount > 2) {
            Log.e("SlidingPaneLayout", "onMeasure: More than two child views are not supported.");
        }
        this.f461g = null;
        int i7 = 0;
        int iMin = paddingTop;
        float f2 = 0.0f;
        while (i7 < childCount) {
            View childAt = getChildAt(i7);
            C0197x c0197x = (C0197x) childAt.getLayoutParams();
            if (childAt.getVisibility() == 8) {
                c0197x.f522c = false;
                i5 = paddingLeft;
                f = f2;
                i6 = iMin;
                z2 = z3;
            } else if (c0197x.f520a > 0.0f) {
                f2 += c0197x.f520a;
                if (c0197x.width == 0) {
                    i5 = paddingLeft;
                    f = f2;
                    i6 = iMin;
                    z2 = z3;
                } else {
                    i3 = c0197x.leftMargin + c0197x.rightMargin;
                    if (c0197x.width == -2) {
                        iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size - i3, Integer.MIN_VALUE);
                    } else if (c0197x.width == -1) {
                        iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size - i3, 1073741824);
                    } else {
                        iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(c0197x.width, 1073741824);
                    }
                    if (c0197x.height == -2) {
                        iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(paddingTop2, Integer.MIN_VALUE);
                    } else if (c0197x.height == -1) {
                        iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(paddingTop2, 1073741824);
                    } else {
                        iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(c0197x.height, 1073741824);
                    }
                    childAt.measure(iMakeMeasureSpec3, iMakeMeasureSpec4);
                    int measuredWidth = childAt.getMeasuredWidth();
                    measuredHeight = childAt.getMeasuredHeight();
                    if (mode2 == Integer.MIN_VALUE && measuredHeight > iMin) {
                        iMin = Math.min(measuredHeight, paddingTop2);
                    }
                    i4 = paddingLeft - measuredWidth;
                    if (i4 < 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c0197x.f521b = z;
                    boolean z4 = z | z3;
                    if (c0197x.f521b) {
                        this.f461g = childAt;
                    }
                    i5 = i4;
                    i6 = iMin;
                    float f3 = f2;
                    z2 = z4;
                    f = f3;
                }
            } else {
                i3 = c0197x.leftMargin + c0197x.rightMargin;
                if (c0197x.width == -2) {
                    iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size - i3, Integer.MIN_VALUE);
                } else if (c0197x.width == -1) {
                    iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size - i3, 1073741824);
                } else {
                    iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(c0197x.width, 1073741824);
                }
                if (c0197x.height == -2) {
                    iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(paddingTop2, Integer.MIN_VALUE);
                } else if (c0197x.height == -1) {
                    iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(paddingTop2, 1073741824);
                } else {
                    iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(c0197x.height, 1073741824);
                }
                childAt.measure(iMakeMeasureSpec3, iMakeMeasureSpec4);
                int measuredWidth2 = childAt.getMeasuredWidth();
                measuredHeight = childAt.getMeasuredHeight();
                if (mode2 == Integer.MIN_VALUE) {
                    iMin = Math.min(measuredHeight, paddingTop2);
                }
                i4 = paddingLeft - measuredWidth2;
                if (i4 < 0) {
                    z = true;
                } else {
                    z = false;
                }
                c0197x.f521b = z;
                boolean z5 = z | z3;
                if (c0197x.f521b) {
                    this.f461g = childAt;
                }
                i5 = i4;
                i6 = iMin;
                float f4 = f2;
                z2 = z5;
                f = f4;
            }
            i7++;
            z3 = z2;
            iMin = i6;
            f2 = f;
            paddingLeft = i5;
        }
        if (z3 || f2 > 0.0f) {
            int i8 = size - this.f459e;
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt2 = getChildAt(i9);
                if (childAt2.getVisibility() != 8) {
                    C0197x c0197x2 = (C0197x) childAt2.getLayoutParams();
                    boolean z6 = c0197x2.width == 0 && c0197x2.f520a > 0.0f;
                    int measuredWidth3 = z6 ? 0 : childAt2.getMeasuredWidth();
                    if (!z3 || childAt2 == this.f461g) {
                        if (c0197x2.f520a > 0.0f) {
                            if (c0197x2.width != 0) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(childAt2.getMeasuredHeight(), 1073741824);
                            } else if (c0197x2.height == -2) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(paddingTop2, Integer.MIN_VALUE);
                            } else {
                                iMakeMeasureSpec = c0197x2.height == -1 ? View.MeasureSpec.makeMeasureSpec(paddingTop2, 1073741824) : View.MeasureSpec.makeMeasureSpec(c0197x2.height, 1073741824);
                            }
                            if (z3) {
                                int i10 = size - (c0197x2.rightMargin + c0197x2.leftMargin);
                                int iMakeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec(i10, 1073741824);
                                if (measuredWidth3 != i10) {
                                    childAt2.measure(iMakeMeasureSpec5, iMakeMeasureSpec);
                                }
                            } else {
                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(((int) ((c0197x2.f520a * Math.max(0, paddingLeft)) / f2)) + measuredWidth3, 1073741824), iMakeMeasureSpec);
                            }
                        }
                    } else if (c0197x2.width < 0 && (measuredWidth3 > i8 || c0197x2.f520a > 0.0f)) {
                        if (!z6) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(childAt2.getMeasuredHeight(), 1073741824);
                        } else if (c0197x2.height == -2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(paddingTop2, Integer.MIN_VALUE);
                        } else {
                            iMakeMeasureSpec2 = c0197x2.height == -1 ? View.MeasureSpec.makeMeasureSpec(paddingTop2, 1073741824) : View.MeasureSpec.makeMeasureSpec(c0197x2.height, 1073741824);
                        }
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec(i8, 1073741824), iMakeMeasureSpec2);
                    }
                }
            }
        }
        setMeasuredDimension(size, iMin);
        this.f460f = z3;
        if (this.f470p.m568a() == 0 || z3) {
            return;
        }
        this.f470p.m589f();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        C0199z c0199z = (C0199z) parcelable;
        super.onRestoreInstanceState(c0199z.getSuperState());
        if (c0199z.f524a) {
            m542b();
        } else {
            m544c();
        }
        this.f471q = c0199z.f524a;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C0199z c0199z = new C0199z(super.onSaveInstanceState());
        c0199z.f524a = m546e() ? m545d() : this.f471q;
        return c0199z;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            this.f472r = true;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f460f) {
            return super.onTouchEvent(motionEvent);
        }
        this.f470p.m577b(motionEvent);
        switch (motionEvent.getAction() & Util.MASK_8BIT) {
            case 0:
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                this.f467m = x;
                this.f468n = y;
                return true;
            case 1:
                if (!m543b(this.f461g)) {
                    return true;
                }
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                float f = x2 - this.f467m;
                float f2 = y2 - this.f468n;
                int iM584d = this.f470p.m584d();
                if ((f * f) + (f2 * f2) >= iM584d * iM584d || !this.f470p.m580b(this.f461g, (int) x2, (int) y2)) {
                    return true;
                }
                m535a(this.f461g, 0);
                return true;
            default:
                return true;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        super.requestChildFocus(view, view2);
        if (isInTouchMode() || this.f460f) {
            return;
        }
        this.f471q = view == this.f461g;
    }

    public void setCoveredFadeColor(int i) {
        this.f457c = i;
    }

    public void setPanelSlideListener(InterfaceC0198y interfaceC0198y) {
        this.f469o = interfaceC0198y;
    }

    public void setParallaxDistance(int i) {
        this.f466l = i;
        requestLayout();
    }

    public void setShadowDrawable(Drawable drawable) {
        this.f458d = drawable;
    }

    public void setShadowResource(int i) {
        setShadowDrawable(getResources().getDrawable(i));
    }

    public void setSliderFadeColor(int i) {
        this.f456b = i;
    }
}
