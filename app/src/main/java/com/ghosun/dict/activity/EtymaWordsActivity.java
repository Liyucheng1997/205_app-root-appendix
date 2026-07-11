package com.ghosun.dict.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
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
import com.ghosun.dict.p027d.C0495b;
import com.ghosun.dict.p027d.C0500f;
import com.ghosun.dict.p030e.C0522f;
import com.ghosun.dict.p031f.C0575o;
import com.ghosun.dict.p031f.C0576p;

/* JADX INFO: loaded from: classes.dex */
public class EtymaWordsActivity extends Activity implements View.OnClickListener, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public MyApplication f718a;

    /* JADX INFO: renamed from: b */
    public C0575o f719b;

    /* JADX INFO: renamed from: c */
    private Context f720c;

    /* JADX INFO: renamed from: d */
    private LinearLayout f721d;

    /* JADX INFO: renamed from: e */
    private RelativeLayout f722e;

    /* JADX INFO: renamed from: f */
    private TextView f723f;

    /* JADX INFO: renamed from: g */
    private ImageButton f724g;

    /* JADX INFO: renamed from: h */
    private ImageButton f725h;

    /* JADX INFO: renamed from: i */
    private ListView f726i;

    /* JADX INFO: renamed from: j */
    private C0206a f727j;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        finish();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i = getIntent().getExtras().getInt("etymaId");
        this.f718a = (MyApplication) getApplicationContext();
        this.f720c = this;
        this.f719b = this.f718a.m761e().m1366e(i);
        this.f718a.m761e().m1361b(this.f719b.getEtymaId());
        setContentView(R.layout.activity_titlebar_imgbtn_tv_imgbtn_listview);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f721d = (LinearLayout) findViewById(R.id.background);
        this.f721d.setBackgroundResource(myApplication.m759c().m1380a());
        this.f722e = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f722e.setBackgroundResource(myApplication.m759c().f2039b);
        this.f723f = (TextView) findViewById(R.id.titlebar_center);
        this.f723f.setText("单词数量［" + C0495b.f1998r.size() + "］");
        this.f723f.setVisibility(0);
        this.f724g = (ImageButton) findViewById(R.id.titlebar_left);
        this.f724g.setVisibility(0);
        this.f724g.setOnClickListener(this);
        this.f725h = (ImageButton) findViewById(R.id.titlebar_right);
        this.f725h.setImageResource(R.drawable.bt_next_1);
        this.f725h.setVisibility(8);
        this.f725h.setOnClickListener(this);
        this.f726i = (ListView) findViewById(R.id.ListView1);
        this.f727j = new C0206a(this, this.f726i, C0522f.class);
        this.f726i.setChoiceMode(1);
        this.f727j.m688f(1);
        this.f726i.setAdapter((ListAdapter) this.f727j);
        this.f726i.setOnItemClickListener(this);
        this.f726i.setDivider(getResources().getDrawable(myApplication.m759c().m1386c()));
        this.f726i.setDividerHeight(1);
        this.f727j.m674a(new C0576p());
        this.f727j.m681b(C0495b.f1998r);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        if (i == 0) {
            return;
        }
        if (!this.f727j.m686d(i)) {
            this.f727j.m687e(i);
            return;
        }
        if (this.f718a.m760d().m1308c(((C0576p) C0495b.f1998r.get(i - 1)).getWord()) >= 0) {
            Intent intent = new Intent(this, (Class<?>) WordMeaning.class);
            intent.putExtra("wordId", i - 1);
            intent.putExtra("insertIntoDao", true);
            intent.putExtra("meaningType", 2);
            startActivity(intent);
        }
    }
}
