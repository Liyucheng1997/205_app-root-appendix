package com.ghosun.dict.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p023a.C0236m;
import com.ghosun.dict.p027d.C0500f;
import com.ghosun.dict.p031f.C0559ap;
import com.p013a.C0201b;
import com.tencent.p037mm.sdk.platformtools.FilePathGenerator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class RememberActivity extends Activity implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public MyApplication f924a;

    /* JADX INFO: renamed from: b */
    private Context f925b;

    /* JADX INFO: renamed from: c */
    private LinearLayout f926c;

    /* JADX INFO: renamed from: d */
    private RelativeLayout f927d;

    /* JADX INFO: renamed from: e */
    private TextView f928e;

    /* JADX INFO: renamed from: f */
    private ImageButton f929f;

    /* JADX INFO: renamed from: g */
    private Button f930g;

    /* JADX INFO: renamed from: h */
    private TextView f931h;

    /* JADX INFO: renamed from: i */
    private TextView f932i;

    /* JADX INFO: renamed from: j */
    private Button f933j;

    /* JADX INFO: renamed from: k */
    private Button f934k;

    /* JADX INFO: renamed from: l */
    private Button f935l;

    /* JADX INFO: renamed from: m */
    private TextView f936m;

    /* JADX INFO: renamed from: n */
    private ProgressBar f937n;

    /* JADX INFO: renamed from: o */
    private Button f938o;

    /* JADX INFO: renamed from: p */
    private Button f939p;

    /* JADX INFO: renamed from: q */
    private boolean f940q = false;

    /* JADX INFO: renamed from: r */
    private List f941r = new ArrayList();

    /* JADX INFO: renamed from: s */
    private C0559ap f942s = null;

    /* JADX INFO: renamed from: a */
    private void m981a(boolean z) {
        int iIndexOf;
        if (z) {
            iIndexOf = this.f941r.indexOf(this.f942s) + 1;
            if (iIndexOf >= this.f941r.size()) {
                Toast.makeText(this.f925b, "已经是最后一条了", 0).show();
                return;
            }
        } else {
            iIndexOf = this.f941r.indexOf(this.f942s) - 1;
            if (iIndexOf < 0) {
                Toast.makeText(this.f925b, "已经是第一条了", 0).show();
                return;
            }
        }
        int i = iIndexOf;
        this.f942s = (C0559ap) this.f941r.get(i);
        this.f931h.setText(this.f942s.word);
        this.f932i.setText(this.f942s.meaning);
        this.f936m.setText(String.valueOf(i + 1) + FilePathGenerator.ANDROID_DIR_SEP + this.f941r.size());
        this.f937n.setProgress(i);
        if (this.f940q) {
            this.f930g.setText("隐藏翻译");
            this.f932i.setVisibility(0);
            this.f933j.setText("隐藏翻译");
        } else {
            this.f930g.setText("显示翻译");
            this.f932i.setVisibility(4);
            this.f933j.setText("显示翻译");
        }
        if (this.f942s.remember_date > new C0201b().m656a(1).m657a(0, 0, 0).m660b()) {
            this.f938o.setClickable(true);
        }
        if (this.f942s.remember_level == 1) {
            this.f939p.setClickable(false);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        switch (view.getId()) {
            case R.id.button1 /* 2131099661 */:
                switch (this.f932i.getVisibility()) {
                    case 0:
                        this.f933j.setText("显示翻译");
                        this.f932i.setVisibility(4);
                        break;
                    case 4:
                        this.f933j.setText("隐藏翻译");
                        this.f932i.setVisibility(0);
                        break;
                }
                break;
            case R.id.button2 /* 2131099741 */:
                m981a(false);
                break;
            case R.id.button4 /* 2131099742 */:
                if (this.f942s.remember_date <= new C0201b().m656a(1).m657a(0, 0, 0).m660b()) {
                    if (this.f942s.remember_level <= 1 || this.f942s.remember_level == 2) {
                        i = 1;
                    } else if (this.f942s.remember_level == 3 || this.f942s.remember_level == 4 || this.f942s.remember_level == 5) {
                        i = 2;
                    } else if (this.f942s.remember_level == 6) {
                        i = 5;
                    } else {
                        i = this.f942s.remember_level == 7 ? 7 : 10;
                    }
                    this.f942s.remember_level++;
                    this.f942s.remember_date = new C0201b().m660b() + ((long) (i * 86400000));
                    new C0236m(this.f925b).m867b(this.f942s);
                    m981a(true);
                }
                break;
            case R.id.button3 /* 2131099743 */:
                m981a(true);
                break;
            case R.id.button5 /* 2131099745 */:
                if (this.f942s.remember_level != 1) {
                    this.f942s.remember_level = 1;
                    new C0236m(this.f925b).m867b(this.f942s);
                    m981a(true);
                }
                break;
            case R.id.titlebar_left /* 2131099806 */:
                finish();
                break;
            case R.id.titlebar_right /* 2131099909 */:
                this.f940q = this.f940q ? false : true;
                if (!this.f940q) {
                    this.f930g.setText("显示翻译");
                    this.f932i.setVisibility(4);
                    this.f933j.setText("显示翻译");
                } else {
                    this.f930g.setText("隐藏翻译");
                    this.f932i.setVisibility(0);
                    this.f933j.setText("隐藏翻译");
                }
                break;
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f924a = (MyApplication) getApplication();
        this.f925b = this;
        setContentView(R.layout.activity_remember);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f926c = (LinearLayout) findViewById(R.id.background);
        this.f926c.setBackgroundResource(myApplication.m759c().m1380a());
        this.f927d = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f927d.setBackgroundResource(myApplication.m759c().f2039b);
        this.f928e = (TextView) findViewById(R.id.titlebar_center);
        this.f928e.setText(" ");
        this.f928e.setVisibility(0);
        this.f929f = (ImageButton) findViewById(R.id.titlebar_left);
        this.f929f.setVisibility(0);
        this.f929f.setOnClickListener(this);
        this.f930g = (Button) findViewById(R.id.titlebar_right);
        this.f930g.setBackgroundResource(myApplication.m759c().f2041d);
        this.f930g.setText("显示翻译");
        this.f930g.setVisibility(0);
        this.f930g.setOnClickListener(this);
        this.f931h = (TextView) findViewById(R.id.textView1);
        this.f932i = (TextView) findViewById(R.id.textView2);
        this.f933j = (Button) findViewById(R.id.button1);
        this.f933j.setOnClickListener(this);
        this.f934k = (Button) findViewById(R.id.button2);
        this.f934k.setOnClickListener(this);
        this.f935l = (Button) findViewById(R.id.button3);
        this.f935l.setOnClickListener(this);
        this.f936m = (TextView) findViewById(R.id.textView3);
        this.f937n = (ProgressBar) findViewById(R.id.progressBar1);
        this.f938o = (Button) findViewById(R.id.button4);
        this.f938o.setOnClickListener(this);
        this.f939p = (Button) findViewById(R.id.button5);
        this.f939p.setOnClickListener(this);
        this.f933j.setBackgroundResource(myApplication.m759c().f2041d);
        this.f934k.setBackgroundResource(myApplication.m759c().f2041d);
        this.f935l.setBackgroundResource(myApplication.m759c().f2041d);
        this.f938o.setBackgroundResource(myApplication.m759c().f2041d);
        this.f939p.setBackgroundResource(myApplication.m759c().f2041d);
        long jM660b = new C0201b().m656a(1).m657a(0, 0, 0).m660b();
        int size = myApplication.m758b().f2066e.size();
        for (int i = 0; i < size; i++) {
            C0559ap c0559ap = (C0559ap) myApplication.m758b().f2066e.get(i);
            if (c0559ap.remember_level <= 0 || c0559ap.remember_date <= 0) {
                this.f941r.add(c0559ap);
            } else if (c0559ap.remember_level <= 1000 && c0559ap.remember_date < jM660b) {
                this.f941r.add(c0559ap);
            }
        }
        this.f937n.setMax(this.f941r.size() - 1);
        m981a(true);
    }
}
