package com.ghosun.dict.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.p014a.C0206a;
import com.android.p019e.C0217a;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p023a.C0238o;
import com.ghosun.dict.p027d.C0500f;
import com.ghosun.dict.p030e.C0541y;
import com.ghosun.dict.p031f.C0561ar;
import com.tencent.p037mm.sdk.ConstantsUI;

/* JADX INFO: loaded from: classes.dex */
public class WordByTalksActivity extends Activity implements View.OnClickListener, AbsListView.OnScrollListener, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public MyApplication f1071a;

    /* JADX INFO: renamed from: b */
    int f1072b = -1;

    /* JADX INFO: renamed from: c */
    int f1073c = 0;

    /* JADX INFO: renamed from: d */
    boolean f1074d = false;

    /* JADX INFO: renamed from: e */
    Context f1075e;

    /* JADX INFO: renamed from: f */
    private LinearLayout f1076f;

    /* JADX INFO: renamed from: g */
    private RelativeLayout f1077g;

    /* JADX INFO: renamed from: h */
    private TextView f1078h;

    /* JADX INFO: renamed from: i */
    private ImageButton f1079i;

    /* JADX INFO: renamed from: j */
    private ImageButton f1080j;

    /* JADX INFO: renamed from: k */
    private ListView f1081k;

    /* JADX INFO: renamed from: l */
    C0206a f1082l;

    /* JADX INFO: renamed from: a */
    private void m1011a() {
        AsyncTaskC0298ca asyncTaskC0298ca = new AsyncTaskC0298ca(this, this.f1075e, false);
        if (MyApplication.f617n.gu_id > 0) {
            asyncTaskC0298ca.m708a("user_id", String.valueOf(MyApplication.f617n.gu_id));
        }
        asyncTaskC0298ca.m708a("start", String.valueOf(this.f1073c * 20));
        asyncTaskC0298ca.m708a("end", String.valueOf((this.f1073c * 20) + 20));
        asyncTaskC0298ca.f565i = "http://dict.dicts.cn/dict/service/Dict/GetWxArticles.svc";
        asyncTaskC0298ca.m710a();
    }

    /* JADX INFO: renamed from: b */
    private void m1013b() {
        AsyncTaskC0299cb asyncTaskC0299cb = new AsyncTaskC0299cb(this, this.f1075e, false);
        asyncTaskC0299cb.m708a("ac_id", String.valueOf(this.f1072b));
        asyncTaskC0299cb.m708a("start", String.valueOf(this.f1073c * 20));
        asyncTaskC0299cb.m708a("end", String.valueOf((this.f1073c * 20) + 20));
        asyncTaskC0299cb.f565i = "http://dict.dicts.cn/dict/service/Dict/GetWxArticlesByAccount.svc";
        asyncTaskC0299cb.m710a();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.titlebar_left /* 2131099806 */:
                finish();
                break;
            case R.id.titlebar_right /* 2131099909 */:
                startActivity(new Intent(this.f1075e, (Class<?>) WordByTalkTypesActivity.class));
                break;
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f1071a = (MyApplication) getApplication();
        this.f1075e = this;
        setContentView(R.layout.activity_titlebar_imgbtn_tv_imgbtn_listview);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f1076f = (LinearLayout) findViewById(R.id.background);
        this.f1076f.setBackgroundResource(myApplication.m759c().m1380a());
        this.f1077g = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f1077g.setBackgroundResource(myApplication.m759c().f2039b);
        this.f1078h = (TextView) findViewById(R.id.titlebar_center);
        this.f1078h.setText("词汇杂谈");
        this.f1078h.setVisibility(0);
        this.f1079i = (ImageButton) findViewById(R.id.titlebar_left);
        this.f1079i.setVisibility(0);
        this.f1079i.setOnClickListener(this);
        this.f1080j = (ImageButton) findViewById(R.id.titlebar_right);
        this.f1080j.setImageResource(R.drawable.bt_next_1);
        this.f1080j.setVisibility(0);
        this.f1080j.setOnClickListener(this);
        this.f1081k = (ListView) findViewById(R.id.ListView1);
        this.f1082l = new C0206a(this, this.f1081k, C0541y.class);
        this.f1081k.setAdapter((ListAdapter) this.f1082l);
        this.f1081k.setOnItemClickListener(this);
        this.f1081k.setOnScrollListener(this);
        this.f1081k.setDivider(getResources().getDrawable(myApplication.m759c().m1386c()));
        this.f1081k.setDividerHeight(1);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        C0561ar c0561ar = (C0561ar) this.f1082l.getItem(i);
        C0238o c0238o = new C0238o(this.f1075e);
        c0561ar.read_type = 1;
        c0238o.m880b(c0561ar);
        this.f1082l.notifyDataSetChanged();
        Intent intent = new Intent(this.f1075e, (Class<?>) Browser.class);
        intent.putExtra("url", c0561ar.a_url);
        intent.putExtra("title", "词汇杂谈");
        intent.putExtra("wx_share_title", ConstantsUI.PREF_FILE_PATH);
        startActivity(intent);
    }

    @Override // android.app.Activity
    protected void onResume() {
        long j = 0;
        super.onResume();
        int i = MyApplication.f546b.getInt("GetWxArticleAccount_ac_id", 0);
        if (this.f1072b != i || this.f1072b == -1) {
            long j2 = MyApplication.f546b.getLong("WxArticlelastTime", 0L);
            if (this.f1072b == i || this.f1072b == -1) {
                j = j2;
            } else {
                this.f1082l.m672a();
                this.f1073c = 0;
                this.f1074d = true;
            }
            this.f1072b = i;
            C0238o c0238o = new C0238o(this.f1075e);
            c0238o.m879b();
            this.f1082l.m676a(c0238o.m878b(this.f1072b));
            this.f1074d = true;
            if (!C0217a.m728a(this.f1075e) || System.currentTimeMillis() - j <= 300000) {
                return;
            }
            this.f1074d = false;
            if (this.f1072b == 0) {
                m1011a();
            } else {
                m1013b();
            }
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
        if (absListView.getLastVisiblePosition() == absListView.getCount() - 1 && i == 0 && C0217a.m728a(this.f1075e) && this.f1074d && this.f1073c >= 0) {
            this.f1074d = false;
            if (this.f1072b == 0) {
                m1011a();
            } else {
                m1013b();
            }
        }
    }
}
