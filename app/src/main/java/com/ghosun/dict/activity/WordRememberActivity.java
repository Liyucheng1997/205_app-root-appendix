package com.ghosun.dict.activity;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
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
import com.ghosun.dict.p030e.C0515ai;
import com.ghosun.dict.p031f.C0548ae;
import com.tencent.p037mm.sdk.ConstantsUI;

/* JADX INFO: loaded from: classes.dex */
public class WordRememberActivity extends Activity implements View.OnClickListener, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public MyApplication f1553a;

    /* JADX INFO: renamed from: b */
    private Context f1554b;

    /* JADX INFO: renamed from: c */
    private LinearLayout f1555c;

    /* JADX INFO: renamed from: d */
    private RelativeLayout f1556d;

    /* JADX INFO: renamed from: e */
    private TextView f1557e;

    /* JADX INFO: renamed from: f */
    private ImageButton f1558f;

    /* JADX INFO: renamed from: g */
    private Button f1559g;

    /* JADX INFO: renamed from: h */
    private ListView f1560h;

    /* JADX INFO: renamed from: i */
    C0206a f1561i;

    /* JADX INFO: renamed from: j */
    ProgressDialog f1562j;

    /* JADX INFO: renamed from: k */
    private int f1563k;

    /* JADX INFO: renamed from: l */
    private String f1564l;

    /* JADX INFO: renamed from: m */
    private final Handler f1565m = new HandlerC0426gu(this);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
        finish();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        this.f1563k = extras.getInt("wordId");
        this.f1564l = extras.getString("etymaIds");
        this.f1553a = (MyApplication) getApplicationContext();
        this.f1554b = this;
        setContentView(R.layout.activity_titlebar_imgbtn_tv_btn_listview);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f1555c = (LinearLayout) findViewById(R.id.background);
        this.f1555c.setBackgroundResource(myApplication.m759c().m1380a());
        this.f1556d = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f1556d.setBackgroundResource(myApplication.m759c().f2039b);
        this.f1557e = (TextView) findViewById(R.id.titlebar_center);
        this.f1557e.setText("助记方法");
        this.f1557e.setVisibility(0);
        this.f1558f = (ImageButton) findViewById(R.id.titlebar_left);
        this.f1558f.setVisibility(0);
        this.f1558f.setOnClickListener(this);
        this.f1559g = (Button) findViewById(R.id.titlebar_right);
        this.f1559g.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1559g.setText(ConstantsUI.PREF_FILE_PATH);
        this.f1559g.setVisibility(8);
        this.f1559g.setOnClickListener(this);
        this.f1560h = (ListView) findViewById(R.id.ListView1);
        this.f1561i = new C0206a(this, this.f1560h, C0515ai.class);
        this.f1560h.setAdapter((ListAdapter) this.f1561i);
        this.f1560h.setOnItemClickListener(this);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        String str;
        C0548ae c0548ae = (C0548ae) this.f1561i.getItem(i);
        if (c0548ae == null || (str = c0548ae.link_id) == null || str.length() <= 0) {
            return;
        }
        String[] strArrSplit = str.split(",");
        if (strArrSplit.length > 1) {
            str = strArrSplit[0];
        }
        Intent intent = new Intent(this.f1554b, (Class<?>) Browser.class);
        intent.putExtra("url", str);
        intent.putExtra("title", ConstantsUI.PREF_FILE_PATH);
        intent.putExtra("wx_share_title", ConstantsUI.PREF_FILE_PATH);
        startActivity(intent);
    }
}
