package com.ghosun.ecreader.p032a;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Scroller;
import com.ghosun.ecreader.activity.ReadAvtivity;
import com.ghosun.ecreader.p033b.DialogC0607e;
import com.p013a.C0204e;

/* JADX INFO: renamed from: com.ghosun.ecreader.a.c */
/* JADX INFO: loaded from: classes.dex */
public class C0589c extends View {

    /* JADX INFO: renamed from: a */
    public int f2282a;

    /* JADX INFO: renamed from: b */
    public boolean f2283b;

    /* JADX INFO: renamed from: c */
    public Handler f2284c;

    /* JADX INFO: renamed from: d */
    private ReadAvtivity f2285d;

    /* JADX INFO: renamed from: e */
    private C0587a f2286e;

    /* JADX INFO: renamed from: f */
    private int f2287f;

    /* JADX INFO: renamed from: g */
    private int f2288g;

    /* JADX INFO: renamed from: h */
    private int f2289h;

    /* JADX INFO: renamed from: i */
    private Bitmap f2290i;

    /* JADX INFO: renamed from: j */
    private Bitmap f2291j;

    /* JADX INFO: renamed from: k */
    private Paint f2292k;

    /* JADX INFO: renamed from: l */
    private Scroller f2293l;

    /* JADX INFO: renamed from: m */
    private PointF f2294m;

    /* JADX INFO: renamed from: n */
    private Point f2295n;

    /* JADX INFO: renamed from: o */
    private Paint f2296o;

    /* JADX INFO: renamed from: p */
    private Rect f2297p;

    /* JADX INFO: renamed from: q */
    private final int f2298q;

    /* JADX INFO: renamed from: r */
    private boolean f2299r;

    /* JADX INFO: renamed from: s */
    private Bitmap[] f2300s;

    /* JADX INFO: renamed from: t */
    private boolean f2301t;

    public C0589c(ReadAvtivity readAvtivity, int i, int i2) {
        super(readAvtivity);
        this.f2287f = 480;
        this.f2288g = 800;
        this.f2289h = this.f2287f / 2;
        this.f2290i = null;
        this.f2291j = null;
        this.f2294m = new PointF();
        this.f2295n = new Point();
        this.f2297p = new Rect();
        this.f2298q = 5;
        this.f2282a = 1;
        this.f2299r = false;
        this.f2283b = false;
        this.f2300s = new Bitmap[2];
        this.f2301t = true;
        this.f2285d = readAvtivity;
        this.f2287f = i;
        this.f2288g = i2;
        this.f2289h = this.f2287f / 2;
        this.f2300s[0] = Bitmap.createBitmap(this.f2287f, this.f2288g, Bitmap.Config.ARGB_8888);
        this.f2300s[1] = Bitmap.createBitmap(this.f2287f, this.f2288g, Bitmap.Config.ARGB_8888);
        this.f2290i = Bitmap.createBitmap(this.f2287f, this.f2288g, Bitmap.Config.ARGB_8888);
        this.f2291j = Bitmap.createBitmap(this.f2287f, this.f2288g, Bitmap.Config.ARGB_8888);
        this.f2292k = new Paint();
        this.f2292k.setStyle(Paint.Style.FILL);
        this.f2296o = new Paint();
        this.f2296o.setColor(-1718026240);
        this.f2296o.setStrokeWidth(2.0f);
        this.f2296o.setStyle(Paint.Style.STROKE);
        this.f2293l = new Scroller(getContext());
        this.f2286e = C0587a.m1424a();
    }

    /* JADX INFO: renamed from: a */
    private void m1444a(int i) {
        this.f2293l.startScroll((int) this.f2294m.x, 0, this.f2299r ? this.f2287f + this.f2295n.x : (-this.f2287f) + this.f2295n.x, 0, i);
    }

    /* JADX INFO: renamed from: a */
    public void m1445a() {
        if (this.f2293l.isFinished()) {
            return;
        }
        this.f2293l.abortAnimation();
    }

    /* JADX INFO: renamed from: a */
    public void m1446a(boolean z) {
        this.f2297p.set(0, 0, 0, 0);
        m1447a(z ? 0 : this.f2287f, 0.0f);
        m1444a(1200);
        postInvalidate();
    }

    /* JADX INFO: renamed from: a */
    public boolean m1447a(float f, float f2) {
        this.f2294m.x = f;
        this.f2299r = this.f2294m.x <= ((float) this.f2289h);
        return this.f2299r;
    }

    /* JADX INFO: renamed from: a */
    public boolean m1448a(MotionEvent motionEvent) {
        int length;
        if (!this.f2283b) {
            switch (motionEvent.getAction()) {
                case 1:
                    if (this.f2282a != 0) {
                        m1444a(1200);
                    }
                    postInvalidate();
                    break;
                case 2:
                    float f = this.f2294m.x;
                    if (this.f2282a != 0) {
                        this.f2294m.x = motionEvent.getX();
                        Point point = this.f2295n;
                        point.x = ((int) (f - this.f2294m.x)) + point.x;
                        postInvalidate();
                    }
                    break;
            }
            return true;
        }
        if (motionEvent.getAction() == 1 && m1450b(motionEvent.getX(), motionEvent.getY())) {
            this.f2297p.set(0, 0, 0, 0);
            if (this.f2282a != 0) {
                m1444a(1200);
            }
            postInvalidate();
            return true;
        }
        float x = motionEvent.getX() - this.f2286e.f2263i;
        int y = (int) motionEvent.getY();
        int i = (y - this.f2286e.f2262h) / this.f2286e.f2260f;
        if (y % this.f2286e.f2260f <= 0) {
            i--;
        }
        int size = i >= this.f2286e.f2270p.size() ? this.f2286e.f2270p.size() - 1 : i;
        String str = (String) this.f2286e.f2270p.get(size);
        float[] fArr = {0.0f};
        int iBreakText = this.f2286e.f2255a.breakText(str, true, x, fArr);
        int iM667b = C0204e.m667b(str, iBreakText);
        int iM663a = C0204e.m663a(str, iBreakText);
        if (iM667b < 0) {
            iM667b = 0;
        }
        int length2 = iM663a > str.length() ? str.length() : iM663a;
        if (iM667b >= length2) {
            this.f2297p.set(0, 0, 0, 0);
            return false;
        }
        String strTrim = str.substring(iM667b, length2).trim();
        int i2 = 10;
        if (iM667b > 0) {
            this.f2286e.f2255a.breakText(str.substring(0, iM667b), true, this.f2286e.f2264j, fArr);
            i2 = ((int) fArr[0]) + this.f2286e.f2263i;
        }
        this.f2286e.f2255a.breakText(str.substring(0, length2), true, this.f2286e.f2264j, fArr);
        int i3 = ((int) fArr[0]) + this.f2286e.f2263i;
        int i4 = (this.f2286e.f2260f * size) + this.f2286e.f2262h + this.f2286e.f2261g + this.f2286e.f2259e;
        this.f2297p.set(i2 - 5, i4 - 5, i3 + 5, this.f2286e.f2258d + i4);
        postInvalidate();
        if (motionEvent.getAction() == 1) {
            int i5 = 0;
            int length3 = 0;
            while (i5 < size) {
                try {
                    length = ((String) this.f2286e.f2270p.get(i5)).getBytes("utf-8").length + length3;
                } catch (Exception e) {
                    length = length3;
                }
                i5++;
                length3 = length;
            }
            try {
                length3 += str.substring(0, iM667b).getBytes("utf-8").length + this.f2286e.f2268n;
            } catch (Exception e2) {
            }
            DialogC0607e dialogC0607e = new DialogC0607e(this.f2285d);
            dialogC0607e.m1511a(strTrim);
            dialogC0607e.m1509a(length3);
            dialogC0607e.m1510a(this.f2284c);
            dialogC0607e.show();
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m1449b() {
        try {
            if (this.f2300s[0] != null) {
                this.f2300s[0].recycle();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            if (this.f2300s[1] != null) {
                this.f2300s[1].recycle();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        this.f2300s = null;
        this.f2290i = null;
        this.f2291j = null;
    }

    /* JADX INFO: renamed from: b */
    public boolean m1450b(float f, float f2) {
        return f < ((float) this.f2286e.f2263i) || f > ((float) (this.f2287f - this.f2286e.f2263i));
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.f2293l.computeScrollOffset()) {
            float f = this.f2294m.x;
            this.f2294m.x = this.f2293l.getCurrX();
            Point point = this.f2295n;
            point.x = ((int) (f - this.f2294m.x)) + point.x;
            postInvalidate();
        }
    }

    public Bitmap getBitmaps() {
        Bitmap bitmap = this.f2300s[this.f2301t ? (char) 0 : (char) 1];
        this.f2301t = this.f2301t ? false : true;
        return bitmap;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        switch (this.f2282a) {
            case 0:
                canvas.drawBitmap(this.f2300s[this.f2301t ? 1 : 0], 0.0f, 0.0f, this.f2292k);
                break;
            case 1:
                if (!this.f2299r) {
                    int i = -(this.f2295n.x >= 0 ? this.f2295n.x : 0);
                    if (this.f2290i != null) {
                        canvas.drawBitmap(this.f2290i, i, 0.0f, this.f2292k);
                    }
                    if (this.f2291j != null && i != 0) {
                        canvas.drawBitmap(this.f2291j, i + this.f2287f, 0.0f, this.f2292k);
                    }
                } else {
                    int i2 = -(this.f2295n.x <= 0 ? this.f2295n.x : 0);
                    if (this.f2290i != null) {
                        canvas.drawBitmap(this.f2290i, i2, 0.0f, this.f2292k);
                    }
                    if (this.f2291j != null && i2 != 0) {
                        canvas.drawBitmap(this.f2291j, i2 - this.f2287f, 0.0f, this.f2292k);
                    }
                }
                break;
        }
        if (this.f2283b) {
            canvas.drawRect(this.f2297p, this.f2296o);
        }
    }

    public void setBitmaps(boolean z) {
        if (z) {
            this.f2290i = this.f2300s[this.f2301t ? (char) 0 : (char) 1];
            this.f2291j = this.f2300s[this.f2301t ? (char) 1 : (char) 0];
        } else {
            this.f2290i = this.f2300s[this.f2301t ? (char) 1 : (char) 0];
            this.f2291j = null;
        }
        this.f2295n.x = 0;
    }
}
