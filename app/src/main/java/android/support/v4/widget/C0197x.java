package android.support.v4.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* JADX INFO: renamed from: android.support.v4.widget.x */
/* JADX INFO: loaded from: classes.dex */
public class C0197x extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: e */
    private static final int[] f519e = {R.attr.layout_weight};

    /* JADX INFO: renamed from: a */
    public float f520a;

    /* JADX INFO: renamed from: b */
    boolean f521b;

    /* JADX INFO: renamed from: c */
    boolean f522c;

    /* JADX INFO: renamed from: d */
    Paint f523d;

    public C0197x() {
        super(-1, -1);
        this.f520a = 0.0f;
    }

    public C0197x(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f520a = 0.0f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f519e);
        this.f520a = typedArrayObtainStyledAttributes.getFloat(0, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    public C0197x(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f520a = 0.0f;
    }

    public C0197x(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f520a = 0.0f;
    }
}
