package com.ghosun.dict.p026c;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;

/* JADX INFO: renamed from: com.ghosun.dict.c.b */
/* JADX INFO: loaded from: classes.dex */
public class C0475b extends PopupWindow {

    /* JADX INFO: renamed from: a */
    public View f1935a;

    /* JADX INFO: renamed from: b */
    public CheckBox f1936b;

    /* JADX INFO: renamed from: c */
    public CheckBox f1937c;

    /* JADX INFO: renamed from: d */
    public TextView f1938d;

    /* JADX INFO: renamed from: e */
    private Context f1939e;

    /* JADX INFO: renamed from: f */
    private Resources f1940f;

    /* JADX INFO: renamed from: g */
    private LayoutInflater f1941g;

    /* JADX INFO: renamed from: h */
    private CompoundButton.OnCheckedChangeListener f1942h;

    public C0475b(Context context, View view, CompoundButton.OnCheckedChangeListener onCheckedChangeListener, View.OnClickListener onClickListener) {
        super(context);
        this.f1939e = context;
        this.f1940f = context.getResources();
        this.f1941g = LayoutInflater.from(context);
        setBackgroundDrawable(new BitmapDrawable());
        setWidth(-2);
        setHeight(-2);
        setFocusable(true);
        setOutsideTouchable(true);
        View viewInflate = this.f1941g.inflate(R.layout.pop_etymamenu, (ViewGroup) null);
        setContentView(viewInflate);
        this.f1942h = onCheckedChangeListener;
        this.f1936b = (CheckBox) viewInflate.findViewById(R.id.checkBoxHidePrefix);
        this.f1936b.setOnCheckedChangeListener(onCheckedChangeListener);
        this.f1937c = (CheckBox) viewInflate.findViewById(R.id.checkBoxHideMeaning);
        this.f1937c.setOnCheckedChangeListener(onCheckedChangeListener);
        this.f1938d = (TextView) viewInflate.findViewById(R.id.TextViewFreq);
        this.f1938d.setOnClickListener(onClickListener);
        update();
        this.f1935a = view;
    }

    /* JADX INFO: renamed from: a */
    public void m1289a(View view) {
        showAsDropDown(view);
    }

    /* JADX INFO: renamed from: a */
    public void m1290a(MyApplication myApplication) {
        this.f1936b.setOnCheckedChangeListener(null);
        this.f1937c.setOnCheckedChangeListener(null);
        this.f1936b.setChecked(myApplication.m761e().m1365d());
        this.f1937c.setChecked(myApplication.m761e().m1369f());
        this.f1936b.setOnCheckedChangeListener(this.f1942h);
        this.f1937c.setOnCheckedChangeListener(this.f1942h);
        m1289a(this.f1935a);
    }
}
