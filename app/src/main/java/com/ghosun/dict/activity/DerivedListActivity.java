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
import com.ghosun.dict.p027d.C0476a;
import com.ghosun.dict.p027d.C0500f;
import com.ghosun.dict.p027d.p028a.C0480d;
import com.ghosun.dict.p030e.C0518b;
import com.ghosun.dict.p031f.C0564d;
import com.tencent.p037mm.sdk.ConstantsUI;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DerivedListActivity extends Activity implements View.OnClickListener, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public MyApplication f667a;

    /* JADX INFO: renamed from: b */
    private Context f668b;

    /* JADX INFO: renamed from: c */
    private LinearLayout f669c;

    /* JADX INFO: renamed from: d */
    private RelativeLayout f670d;

    /* JADX INFO: renamed from: e */
    private TextView f671e;

    /* JADX INFO: renamed from: f */
    private ImageButton f672f;

    /* JADX INFO: renamed from: g */
    private Button f673g;

    /* JADX INFO: renamed from: h */
    private ListView f674h;

    /* JADX INFO: renamed from: i */
    private C0206a f675i;

    /* JADX INFO: renamed from: j */
    private int f676j;

    /* JADX INFO: renamed from: k */
    private List f677k;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
        finish();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        int iA;
        super.onCreate(bundle);
        this.f676j = getIntent().getIntExtra("wordid", 0);
        this.f667a = (MyApplication) getApplicationContext();
        this.f668b = this;
        setContentView(R.layout.activity_titlebar_imgbtn_tv_btn_listview);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f669c = (LinearLayout) findViewById(R.id.background);
        this.f669c.setBackgroundResource(myApplication.m759c().m1380a());
        this.f670d = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f670d.setBackgroundResource(myApplication.m759c().f2039b);
        this.f671e = (TextView) findViewById(R.id.titlebar_center);
        this.f671e.setText("派生词/合成词");
        this.f671e.setVisibility(0);
        this.f672f = (ImageButton) findViewById(R.id.titlebar_left);
        this.f672f.setVisibility(0);
        this.f672f.setOnClickListener(this);
        this.f673g = (Button) findViewById(R.id.titlebar_right);
        this.f673g.setBackgroundResource(myApplication.m759c().f2041d);
        this.f673g.setText(ConstantsUI.PREF_FILE_PATH);
        this.f673g.setVisibility(8);
        this.f673g.setOnClickListener(this);
        this.f674h = (ListView) findViewById(R.id.ListView1);
        this.f675i = new C0206a(this, this.f674h, C0518b.class);
        this.f674h.setAdapter((ListAdapter) this.f675i);
        this.f674h.setOnItemClickListener(this);
        this.f674h.setDivider(getResources().getDrawable(myApplication.m759c().m1386c()));
        this.f674h.setDividerHeight(1);
        String str = null;
        C0480d c0480dM769m = myApplication.m769m();
        if (c0480dM769m != null && (iA = c0480dM769m.m1338a(String.format("%06d", Integer.valueOf(this.f676j + 1)).getBytes())) != -1) {
            str = new String(c0480dM769m.m1346c(iA));
        }
        C0476a c0476aM760d = myApplication.m760d();
        this.f677k = new ArrayList();
        byte[] bArrM1314e = c0476aM760d.m1314e(this.f676j);
        byte[] bArrM1316f = c0476aM760d.m1316f(this.f676j);
        C0564d c0564d = new C0564d();
        c0564d.name = new String(bArrM1314e);
        c0564d.author = new String(bArrM1316f);
        this.f677k.add(c0564d);
        String[] strArrSplit = str.split(",");
        for (int i = 0; i < strArrSplit.length; i++) {
            byte[] bArrM1314e2 = c0476aM760d.m1314e(Integer.valueOf(strArrSplit[i]).intValue() - 1);
            byte[] bArrM1316f2 = c0476aM760d.m1316f(Integer.valueOf(strArrSplit[i]).intValue() - 1);
            C0564d c0564d2 = new C0564d();
            c0564d2.version = Integer.valueOf(strArrSplit[i]).intValue();
            c0564d2.name = new String(bArrM1314e2);
            c0564d2.author = new String(bArrM1316f2);
            this.f677k.add(c0564d2);
        }
        this.f675i.m676a(this.f677k);
        this.f675i.notifyDataSetChanged();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        int i2 = i == 0 ? this.f676j + 1 : ((C0564d) this.f677k.get(i)).version;
        Intent intent = new Intent(this.f668b, (Class<?>) WordMeaning.class);
        intent.putExtra("wordId", i2 - 1);
        intent.putExtra("insertIntoDao", false);
        intent.putExtra("meaningType", 5);
        startActivity(intent);
    }
}
