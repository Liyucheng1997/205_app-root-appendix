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
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p027d.C0500f;
import com.ghosun.dict.p030e.C0534r;

/* JADX INFO: loaded from: classes.dex */
public class SuggestionListActivity extends Activity implements View.OnClickListener, AbsListView.OnScrollListener, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public MyApplication f965a;

    /* JADX INFO: renamed from: b */
    int f966b = 0;

    /* JADX INFO: renamed from: c */
    boolean f967c = false;

    /* JADX INFO: renamed from: d */
    Context f968d;

    /* JADX INFO: renamed from: e */
    private LinearLayout f969e;

    /* JADX INFO: renamed from: f */
    private RelativeLayout f970f;

    /* JADX INFO: renamed from: g */
    private TextView f971g;

    /* JADX INFO: renamed from: h */
    private ImageButton f972h;

    /* JADX INFO: renamed from: i */
    private ImageButton f973i;

    /* JADX INFO: renamed from: j */
    private ListView f974j;

    /* JADX INFO: renamed from: k */
    C0206a f975k;

    /* JADX INFO: renamed from: a */
    private void m990a() {
        AsyncTaskC0287bq asyncTaskC0287bq = new AsyncTaskC0287bq(this, this.f968d, false);
        asyncTaskC0287bq.m708a("userId", String.valueOf(MyApplication.f617n.gu_id));
        asyncTaskC0287bq.m708a("userType", String.valueOf(MyApplication.f617n.gu_type));
        asyncTaskC0287bq.m708a("start", String.valueOf(this.f966b * 20));
        asyncTaskC0287bq.m708a("end", String.valueOf((this.f966b * 20) + 20));
        asyncTaskC0287bq.f565i = "http://auth.dicts.cn/dict/service/UserCenter/GetFeedBacks.svc";
        asyncTaskC0287bq.m710a();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.titlebar_left /* 2131099806 */:
                finish();
                break;
            case R.id.titlebar_right /* 2131099909 */:
                Intent intent = new Intent(this.f968d, (Class<?>) UpSuggestionActivity.class);
                intent.putExtra("type", 0);
                startActivity(intent);
                break;
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f965a = (MyApplication) getApplication();
        this.f968d = this;
        setContentView(R.layout.activity_titlebar_imgbtn_tv_imgbtn_listview);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f969e = (LinearLayout) findViewById(R.id.background);
        this.f969e.setBackgroundResource(myApplication.m759c().m1380a());
        this.f970f = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f970f.setBackgroundResource(myApplication.m759c().f2039b);
        this.f971g = (TextView) findViewById(R.id.titlebar_center);
        this.f971g.setText("意见与建议");
        this.f971g.setVisibility(0);
        this.f972h = (ImageButton) findViewById(R.id.titlebar_left);
        this.f972h.setVisibility(0);
        this.f972h.setOnClickListener(this);
        this.f973i = (ImageButton) findViewById(R.id.titlebar_right);
        this.f973i.setImageResource(R.drawable.mail);
        this.f973i.setVisibility(0);
        this.f973i.setOnClickListener(this);
        this.f974j = (ListView) findViewById(R.id.ListView1);
        this.f975k = new C0206a(this, this.f974j, C0534r.class);
        this.f974j.setAdapter((ListAdapter) this.f975k);
        this.f974j.setOnItemClickListener(this);
        this.f974j.setOnScrollListener(this);
        this.f974j.setDivider(getResources().getDrawable(myApplication.m759c().m1386c()));
        this.f974j.setDividerHeight(1);
        this.f967c = false;
        m990a();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
        if (absListView.getLastVisiblePosition() == absListView.getCount() - 1 && i == 0 && this.f967c && this.f966b >= 0) {
            this.f967c = false;
            m990a();
        }
    }
}
