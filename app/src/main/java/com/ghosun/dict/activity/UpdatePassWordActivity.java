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
import android.widget.Toast;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p027d.C0500f;
import com.p013a.C0203d;
import com.p013a.C0204e;
import com.tencent.p037mm.sdk.ConstantsUI;

/* JADX INFO: loaded from: classes.dex */
public class UpdatePassWordActivity extends Activity implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public MyApplication f997a;

    /* JADX INFO: renamed from: b */
    Context f998b;

    /* JADX INFO: renamed from: c */
    EditText f999c;

    /* JADX INFO: renamed from: d */
    EditText f1000d;

    /* JADX INFO: renamed from: e */
    EditText f1001e;

    /* JADX INFO: renamed from: f */
    private LinearLayout f1002f;

    /* JADX INFO: renamed from: g */
    private RelativeLayout f1003g;

    /* JADX INFO: renamed from: h */
    private TextView f1004h;

    /* JADX INFO: renamed from: i */
    private ImageButton f1005i;

    /* JADX INFO: renamed from: j */
    private Button f1006j;

    /* JADX INFO: renamed from: k */
    private Button f1007k;

    /* JADX INFO: renamed from: a */
    private void m994a(View view, String str, String str2) {
        AsyncTaskC0290bt asyncTaskC0290bt = new AsyncTaskC0290bt(this, this.f998b, false, str2);
        if (view != null) {
            asyncTaskC0290bt.f558b = view;
        }
        asyncTaskC0290bt.m708a("userId", String.valueOf(MyApplication.f617n.gu_id));
        try {
            asyncTaskC0290bt.m708a("currentPwd", C0203d.m662a(str.getBytes()));
            asyncTaskC0290bt.m708a("newPwd", C0203d.m662a(str2.getBytes()));
        } catch (Exception e) {
            e.printStackTrace();
        }
        asyncTaskC0290bt.f565i = "http://auth.dicts.cn/dict/service/UserCenter/ChangePassword.au";
        asyncTaskC0290bt.m710a();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.button1 /* 2131099661 */:
                String strTrim = this.f999c.getText().toString().trim();
                if (!C0204e.m666a(strTrim)) {
                    String strTrim2 = this.f1000d.getText().toString().trim();
                    if (!C0204e.m666a(strTrim2)) {
                        String strTrim3 = this.f1001e.getText().toString().trim();
                        if (C0204e.m666a(strTrim3)) {
                            Toast.makeText(this, "请填写必要数据", 0).show();
                        } else if (!C0204e.m665a(strTrim2, strTrim3)) {
                            Toast.makeText(this, "新密码不一致", 0).show();
                        } else {
                            m994a(view, strTrim, strTrim2);
                        }
                    } else {
                        Toast.makeText(this, "请填写必要数据", 0).show();
                    }
                } else {
                    Toast.makeText(this, "请填写必要数据", 0).show();
                }
                break;
            case R.id.titlebar_left /* 2131099806 */:
                finish();
                break;
            default:
                finish();
                break;
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f997a = (MyApplication) getApplicationContext();
        this.f998b = this;
        setContentView(R.layout.activity_updatepassword);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f1002f = (LinearLayout) findViewById(R.id.background);
        this.f1002f.setBackgroundResource(myApplication.m759c().m1380a());
        this.f1003g = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f1003g.setBackgroundResource(myApplication.m759c().f2039b);
        this.f1004h = (TextView) findViewById(R.id.titlebar_center);
        this.f1004h.setText("修改密码");
        this.f1004h.setVisibility(0);
        this.f1005i = (ImageButton) findViewById(R.id.titlebar_left);
        this.f1005i.setVisibility(0);
        this.f1005i.setOnClickListener(this);
        this.f1006j = (Button) findViewById(R.id.titlebar_right);
        this.f1006j.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1006j.setText(ConstantsUI.PREF_FILE_PATH);
        this.f1006j.setVisibility(8);
        this.f1006j.setOnClickListener(this);
        this.f999c = (EditText) findViewById(R.id.editText1);
        this.f1000d = (EditText) findViewById(R.id.editText2);
        this.f1001e = (EditText) findViewById(R.id.editText3);
        this.f1007k = (Button) findViewById(R.id.button1);
        this.f1007k.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1007k.setOnClickListener(this);
    }
}
