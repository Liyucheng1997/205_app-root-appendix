package com.ghosun.dict.activity;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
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

/* JADX INFO: loaded from: classes.dex */
public class LoginActivity extends Activity implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public MyApplication f757a;

    /* JADX INFO: renamed from: b */
    Context f758b;

    /* JADX INFO: renamed from: c */
    private LinearLayout f759c;

    /* JADX INFO: renamed from: d */
    private RelativeLayout f760d;

    /* JADX INFO: renamed from: e */
    private TextView f761e;

    /* JADX INFO: renamed from: f */
    private ImageButton f762f;

    /* JADX INFO: renamed from: g */
    private Button f763g;

    /* JADX INFO: renamed from: h */
    private EditText f764h;

    /* JADX INFO: renamed from: i */
    private EditText f765i;

    /* JADX INFO: renamed from: j */
    private Button f766j;

    /* JADX INFO: renamed from: a */
    private void m919a(View view, String str, String str2) {
        AsyncTaskC0439t asyncTaskC0439t = new AsyncTaskC0439t(this, this.f758b, true, str2);
        if (view != null) {
            asyncTaskC0439t.f558b = view;
        }
        asyncTaskC0439t.m708a("userId", str);
        try {
            asyncTaskC0439t.m708a("password", C0203d.m662a(str2.getBytes()));
        } catch (Exception e) {
            e.printStackTrace();
        }
        asyncTaskC0439t.m708a("loginType", "1");
        asyncTaskC0439t.f565i = "http://auth.dicts.cn/dict/service/UserCenter/Login.au";
        asyncTaskC0439t.m710a();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.button1 /* 2131099661 */:
                String strTrim = this.f764h.getText().toString().trim();
                if (!C0204e.m666a(strTrim)) {
                    String strTrim2 = this.f765i.getText().toString().trim();
                    if (!C0204e.m666a(strTrim2)) {
                        m919a(view, strTrim, strTrim2);
                    } else {
                        Toast.makeText(this.f758b, "请输入密码", 0).show();
                    }
                } else {
                    Toast.makeText(this.f758b, "请输入账号", 0).show();
                }
                break;
            case R.id.button2 /* 2131099741 */:
                new AlertDialog.Builder(this).setTitle("隐私政策").setMessage("本应用（词根词缀字典）注重并保护所有使用服务用户的个人隐私权。为了给您提供更准确、更有个性化的服务，本应用会按照本隐私权政策的规定使用和披露您的个人信息。但本应用将以高度的勤勉、审慎义务对待这些信息。除本隐私权政策另有规定外，在未征得您事先许可的情况下，本应用不会将这些信息对外披露或向第三方提供。本应用会不时更新本隐私权政策。您在同意本应用服务使用协议之时，即视为您已经同意本隐私权政策全部内容。本隐私权政策属于本应用服务使用协议不可分割的一部分。\n\n1.适用范围\n\na)在您使用本应用网络服务，本应用不自动接收并记录的您的手机上的信息；\n\n2.信息的使用\n\na)本应用会将单词笔记和生词本其上传至服务器，以便您能够更好地使用APP。\n\n3.信息披露\n\na)本应用不会将您的信息披露给不受信任的第三方。\n\nb)根据法律的有关规定，或者行政或司法机构的要求，向第三方或者行政、司法机构披露；\n\nc)如您出现违反中国有关法律、法规或者相关规则的情况，需要向第三方披露；\n\n4.信息存储和交换\n\n本应用收集的有关您的信息和资料将保存在本应用及（或）其关联公司的服务器上，这些信息和资料可能传送至您所在国家、地区或本应用收集信息和资料所在地的境外并在境外被访问、存储和展示。\n\n5.信息安全\n\na)在使用本应用网络服务进行网上交易时，您不可避免的要向交易对方或潜在的交易对方披露自己的个人信息，如联络方式或者邮政地址。请您妥善保护自己的个人信息，仅在必要的情形下向他人提供。如您发现自己的个人信息泄密，请您立即联络本应用客服，以便本应用采取相应措施。\n\n\n开发者：高伟东").setPositiveButton("确定", new DialogInterfaceOnClickListenerC0438s(this)).create().show();
                break;
            case R.id.titlebar_left /* 2131099806 */:
                finish();
                break;
            case R.id.titlebar_right /* 2131099909 */:
                startActivity(new Intent(this.f758b, (Class<?>) RegisterActivity.class));
                break;
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f757a = (MyApplication) getApplicationContext();
        this.f758b = this;
        setContentView(R.layout.activity_login);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f759c = (LinearLayout) findViewById(R.id.background);
        this.f759c.setBackgroundResource(myApplication.m759c().m1380a());
        this.f760d = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f760d.setBackgroundResource(myApplication.m759c().f2039b);
        this.f761e = (TextView) findViewById(R.id.titlebar_center);
        this.f761e.setText("登  录");
        this.f761e.setVisibility(0);
        this.f762f = (ImageButton) findViewById(R.id.titlebar_left);
        this.f762f.setVisibility(0);
        this.f762f.setOnClickListener(this);
        this.f763g = (Button) findViewById(R.id.titlebar_right);
        this.f763g.setBackgroundResource(myApplication.m759c().f2041d);
        this.f763g.setText("注册");
        this.f763g.setVisibility(0);
        this.f763g.setOnClickListener(this);
        this.f764h = (EditText) findViewById(R.id.editText1);
        this.f765i = (EditText) findViewById(R.id.editText2);
        this.f766j = (Button) findViewById(R.id.button1);
        this.f766j.setBackgroundResource(myApplication.m759c().f2041d);
        this.f766j.setOnClickListener(this);
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        this.f764h.setText(MyApplication.f617n.gu_login_name);
        this.f765i.setText(MyApplication.f617n.gu_password);
    }
}
