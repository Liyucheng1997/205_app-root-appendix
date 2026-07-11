package android.support.v4.view;
import android.util.AttributeSet;
import android.content.Context;

import android.R;
import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import com.tencent.p037mm.sdk.platformtools.BackwardSupportUtil;
import com.tencent.p037mm.sdk.platformtools.Util;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class PagerTitleStrip extends ViewGroup implements InterfaceC0131bl {
    public PagerTitleStrip(Context context) { super(context); }
    public PagerTitleStrip(Context context, AttributeSet attrs) { super(context, attrs); }


    /* JADX INFO: renamed from: n */
    private static final int[] f298n = {R.attr.textAppearance, R.attr.textSize, R.attr.textColor, R.attr.gravity};

    /* JADX INFO: renamed from: o */
    private static final int[] f299o = {R.attr.textAllCaps};

    /* JADX INFO: renamed from: q */
    private static final InterfaceC0099ag f300q;

    /* JADX INFO: renamed from: a */
    ViewPager f301a;

    /* JADX INFO: renamed from: b */
    TextView f302b;

    /* JADX INFO: renamed from: c */
    TextView f303c;

    /* JADX INFO: renamed from: d */
    TextView f304d;

    /* JADX INFO: renamed from: e */
    int f305e;

    /* JADX INFO: renamed from: f */
    private int f306f;

    /* JADX INFO: renamed from: g */
    float f307g;

    /* JADX INFO: renamed from: h */
    private int f308h;

    /* JADX INFO: renamed from: i */
    private int f309i;

    /* JADX INFO: renamed from: j */
    private boolean f310j;

    /* JADX INFO: renamed from: k */
    private boolean f311k;

    /* JADX INFO: renamed from: l */
    private  C0098af f312l;

    /* JADX INFO: renamed from: m */
    private WeakReference f313m;

    /* JADX INFO: renamed from: p */
    private int f314p;

    static {
        if (Build.VERSION.SDK_INT >= 14) {
            f300q = new C0101ai();
        } else {
            f300q = new C0100ah();
        }
    }

    private static void setSingleLineAllCaps(TextView textView) {
        f300q.mo379a(textView);
    }

    /* JADX INFO: renamed from: a */
    void mo273a(int i, float f, boolean z) {
        int i2;
        int i3;
        int i4;
        if (i != this.f306f) {
            m275a(i, this.f301a.getAdapter());
        } else if (!z && f == this.f307g) {
            return;
        }
        this.f311k = true;
        int measuredWidth = this.f302b.getMeasuredWidth();
        int measuredWidth2 = this.f303c.getMeasuredWidth();
        int measuredWidth3 = this.f304d.getMeasuredWidth();
        int i5 = measuredWidth2 / 2;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i6 = paddingRight + i5;
        int i7 = (width - (paddingLeft + i5)) - i6;
        float f2 = 0.5f + f;
        if (f2 > 1.0f) {
            f2 -= 1.0f;
        }
        int i8 = ((width - i6) - ((int) (f2 * i7))) - (measuredWidth2 / 2);
        int i9 = i8 + measuredWidth2;
        int baseline = this.f302b.getBaseline();
        int baseline2 = this.f303c.getBaseline();
        int baseline3 = this.f304d.getBaseline();
        int iMax = Math.max(Math.max(baseline, baseline2), baseline3);
        int i10 = iMax - baseline;
        int i11 = iMax - baseline2;
        int i12 = iMax - baseline3;
        int iMax2 = Math.max(Math.max(this.f302b.getMeasuredHeight() + i10, this.f303c.getMeasuredHeight() + i11), this.f304d.getMeasuredHeight() + i12);
        switch (this.f309i & 112) {
            case BackwardSupportUtil.ANDROID_API_LEVEL_16 /* 16 */:
                int i13 = (((height - paddingTop) - paddingBottom) - iMax2) / 2;
                i2 = i13 + i10;
                i3 = i11 + i13;
                i4 = i13 + i12;
                break;
            case 80:
                int i14 = (height - paddingBottom) - iMax2;
                i2 = i14 + i10;
                i3 = i11 + i14;
                i4 = i14 + i12;
                break;
            default:
                i2 = paddingTop + i10;
                i3 = i11 + paddingTop;
                i4 = paddingTop + i12;
                break;
        }
        this.f303c.layout(i8, i3, i9, this.f303c.getMeasuredHeight() + i3);
        int iMin = Math.min(paddingLeft, (i8 - this.f308h) - measuredWidth);
        this.f302b.layout(iMin, i2, measuredWidth + iMin, this.f302b.getMeasuredHeight() + i2);
        int iMax3 = Math.max((width - paddingRight) - measuredWidth3, this.f308h + i9);
        this.f304d.layout(iMax3, i4, iMax3 + measuredWidth3, this.f304d.getMeasuredHeight() + i4);
        this.f307g = f;
        this.f311k = false;
    }

    /* JADX INFO: renamed from: a */
    void m275a(int i, AbstractC0097ae abstractC0097ae) {
        CharSequence charSequenceM360a = null;
        int iMo358a = abstractC0097ae != null ? abstractC0097ae.mo358a() : 0;
        this.f310j = true;
        this.f302b.setText((i < 1 || abstractC0097ae == null) ? null : abstractC0097ae.m360a(i - 1));
        this.f303c.setText((abstractC0097ae == null || i >= iMo358a) ? null : abstractC0097ae.m360a(i));
        if (i + 1 < iMo358a && abstractC0097ae != null) {
            charSequenceM360a = abstractC0097ae.m360a(i + 1);
        }
        this.f304d.setText(charSequenceM360a);
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) (width * 0.8f), Integer.MIN_VALUE);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(height, Integer.MIN_VALUE);
        this.f302b.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.f303c.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.f304d.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.f306f = i;
        if (!this.f311k) {
            mo273a(i, this.f307g, false);
        }
        this.f310j = false;
    }

    /* JADX INFO: renamed from: a */
    void m276a(AbstractC0097ae abstractC0097ae, AbstractC0097ae abstractC0097ae2) {
        if (abstractC0097ae != null) {
            abstractC0097ae.m372b(this.f312l);
            this.f313m = null;
        }
        if (abstractC0097ae2 != null) {
            abstractC0097ae2.m363a((DataSetObserver) this.f312l);
            this.f313m = new WeakReference(abstractC0097ae2);
        }
        if (this.f301a != null) {
            this.f306f = -1;
            this.f307g = -1.0f;
            m275a(this.f301a.getCurrentItem(), abstractC0097ae2);
            requestLayout();
        }
    }

    int getMinHeight() {
        Drawable background = getBackground();
        if (background != null) {
            return background.getIntrinsicHeight();
        }
        return 0;
    }

    public int getTextSpacing() {
        return this.f308h;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (!(parent instanceof ViewPager)) {
            throw new IllegalStateException("PagerTitleStrip must be a direct child of a ViewPager.");
        }
        ViewPager viewPager = (ViewPager) parent;
        AbstractC0097ae adapter = viewPager.getAdapter();
        viewPager.m299a(this.f312l);
        viewPager.setOnAdapterChangeListener(this.f312l);
        this.f301a = viewPager;
        m276a(this.f313m != null ? (AbstractC0097ae) this.f313m.get() : null, adapter);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f301a != null) {
            m276a(this.f301a.getAdapter(), (AbstractC0097ae) null);
            this.f301a.m299a((InterfaceC0136bq) null);
            this.f301a.setOnAdapterChangeListener(null);
            this.f301a = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.f301a != null) {
            mo273a(this.f306f, this.f307g >= 0.0f ? this.f307g : 0.0f, true);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824) {
            throw new IllegalStateException("Must measure with an exact width");
        }
        int minHeight = getMinHeight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) (size * 0.8f), Integer.MIN_VALUE);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2 - paddingTop, Integer.MIN_VALUE);
        this.f302b.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.f303c.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.f304d.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        if (mode2 == 1073741824) {
            setMeasuredDimension(size, size2);
        } else {
            setMeasuredDimension(size, Math.max(minHeight, this.f303c.getMeasuredHeight() + paddingTop));
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f310j) {
            return;
        }
        super.requestLayout();
    }

    public void setGravity(int i) {
        this.f309i = i;
        requestLayout();
    }

    public void setNonPrimaryAlpha(float f) {
        this.f314p = ((int) (255.0f * f)) & Util.MASK_8BIT;
        int i = (this.f314p << 24) | (this.f305e & 16777215);
        this.f302b.setTextColor(i);
        this.f304d.setTextColor(i);
    }

    public void setTextColor(int i) {
        this.f305e = i;
        this.f303c.setTextColor(i);
        int i2 = (this.f314p << 24) | (this.f305e & 16777215);
        this.f302b.setTextColor(i2);
        this.f304d.setTextColor(i2);
    }

    public void setTextSpacing(int i) {
        this.f308h = i;
        requestLayout();
    }
}
