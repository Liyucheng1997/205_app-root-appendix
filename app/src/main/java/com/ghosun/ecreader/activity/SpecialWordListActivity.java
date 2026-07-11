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
import com.ghosun.dict.p031f.C0552ai;
import com.ghosun.dict.p031f.C0553aj;
import com.ghosun.ecreader.p035d.C0615c;
import com.tencent.p037mm.sdk.ConstantsUI;
import com.tencent.p037mm.sdk.platformtools.BackwardSupportUtil;
import com.tencent.p037mm.sdk.platformtools.LocaleUtil;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes.dex */
public class SpecialWordListActivity extends Activity implements View.OnClickListener, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    int f2363a = 0;

    /* JADX INFO: renamed from: b */
    boolean f2364b = false;

    /* JADX INFO: renamed from: c */
    C0615c f2365c;

    /* JADX INFO: renamed from: d */
    String f2366d;

    /* JADX INFO: renamed from: e */
    int f2367e;

    /* JADX INFO: renamed from: f */
    C0552ai f2368f;

    /* JADX INFO: renamed from: g */
    private Context f2369g;

    /* JADX INFO: renamed from: h */
    LayoutInflater f2370h;

    /* JADX INFO: renamed from: i */
    private Button f2371i;

    /* JADX INFO: renamed from: j */
    private TextView f2372j;

    /* JADX INFO: renamed from: k */
    private Button f2373k;

    /* JADX INFO: renamed from: l */
    private ListView f2374l;

    /* JADX INFO: renamed from: m */
    C0598i f2375m;

    /* JADX INFO: renamed from: a */
    private void m1473a(boolean z, String str, String str2, boolean z2, String str3) {
        ViewOnClickListenerC0596g viewOnClickListenerC0596g = (z2 || z) ? new ViewOnClickListenerC0596g(this) : null;
        if (z) {
            this.f2371i = (Button) findViewById(R.id.ButtonTitleBarLeft);
            Button button = this.f2371i;
            if (str == null) {
                str = ConstantsUI.PREF_FILE_PATH;
            }
            button.setText(str);
            this.f2371i.setVisibility(0);
            this.f2371i.setOnClickListener(viewOnClickListenerC0596g);
        }
        if (z2) {
            this.f2373k = (Button) findViewById(R.id.ButtonTitleBarRight);
            Button button2 = this.f2373k;
            if (str3 == null) {
                str3 = ConstantsUI.PREF_FILE_PATH;
            }
            button2.setText(str3);
            this.f2373k.setVisibility(0);
            this.f2373k.setOnClickListener(viewOnClickListenerC0596g);
        }
        if (str2 != null) {
            this.f2372j = (TextView) findViewById(R.id.MarqueeTextTitleBarCenter);
            this.f2372j.setText(str2);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        this.f2367e = getIntent().getIntExtra("type", 0);
        this.f2366d = getIntent().getStringExtra("File");
        this.f2368f = ((MyApplication) getApplication()).m756a(this.f2366d);
        if (this.f2368f.f2201I.size() <= 0) {
            int intExtra = getIntent().getIntExtra("pos", 0);
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(this.f2366d, "r");
                randomAccessFile.seek(intExtra);
                byte[] bArr = new byte[this.f2368f.f2203a - this.f2368f.f2204b];
                randomAccessFile.read(bArr);
                this.f2368f.m1423b(bArr);
                randomAccessFile.close();
            } catch (Exception e) {
                e.printStackTrace();
                finish();
                return;
            }
        }
        this.f2365c = C0615c.m1517a();
        this.f2369g = this;
        this.f2370h = LayoutInflater.from(this.f2369g);
        setContentView(R.layout.activity_specialwordlist);
        switch (this.f2367e) {
            case 2:
                str = this.f2368f.f2198F;
                break;
            case 4:
                str = this.f2368f.f2197E;
                break;
            case 8:
                str = this.f2368f.f2196D;
                break;
            case BackwardSupportUtil.ANDROID_API_LEVEL_16 /* 16 */:
                str = this.f2368f.f2195C;
                break;
            case 32:
                str = this.f2368f.f2194B;
                break;
            case 64:
                str = this.f2368f.f2193A;
                break;
            case 128:
                str = this.f2368f.f2228z;
                break;
            default:
                str = "词汇列表";
                break;
        }
        m1473a(true, "返回", str, false, null);
        this.f2374l = (ListView) findViewById(R.id.ListView);
        this.f2375m = new C0598i(this);
        this.f2374l.setAdapter((ListAdapter) this.f2375m);
        this.f2374l.setOnItemClickListener(this);
        this.f2374l.setOnScrollListener(new C0595f(this));
        this.f2363a = 0;
        this.f2364b = false;
        new AsyncTaskC0597h(this).execute(1);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        C0553aj c0553ajM1482a = this.f2375m.getItem(i);
        Intent intent = new Intent(this.f2369g, (Class<?>) SpecialWordPostiontListActivity.class);
        intent.putExtra("File", this.f2366d);
        intent.putExtra(LocaleUtil.INDONESIAN, c0553ajM1482a.f2229a);
        startActivity(intent);
    }
}
