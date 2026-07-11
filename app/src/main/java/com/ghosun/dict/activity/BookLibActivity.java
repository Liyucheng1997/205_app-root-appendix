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
import com.ghosun.dict.p023a.C0224a;
import com.ghosun.dict.p027d.C0500f;
import com.ghosun.dict.p030e.C0506a;
import com.ghosun.dict.p031f.C0564d;
import com.ghosun.ecreader.activity.ReadAvtivity;
import com.tencent.p037mm.sdk.ConstantsUI;

/* JADX INFO: loaded from: classes.dex */
public class BookLibActivity extends Activity implements View.OnClickListener, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public MyApplication f646a;

    /* JADX INFO: renamed from: b */
    private Context f647b;

    /* JADX INFO: renamed from: c */
    private LinearLayout f648c;

    /* JADX INFO: renamed from: d */
    private RelativeLayout f649d;

    /* JADX INFO: renamed from: e */
    private TextView f650e;

    /* JADX INFO: renamed from: f */
    private ImageButton f651f;

    /* JADX INFO: renamed from: g */
    private Button f652g;

    /* JADX INFO: renamed from: h */
    private ListView f653h;

    /* JADX INFO: renamed from: i */
    private C0206a f654i;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
        finish();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f646a = (MyApplication) getApplicationContext();
        this.f647b = this;
        setContentView(R.layout.activity_titlebar_imgbtn_tv_btn_listview);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f648c = (LinearLayout) findViewById(R.id.background);
        this.f648c.setBackgroundResource(myApplication.m759c().m1380a());
        this.f649d = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f649d.setBackgroundResource(myApplication.m759c().f2039b);
        this.f650e = (TextView) findViewById(R.id.titlebar_center);
        this.f650e.setText("英语阅读");
        this.f650e.setVisibility(0);
        this.f651f = (ImageButton) findViewById(R.id.titlebar_left);
        this.f651f.setVisibility(0);
        this.f651f.setOnClickListener(this);
        this.f652g = (Button) findViewById(R.id.titlebar_right);
        this.f652g.setBackgroundResource(myApplication.m759c().f2041d);
        this.f652g.setText(ConstantsUI.PREF_FILE_PATH);
        this.f652g.setVisibility(8);
        this.f652g.setOnClickListener(this);
        this.f653h = (ListView) findViewById(R.id.ListView1);
        this.f654i = new C0206a(this, this.f653h, C0506a.class);
        this.f653h.setAdapter((ListAdapter) this.f654i);
        this.f653h.setOnItemClickListener(this);
        this.f653h.setDivider(getResources().getDrawable(myApplication.m759c().m1386c()));
        this.f653h.setDividerHeight(1);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        if (i == this.f654i.getCount() - 1) {
            startActivity(new Intent(this.f647b, (Class<?>) NetBookLibActivity.class));
            return;
        }
        C0564d c0564dM787c = new C0224a(this.f647b).m787c(((C0564d) this.f654i.getItem(i)).getId());
        this.f646a.f629m = c0564dM787c;
        Intent intent = new Intent(this.f647b, (Class<?>) ReadAvtivity.class);
        intent.putExtra("BookVoId", c0564dM787c.f0id);
        startActivity(intent);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f654i.m676a(new C0224a(this.f647b).m782a());
        this.f654i.m674a(new C0564d());
        this.f654i.notifyDataSetChanged();
    }
}
