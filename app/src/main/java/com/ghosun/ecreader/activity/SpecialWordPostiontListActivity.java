package com.ghosun.ecreader.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p031f.C0553aj;
import com.ghosun.dict.p031f.C0554ak;
import com.tencent.p037mm.sdk.ConstantsUI;
import com.tencent.p037mm.sdk.platformtools.LocaleUtil;

/* JADX INFO: loaded from: classes.dex */
public class SpecialWordPostiontListActivity extends Activity implements View.OnClickListener, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    private Context f2376a;

    /* JADX INFO: renamed from: b */
    LayoutInflater f2377b;

    /* JADX INFO: renamed from: c */
    MyApplication f2378c;

    /* JADX INFO: renamed from: d */
    private Button f2379d;

    /* JADX INFO: renamed from: e */
    private TextView f2380e;

    /* JADX INFO: renamed from: f */
    private Button f2381f;

    /* JADX INFO: renamed from: g */
    private ListView f2382g;

    /* JADX INFO: renamed from: h */
    private C0601l f2383h;

    /* JADX INFO: renamed from: a */
    private void m1478a(boolean z, String str, String str2, boolean z2, String str3) {
        ViewOnClickListenerC0600k viewOnClickListenerC0600k = (z2 || z) ? new ViewOnClickListenerC0600k(this) : null;
        if (z) {
            this.f2379d = (Button) findViewById(R.id.ButtonTitleBarLeft);
            Button button = this.f2379d;
            if (str == null) {
                str = ConstantsUI.PREF_FILE_PATH;
            }
            button.setText(str);
            this.f2379d.setVisibility(0);
            this.f2379d.setOnClickListener(viewOnClickListenerC0600k);
        }
        if (z2) {
            this.f2381f = (Button) findViewById(R.id.ButtonTitleBarRight);
            Button button2 = this.f2381f;
            if (str3 == null) {
                str3 = ConstantsUI.PREF_FILE_PATH;
            }
            button2.setText(str3);
            this.f2381f.setVisibility(0);
            this.f2381f.setOnClickListener(viewOnClickListenerC0600k);
        }
        if (str2 != null) {
            this.f2380e = (TextView) findViewById(R.id.MarqueeTextTitleBarCenter);
            this.f2380e.setText(str2);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int intExtra = getIntent().getIntExtra(LocaleUtil.INDONESIAN, -1);
        if (intExtra == -1) {
            finish();
            return;
        }
        String stringExtra = getIntent().getStringExtra("File");
        this.f2378c = (MyApplication) getApplication();
        C0553aj c0553aj = (C0553aj) this.f2378c.m756a(stringExtra).f2202J.get(Integer.valueOf(intExtra));
        this.f2376a = this;
        this.f2377b = LayoutInflater.from(this.f2376a);
        setContentView(R.layout.activity_specialwordlist);
        m1478a(true, "返回", c0553aj.f2230b, false, null);
        this.f2382g = (ListView) findViewById(R.id.ListView);
        this.f2383h = new C0601l(this);
        this.f2382g.setAdapter((ListAdapter) this.f2383h);
        this.f2382g.setOnItemClickListener(this);
        this.f2383h.m1485a(c0553aj.f2231c);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        C0554ak c0554akM1484a = this.f2383h.getItem(i);
        this.f2378c.f629m.readedChapter = c0554akM1484a.f2233a;
        int i2 = c0554akM1484a.f2234b - 80;
        if (i2 < 0) {
            i2 = 0;
        }
        this.f2378c.f629m.readedPosition = i2;
        Intent intent = new Intent(this.f2376a, (Class<?>) ReadAvtivity.class);
        intent.setFlags(67108864);
        intent.putExtra("BookVoId", this.f2378c.f629m.f0id);
        intent.putExtra("data1", c0554akM1484a.f2234b);
        intent.putExtra("data2", c0554akM1484a.f2235c);
        startActivity(intent);
    }
}
