package com.ghosun.dict.activity;

import android.app.Activity;
import android.app.AlertDialog;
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
public class RegisterActivity extends Activity implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public MyApplication f912a;

    /* JADX INFO: renamed from: b */
    Context f913b;

    /* JADX INFO: renamed from: c */
    private LinearLayout f914c;

    /* JADX INFO: renamed from: d */
    private RelativeLayout f915d;

    /* JADX INFO: renamed from: e */
    private TextView f916e;

    /* JADX INFO: renamed from: f */
    private ImageButton f917f;

    /* JADX INFO: renamed from: g */
    private Button f918g;

    /* JADX INFO: renamed from: h */
    private EditText f919h;

    /* JADX INFO: renamed from: i */
    private EditText f920i;

    /* JADX INFO: renamed from: j */
    private EditText f921j;

    /* JADX INFO: renamed from: k */
    private EditText f922k;

    /* JADX INFO: renamed from: l */
    private Button f923l;

    /* JADX INFO: renamed from: a */
    private void m980a(View view, String str, String str2, String str3) {
        AsyncTaskC0284bn asyncTaskC0284bn = new AsyncTaskC0284bn(this, this.f913b, true, str, str2);
        if (view != null) {
            asyncTaskC0284bn.f558b = view;
        }
        asyncTaskC0284bn.m708a("loginName", str);
        try {
            asyncTaskC0284bn.m708a("password", C0203d.m662a(str2.getBytes()));
        } catch (Exception e) {
            e.printStackTrace();
        }
        asyncTaskC0284bn.m708a("userType", "0");
        asyncTaskC0284bn.m708a("realName", str3);
        asyncTaskC0284bn.m708a("sex", "0");
        asyncTaskC0284bn.f565i = "http://auth.dicts.cn/dict/service/UserCenter/Register.au";
        asyncTaskC0284bn.m710a();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.button1 /* 2131099661 */:
                String strTrim = this.f919h.getText().toString().trim();
                if (!C0204e.m666a(strTrim)) {
                    String strTrim2 = this.f920i.getText().toString().trim();
                    if (!C0204e.m666a(strTrim2)) {
                        String strTrim3 = this.f921j.getText().toString().trim();
                        if (!C0204e.m666a(strTrim3)) {
                            String strTrim4 = this.f922k.getText().toString().trim();
                            if (C0204e.m666a(strTrim4)) {
                                Toast.makeText(this.f913b, "请输入密码", 0).show();
                            } else if (!C0204e.m665a(strTrim3, strTrim4)) {
                                Toast.makeText(this.f913b, "密码不一致", 0).show();
                            } else {
                                m980a(view, strTrim, strTrim3, strTrim2);
                            }
                        } else {
                            Toast.makeText(this.f913b, "请输入密码", 0).show();
                        }
                    } else {
                        Toast.makeText(this.f913b, "请输入姓名", 0).show();
                    }
                } else {
                    Toast.makeText(this.f913b, "请输入手机号", 0).show();
                }
                break;
            case R.id.button2 /* 2131099741 */:
                new AlertDialog.Builder(this).setTitle("隐私政策").setMessage("本应用（词根词缀字典）注重并保护所有使用服务用户的个人隐私权。为了给您提供更准确、更有个性化的服务，本应用会按照本隐私权政策的规定使用和披露您的个人信息。但本应用将以高度的勤勉、审慎义务对待这些信息。除本隐私权政策另有规定外，在未征得您事先许可的情况下，本应用不会将这些信息对外披露或向第三方提供。本应用会不时更新本隐私权政策。您在同意本应用服务使用协议之时，即视为您已经同意本隐私权政策全部内容。本隐私权政策属于本应用服务使用协议不可分割的一部分。\n\n1.适用范围\n\na)在您使用本应用网络服务，本应用不自动接收并记录的您的手机上的信息；\n\n2.信息的使用\n\na)本应用会将单词笔记和生词本其上传至服务器，以便您能够更好地使用APP。\n\n3.信息披露\n\na)本应用不会将您的信息披露给不受信任的第三方。\n\nb)根据法律的有关规定，或者行政或司法机构的要求，向第三方或者行政、司法机构披露；\n\nc)如您出现违反中国有关法律、法规或者相关规则的情况，需要向第三方披露；\n\n4.信息存储和交换\n\n本应用收集的有关您的信息和资料将保存在本应用及（或）其关联公司的服务器上，这些信息和资料可能传送至您所在国家、地区或本应用收集信息和资料所在地的境外并在境外被访问、存储和展示。\n\n5.信息安全\n\na)在使用本应用网络服务进行网上交易时，您不可避免的要向交易对方或潜在的交易对方披露自己的个人信息，如联络方式或者邮政地址。请您妥善保护自己的个人信息，仅在必要的情形下向他人提供。如您发现自己的个人信息泄密，请您立即联络本应用客服，以便本应用采取相应措施。\n\n\n开发者：高伟东").setPositiveButton("确定", new DialogInterfaceOnClickListenerC0283bm(this)).create().show();
                break;
            case R.id.titlebar_left /* 2131099806 */:
                finish();
                break;
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f912a = (MyApplication) getApplicationContext();
        this.f913b = this;
        setContentView(R.layout.activity_register);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f914c = (LinearLayout) findViewById(R.id.background);
        this.f914c.setBackgroundResource(myApplication.m759c().m1380a());
        this.f915d = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f915d.setBackgroundResource(myApplication.m759c().f2039b);
        this.f916e = (TextView) findViewById(R.id.titlebar_center);
        this.f916e.setText("注  册");
        this.f916e.setVisibility(0);
        this.f917f = (ImageButton) findViewById(R.id.titlebar_left);
        this.f917f.setVisibility(0);
        this.f917f.setOnClickListener(this);
        this.f918g = (Button) findViewById(R.id.titlebar_right);
        this.f918g.setBackgroundResource(myApplication.m759c().f2041d);
        this.f918g.setText(ConstantsUI.PREF_FILE_PATH);
        this.f918g.setVisibility(8);
        this.f918g.setOnClickListener(this);
        this.f919h = (EditText) findViewById(R.id.editText1);
        this.f920i = (EditText) findViewById(R.id.editText2);
        this.f921j = (EditText) findViewById(R.id.editText3);
        this.f922k = (EditText) findViewById(R.id.editText4);
        this.f923l = (Button) findViewById(R.id.button1);
        this.f923l.setBackgroundResource(myApplication.m759c().f2041d);
        this.f923l.setOnClickListener(this);
    }
}
