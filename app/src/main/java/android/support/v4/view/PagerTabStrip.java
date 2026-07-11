package android.support.v4.view;
import android.util.AttributeSet;
import android.content.Context;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;

/* JADX INFO: loaded from: classes.dex */
public class PagerTabStrip extends PagerTitleStrip {
    public PagerTabStrip(Context context) { super(context); }
    public PagerTabStrip(Context context, AttributeSet attrs) { super(context, attrs); }


    /* JADX INFO: renamed from: f */
    private int f282f;

    /* JADX INFO: renamed from: g */
    private int f283g;

    /* JADX INFO: renamed from: h */
    private int f284h;

    /* JADX INFO: renamed from: i */
    private int f285i;

    /* JADX INFO: renamed from: j */
    private int f286j;

    /* JADX INFO: renamed from: k */
    private int f287k;

    /* JADX INFO: renamed from: l */
    private  Paint f288l;

    /* JADX INFO: renamed from: m */
    private  Rect f289m;

    /* JADX INFO: renamed from: n */
    private int f290n;

    /* JADX INFO: renamed from: o */
    private boolean f291o;

    /* JADX INFO: renamed from: p */
    private boolean f292p;

    /* JADX INFO: renamed from: q */
    private int f293q;

    /* JADX INFO: renamed from: r */
    private boolean f294r;

    /* JADX INFO: renamed from: s */
    private float f295s;

    /* JADX INFO: renamed from: t */
    private float f296t;

    /* JADX INFO: renamed from: u */
    private int f297u;

    @Override // android.support.v4.view.PagerTitleStrip
    /* JADX INFO: renamed from: a */
    void mo273a(int i, float f, boolean z) {
        Rect rect = this.f289m;
        int height = getHeight();
        int left = this.f303c.getLeft() - this.f287k;
        int right = this.f303c.getRight() + this.f287k;
        int i2 = height - this.f283g;
        rect.set(left, i2, right, height);
        super.mo273a(i, f, z);
        this.f290n = (int) (Math.abs(f - 0.5f) * 2.0f * 255.0f);
        rect.union(this.f303c.getLeft() - this.f287k, i2, this.f303c.getRight() + this.f287k, height);
        invalidate(rect);
    }

    public boolean getDrawFullUnderline() {
        return this.f291o;
    }

    @Override // android.support.v4.view.PagerTitleStrip
    int getMinHeight() {
        return Math.max(super.getMinHeight(), this.f286j);
    }

    public int getTabIndicatorColor() {
        return this.f282f;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        int left = this.f303c.getLeft() - this.f287k;
        int right = this.f303c.getRight() + this.f287k;
        int i = height - this.f283g;
        this.f288l.setColor((this.f290n << 24) | (this.f282f & 16777215));
        canvas.drawRect(left, i, right, height, this.f288l);
        if (this.f291o) {
            this.f288l.setColor((-16777216) | (this.f282f & 16777215));
            canvas.drawRect(getPaddingLeft(), height - this.f293q, getWidth() - getPaddingRight(), height, this.f288l);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0 && this.f294r) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        switch (action) {
            case 0:
                this.f295s = x;
                this.f296t = y;
                this.f294r = false;
                break;
            case 1:
                if (x < this.f303c.getLeft() - this.f287k) {
                    this.f301a.setCurrentItem(this.f301a.getCurrentItem() - 1);
                } else if (x > this.f303c.getRight() + this.f287k) {
                    this.f301a.setCurrentItem(this.f301a.getCurrentItem() + 1);
                }
                break;
            case 2:
                if (Math.abs(x - this.f295s) > this.f297u || Math.abs(y - this.f296t) > this.f297u) {
                    this.f294r = true;
                }
                break;
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        if (this.f292p) {
            return;
        }
        this.f291o = ((-16777216) & i) == 0;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        if (this.f292p) {
            return;
        }
        this.f291o = drawable == null;
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        if (this.f292p) {
            return;
        }
        this.f291o = i == 0;
    }

    public void setDrawFullUnderline(boolean z) {
        this.f291o = z;
        this.f292p = true;
        invalidate();
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        if (i4 < this.f284h) {
            i4 = this.f284h;
        }
        super.setPadding(i, i2, i3, i4);
    }

    public void setTabIndicatorColor(int i) {
        this.f282f = i;
        this.f288l.setColor(this.f282f);
        invalidate();
    }

    public void setTabIndicatorColorResource(int i) {
        setTabIndicatorColor(getContext().getResources().getColor(i));
    }

    @Override // android.support.v4.view.PagerTitleStrip
    public void setTextSpacing(int i) {
        if (i < this.f285i) {
            i = this.f285i;
        }
        super.setTextSpacing(i);
    }
}
