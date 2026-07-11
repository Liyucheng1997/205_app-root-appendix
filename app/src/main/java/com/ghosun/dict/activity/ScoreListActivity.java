package com.ghosun.dict.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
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
import com.ghosun.dict.p030e.C0532p;
import com.tencent.p037mm.sdk.ConstantsUI;

/* JADX INFO: loaded from: classes.dex */
public class ScoreListActivity extends Activity implements View.OnClickListener, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public MyApplication f943a;

    /* JADX INFO: renamed from: b */
    int f944b = 0;

    /* JADX INFO: renamed from: c */
    boolean f945c = false;

    /* JADX INFO: renamed from: d */
    Context f946d;

    /* JADX INFO: renamed from: e */
    private LinearLayout f947e;

    /* JADX INFO: renamed from: f */
    private RelativeLayout f948f;

    /* JADX INFO: renamed from: g */
    TextView f949g;

    /* JADX INFO: renamed from: h */
    private ImageButton f950h;

    /* JADX INFO: renamed from: i */
    private Button f951i;

    /* JADX INFO: renamed from: j */
    private ListView f952j;

    /* JADX INFO: renamed from: k */
    C0206a f953k;

    /* JADX INFO: renamed from: a */
    private void m983a() {
        AsyncTaskC0285bo asyncTaskC0285bo = new AsyncTaskC0285bo(this, this.f946d, false);
        asyncTaskC0285bo.m708a("userId", String.valueOf(MyApplication.f617n.gu_id));
        asyncTaskC0285bo.m708a("start", String.valueOf(this.f944b * 10));
        asyncTaskC0285bo.m708a("end", String.valueOf((this.f944b * 10) + 10));
        asyncTaskC0285bo.f565i = "http://dict.dicts.cn/dict/service/Prize/GetPrizesByUser.svc";
        asyncTaskC0285bo.m710a();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.titlebar_left /* 2131099806 */:
                finish();
                break;
            case R.id.titlebar_right /* 2131099909 */:
                Intent intent = new Intent(this.f946d, (Class<?>) UpSuggestionActivity.class);
                intent.putExtra("type", 0);
                startActivity(intent);
                break;
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f943a = (MyApplication) getApplication();
        this.f946d = this;
        setContentView(R.layout.activity_titlebar_imgbtn_tv_btn_vertical_tv_listview);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f947e = (LinearLayout) findViewById(R.id.background);
        this.f947e.setBackgroundResource(myApplication.m759c().m1380a());
        this.f948f = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f948f.setBackgroundResource(myApplication.m759c().f2039b);
        this.f949g = (TextView) findViewById(R.id.titlebar_center);
        this.f949g.setText("积分合计:");
        this.f949g.setVisibility(0);
        this.f950h = (ImageButton) findViewById(R.id.titlebar_left);
        this.f950h.setVisibility(0);
        this.f950h.setOnClickListener(this);
        this.f951i = (Button) findViewById(R.id.titlebar_right);
        this.f951i.setBackgroundResource(myApplication.m759c().f2041d);
        this.f951i.setText(ConstantsUI.PREF_FILE_PATH);
        this.f951i.setVisibility(8);
        this.f951i.setOnClickListener(this);
        this.f952j = (ListView) findViewById(R.id.ListView1);
        this.f953k = new C0206a(this, this.f952j, C0532p.class);
        this.f952j.setAdapter((ListAdapter) this.f953k);
        this.f952j.setOnItemClickListener(this);
        this.f952j.setDivider(getResources().getDrawable(myApplication.m759c().m1386c()));
        this.f952j.setDividerHeight(1);
        this.f945c = false;
        m983a();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
    }
}
