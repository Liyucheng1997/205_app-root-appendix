package com.ghosun.dict.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.p014a.C0206a;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p027d.C0500f;
import com.ghosun.dict.p030e.C0529m;
import com.ghosun.dict.p031f.C0582v;
import com.tencent.p037mm.sdk.ConstantsUI;

/* JADX INFO: loaded from: classes.dex */
public class NetBookLibActivity extends Activity implements View.OnClickListener, AbsListView.OnScrollListener, AdapterView.OnItemClickListener, RadioGroup.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a */
    public MyApplication f866a;

    /* JADX INFO: renamed from: b */
    Context f867b;

    /* JADX INFO: renamed from: c */
    private LinearLayout f868c;

    /* JADX INFO: renamed from: d */
    private RelativeLayout f869d;

    /* JADX INFO: renamed from: e */
    private TextView f870e;

    /* JADX INFO: renamed from: f */
    private ImageButton f871f;

    /* JADX INFO: renamed from: g */
    private Button f872g;

    /* JADX INFO: renamed from: h */
    private RadioGroup f873h;

    /* JADX INFO: renamed from: i */
    private ListView f874i;

    /* JADX INFO: renamed from: j */
    C0206a f875j;

    /* JADX INFO: renamed from: k */
    C0272bb f876k;

    /* JADX INFO: renamed from: l */
    private C0272bb[] f877l = {new C0272bb(this, 1), new C0272bb(this, 3), new C0272bb(this, 2)};

    /* JADX INFO: renamed from: a */
    private void m957a(C0272bb c0272bb) {
        AsyncTaskC0271ba asyncTaskC0271ba = new AsyncTaskC0271ba(this, this.f867b, false, c0272bb);
        asyncTaskC0271ba.m708a("type_id", String.valueOf(c0272bb.f1624a));
        asyncTaskC0271ba.m708a("start", String.valueOf(c0272bb.f1625b * 20));
        asyncTaskC0271ba.m708a("end", String.valueOf((c0272bb.f1625b * 20) + 20));
        asyncTaskC0271ba.f565i = "http://dict.dicts.cn/dict/service/Dict/GetBooks.svc";
        asyncTaskC0271ba.m712a(true);
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int i) {
        switch (i) {
            case R.id.radio0 /* 2131099727 */:
                this.f876k = this.f877l[0];
                break;
            case R.id.radio1 /* 2131099728 */:
                this.f876k = this.f877l[1];
                break;
            case R.id.radio2 /* 2131099729 */:
                this.f876k = this.f877l[2];
                break;
        }
        this.f875j.m676a(this.f876k.f1627d);
        if (this.f876k.f1625b == 0) {
            m957a(this.f876k);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
        finish();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f866a = (MyApplication) getApplicationContext();
        this.f867b = this;
        setContentView(R.layout.activity_netbooklib);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f868c = (LinearLayout) findViewById(R.id.background);
        this.f868c.setBackgroundResource(myApplication.m759c().m1380a());
        this.f869d = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f869d.setBackgroundResource(myApplication.m759c().f2039b);
        this.f870e = (TextView) findViewById(R.id.titlebar_center);
        this.f870e.setText("下载");
        this.f870e.setVisibility(0);
        this.f871f = (ImageButton) findViewById(R.id.titlebar_left);
        this.f871f.setVisibility(0);
        this.f871f.setOnClickListener(this);
        this.f872g = (Button) findViewById(R.id.titlebar_right);
        this.f872g.setBackgroundResource(myApplication.m759c().f2041d);
        this.f872g.setText(ConstantsUI.PREF_FILE_PATH);
        this.f872g.setVisibility(8);
        this.f872g.setOnClickListener(this);
        this.f873h = (RadioGroup) findViewById(R.id.radioGroup1);
        this.f873h.setOnCheckedChangeListener(this);
        this.f874i = (ListView) findViewById(R.id.ListView1);
        this.f875j = new C0206a(this, this.f874i, C0529m.class);
        this.f874i.setAdapter((ListAdapter) this.f875j);
        this.f874i.setOnItemClickListener(this);
        this.f874i.setOnScrollListener(this);
        this.f874i.setDivider(getResources().getDrawable(myApplication.m759c().m1386c()));
        this.f874i.setDividerHeight(1);
        this.f873h.setBackgroundResource(myApplication.m759c().f2041d);
        this.f876k = this.f877l[0];
        this.f876k.f1626c = false;
        m957a(this.f876k);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        C0582v c0582v = (C0582v) this.f875j.getItem(i);
        Intent intent = new Intent(this.f867b, (Class<?>) NetBookLibDownActivity.class);
        intent.putExtra("NetBookVo", c0582v);
        startActivity(intent);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
        if (absListView.getLastVisiblePosition() == absListView.getCount() - 1 && i == 0 && this.f876k.f1626c && this.f876k.f1625b >= 0) {
            this.f876k.f1626c = false;
            m957a(this.f876k);
        }
    }
}
