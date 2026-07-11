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
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.p014a.C0206a;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p027d.C0500f;
import com.ghosun.dict.p030e.C0542z;
import com.ghosun.dict.p031f.C0544aa;
import com.tencent.p037mm.sdk.ConstantsUI;

/* JADX INFO: loaded from: classes.dex */
public class WordCardExamRecordListActivity extends Activity implements View.OnClickListener, AbsListView.OnScrollListener, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public MyApplication f1172a;

    /* JADX INFO: renamed from: b */
    int f1173b = 0;

    /* JADX INFO: renamed from: c */
    boolean f1174c = false;

    /* JADX INFO: renamed from: d */
    Context f1175d;

    /* JADX INFO: renamed from: e */
    private LinearLayout f1176e;

    /* JADX INFO: renamed from: f */
    private RelativeLayout f1177f;

    /* JADX INFO: renamed from: g */
    private TextView f1178g;

    /* JADX INFO: renamed from: h */
    private ImageButton f1179h;

    /* JADX INFO: renamed from: i */
    private Button f1180i;

    /* JADX INFO: renamed from: j */
    private ListView f1181j;

    /* JADX INFO: renamed from: k */
    C0206a f1182k;

    /* JADX INFO: renamed from: l */
    private int f1183l;

    /* JADX INFO: renamed from: a */
    private void m1091a() {
        AsyncTaskC0322cy asyncTaskC0322cy = new AsyncTaskC0322cy(this, this.f1175d, false);
        asyncTaskC0322cy.m708a("user_id", String.valueOf(MyApplication.f617n.gu_id));
        asyncTaskC0322cy.m708a("start", String.valueOf(this.f1173b * 20));
        asyncTaskC0322cy.m708a("end", String.valueOf((this.f1173b * 20) + 20));
        asyncTaskC0322cy.f565i = "http://192.168.1.121:83/service/Qdb/" + (this.f1183l == 0 ? "GetMyExams.svc" : "GetMyErrorExams.svc");
        asyncTaskC0322cy.m710a();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
        finish();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f1183l = getIntent().getIntExtra("type", 0);
        this.f1172a = (MyApplication) getApplicationContext();
        this.f1175d = this;
        setContentView(R.layout.activity_titlebar_imgbtn_tv_btn_listview);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f1176e = (LinearLayout) findViewById(R.id.background);
        this.f1176e.setBackgroundResource(myApplication.m759c().m1380a());
        this.f1177f = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f1177f.setBackgroundResource(myApplication.m759c().f2039b);
        this.f1178g = (TextView) findViewById(R.id.titlebar_center);
        this.f1178g.setText(this.f1183l == 0 ? "刷题记录" : "错题本");
        this.f1178g.setVisibility(0);
        this.f1179h = (ImageButton) findViewById(R.id.titlebar_left);
        this.f1179h.setVisibility(0);
        this.f1179h.setOnClickListener(this);
        this.f1180i = (Button) findViewById(R.id.titlebar_right);
        this.f1180i.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1180i.setText(ConstantsUI.PREF_FILE_PATH);
        this.f1180i.setVisibility(8);
        this.f1180i.setOnClickListener(this);
        this.f1181j = (ListView) findViewById(R.id.ListView1);
        this.f1182k = new C0206a(this, this.f1181j, C0542z.class);
        this.f1181j.setAdapter((ListAdapter) this.f1182k);
        this.f1181j.setDivider(getResources().getDrawable(myApplication.m759c().f2039b));
        this.f1181j.setDividerHeight(1);
        this.f1181j.setOnItemClickListener(this);
        this.f1181j.setOnScrollListener(this);
        this.f1174c = false;
        m1091a();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        C0544aa c0544aa = (C0544aa) this.f1182k.getItem(i);
        Intent intent = new Intent(this.f1175d, (Class<?>) (c0544aa.passage_type == 3 ? WordCardExam1Activity.class : WordCardExamActivity.class));
        intent.putExtra("p_id", c0544aa.passage_id);
        intent.putExtra("isFinish", true);
        intent.putExtra("title", c0544aa.passage_title);
        intent.putExtra("er_result", c0544aa.er_result);
        startActivity(intent);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
        if (absListView.getLastVisiblePosition() == absListView.getCount() - 1 && i == 0 && this.f1174c && this.f1173b >= 0) {
            this.f1174c = false;
            m1091a();
        }
    }
}
