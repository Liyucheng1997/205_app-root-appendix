package com.ghosun.dict.activity;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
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
import com.ghosun.dict.p023a.C0228e;
import com.ghosun.dict.p023a.C0234k;
import com.ghosun.dict.p023a.C0236m;
import com.ghosun.dict.p027d.C0500f;
import com.ghosun.dict.p030e.C0538v;
import com.ghosun.dict.p031f.C0564d;
import com.ghosun.dict.p031f.C0580t;
import com.p013a.C0204e;
import com.tencent.p037mm.sdk.ConstantsUI;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class WordBookGroupActivity extends Activity implements View.OnClickListener, AdapterView.OnItemClickListener, AdapterView.OnItemLongClickListener {

    /* JADX INFO: renamed from: a */
    public MyApplication f1032a;

    /* JADX INFO: renamed from: b */
    int f1033b = 0;

    /* JADX INFO: renamed from: c */
    Context f1034c;

    /* JADX INFO: renamed from: d */
    private LinearLayout f1035d;

    /* JADX INFO: renamed from: e */
    private RelativeLayout f1036e;

    /* JADX INFO: renamed from: f */
    private TextView f1037f;

    /* JADX INFO: renamed from: g */
    private ImageButton f1038g;

    /* JADX INFO: renamed from: h */
    private Button f1039h;

    /* JADX INFO: renamed from: i */
    private EditText f1040i;

    /* JADX INFO: renamed from: j */
    private Button f1041j;

    /* JADX INFO: renamed from: k */
    private ListView f1042k;

    /* JADX INFO: renamed from: l */
    C0206a f1043l;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.button1 /* 2131099661 */:
                String strTrim = this.f1040i.getText().toString().trim();
                if (!C0204e.m666a(strTrim)) {
                    C0228e c0228e = new C0228e(this.f1034c);
                    if (c0228e.m800a(strTrim) <= 0) {
                        int iM802b = c0228e.m802b(strTrim);
                        C0580t c0580t = new C0580t();
                        c0580t.type = 0;
                        c0580t.f2251id = iM802b;
                        c0580t.name = String.valueOf(strTrim) + "[0]";
                        this.f1043l.m679b(this.f1033b, c0580t);
                        this.f1033b++;
                    }
                }
                break;
            default:
                finish();
                break;
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f1032a = (MyApplication) getApplicationContext();
        this.f1034c = this;
        setContentView(R.layout.acitivity_wordbookgroup);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f1035d = (LinearLayout) findViewById(R.id.background);
        this.f1035d.setBackgroundResource(myApplication.m759c().m1380a());
        this.f1036e = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f1036e.setBackgroundResource(myApplication.m759c().f2039b);
        this.f1037f = (TextView) findViewById(R.id.titlebar_center);
        this.f1037f.setText("分组管理");
        this.f1037f.setVisibility(0);
        this.f1038g = (ImageButton) findViewById(R.id.titlebar_left);
        this.f1038g.setVisibility(0);
        this.f1038g.setOnClickListener(this);
        this.f1039h = (Button) findViewById(R.id.titlebar_right);
        this.f1039h.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1039h.setText(ConstantsUI.PREF_FILE_PATH);
        this.f1039h.setVisibility(8);
        this.f1039h.setOnClickListener(this);
        this.f1040i = (EditText) findViewById(R.id.editText1);
        this.f1041j = (Button) findViewById(R.id.button1);
        this.f1041j.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1041j.setOnClickListener(this);
        this.f1042k = (ListView) findViewById(R.id.ListView1);
        this.f1043l = new C0206a(this, this.f1042k, C0538v.class);
        this.f1042k.setAdapter((ListAdapter) this.f1043l);
        this.f1042k.setOnItemClickListener(this);
        this.f1042k.setOnItemLongClickListener(this);
        this.f1042k.setDivider(getResources().getDrawable(myApplication.m759c().m1386c()));
        this.f1042k.setDividerHeight(1);
        if (myApplication.m759c().m1385b()) {
            this.f1040i.setBackgroundColor(-7829368);
        }
        C0236m c0236m = new C0236m(this.f1034c);
        C0234k c0234k = new C0234k(this.f1034c);
        C0580t c0580t = new C0580t();
        c0580t.type = 1;
        c0580t.name = "查询历史[" + c0234k.m829b() + "]";
        this.f1043l.m674a(c0580t);
        C0580t c0580t2 = new C0580t();
        c0580t2.type = 0;
        c0580t2.f2251id = -1;
        c0580t2.name = "全部生词[" + c0236m.m865b() + "]";
        this.f1043l.m674a(c0580t2);
        C0580t c0580t3 = new C0580t();
        c0580t3.type = 0;
        c0580t3.f2251id = 0;
        c0580t3.name = "系统生词[" + c0236m.m866b(0) + "]";
        this.f1043l.m674a(c0580t3);
        List listM801a = new C0228e(this.f1034c).m801a();
        int size = listM801a.size();
        for (int i = 0; i < size; i++) {
            C0580t c0580t4 = (C0580t) listM801a.get(i);
            c0580t4.type = 0;
            c0580t4.name = String.valueOf(c0580t4.name) + "[" + c0236m.m866b(c0580t4.f2251id) + "]";
            this.f1043l.m674a(c0580t4);
        }
        this.f1033b = this.f1043l.getCount();
        List listM782a = new C0224a(this.f1034c).m782a();
        int size2 = listM782a.size();
        for (int i2 = 0; i2 < size2; i2++) {
            C0564d c0564d = (C0564d) listM782a.get(i2);
            C0580t c0580t5 = new C0580t();
            c0580t5.type = 2;
            c0580t5.f2251id = c0564d.f0id;
            c0580t5.name = String.valueOf(c0564d.name) + "[" + c0564d.word_count + "]";
            this.f1043l.m674a(c0580t5);
        }
        this.f1043l.notifyDataSetChanged();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        menu.add(1, 1, 1, ConstantsUI.PREF_FILE_PATH);
        return true;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        C0580t c0580t = (C0580t) this.f1043l.getItem(i);
        this.f1032a.m758b().m1411a(c0580t.type, c0580t.f2251id);
        finish();
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i, long j) {
        C0580t c0580t = (C0580t) this.f1043l.getItem(i);
        if (c0580t.type == 0 && c0580t.f2251id > 0) {
            new AlertDialog.Builder(this).setTitle("删除？").setPositiveButton("确定", new DialogInterfaceOnClickListenerC0295by(this, c0580t)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
        }
        return false;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        switch (menuItem.getItemId()) {
            case 1:
                this.f1032a.m759c().m1387c(MyApplication.f546b);
                this.f1043l.notifyDataSetChanged();
                this.f1035d.setBackgroundResource(this.f1032a.m759c().m1380a());
                this.f1042k.setBackgroundResource(this.f1032a.m759c().m1380a());
                break;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        menu.getItem(0).setTitle(this.f1032a.m759c().m1380a() == R.color.gray ? "普通模式" : "护眼模式");
        return true;
    }
}
