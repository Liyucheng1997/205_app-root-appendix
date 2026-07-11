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
import com.ghosun.dict.p023a.C0231h;
import com.ghosun.dict.p027d.C0500f;
import com.ghosun.dict.p030e.C0537u;
import com.ghosun.dict.p031f.C0584x;

/* JADX INFO: loaded from: classes.dex */
public class WebReadListActivity extends Activity implements View.OnClickListener, AbsListView.OnScrollListener, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public MyApplication f1008a;

    /* JADX INFO: renamed from: b */
    int f1009b = 0;

    /* JADX INFO: renamed from: c */
    boolean f1010c = false;

    /* JADX INFO: renamed from: d */
    Context f1011d;

    /* JADX INFO: renamed from: e */
    private LinearLayout f1012e;

    /* JADX INFO: renamed from: f */
    private RelativeLayout f1013f;

    /* JADX INFO: renamed from: g */
    private TextView f1014g;

    /* JADX INFO: renamed from: h */
    private ImageButton f1015h;

    /* JADX INFO: renamed from: i */
    private ImageButton f1016i;

    /* JADX INFO: renamed from: j */
    private ListView f1017j;

    /* JADX INFO: renamed from: k */
    C0206a f1018k;

    /* JADX INFO: renamed from: a */
    private void m996a() {
        AsyncTaskC0291bu asyncTaskC0291bu = new AsyncTaskC0291bu(this, this.f1011d, false);
        asyncTaskC0291bu.m708a("typeId", String.valueOf(-1));
        asyncTaskC0291bu.m708a("start", String.valueOf(this.f1009b * 20));
        asyncTaskC0291bu.m708a("end", String.valueOf((this.f1009b * 20) + 20));
        asyncTaskC0291bu.f565i = "http://www.dicts.cn/dict/service/Cms/GetNewses.svc";
        asyncTaskC0291bu.m710a();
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
        this.f1008a = (MyApplication) getApplication();
        this.f1011d = this;
        setContentView(R.layout.activity_titlebar_imgbtn_tv_imgbtn_listview);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f1012e = (LinearLayout) findViewById(R.id.background);
        this.f1012e.setBackgroundResource(myApplication.m759c().m1380a());
        this.f1013f = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f1013f.setBackgroundResource(myApplication.m759c().f2039b);
        this.f1014g = (TextView) findViewById(R.id.titlebar_center);
        this.f1014g.setText("每日读一读");
        this.f1014g.setVisibility(0);
        this.f1015h = (ImageButton) findViewById(R.id.titlebar_left);
        this.f1015h.setVisibility(0);
        this.f1015h.setOnClickListener(this);
        this.f1016i = (ImageButton) findViewById(R.id.titlebar_right);
        this.f1016i.setImageResource(R.drawable.bt_next_1);
        this.f1016i.setVisibility(8);
        this.f1016i.setOnClickListener(this);
        this.f1017j = (ListView) findViewById(R.id.ListView1);
        this.f1018k = new C0206a(this, this.f1017j, C0537u.class);
        this.f1017j.setAdapter((ListAdapter) this.f1018k);
        this.f1017j.setOnItemClickListener(this);
        this.f1017j.setOnScrollListener(this);
        this.f1017j.setDivider(getResources().getDrawable(myApplication.m759c().m1386c()));
        this.f1017j.setDividerHeight(1);
        long j = MyApplication.f546b.getLong("wrllastTime", 0L);
        C0231h c0231h = new C0231h(this.f1011d);
        c0231h.m819c();
        this.f1018k.m676a(c0231h.m814a());
        this.f1010c = true;
        if (!C0217a.m728a(this.f1011d) || System.currentTimeMillis() - j <= 300000) {
            return;
        }
        this.f1010c = false;
        m996a();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        C0584x c0584x = (C0584x) this.f1018k.getItem(i);
        C0231h c0231h = new C0231h(this.f1011d);
        c0584x.read_type = 1;
        c0231h.m818b(c0584x);
        this.f1018k.notifyDataSetChanged();
        Intent intent = new Intent(this.f1011d, (Class<?>) WebReader.class);
        intent.putExtra("url", c0584x.gn_url);
        startActivity(intent);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
        if (absListView.getLastVisiblePosition() == absListView.getCount() - 1 && i == 0 && C0217a.m728a(this.f1011d) && this.f1010c && this.f1009b >= 0) {
            this.f1010c = false;
            m996a();
        }
    }
}
