package com.ghosun.dict.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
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
import com.android.ui.BaseActivity;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p023a.C0232i;
import com.ghosun.dict.p030e.ViewOnClickListenerC0526j;
import com.ghosun.dict.p031f.C0558ao;
import com.p013a.C0201b;
import com.tencent.p037mm.sdk.ConstantsUI;

/* JADX INFO: loaded from: classes.dex */
public class MainWordNoteActivity extends BaseActivity implements View.OnClickListener, AbsListView.OnScrollListener, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: b */
    public MyApplication f851b;

    /* JADX INFO: renamed from: c */
    public int f852c;

    /* JADX INFO: renamed from: d */
    public int f853d;

    /* JADX INFO: renamed from: e */
    long f854e = 0;

    /* JADX INFO: renamed from: f */
    public boolean f855f = false;

    /* JADX INFO: renamed from: g */
    int f856g = 0;

    /* JADX INFO: renamed from: h */
    boolean f857h = false;

    /* JADX INFO: renamed from: i */
    Context f858i;

    /* JADX INFO: renamed from: j */
    private LinearLayout f859j;

    /* JADX INFO: renamed from: k */
    private RelativeLayout f860k;

    /* JADX INFO: renamed from: l */
    private TextView f861l;

    /* JADX INFO: renamed from: m */
    private ImageButton f862m;

    /* JADX INFO: renamed from: n */
    private Button f863n;

    /* JADX INFO: renamed from: o */
    private ListView f864o;

    /* JADX INFO: renamed from: p */
    C0206a f865p;

    /* JADX INFO: renamed from: b */
    private void m955b() {
        AsyncTaskC0269az asyncTaskC0269az = new AsyncTaskC0269az(this, this.f858i, false);
        asyncTaskC0269az.m708a("userId", ConstantsUI.PREF_FILE_PATH);
        asyncTaskC0269az.m708a("wordId ", ConstantsUI.PREF_FILE_PATH);
        asyncTaskC0269az.m708a("start", String.valueOf(this.f856g * 10));
        asyncTaskC0269az.m708a("end", String.valueOf((this.f856g * 10) + 10));
        asyncTaskC0269az.f565i = "http://dict.dicts.cn/dict/service/Dict/GetNotes.svc";
        asyncTaskC0269az.m710a();
    }

    @Override // com.android.ui.BaseActivity
    /* JADX INFO: renamed from: a */
    public void mo746a(Object... objArr) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        finish();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f851b = (MyApplication) getApplicationContext();
        this.f858i = m745a();
        this.f852c = (int) getResources().getDimension(R.dimen.wordnote_iv_w);
        this.f853d = MyApplication.f545a.widthPixels / 4;
        setContentView(R.layout.activity_titlebar_imgbtn_tv_btn_listview);
        this.f859j = (LinearLayout) findViewById(R.id.background);
        this.f859j.setBackgroundResource(this.f851b.m759c().m1380a());
        this.f860k = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f860k.setBackgroundResource(this.f851b.m759c().f2039b);
        this.f861l = (TextView) findViewById(R.id.titlebar_center);
        this.f861l.setText("单词笔记");
        this.f861l.setVisibility(0);
        this.f862m = (ImageButton) findViewById(R.id.titlebar_left);
        this.f862m.setVisibility(0);
        this.f862m.setOnClickListener(this);
        this.f863n = (Button) findViewById(R.id.titlebar_right);
        this.f863n.setBackgroundResource(this.f851b.m759c().f2041d);
        this.f863n.setText(ConstantsUI.PREF_FILE_PATH);
        this.f863n.setVisibility(8);
        this.f864o = (ListView) findViewById(R.id.ListView1);
        this.f865p = new C0206a(this, this.f864o, ViewOnClickListenerC0526j.class);
        this.f864o.setAdapter((ListAdapter) this.f865p);
        this.f864o.setDividerHeight(1);
        this.f864o.setOnItemClickListener(this);
        this.f864o.setOnScrollListener(this);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        C0558ao c0558ao = (C0558ao) this.f865p.getItem(i);
        if (c0558ao.nb_type == 3) {
            Intent intent = new Intent(this.f858i, (Class<?>) Browser.class);
            intent.putExtra("url", c0558ao.nb_url);
            intent.putExtra("title", ConstantsUI.PREF_FILE_PATH);
            intent.putExtra("wx_share_title", ConstantsUI.PREF_FILE_PATH);
            startActivity(intent);
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        switch (menuItem.getItemId()) {
            case 1:
                this.f851b.m759c().m1387c(MyApplication.f546b);
                this.f859j.setBackgroundResource(this.f851b.m759c().m1380a());
                this.f864o.setBackgroundResource(this.f851b.m759c().m1380a());
                break;
        }
        return true;
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        menu.clear();
        menu.add(0, 1, 0, this.f851b.m759c().m1380a() == R.color.gray ? "普通模式" : "护眼模式");
        return true;
    }

    @Override // com.android.ui.BaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f859j.setBackgroundResource(this.f851b.m759c().m1380a());
        this.f860k.setBackgroundResource(this.f851b.m759c().f2039b);
        this.f864o.setDivider(getResources().getDrawable(this.f851b.m759c().f2039b));
        if (this.f855f) {
            this.f855f = false;
            return;
        }
        if (this.f865p.getCount() <= 0) {
            this.f865p.m676a(new C0232i(this.f858i).m821b(0));
        }
        C0201b c0201b = new C0201b();
        if (c0201b.m660b() - this.f854e >= 300000) {
            this.f854e = c0201b.m660b();
            this.f856g = 0;
            this.f857h = false;
            m955b();
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
        if (absListView.getLastVisiblePosition() == absListView.getCount() - 1 && i == 0 && this.f857h && this.f856g >= 0) {
            this.f857h = false;
            m955b();
        }
    }
}
