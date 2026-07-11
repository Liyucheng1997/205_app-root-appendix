package com.ghosun.dict.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ExpandableListView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p027d.C0500f;
import com.ghosun.dict.p031f.C0579s;
import com.tencent.p037mm.sdk.ConstantsUI;

/* JADX INFO: loaded from: classes.dex */
public class GrammerActivity extends Activity implements View.OnClickListener, ExpandableListView.OnChildClickListener, ExpandableListView.OnGroupClickListener {

    /* JADX INFO: renamed from: a */
    public MyApplication f745a;

    /* JADX INFO: renamed from: b */
    Context f746b;

    /* JADX INFO: renamed from: c */
    LayoutInflater f747c;

    /* JADX INFO: renamed from: d */
    private LinearLayout f748d;

    /* JADX INFO: renamed from: e */
    private RelativeLayout f749e;

    /* JADX INFO: renamed from: f */
    private TextView f750f;

    /* JADX INFO: renamed from: g */
    private ImageButton f751g;

    /* JADX INFO: renamed from: h */
    private Button f752h;

    /* JADX INFO: renamed from: i */
    private ExpandableListView f753i;

    /* JADX INFO: renamed from: j */
    C0434o f754j;

    /* JADX INFO: renamed from: a */
    private void m914a() {
        AsyncTaskC0433n asyncTaskC0433n = new AsyncTaskC0433n(this, this.f746b, true);
        asyncTaskC0433n.m708a("version", "0");
        asyncTaskC0433n.f565i = "http://dict.dicts.cn/dict/service/Dict/GetGrammers.svc";
        asyncTaskC0433n.m710a();
    }

    @Override // android.widget.ExpandableListView.OnChildClickListener
    public boolean onChildClick(ExpandableListView expandableListView, View view, int i, int i2, long j) {
        C0579s child = this.f754j.getChild(i, i2);
        if (child != null) {
            Intent intent = new Intent(this.f746b, (Class<?>) Browser.class);
            intent.putExtra("url", "http://datas.dicts.cn" + child.g_html);
            intent.putExtra("title", ConstantsUI.PREF_FILE_PATH);
            intent.putExtra("wx_share_title", "语法-" + child.g_title);
            startActivity(intent);
        }
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
        finish();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f745a = (MyApplication) getApplicationContext();
        this.f746b = this;
        this.f747c = LayoutInflater.from(this.f746b);
        setContentView(R.layout.activity_titlebar_imgbtn_tv_btn_expandablelistview);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f748d = (LinearLayout) findViewById(R.id.background);
        this.f748d.setBackgroundResource(myApplication.m759c().m1380a());
        this.f749e = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f749e.setBackgroundResource(myApplication.m759c().f2039b);
        this.f750f = (TextView) findViewById(R.id.titlebar_center);
        this.f750f.setText("语 法");
        this.f750f.setVisibility(0);
        this.f751g = (ImageButton) findViewById(R.id.titlebar_left);
        this.f751g.setVisibility(0);
        this.f751g.setOnClickListener(this);
        this.f752h = (Button) findViewById(R.id.titlebar_right);
        this.f752h.setBackgroundResource(myApplication.m759c().f2041d);
        this.f752h.setText(ConstantsUI.PREF_FILE_PATH);
        this.f752h.setVisibility(8);
        this.f752h.setOnClickListener(this);
        this.f753i = (ExpandableListView) findViewById(R.id.ExpandableListView1);
        this.f753i.setBackgroundResource(myApplication.m759c().m1380a());
        this.f753i.setDivider(getResources().getDrawable(myApplication.m759c().f2039b));
        this.f753i.setChildDivider(getResources().getDrawable(myApplication.m759c().f2039b));
        this.f753i.setDividerHeight(1);
        this.f753i.setGroupIndicator(null);
        this.f754j = new C0434o(this);
        this.f753i.setAdapter(this.f754j);
        this.f753i.setOnChildClickListener(this);
        this.f753i.setOnGroupClickListener(this);
        m914a();
    }

    @Override // android.widget.ExpandableListView.OnGroupClickListener
    public boolean onGroupClick(ExpandableListView expandableListView, View view, int i, long j) {
        this.f754j.notifyDataSetChanged();
        return false;
    }
}
