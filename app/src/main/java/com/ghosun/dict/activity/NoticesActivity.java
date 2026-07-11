package com.ghosun.dict.activity;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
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
import android.widget.Toast;
import com.android.p014a.C0206a;
import com.android.p019e.C0217a;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p027d.C0500f;
import com.ghosun.dict.p030e.C0531o;
import com.ghosun.dict.p031f.C0585y;
import com.tencent.p037mm.sdk.ConstantsUI;

/* JADX INFO: loaded from: classes.dex */
public class NoticesActivity extends Activity implements View.OnClickListener, AbsListView.OnScrollListener, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public MyApplication f901a;

    /* JADX INFO: renamed from: b */
    int f902b = 0;

    /* JADX INFO: renamed from: c */
    boolean f903c = false;

    /* JADX INFO: renamed from: d */
    Context f904d;

    /* JADX INFO: renamed from: e */
    private LinearLayout f905e;

    /* JADX INFO: renamed from: f */
    private RelativeLayout f906f;

    /* JADX INFO: renamed from: g */
    private TextView f907g;

    /* JADX INFO: renamed from: h */
    private ImageButton f908h;

    /* JADX INFO: renamed from: i */
    private ImageButton f909i;

    /* JADX INFO: renamed from: j */
    private ListView f910j;

    /* JADX INFO: renamed from: k */
    C0206a f911k;

    /* JADX INFO: renamed from: a */
    private void m977a() {
        AsyncTaskC0282bl asyncTaskC0282bl = new AsyncTaskC0282bl(this, this.f904d, false);
        if (MyApplication.f617n.gu_id > 0) {
            asyncTaskC0282bl.m708a("user_id", String.valueOf(MyApplication.f617n.gu_id));
        }
        asyncTaskC0282bl.m708a("start", String.valueOf(this.f902b * 20));
        asyncTaskC0282bl.m708a("end", String.valueOf((this.f902b * 20) + 20));
        asyncTaskC0282bl.f565i = "http://www.dicts.cn/dict/service/Cms/GetNotices.svc";
        asyncTaskC0282bl.m710a();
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
        this.f901a = (MyApplication) getApplication();
        this.f904d = this;
        setContentView(R.layout.activity_titlebar_imgbtn_tv_imgbtn_listview);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f905e = (LinearLayout) findViewById(R.id.background);
        this.f905e.setBackgroundResource(myApplication.m759c().m1380a());
        this.f906f = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f906f.setBackgroundResource(myApplication.m759c().f2039b);
        this.f907g = (TextView) findViewById(R.id.titlebar_center);
        this.f907g.setText("通知（点击可复制）");
        this.f907g.setVisibility(0);
        this.f908h = (ImageButton) findViewById(R.id.titlebar_left);
        this.f908h.setVisibility(0);
        this.f908h.setOnClickListener(this);
        this.f909i = (ImageButton) findViewById(R.id.titlebar_right);
        this.f909i.setImageResource(R.drawable.bt_next_1);
        this.f909i.setVisibility(8);
        this.f909i.setOnClickListener(this);
        this.f910j = (ListView) findViewById(R.id.ListView1);
        this.f911k = new C0206a(this, this.f910j, C0531o.class);
        this.f910j.setAdapter((ListAdapter) this.f911k);
        this.f910j.setOnItemClickListener(this);
        this.f910j.setOnScrollListener(this);
        this.f910j.setDivider(getResources().getDrawable(myApplication.m759c().m1386c()));
        this.f910j.setDividerHeight(1);
        this.f903c = false;
        m977a();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        C0585y c0585y = (C0585y) this.f911k.getItem(i);
        if (c0585y.nt_type != 4) {
            ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text", c0585y.nt_title));
            Toast.makeText(this.f904d, "内容已复制。", 0).show();
            return;
        }
        Intent intent = new Intent(this.f904d, (Class<?>) Browser.class);
        intent.putExtra("url", c0585y.nt_content);
        intent.putExtra("title", "通知");
        intent.putExtra("wx_share_title", ConstantsUI.PREF_FILE_PATH);
        startActivity(intent);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
        if (absListView.getLastVisiblePosition() == absListView.getCount() - 1 && i == 0 && C0217a.m728a(this.f904d) && this.f903c && this.f902b >= 0) {
            this.f903c = false;
            m977a();
        }
    }
}
