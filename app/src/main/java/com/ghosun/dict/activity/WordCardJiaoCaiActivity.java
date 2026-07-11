package com.ghosun.dict.activity;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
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
import com.ghosun.dict.p023a.C0225b;
import com.ghosun.dict.p027d.C0500f;
import com.ghosun.dict.p030e.C0507aa;
import com.ghosun.dict.p031f.C0562b;
import com.tencent.p037mm.sdk.ConstantsUI;

/* JADX INFO: loaded from: classes.dex */
public class WordCardJiaoCaiActivity extends Activity implements View.OnClickListener, AdapterView.OnItemClickListener, AdapterView.OnItemLongClickListener {

    /* JADX INFO: renamed from: a */
    public MyApplication f1184a;

    /* JADX INFO: renamed from: b */
    Context f1185b;

    /* JADX INFO: renamed from: c */
    private LinearLayout f1186c;

    /* JADX INFO: renamed from: d */
    private RelativeLayout f1187d;

    /* JADX INFO: renamed from: e */
    private TextView f1188e;

    /* JADX INFO: renamed from: f */
    private ImageButton f1189f;

    /* JADX INFO: renamed from: g */
    private Button f1190g;

    /* JADX INFO: renamed from: h */
    private ListView f1191h;

    /* JADX INFO: renamed from: i */
    private C0206a f1192i;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
        finish();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f1184a = (MyApplication) getApplicationContext();
        this.f1185b = this;
        setContentView(R.layout.activity_titlebar_imgbtn_tv_btn_listview);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f1186c = (LinearLayout) findViewById(R.id.background);
        this.f1186c.setBackgroundResource(myApplication.m759c().m1380a());
        this.f1187d = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f1187d.setBackgroundResource(myApplication.m759c().f2039b);
        this.f1188e = (TextView) findViewById(R.id.titlebar_center);
        this.f1188e.setText("我的教材");
        this.f1188e.setVisibility(0);
        this.f1189f = (ImageButton) findViewById(R.id.titlebar_left);
        this.f1189f.setVisibility(0);
        this.f1189f.setOnClickListener(this);
        this.f1190g = (Button) findViewById(R.id.titlebar_right);
        this.f1190g.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1190g.setText(ConstantsUI.PREF_FILE_PATH);
        this.f1190g.setVisibility(8);
        this.f1190g.setOnClickListener(this);
        this.f1191h = (ListView) findViewById(R.id.ListView1);
        this.f1192i = new C0206a(this, this.f1191h, C0507aa.class);
        this.f1191h.setAdapter((ListAdapter) this.f1192i);
        this.f1191h.setOnItemClickListener(this);
        this.f1191h.setOnItemLongClickListener(this);
        this.f1187d.setBackgroundResource(myApplication.m759c().f2039b);
        this.f1191h.setDivider(getResources().getDrawable(myApplication.m759c().f2039b));
        this.f1191h.setDividerHeight(1);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        if (i == this.f1192i.getCount() - 1) {
            startActivity(new Intent(this.f1185b, (Class<?>) WordCardJiaoCaiDownLoadActivity.class));
        } else {
            new AlertDialog.Builder(this.f1185b).setTitle("请选择学习方法").setItems(new String[]{"选择-英汉", "选择-汉英", "听写"}, new DialogInterfaceOnClickListenerC0323cz(this, (C0562b) this.f1192i.getItem(i))).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
        }
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i, long j) {
        new C0225b(this.f1185b).m790b((C0562b) this.f1192i.getItem(i));
        this.f1192i.m683c(i);
        return true;
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f1192i.m676a(new C0225b(this.f1185b).m788a());
        this.f1192i.m680b(new C0562b());
    }
}
