package android.support.v4.widget;

import android.support.v4.view.C0104al;
import android.support.v4.view.C0165z;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import java.util.Arrays;

/* JADX INFO: renamed from: android.support.v4.widget.af */
/* JADX INFO: loaded from: classes.dex */
public class C0172af {

    /* JADX INFO: renamed from: v */
    private static final Interpolator f478v = new InterpolatorC0173ag();

    /* JADX INFO: renamed from: a */
    private int f479a;

    /* JADX INFO: renamed from: b */
    private int f480b;

    /* JADX INFO: renamed from: c */
    private int f481c;

    /* JADX INFO: renamed from: d */
    private float[] f482d;

    /* JADX INFO: renamed from: e */
    private float[] f483e;

    /* JADX INFO: renamed from: f */
    private float[] f484f;

    /* JADX INFO: renamed from: g */
    private float[] f485g;

    /* JADX INFO: renamed from: h */
    private int[] f486h;

    /* JADX INFO: renamed from: i */
    private int[] f487i;

    /* JADX INFO: renamed from: j */
    private int[] f488j;

    /* JADX INFO: renamed from: k */
    private int f489k;

    /* JADX INFO: renamed from: l */
    private VelocityTracker f490l;

    /* JADX INFO: renamed from: m */
    private float f491m;

    /* JADX INFO: renamed from: n */
    private float f492n;

    /* JADX INFO: renamed from: o */
    private int f493o;

    /* JADX INFO: renamed from: p */
    private int f494p;

    /* JADX INFO: renamed from: q */
    private C0187n f495q;

    /* JADX INFO: renamed from: r */
    private  AbstractC0174ah f496r;

    /* JADX INFO: renamed from: s */
    private View f497s;

    /* JADX INFO: renamed from: t */
    private boolean f498t;

    /* JADX INFO: renamed from: u */
    private  ViewGroup f499u;

    /* JADX INFO: renamed from: w */
    private  Runnable f500w;

    /* JADX INFO: renamed from: a */
    private float m550a(float f) {
        return (float) Math.sin((float) (((double) (f - 0.5f)) * 0.4712389167638204d));
    }

    /* JADX INFO: renamed from: a */
    private float m551a(float f, float f2, float f3) {
        float fAbs = Math.abs(f);
        if (fAbs < f2) {
            return 0.0f;
        }
        if (fAbs > f3) {
            return f <= 0.0f ? -f3 : f3;
        }
        return f;
    }

    /* JADX INFO: renamed from: a */
    private int m552a(int i, int i2, int i3) {
        if (i == 0) {
            return 0;
        }
        int width = this.f499u.getWidth();
        int i4 = width / 2;
        float fM550a = (m550a(Math.min(1.0f, Math.abs(i) / width)) * i4) + i4;
        int iAbs = Math.abs(i2);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fM550a / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f), 600);
    }

    /* JADX INFO: renamed from: a */
    private int m553a(View view, int i, int i2, int i3, int i4) {
        int iM559b = m559b(i3, (int) this.f492n, (int) this.f491m);
        int iM559b2 = m559b(i4, (int) this.f492n, (int) this.f491m);
        int iAbs = Math.abs(i);
        int iAbs2 = Math.abs(i2);
        int iAbs3 = Math.abs(iM559b);
        int iAbs4 = Math.abs(iM559b2);
        int i5 = iAbs3 + iAbs4;
        int i6 = iAbs + iAbs2;
        return (int) (((iM559b2 != 0 ? iAbs4 / i5 : iAbs2 / i6) * m552a(i2, iM559b2, this.f496r.m597b(view))) + ((iM559b != 0 ? iAbs3 / i5 : iAbs / i6) * m552a(i, iM559b, this.f496r.mo590a(view))));
    }

    /* JADX INFO: renamed from: a */
    private void m554a(float f, float f2) {
        this.f498t = true;
        this.f496r.mo594a(this.f497s, f, f2);
        this.f498t = false;
        if (this.f479a == 1) {
            m576b(0);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m555a(float f, float f2, int i) {
        m565f(i);
        float[] fArr = this.f482d;
        this.f484f[i] = f;
        fArr[i] = f;
        float[] fArr2 = this.f483e;
        this.f485g[i] = f2;
        fArr2[i] = f2;
        this.f486h[i] = m564f((int) f, (int) f2);
        this.f489k |= 1 << i;
    }

    /* JADX INFO: renamed from: a */
    private boolean m556a(float f, float f2, int i, int i2) {
        float fAbs = Math.abs(f);
        float fAbs2 = Math.abs(f2);
        if ((this.f486h[i] & i2) != i2 || (this.f494p & i2) == 0 || (this.f488j[i] & i2) == i2 || (this.f487i[i] & i2) == i2) {
            return false;
        }
        if (fAbs <= this.f480b && fAbs2 <= this.f480b) {
            return false;
        }
        if (fAbs >= fAbs2 * 0.5f || !this.f496r.mo601b(i2)) {
            return (this.f487i[i] & i2) == 0 && fAbs > ((float) this.f480b);
        }
        int[] iArr = this.f488j;
        iArr[i] = iArr[i] | i2;
        return false;
    }

    /* JADX INFO: renamed from: a */
    private boolean m557a(int i, int i2, int i3, int i4) {
        int left = this.f497s.getLeft();
        int top = this.f497s.getTop();
        int i5 = i - left;
        int i6 = i2 - top;
        if (i5 == 0 && i6 == 0) {
            this.f495q.m634g();
            m576b(0);
            return false;
        }
        this.f495q.m627a(left, top, i5, i6, m553a(this.f497s, i5, i6, i3, i4));
        m576b(2);
        return true;
    }

    /* JADX INFO: renamed from: a */
    private boolean m558a(View view, float f, float f2) {
        if (view == null) {
            return false;
        }
        boolean z = this.f496r.mo590a(view) > 0;
        boolean z2 = this.f496r.m597b(view) > 0;
        if (z && z2) {
            return (f * f) + (f2 * f2) > ((float) (this.f480b * this.f480b));
        }
        if (z) {
            return Math.abs(f) > ((float) this.f480b);
        }
        return z2 && Math.abs(f2) > ((float) this.f480b);
    }

    /* JADX INFO: renamed from: b */
    private int m559b(int i, int i2, int i3) {
        int iAbs = Math.abs(i);
        if (iAbs < i2) {
            return 0;
        }
        if (iAbs > i3) {
            return i <= 0 ? -i3 : i3;
        }
        return i;
    }

    /* JADX INFO: renamed from: b */
    private void m560b(float f, float f2, int i) {
        int i2 = m556a(f, f2, i, 1) ? 1 : 0;
        if (m556a(f2, f, i, 4)) {
            i2 |= 4;
        }
        if (m556a(f, f2, i, 2)) {
            i2 |= 2;
        }
        if (m556a(f2, f, i, 8)) {
            i2 |= 8;
        }
        if (i2 != 0) {
            int[] iArr = this.f487i;
            iArr[i] = iArr[i] | i2;
            this.f496r.mo599b(i2, i);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m561b(int i, int i2, int i3, int i4) {
        int iMo591a;
        int iMo598b;
        int left = this.f497s.getLeft();
        int top = this.f497s.getTop();
        if (i3 != 0) {
            iMo591a = this.f496r.mo591a(this.f497s, i, i3);
            this.f497s.offsetLeftAndRight(iMo591a - left);
        } else {
            iMo591a = i;
        }
        if (i4 != 0) {
            iMo598b = this.f496r.mo598b(this.f497s, i2, i4);
            this.f497s.offsetTopAndBottom(iMo598b - top);
        } else {
            iMo598b = i2;
        }
        if (i3 == 0 && i4 == 0) {
            return;
        }
        this.f496r.mo595a(this.f497s, iMo591a, iMo598b, iMo591a - left, iMo598b - top);
    }

    /* JADX INFO: renamed from: c */
    private void m562c(MotionEvent motionEvent) {
        int iM492c = C0165z.m492c(motionEvent);
        for (int i = 0; i < iM492c; i++) {
            int iM490b = C0165z.m490b(motionEvent, i);
            float fM491c = C0165z.m491c(motionEvent, i);
            float fM493d = C0165z.m493d(motionEvent, i);
            this.f484f[iM490b] = fM491c;
            this.f485g[iM490b] = fM493d;
        }
    }

    /* JADX INFO: renamed from: e */
    private void m563e(int i) {
        if (this.f482d == null) {
            return;
        }
        this.f482d[i] = 0.0f;
        this.f483e[i] = 0.0f;
        this.f484f[i] = 0.0f;
        this.f485g[i] = 0.0f;
        this.f486h[i] = 0;
        this.f487i[i] = 0;
        this.f488j[i] = 0;
        this.f489k &= (1 << i) ^ (-1);
    }

    /* JADX INFO: renamed from: f */
    private int m564f(int i, int i2) {
        int i3 = i < this.f499u.getLeft() + this.f493o ? 1 : 0;
        if (i2 < this.f499u.getTop() + this.f493o) {
            i3 |= 4;
        }
        if (i > this.f499u.getRight() - this.f493o) {
            i3 |= 2;
        }
        return i2 > this.f499u.getBottom() - this.f493o ? i3 | 8 : i3;
    }

    /* JADX INFO: renamed from: f */
    private void m565f(int i) {
        if (this.f482d == null || this.f482d.length <= i) {
            float[] fArr = new float[i + 1];
            float[] fArr2 = new float[i + 1];
            float[] fArr3 = new float[i + 1];
            float[] fArr4 = new float[i + 1];
            int[] iArr = new int[i + 1];
            int[] iArr2 = new int[i + 1];
            int[] iArr3 = new int[i + 1];
            if (this.f482d != null) {
                System.arraycopy(this.f482d, 0, fArr, 0, this.f482d.length);
                System.arraycopy(this.f483e, 0, fArr2, 0, this.f483e.length);
                System.arraycopy(this.f484f, 0, fArr3, 0, this.f484f.length);
                System.arraycopy(this.f485g, 0, fArr4, 0, this.f485g.length);
                System.arraycopy(this.f486h, 0, iArr, 0, this.f486h.length);
                System.arraycopy(this.f487i, 0, iArr2, 0, this.f487i.length);
                System.arraycopy(this.f488j, 0, iArr3, 0, this.f488j.length);
            }
            this.f482d = fArr;
            this.f483e = fArr2;
            this.f484f = fArr3;
            this.f485g = fArr4;
            this.f486h = iArr;
            this.f487i = iArr2;
            this.f488j = iArr3;
        }
    }

    /* JADX INFO: renamed from: g */
    private void m566g() {
        if (this.f482d == null) {
            return;
        }
        Arrays.fill(this.f482d, 0.0f);
        Arrays.fill(this.f483e, 0.0f);
        Arrays.fill(this.f484f, 0.0f);
        Arrays.fill(this.f485g, 0.0f);
        Arrays.fill(this.f486h, 0);
        Arrays.fill(this.f487i, 0);
        Arrays.fill(this.f488j, 0);
        this.f489k = 0;
    }

    /* JADX INFO: renamed from: h */
    private void m567h() {
        this.f490l.computeCurrentVelocity(1000, this.f491m);
        m554a(m551a(C0104al.m381a(this.f490l, this.f481c), this.f492n, this.f491m), m551a(C0104al.m382b(this.f490l, this.f481c), this.f492n, this.f491m));
    }

    /* JADX INFO: renamed from: a */
    public int m568a() {
        return this.f479a;
    }

    /* JADX INFO: renamed from: a */
    public void m569a(View view, int i) {
        if (view.getParent() != this.f499u) {
            throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f499u + ")");
        }
        this.f497s = view;
        this.f481c = i;
        this.f496r.mo600b(view, i);
        m576b(1);
    }

    /* JADX INFO: renamed from: a */
    public boolean m570a(int i) {
        return (this.f489k & (1 << i)) != 0;
    }

    /* JADX INFO: renamed from: a */
    public boolean m571a(int i, int i2) {
        if (this.f498t) {
            return m557a(i, i2, (int) C0104al.m381a(this.f490l, this.f481c), (int) C0104al.m382b(this.f490l, this.f481c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX INFO: renamed from: a */
    public boolean m572a(MotionEvent motionEvent) {
        View viewM587e;
        View viewM587e2;
        int iM487a = C0165z.m487a(motionEvent);
        int iM489b = C0165z.m489b(motionEvent);
        if (iM487a == 0) {
            m588e();
        }
        if (this.f490l == null) {
            this.f490l = VelocityTracker.obtain();
        }
        this.f490l.addMovement(motionEvent);
        switch (iM487a) {
            case 0:
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                int iM490b = C0165z.m490b(motionEvent, 0);
                m555a(x, y, iM490b);
                View viewM587e3 = m587e((int) x, (int) y);
                if (viewM587e3 == this.f497s && this.f479a == 2) {
                    m579b(viewM587e3, iM490b);
                }
                int i = this.f486h[iM490b];
                if ((this.f494p & i) != 0) {
                    this.f496r.mo593a(i & this.f494p, iM490b);
                }
                break;
            case 1:
            case 3:
                m588e();
                break;
            case 2:
                int iM492c = C0165z.m492c(motionEvent);
                for (int i2 = 0; i2 < iM492c; i2++) {
                    int iM490b2 = C0165z.m490b(motionEvent, i2);
                    float fM491c = C0165z.m491c(motionEvent, i2);
                    float fM493d = C0165z.m493d(motionEvent, i2);
                    float f = fM491c - this.f482d[iM490b2];
                    float f2 = fM493d - this.f483e[iM490b2];
                    m560b(f, f2, iM490b2);
                    if (this.f479a == 1 || ((viewM587e = m587e((int) fM491c, (int) fM493d)) != null && m558a(viewM587e, f, f2) && m579b(viewM587e, iM490b2))) {
                        m562c(motionEvent);
                    }
                    break;
                }
                m562c(motionEvent);
                break;
            case 5:
                int iM490b3 = C0165z.m490b(motionEvent, iM489b);
                float fM491c2 = C0165z.m491c(motionEvent, iM489b);
                float fM493d2 = C0165z.m493d(motionEvent, iM489b);
                m555a(fM491c2, fM493d2, iM490b3);
                if (this.f479a == 0) {
                    int i3 = this.f486h[iM490b3];
                    if ((this.f494p & i3) != 0) {
                        this.f496r.mo593a(i3 & this.f494p, iM490b3);
                    }
                } else if (this.f479a == 2 && (viewM587e2 = m587e((int) fM491c2, (int) fM493d2)) == this.f497s) {
                    m579b(viewM587e2, iM490b3);
                }
                break;
            case 6:
                m563e(C0165z.m490b(motionEvent, iM489b));
                break;
        }
        return this.f479a == 1;
    }

    /* JADX INFO: renamed from: a */
    public boolean m573a(View view, int i, int i2) {
        this.f497s = view;
        this.f481c = -1;
        return m557a(i, i2, 0, 0);
    }

    /* JADX INFO: renamed from: a */
    public boolean m574a(boolean z) {
        boolean zM628a;
        if (this.f479a == 2) {
            boolean zM633f = this.f495q.m633f();
            int iM629b = this.f495q.m629b();
            int iM630c = this.f495q.m630c();
            int left = iM629b - this.f497s.getLeft();
            int top = iM630c - this.f497s.getTop();
            if (left != 0) {
                this.f497s.offsetLeftAndRight(left);
            }
            if (top != 0) {
                this.f497s.offsetTopAndBottom(top);
            }
            if (left != 0 || top != 0) {
                this.f496r.mo595a(this.f497s, iM629b, iM630c, left, top);
            }
            if (zM633f && iM629b == this.f495q.m631d() && iM630c == this.f495q.m632e()) {
                this.f495q.m634g();
                zM628a = this.f495q.m628a();
            } else {
                zM628a = zM633f;
            }
            if (!zM628a) {
                if (z) {
                    this.f499u.post(this.f500w);
                } else {
                    m576b(0);
                }
            }
        }
        return this.f479a == 2;
    }

    /* JADX INFO: renamed from: b */
    public int m575b() {
        return this.f493o;
    }

    /* JADX INFO: renamed from: b */
    void m576b(int i) {
        if (this.f479a != i) {
            this.f479a = i;
            this.f496r.mo592a(i);
            if (i == 0) {
                this.f497s = null;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m577b(MotionEvent motionEvent) {
        int i;
        int i2 = 0;
        int iM487a = C0165z.m487a(motionEvent);
        int iM489b = C0165z.m489b(motionEvent);
        if (iM487a == 0) {
            m588e();
        }
        if (this.f490l == null) {
            this.f490l = VelocityTracker.obtain();
        }
        this.f490l.addMovement(motionEvent);
        switch (iM487a) {
            case 0:
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                int iM490b = C0165z.m490b(motionEvent, 0);
                View viewM587e = m587e((int) x, (int) y);
                m555a(x, y, iM490b);
                m579b(viewM587e, iM490b);
                int i3 = this.f486h[iM490b];
                if ((this.f494p & i3) != 0) {
                    this.f496r.mo593a(i3 & this.f494p, iM490b);
                }
                break;
            case 1:
                if (this.f479a == 1) {
                    m567h();
                }
                m588e();
                break;
            case 2:
                if (this.f479a != 1) {
                    int iM492c = C0165z.m492c(motionEvent);
                    while (i2 < iM492c) {
                        int iM490b2 = C0165z.m490b(motionEvent, i2);
                        float fM491c = C0165z.m491c(motionEvent, i2);
                        float fM493d = C0165z.m493d(motionEvent, i2);
                        float f = fM491c - this.f482d[iM490b2];
                        float f2 = fM493d - this.f483e[iM490b2];
                        m560b(f, f2, iM490b2);
                        if (this.f479a != 1) {
                            View viewM587e2 = m587e((int) fM491c, (int) fM493d);
                            if (!m558a(viewM587e2, f, f2) || !m579b(viewM587e2, iM490b2)) {
                                i2++;
                            }
                        }
                        m562c(motionEvent);
                        break;
                    }
                    m562c(motionEvent);
                } else {
                    int iM488a = C0165z.m488a(motionEvent, this.f481c);
                    float fM491c2 = C0165z.m491c(motionEvent, iM488a);
                    float fM493d2 = C0165z.m493d(motionEvent, iM488a);
                    int i4 = (int) (fM491c2 - this.f484f[this.f481c]);
                    int i5 = (int) (fM493d2 - this.f485g[this.f481c]);
                    m561b(this.f497s.getLeft() + i4, this.f497s.getTop() + i5, i4, i5);
                    m562c(motionEvent);
                }
                break;
            case 3:
                if (this.f479a == 1) {
                    m554a(0.0f, 0.0f);
                }
                m588e();
                break;
            case 5:
                int iM490b3 = C0165z.m490b(motionEvent, iM489b);
                float fM491c3 = C0165z.m491c(motionEvent, iM489b);
                float fM493d3 = C0165z.m493d(motionEvent, iM489b);
                m555a(fM491c3, fM493d3, iM490b3);
                if (this.f479a == 0) {
                    m579b(m587e((int) fM491c3, (int) fM493d3), iM490b3);
                    int i6 = this.f486h[iM490b3];
                    if ((this.f494p & i6) != 0) {
                        this.f496r.mo593a(i6 & this.f494p, iM490b3);
                    }
                } else if (m586d((int) fM491c3, (int) fM493d3)) {
                    m579b(this.f497s, iM490b3);
                }
                break;
            case 6:
                int iM490b4 = C0165z.m490b(motionEvent, iM489b);
                if (this.f479a == 1 && iM490b4 == this.f481c) {
                    int iM492c2 = C0165z.m492c(motionEvent);
                    while (true) {
                        if (i2 >= iM492c2) {
                            i = -1;
                            break;
                        }
                        int iM490b5 = C0165z.m490b(motionEvent, i2);
                        if (iM490b5 != this.f481c) {
                            if (m587e((int) C0165z.m491c(motionEvent, i2), (int) C0165z.m493d(motionEvent, i2)) == this.f497s && m579b(this.f497s, iM490b5)) {
                                i = this.f481c;
                                break;
                            }
                        }
                        i2++;
                    }
                    if (i == -1) {
                        m567h();
                    }
                }
                m563e(iM490b4);
                break;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m578b(int i, int i2) {
        if (!m570a(i2)) {
            return false;
        }
        boolean z = (i & 1) == 1;
        boolean z2 = (i & 2) == 2;
        float f = this.f484f[i2] - this.f482d[i2];
        float f2 = this.f485g[i2] - this.f483e[i2];
        if (z && z2) {
            return (f * f) + (f2 * f2) > ((float) (this.f480b * this.f480b));
        }
        if (z) {
            return Math.abs(f) > ((float) this.f480b);
        }
        return z2 && Math.abs(f2) > ((float) this.f480b);
    }

    /* JADX INFO: renamed from: b */
    boolean m579b(View view, int i) {
        if (view == this.f497s && this.f481c == i) {
            return true;
        }
        if (view == null || !this.f496r.mo596a(view, i)) {
            return false;
        }
        this.f481c = i;
        m569a(view, i);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public boolean m580b(View view, int i, int i2) {
        return view != null && i >= view.getLeft() && i < view.getRight() && i2 >= view.getTop() && i2 < view.getBottom();
    }

    /* JADX INFO: renamed from: c */
    public View m581c() {
        return this.f497s;
    }

    /* JADX INFO: renamed from: c */
    public boolean m582c(int i) {
        int length = this.f482d.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (m578b(i, i2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public boolean m583c(int i, int i2) {
        return m570a(i2) && (this.f486h[i2] & i) != 0;
    }

    /* JADX INFO: renamed from: d */
    public int m584d() {
        return this.f480b;
    }

    /* JADX INFO: renamed from: d */
    public boolean m585d(int i) {
        int length = this.f486h.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (m583c(i, i2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public boolean m586d(int i, int i2) {
        return m580b(this.f497s, i, i2);
    }

    /* JADX INFO: renamed from: e */
    public View m587e(int i, int i2) {
        for (int childCount = this.f499u.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f499u.getChildAt(this.f496r.m602c(childCount));
            if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public void m588e() {
        this.f481c = -1;
        m566g();
        if (this.f490l != null) {
            this.f490l.recycle();
            this.f490l = null;
        }
    }

    /* JADX INFO: renamed from: f */
    public void m589f() {
        m588e();
        if (this.f479a == 2) {
            int iM629b = this.f495q.m629b();
            int iM630c = this.f495q.m630c();
            this.f495q.m634g();
            int iM629b2 = this.f495q.m629b();
            int iM630c2 = this.f495q.m630c();
            this.f496r.mo595a(this.f497s, iM629b2, iM630c2, iM629b2 - iM629b, iM630c2 - iM630c);
        }
        m576b(0);
    }
}
