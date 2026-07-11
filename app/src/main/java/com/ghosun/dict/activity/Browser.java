package com.ghosun.dict.activity;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.p017d.p018a.C0214b;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p027d.C0500f;
import com.p013a.C0204e;
import com.tencent.p037mm.sdk.ConstantsUI;

/* JADX INFO: loaded from: classes.dex */
public class Browser extends Activity implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public MyApplication f655a;

    /* JADX INFO: renamed from: b */
    public String f656b;

    /* JADX INFO: renamed from: c */
    public String f657c;

    /* JADX INFO: renamed from: d */
    private Context f658d;

    /* JADX INFO: renamed from: e */
    private LinearLayout f659e;

    /* JADX INFO: renamed from: f */
    private RelativeLayout f660f;

    /* JADX INFO: renamed from: g */
    private TextView f661g;

    /* JADX INFO: renamed from: h */
    private ImageButton f662h;

    /* JADX INFO: renamed from: i */
    private ImageButton f663i;

    /* JADX INFO: renamed from: j */
    private WebView f664j;

    /* JADX INFO: renamed from: k */
    ProgressBar f665k;

    /* JADX INFO: renamed from: l */
    private C0214b f666l;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.titlebar_right /* 2131099909 */:
                this.f666l = C0214b.m717a(this.f658d);
                this.f666l.m721a(this.f658d, this.f656b, this.f657c, (Bitmap) null, "词根词缀记忆字典", (String) null);
                break;
            default:
                finish();
                break;
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        this.f656b = extras.getString("url");
        String string = extras.getString("title");
        this.f657c = extras.getString("wx_share_title");
        this.f655a = (MyApplication) getApplicationContext();
        this.f658d = this;
        setContentView(R.layout.activity_titlebar_imgbtn_tv_imgbtn_webview_progressbar);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f659e = (LinearLayout) findViewById(R.id.background);
        this.f659e.setBackgroundResource(myApplication.m759c().m1380a());
        this.f660f = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f660f.setBackgroundResource(myApplication.m759c().f2039b);
        this.f661g = (TextView) findViewById(R.id.titlebar_center);
        this.f661g.setText(string);
        this.f661g.setVisibility(0);
        this.f662h = (ImageButton) findViewById(R.id.titlebar_left);
        this.f662h.setVisibility(0);
        this.f662h.setOnClickListener(this);
        this.f663i = (ImageButton) findViewById(R.id.titlebar_right);
        this.f663i.setImageResource(R.drawable.bt_wx);
        if (C0204e.m666a(this.f657c)) {
            this.f663i.setVisibility(8);
        } else {
            this.f663i.setVisibility(0);
            this.f663i.setOnClickListener(this);
        }
        this.f665k = (ProgressBar) findViewById(R.id.pgWebLoad);
        this.f664j = (WebView) findViewById(R.id.WVContent);
        this.f664j.getSettings().setDefaultTextEncodingName("utf-8");
        this.f664j.getSettings().setSupportZoom(true);
        this.f664j.getSettings().setBuiltInZoomControls(true);
        this.f664j.getSettings().setJavaScriptEnabled(true);
        this.f664j.setWebChromeClient(new C0239a(this));
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f664j.loadData(ConstantsUI.PREF_FILE_PATH, "text/html", "utf-8");
        this.f665k.setVisibility(0);
        if (C0204e.m666a(this.f656b)) {
            return;
        }
        this.f664j.loadUrl(this.f656b);
    }
}
