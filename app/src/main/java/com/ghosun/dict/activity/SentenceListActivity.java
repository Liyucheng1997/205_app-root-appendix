package com.ghosun.dict.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.p014a.C0206a;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p027d.C0500f;
import com.ghosun.dict.p030e.C0533q;

/* JADX INFO: loaded from: classes.dex */
public class SentenceListActivity extends Activity implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public MyApplication f954a;

    /* JADX INFO: renamed from: b */
    int f955b;

    /* JADX INFO: renamed from: c */
    String f956c;

    /* JADX INFO: renamed from: d */
    Context f957d;

    /* JADX INFO: renamed from: e */
    private LinearLayout f958e;

    /* JADX INFO: renamed from: f */
    private RelativeLayout f959f;

    /* JADX INFO: renamed from: g */
    private TextView f960g;

    /* JADX INFO: renamed from: h */
    private ImageButton f961h;

    /* JADX INFO: renamed from: i */
    private ImageButton f962i;

    /* JADX INFO: renamed from: j */
    private ListView f963j;

    /* JADX INFO: renamed from: k */
    C0206a f964k;

    /* JADX INFO: renamed from: a */
    private void m987a() {
        AsyncTaskC0286bp asyncTaskC0286bp = new AsyncTaskC0286bp(this, this.f957d, false);
        asyncTaskC0286bp.m708a("word_id", String.valueOf(this.f955b + 1));
        asyncTaskC0286bp.m708a("word", this.f956c);
        asyncTaskC0286bp.f565i = "http://dict.dicts.cn/dict/service/Dict/GetSentences.svc";
        asyncTaskC0286bp.m710a();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.titlebar_left /* 2131099806 */:
                finish();
                break;
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f955b = getIntent().getIntExtra("word_id", 0);
        this.f956c = getIntent().getStringExtra("word");
        this.f954a = (MyApplication) getApplication();
        this.f957d = this;
        setContentView(R.layout.activity_titlebar_imgbtn_tv_imgbtn_listview);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f958e = (LinearLayout) findViewById(R.id.background);
        this.f958e.setBackgroundResource(myApplication.m759c().m1380a());
        this.f959f = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f959f.setBackgroundResource(myApplication.m759c().f2039b);
        this.f960g = (TextView) findViewById(R.id.titlebar_center);
        this.f960g.setText("经典例句");
        this.f960g.setVisibility(0);
        this.f961h = (ImageButton) findViewById(R.id.titlebar_left);
        this.f961h.setVisibility(0);
        this.f961h.setOnClickListener(this);
        this.f962i = (ImageButton) findViewById(R.id.titlebar_right);
        this.f962i.setImageResource(R.drawable.bt_next_1);
        this.f962i.setVisibility(8);
        this.f962i.setOnClickListener(this);
        this.f963j = (ListView) findViewById(R.id.ListView1);
        this.f964k = new C0206a(this, this.f963j, C0533q.class);
        this.f963j.setAdapter((ListAdapter) this.f964k);
        this.f963j.setDivider(getResources().getDrawable(myApplication.m759c().f2039b));
        this.f963j.setDividerHeight(1);
        m987a();
    }
}
