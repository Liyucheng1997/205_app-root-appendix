package com.ghosun.ecreader.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p031f.C0552ai;
import com.ghosun.ecreader.p035d.C0615c;
import com.tencent.p037mm.sdk.ConstantsUI;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class SpecialWordActivity extends Activity implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    C0552ai f2353a;

    /* JADX INFO: renamed from: b */
    C0615c f2354b;

    /* JADX INFO: renamed from: c */
    String f2355c;

    /* JADX INFO: renamed from: d */
    int f2356d;

    /* JADX INFO: renamed from: e */
    Context f2357e;

    /* JADX INFO: renamed from: f */
    private LayoutInflater f2358f;

    /* JADX INFO: renamed from: g */
    private Button f2359g;

    /* JADX INFO: renamed from: h */
    private TextView f2360h;

    /* JADX INFO: renamed from: i */
    private Button f2361i;

    /* JADX INFO: renamed from: j */
    private LinearLayout f2362j;

    /* JADX INFO: renamed from: a */
    private View m1470a(String str, int i, int i2, int i3, int i4) {
        View viewInflate = this.f2358f.inflate(R.layout.layout_bilitu, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.textViewName);
        ProgressBar progressBar = (ProgressBar) viewInflate.findViewById(R.id.progressBar1);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.textView1);
        ProgressBar progressBar2 = (ProgressBar) viewInflate.findViewById(R.id.progressBar2);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.textView2);
        TextView textView4 = (TextView) viewInflate.findViewById(R.id.textViewInfo);
        textView.setText(str);
        progressBar.setMax(this.f2353a.f2205c);
        progressBar.setProgress(i);
        textView2.setText(String.valueOf(i));
        progressBar2.setMax(this.f2353a.f2205c);
        progressBar2.setSecondaryProgress(i2);
        textView3.setText(String.valueOf(i2));
        textView4.setText("在本书中共出现" + i3 + "频次");
        viewInflate.setOnClickListener(new ViewOnClickListenerC0593d(this, i4));
        return viewInflate;
    }

    /* JADX INFO: renamed from: a */
    private void m1471a(boolean z, String str, String str2, boolean z2, String str3) {
        ViewOnClickListenerC0594e viewOnClickListenerC0594e = (z2 || z) ? new ViewOnClickListenerC0594e(this) : null;
        if (z) {
            this.f2359g = (Button) findViewById(R.id.ButtonTitleBarLeft);
            Button button = this.f2359g;
            if (str == null) {
                str = ConstantsUI.PREF_FILE_PATH;
            }
            button.setText(str);
            this.f2359g.setVisibility(0);
            this.f2359g.setOnClickListener(viewOnClickListenerC0594e);
        }
        if (z2) {
            this.f2361i = (Button) findViewById(R.id.ButtonTitleBarRight);
            Button button2 = this.f2361i;
            if (str3 == null) {
                str3 = ConstantsUI.PREF_FILE_PATH;
            }
            button2.setText(str3);
            this.f2361i.setVisibility(0);
            this.f2361i.setOnClickListener(viewOnClickListenerC0594e);
        }
        if (str2 != null) {
            this.f2360h = (TextView) findViewById(R.id.MarqueeTextTitleBarCenter);
            this.f2360h.setText(str2);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f2357e = this;
        this.f2356d = getIntent().getIntExtra("pos", -1);
        if (this.f2356d == -1) {
            finish();
            return;
        }
        this.f2355c = getIntent().getStringExtra("File");
        try {
            this.f2353a = ((MyApplication) getApplication()).m756a(this.f2355c);
            RandomAccessFile randomAccessFile = new RandomAccessFile(this.f2355c, "r");
            randomAccessFile.seek(this.f2356d);
            byte[] bArr = new byte[4];
            if (randomAccessFile.read(bArr) <= 0) {
                Toast.makeText(this.f2357e, "没有重点词汇列表", 0).show();
                finish();
            } else {
                this.f2353a.f2203a = ByteBuffer.wrap(bArr).getInt();
                byte[] bArr2 = new byte[this.f2353a.f2204b];
                randomAccessFile.read(bArr2);
                this.f2353a.m1422a(bArr2);
                randomAccessFile.close();
                this.f2354b = C0615c.m1517a();
                if (this.f2353a.f2205c < this.f2354b.f2466q) {
                    this.f2353a.f2205c = this.f2354b.f2466q;
                }
                if (this.f2353a.f2205c < this.f2354b.f2467r) {
                    this.f2353a.f2205c = this.f2354b.f2467r;
                }
                if (this.f2353a.f2205c < this.f2354b.f2468s) {
                    this.f2353a.f2205c = this.f2354b.f2468s;
                }
                if (this.f2353a.f2205c < this.f2354b.f2469t) {
                    this.f2353a.f2205c = this.f2354b.f2469t;
                }
                if (this.f2353a.f2205c < this.f2354b.f2470u) {
                    this.f2353a.f2205c = this.f2354b.f2470u;
                }
                if (this.f2353a.f2205c < this.f2354b.f2471v) {
                    this.f2353a.f2205c = this.f2354b.f2471v;
                }
                if (this.f2353a.f2205c < this.f2354b.f2472w) {
                    this.f2353a.f2205c = this.f2354b.f2472w;
                }
                this.f2358f = LayoutInflater.from(this.f2357e);
                setContentView(R.layout.activity_specialword);
                m1471a(true, "返回", "词汇", false, (String) null);
                this.f2362j = (LinearLayout) findViewById(R.id.LinearLayoutBLT);
                this.f2362j.addView(m1470a(this.f2353a.f2228z, this.f2353a.f2218p, this.f2354b.f2466q, this.f2353a.f2209g, 128));
                this.f2362j.addView(m1470a(this.f2353a.f2193A, this.f2353a.f2219q, this.f2354b.f2467r, this.f2353a.f2210h, 64));
                this.f2362j.addView(m1470a(this.f2353a.f2194B, this.f2353a.f2220r, this.f2354b.f2468s, this.f2353a.f2211i, 32));
                this.f2362j.addView(m1470a(this.f2353a.f2195C, this.f2353a.f2221s, this.f2354b.f2469t, this.f2353a.f2212j, 16));
                this.f2362j.addView(m1470a(this.f2353a.f2196D, this.f2353a.f2222t, this.f2354b.f2470u, this.f2353a.f2213k, 8));
                this.f2362j.addView(m1470a(this.f2353a.f2197E, this.f2353a.f2223u, this.f2354b.f2471v, this.f2353a.f2214l, 4));
                this.f2362j.addView(m1470a(this.f2353a.f2198F, this.f2353a.f2224v, this.f2354b.f2472w, this.f2353a.f2215m, 2));
            }
        } catch (Exception e) {
            e.printStackTrace();
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f2353a = null;
    }
}
