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
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;

/* JADX INFO: renamed from: com.ghosun.dict.c.a */
/* JADX INFO: loaded from: classes.dex */
public class C0474a extends PopupWindow {

    /* JADX INFO: renamed from: a */
    public View f1915a;

    /* JADX INFO: renamed from: b */
    public CheckBox f1916b;

    /* JADX INFO: renamed from: c */
    public CheckBox f1917c;

    /* JADX INFO: renamed from: d */
    public CheckBox f1918d;

    /* JADX INFO: renamed from: e */
    public CheckBox f1919e;

    /* JADX INFO: renamed from: f */
    public CheckBox f1920f;

    /* JADX INFO: renamed from: g */
    public CheckBox f1921g;

    /* JADX INFO: renamed from: h */
    public CheckBox f1922h;

    /* JADX INFO: renamed from: i */
    public CheckBox f1923i;

    /* JADX INFO: renamed from: j */
    public CheckBox f1924j;

    /* JADX INFO: renamed from: k */
    public CheckBox f1925k;

    /* JADX INFO: renamed from: l */
    public CheckBox f1926l;

    /* JADX INFO: renamed from: m */
    public CheckBox f1927m;

    /* JADX INFO: renamed from: n */
    public CheckBox f1928n;

    /* JADX INFO: renamed from: o */
    public CheckBox f1929o;

    /* JADX INFO: renamed from: p */
    public CheckBox f1930p;

    /* JADX INFO: renamed from: q */
    private Context f1931q;

    /* JADX INFO: renamed from: r */
    private Resources f1932r;

    /* JADX INFO: renamed from: s */
    private LayoutInflater f1933s;

    /* JADX INFO: renamed from: t */
    private CompoundButton.OnCheckedChangeListener f1934t;

    public C0474a(Context context, View view, CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        super(context);
        this.f1931q = context;
        this.f1932r = context.getResources();
        this.f1933s = LayoutInflater.from(context);
        setBackgroundDrawable(new BitmapDrawable());
        setWidth(-2);
        setHeight(-2);
        setFocusable(true);
        setOutsideTouchable(true);
        View viewInflate = this.f1933s.inflate(R.layout.pop_dictmenu, (ViewGroup) null);
        setContentView(viewInflate);
        this.f1934t = onCheckedChangeListener;
        this.f1916b = (CheckBox) viewInflate.findViewById(R.id.checkBoxxszych);
        this.f1916b.setOnCheckedChangeListener(onCheckedChangeListener);
        this.f1917c = (CheckBox) viewInflate.findViewById(R.id.checkBoxxscz);
        this.f1917c.setOnCheckedChangeListener(onCheckedChangeListener);
        this.f1918d = (CheckBox) viewInflate.findViewById(R.id.checkBoxzxsksch);
        this.f1918d.setOnCheckedChangeListener(onCheckedChangeListener);
        this.f1919e = (CheckBox) viewInflate.findViewById(R.id.checkBoxgk);
        this.f1919e.setOnCheckedChangeListener(onCheckedChangeListener);
        this.f1920f = (CheckBox) viewInflate.findViewById(R.id.checkBoxsj);
        this.f1920f.setOnCheckedChangeListener(onCheckedChangeListener);
        this.f1921g = (CheckBox) viewInflate.findViewById(R.id.checkBoxlj);
        this.f1921g.setOnCheckedChangeListener(onCheckedChangeListener);
        this.f1922h = (CheckBox) viewInflate.findViewById(R.id.checkBoxzs);
        this.f1922h.setOnCheckedChangeListener(onCheckedChangeListener);
        this.f1923i = (CheckBox) viewInflate.findViewById(R.id.checkBoxzb);
        this.f1923i.setOnCheckedChangeListener(onCheckedChangeListener);
        this.f1924j = (CheckBox) viewInflate.findViewById(R.id.checkBoxky);
        this.f1924j.setOnCheckedChangeListener(onCheckedChangeListener);
        this.f1925k = (CheckBox) viewInflate.findViewById(R.id.checkBoxys);
        this.f1925k.setOnCheckedChangeListener(onCheckedChangeListener);
        this.f1926l = (CheckBox) viewInflate.findViewById(R.id.checkBoxtf);
        this.f1926l.setOnCheckedChangeListener(onCheckedChangeListener);
        this.f1927m = (CheckBox) viewInflate.findViewById(R.id.checkBoxgre);
        this.f1927m.setOnCheckedChangeListener(onCheckedChangeListener);
        this.f1928n = (CheckBox) viewInflate.findViewById(R.id.checkBoxnxjs);
        this.f1928n.setOnCheckedChangeListener(onCheckedChangeListener);
        this.f1929o = (CheckBox) viewInflate.findViewById(R.id.checkBoxxshy);
        this.f1929o.setOnCheckedChangeListener(onCheckedChangeListener);
        this.f1930p = (CheckBox) viewInflate.findViewById(R.id.checkBoxeyes);
        this.f1930p.setOnCheckedChangeListener(onCheckedChangeListener);
        update();
        this.f1915a = view;
    }

    /* JADX INFO: renamed from: a */
    public void m1287a(View view) {
        showAsDropDown(view);
    }

    /* JADX INFO: renamed from: a */
    public void m1288a(MyApplication myApplication) {
        this.f1916b.setOnCheckedChangeListener(null);
        this.f1917c.setOnCheckedChangeListener(null);
        this.f1918d.setOnCheckedChangeListener(null);
        this.f1919e.setOnCheckedChangeListener(null);
        this.f1920f.setOnCheckedChangeListener(null);
        this.f1921g.setOnCheckedChangeListener(null);
        this.f1922h.setOnCheckedChangeListener(null);
        this.f1923i.setOnCheckedChangeListener(null);
        this.f1924j.setOnCheckedChangeListener(null);
        this.f1925k.setOnCheckedChangeListener(null);
        this.f1926l.setOnCheckedChangeListener(null);
        this.f1927m.setOnCheckedChangeListener(null);
        this.f1928n.setOnCheckedChangeListener(null);
        this.f1929o.setOnCheckedChangeListener(null);
        this.f1930p.setOnCheckedChangeListener(null);
        this.f1916b.setChecked(myApplication.m760d().m1329p());
        this.f1917c.setChecked(myApplication.m760d().m1328o());
        this.f1918d.setChecked(myApplication.m760d().m1327n());
        this.f1919e.setChecked((myApplication.m760d().f1948a & 512) == 512);
        this.f1920f.setChecked((myApplication.m760d().f1948a & 16) == 16);
        this.f1921g.setChecked((myApplication.m760d().f1948a & 8) == 8);
        this.f1922h.setChecked((myApplication.m760d().f1948a & 4) == 4);
        this.f1923i.setChecked((myApplication.m760d().f1948a & 2) == 2);
        this.f1924j.setChecked((myApplication.m760d().f1948a & 32) == 32);
        this.f1925k.setChecked((myApplication.m760d().f1948a & 256) == 256);
        this.f1926l.setChecked((myApplication.m760d().f1948a & 128) == 128);
        this.f1927m.setChecked((myApplication.m760d().f1948a & 64) == 64);
        this.f1928n.setChecked(myApplication.m760d().m1333t());
        this.f1929o.setChecked(myApplication.m760d().m1331r());
        this.f1930p.setChecked(myApplication.m759c().m1380a() == R.color.gray);
        this.f1916b.setOnCheckedChangeListener(this.f1934t);
        this.f1917c.setOnCheckedChangeListener(this.f1934t);
        this.f1918d.setOnCheckedChangeListener(this.f1934t);
        this.f1919e.setOnCheckedChangeListener(this.f1934t);
        this.f1920f.setOnCheckedChangeListener(this.f1934t);
        this.f1921g.setOnCheckedChangeListener(this.f1934t);
        this.f1922h.setOnCheckedChangeListener(this.f1934t);
        this.f1923i.setOnCheckedChangeListener(this.f1934t);
        this.f1924j.setOnCheckedChangeListener(this.f1934t);
        this.f1925k.setOnCheckedChangeListener(this.f1934t);
        this.f1926l.setOnCheckedChangeListener(this.f1934t);
        this.f1927m.setOnCheckedChangeListener(this.f1934t);
        this.f1928n.setOnCheckedChangeListener(this.f1934t);
        this.f1929o.setOnCheckedChangeListener(this.f1934t);
        this.f1930p.setOnCheckedChangeListener(this.f1934t);
        m1287a(this.f1915a);
    }
}
