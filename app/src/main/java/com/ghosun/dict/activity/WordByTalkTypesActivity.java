package com.ghosun.dict.activity;

import android.app.Activity;
import android.content.Context;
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
import com.ghosun.dict.p027d.C0500f;
import com.ghosun.dict.p030e.C0540x;
import com.ghosun.dict.p031f.C0560aq;

/* JADX INFO: loaded from: classes.dex */
public class WordByTalkTypesActivity extends Activity implements View.OnClickListener, AbsListView.OnScrollListener, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public MyApplication f1060a;

    /* JADX INFO: renamed from: b */
    int f1061b = 0;

    /* JADX INFO: renamed from: c */
    boolean f1062c = false;

    /* JADX INFO: renamed from: d */
    Context f1063d;

    /* JADX INFO: renamed from: e */
    private LinearLayout f1064e;

    /* JADX INFO: renamed from: f */
    private RelativeLayout f1065f;

    /* JADX INFO: renamed from: g */
    private TextView f1066g;

    /* JADX INFO: renamed from: h */
    private ImageButton f1067h;

    /* JADX INFO: renamed from: i */
    private ImageButton f1068i;

    /* JADX INFO: renamed from: j */
    private ListView f1069j;

    /* JADX INFO: renamed from: k */
    C0206a f1070k;

    /* JADX INFO: renamed from: a */
    private void m1008a() {
        AsyncTaskC0296bz asyncTaskC0296bz = new AsyncTaskC0296bz(this, this.f1063d, false);
        asyncTaskC0296bz.m708a("start", String.valueOf(this.f1061b * 20));
        asyncTaskC0296bz.m708a("end", String.valueOf((this.f1061b * 20) + 20));
        asyncTaskC0296bz.f565i = "http://dict.dicts.cn/dict/service/Dict/GetWxArticleAccount.svc";
        asyncTaskC0296bz.m710a();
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
        this.f1060a = (MyApplication) getApplication();
        this.f1063d = this;
        setContentView(R.layout.activity_titlebar_imgbtn_tv_imgbtn_listview);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f1064e = (LinearLayout) findViewById(R.id.background);
        this.f1064e.setBackgroundResource(myApplication.m759c().m1380a());
        this.f1065f = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f1065f.setBackgroundResource(myApplication.m759c().f2039b);
        this.f1066g = (TextView) findViewById(R.id.titlebar_center);
        this.f1066g.setText("类别");
        this.f1066g.setVisibility(0);
        this.f1067h = (ImageButton) findViewById(R.id.titlebar_left);
        this.f1067h.setVisibility(0);
        this.f1067h.setOnClickListener(this);
        this.f1068i = (ImageButton) findViewById(R.id.titlebar_right);
        this.f1068i.setImageResource(R.drawable.bt_next_1);
        this.f1068i.setVisibility(8);
        this.f1068i.setOnClickListener(this);
        this.f1069j = (ListView) findViewById(R.id.ListView1);
        this.f1070k = new C0206a(this, this.f1069j, C0540x.class);
        this.f1069j.setChoiceMode(1);
        this.f1070k.m688f(1);
        this.f1069j.setAdapter((ListAdapter) this.f1070k);
        this.f1069j.setOnItemClickListener(this);
        this.f1069j.setOnScrollListener(this);
        this.f1069j.setDivider(getResources().getDrawable(myApplication.m759c().m1386c()));
        this.f1069j.setDividerHeight(1);
        C0560aq c0560aq = new C0560aq();
        c0560aq.ac_id = 0;
        c0560aq.ac_title = "全部";
        this.f1070k.m674a(c0560aq);
        this.f1070k.m687e(MyApplication.f546b.getInt("GetWxArticleAccount_ac_id", 0));
        this.f1062c = false;
        m1008a();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        C0560aq c0560aq = (C0560aq) this.f1070k.getItem(i);
        if (this.f1070k.m686d(c0560aq.ac_id)) {
            return;
        }
        this.f1070k.m687e(c0560aq.ac_id);
        MyApplication.f546b.edit().putInt("GetWxArticleAccount_ac_id", c0560aq.ac_id).commit();
        finish();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
        if (absListView.getLastVisiblePosition() == absListView.getCount() - 1 && i == 0 && C0217a.m728a(this.f1063d) && this.f1062c && this.f1061b >= 0) {
            this.f1062c = false;
            m1008a();
        }
    }
}
