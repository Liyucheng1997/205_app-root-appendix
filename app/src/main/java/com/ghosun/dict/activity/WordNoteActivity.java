package com.ghosun.dict.activity;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.CompoundButton;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.p014a.C0206a;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p027d.C0500f;
import com.ghosun.dict.p030e.ViewOnClickListenerC0512af;
import com.p013a.C0201b;
import com.p013a.C0203d;
import com.tencent.p037mm.sdk.ConstantsUI;

/* JADX INFO: loaded from: classes.dex */
public class WordNoteActivity extends Activity implements View.OnClickListener, CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: A */
    String f1491A;

    /* JADX INFO: renamed from: a */
    public MyApplication f1492a;

    /* JADX INFO: renamed from: b */
    public int f1493b;

    /* JADX INFO: renamed from: c */
    public int f1494c;

    /* JADX INFO: renamed from: d */
    long f1495d = 0;

    /* JADX INFO: renamed from: e */
    public boolean f1496e = false;

    /* JADX INFO: renamed from: f */
    AdapterView.OnItemClickListener f1497f = new C0412gg(this);

    /* JADX INFO: renamed from: g */
    int f1498g = 0;

    /* JADX INFO: renamed from: h */
    boolean f1499h = false;

    /* JADX INFO: renamed from: i */
    AbsListView.OnScrollListener f1500i = new C0413gh(this);

    /* JADX INFO: renamed from: j */
    AdapterView.OnItemClickListener f1501j = new C0414gi(this);

    /* JADX INFO: renamed from: k */
    int f1502k = 0;

    /* JADX INFO: renamed from: l */
    boolean f1503l = false;

    /* JADX INFO: renamed from: m */
    AbsListView.OnScrollListener f1504m = new C0415gj(this);

    /* JADX INFO: renamed from: n */
    Context f1505n;

    /* JADX INFO: renamed from: o */
    private LinearLayout f1506o;

    /* JADX INFO: renamed from: p */
    private RelativeLayout f1507p;

    /* JADX INFO: renamed from: q */
    private TextView f1508q;

    /* JADX INFO: renamed from: r */
    private ImageButton f1509r;

    /* JADX INFO: renamed from: s */
    private ImageButton f1510s;

    /* JADX INFO: renamed from: t */
    private RadioButton f1511t;

    /* JADX INFO: renamed from: u */
    private RadioButton f1512u;

    /* JADX INFO: renamed from: v */
    private ListView f1513v;

    /* JADX INFO: renamed from: w */
    private ListView f1514w;

    /* JADX INFO: renamed from: x */
    C0206a f1515x;

    /* JADX INFO: renamed from: y */
    C0206a f1516y;

    /* JADX INFO: renamed from: z */
    int f1517z;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m1220a() {
        AsyncTaskC0417gl asyncTaskC0417gl = new AsyncTaskC0417gl(this, this.f1505n, false);
        String strM658a = new C0201b().m658a("yyyyMMddHHmmss");
        String str = String.valueOf("20170808gwd888") + strM658a;
        String str2 = String.valueOf(this.f1491A) + "20170808gwd888";
        asyncTaskC0417gl.m708a("version", "1");
        try {
            asyncTaskC0417gl.m708a("securities", C0203d.m662a(str.getBytes()));
            asyncTaskC0417gl.m708a("word", C0203d.m662a(str2.getBytes()));
        } catch (Exception e) {
            e.printStackTrace();
        }
        asyncTaskC0417gl.m708a("pubkey", strM658a);
        asyncTaskC0417gl.m708a("userId", ConstantsUI.PREF_FILE_PATH);
        asyncTaskC0417gl.m708a("wordId", String.valueOf(this.f1517z));
        asyncTaskC0417gl.m708a("start", String.valueOf(this.f1498g * 10));
        asyncTaskC0417gl.m708a("end", String.valueOf((this.f1498g * 10) + 10));
        asyncTaskC0417gl.f565i = "http://dict.dicts.cn/dict/service/Dict/GetNotes.svc";
        asyncTaskC0417gl.m710a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m1222b() {
        AsyncTaskC0418gm asyncTaskC0418gm = new AsyncTaskC0418gm(this, this.f1505n, false);
        asyncTaskC0418gm.m708a("userId", String.valueOf(MyApplication.f617n.gu_id));
        asyncTaskC0418gm.m708a("wordId", String.valueOf(this.f1517z));
        asyncTaskC0418gm.m708a("start", String.valueOf(this.f1502k * 10));
        asyncTaskC0418gm.m708a("end", String.valueOf((this.f1502k * 10) + 10));
        asyncTaskC0418gm.f565i = "http://dict.dicts.cn/dict/service/Dict/GetNotes.svc";
        asyncTaskC0418gm.m710a();
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        if (z) {
            switch (compoundButton.getId()) {
                case R.id.radio0 /* 2131099727 */:
                    this.f1513v.setVisibility(0);
                    this.f1514w.setVisibility(8);
                    if (this.f1515x.getCount() <= 0) {
                        this.f1498g = 0;
                        this.f1499h = false;
                        m1220a();
                    }
                    break;
                case R.id.radio1 /* 2131099728 */:
                    this.f1514w.setVisibility(0);
                    this.f1513v.setVisibility(8);
                    if (MyApplication.f617n.gu_id <= 0) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(this.f1505n);
                        builder.setCancelable(true);
                        builder.setTitle("未登录");
                        builder.setMessage("是否登录？");
                        builder.setPositiveButton("登录", new DialogInterfaceOnClickListenerC0416gk(this));
                        builder.setNegativeButton("取消", (DialogInterface.OnClickListener) null);
                        builder.show();
                    } else if (this.f1516y.getCount() <= 0) {
                        this.f1502k = 0;
                        this.f1503l = false;
                        m1222b();
                    }
                    break;
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.titlebar_left /* 2131099806 */:
                finish();
                break;
            case R.id.titlebar_right /* 2131099909 */:
                if (MyApplication.f617n.gu_id > 0) {
                    Intent intent = new Intent(this.f1505n, (Class<?>) WordNoteAddActivity.class);
                    intent.putExtra("wordId", this.f1517z);
                    intent.putExtra("word", this.f1491A);
                    startActivity(intent);
                } else {
                    startActivity(new Intent(this.f1505n, (Class<?>) LoginActivity.class));
                }
                break;
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f1492a = (MyApplication) getApplication();
        this.f1505n = this;
        this.f1517z = getIntent().getIntExtra("wordId", 0);
        this.f1491A = getIntent().getStringExtra("word");
        this.f1493b = (int) getResources().getDimension(R.dimen.wordnote_iv_w);
        this.f1494c = MyApplication.f545a.widthPixels / 4;
        setContentView(R.layout.activity_wordnote);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f1506o = (LinearLayout) findViewById(R.id.background);
        this.f1506o.setBackgroundResource(myApplication.m759c().m1380a());
        this.f1507p = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f1507p.setBackgroundResource(myApplication.m759c().f2039b);
        this.f1508q = (TextView) findViewById(R.id.titlebar_center);
        this.f1508q.setText("单词笔记");
        this.f1508q.setVisibility(0);
        this.f1509r = (ImageButton) findViewById(R.id.titlebar_left);
        this.f1509r.setVisibility(0);
        this.f1509r.setOnClickListener(this);
        this.f1510s = (ImageButton) findViewById(R.id.titlebar_right);
        this.f1510s.setImageResource(R.drawable.bt_add_1);
        this.f1510s.setVisibility(0);
        this.f1510s.setOnClickListener(this);
        this.f1511t = (RadioButton) findViewById(R.id.radio0);
        this.f1512u = (RadioButton) findViewById(R.id.radio1);
        this.f1511t.setOnCheckedChangeListener(this);
        this.f1512u.setOnCheckedChangeListener(this);
        this.f1513v = (ListView) findViewById(R.id.listView1);
        this.f1515x = new C0206a(this, this.f1513v, ViewOnClickListenerC0512af.class);
        this.f1513v.setAdapter((ListAdapter) this.f1515x);
        this.f1513v.setOnItemClickListener(this.f1497f);
        this.f1513v.setOnScrollListener(this.f1500i);
        this.f1514w = (ListView) findViewById(R.id.listView2);
        this.f1516y = new C0206a(this, this.f1514w, ViewOnClickListenerC0512af.class);
        this.f1514w.setAdapter((ListAdapter) this.f1516y);
        this.f1514w.setOnItemClickListener(this.f1501j);
        this.f1514w.setOnScrollListener(this.f1504m);
        this.f1513v.setDivider(getResources().getDrawable(myApplication.m759c().m1386c()));
        this.f1513v.setDividerHeight(1);
        this.f1514w.setDivider(getResources().getDrawable(myApplication.m759c().m1386c()));
        this.f1514w.setDividerHeight(1);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.f1496e) {
            this.f1496e = false;
            return;
        }
        C0201b c0201b = new C0201b();
        if (c0201b.m660b() - this.f1495d >= 300000) {
            this.f1495d = c0201b.m660b();
            this.f1502k = 0;
            this.f1498g = 0;
            this.f1503l = true;
            this.f1499h = true;
            this.f1515x.m677b();
            this.f1516y.m677b();
            if (this.f1511t.isChecked()) {
                this.f1513v.setVisibility(0);
                this.f1514w.setVisibility(8);
                this.f1499h = false;
                m1220a();
                return;
            }
            if (MyApplication.f617n.gu_id <= 0) {
                startActivity(new Intent(this.f1505n, (Class<?>) LoginActivity.class));
                return;
            }
            this.f1514w.setVisibility(0);
            this.f1513v.setVisibility(8);
            this.f1503l = false;
            m1222b();
        }
    }
}
