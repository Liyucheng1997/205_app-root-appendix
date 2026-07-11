package com.ghosun.dict.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p027d.C0500f;
import com.p013a.C0204e;
import com.tencent.p037mm.sdk.ConstantsUI;

/* JADX INFO: loaded from: classes.dex */
public class WordCardLibChooseCustomActivity extends Activity implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public MyApplication f1214a;

    /* JADX INFO: renamed from: b */
    Context f1215b;

    /* JADX INFO: renamed from: c */
    private LinearLayout f1216c;

    /* JADX INFO: renamed from: d */
    private RelativeLayout f1217d;

    /* JADX INFO: renamed from: e */
    private TextView f1218e;

    /* JADX INFO: renamed from: f */
    private ImageButton f1219f;

    /* JADX INFO: renamed from: g */
    private Button f1220g;

    /* JADX INFO: renamed from: h */
    private EditText f1221h;

    /* JADX INFO: renamed from: i */
    private Button f1222i;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.button1 /* 2131099661 */:
                String strTrim = this.f1221h.getText().toString().trim();
                if (!C0204e.m666a(strTrim)) {
                    new AsyncTaskC0336dl(this).execute(strTrim);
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
        this.f1214a = (MyApplication) getApplication();
        this.f1215b = this;
        setContentView(R.layout.acitivity_wordcardlibchoosecustom);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f1216c = (LinearLayout) findViewById(R.id.background);
        this.f1216c.setBackgroundResource(myApplication.m759c().m1380a());
        this.f1217d = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f1217d.setBackgroundResource(myApplication.m759c().f2039b);
        this.f1218e = (TextView) findViewById(R.id.titlebar_center);
        this.f1218e.setText("自定义导入");
        this.f1218e.setVisibility(0);
        this.f1219f = (ImageButton) findViewById(R.id.titlebar_left);
        this.f1219f.setVisibility(0);
        this.f1219f.setOnClickListener(this);
        this.f1220g = (Button) findViewById(R.id.titlebar_right);
        this.f1220g.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1220g.setText(ConstantsUI.PREF_FILE_PATH);
        this.f1220g.setVisibility(8);
        this.f1220g.setOnClickListener(this);
        this.f1221h = (EditText) findViewById(R.id.editText1);
        this.f1222i = (Button) findViewById(R.id.button1);
        this.f1222i.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1222i.setOnClickListener(this);
    }
}
