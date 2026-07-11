package com.ghosun.dict.activity;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.android.p019e.C0217a;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p027d.C0500f;
import com.p013a.C0204e;
import com.tencent.p037mm.sdk.ConstantsUI;

/* JADX INFO: loaded from: classes.dex */
public class UpSuggestionActivity extends Activity implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    private MyApplication f988a;

    /* JADX INFO: renamed from: b */
    Context f989b;

    /* JADX INFO: renamed from: c */
    private LinearLayout f990c;

    /* JADX INFO: renamed from: d */
    private RelativeLayout f991d;

    /* JADX INFO: renamed from: e */
    private TextView f992e;

    /* JADX INFO: renamed from: f */
    private ImageButton f993f;

    /* JADX INFO: renamed from: g */
    private Button f994g;

    /* JADX INFO: renamed from: h */
    private EditText f995h;

    /* JADX INFO: renamed from: i */
    private Button f996i;

    /* JADX INFO: renamed from: a */
    private void m993a(View view, String str) {
        AsyncTaskC0289bs asyncTaskC0289bs = new AsyncTaskC0289bs(this, this.f989b, false);
        if (view != null) {
            asyncTaskC0289bs.f558b = view;
        }
        asyncTaskC0289bs.m708a("type", String.valueOf(0));
        asyncTaskC0289bs.m708a("userId", String.valueOf(MyApplication.f617n.gu_id));
        asyncTaskC0289bs.m708a("userName", MyApplication.f617n.gu_real_name);
        asyncTaskC0289bs.m708a("userAvatar", MyApplication.f617n.gu_avatar);
        asyncTaskC0289bs.m708a("platform", "3");
        try {
            asyncTaskC0289bs.m708a("app_version", C0217a.m727a((Activity) this));
        } catch (Exception e) {
            asyncTaskC0289bs.m708a("app_version", "1.0.0");
        }
        asyncTaskC0289bs.m708a("title", str);
        asyncTaskC0289bs.f565i = "http://auth.dicts.cn/dict/service/UserCenter/PostFeedBack.svc";
        asyncTaskC0289bs.m710a();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.button1 /* 2131099661 */:
                String strTrim = this.f995h.getText().toString().trim();
                if (!C0204e.m666a(strTrim)) {
                    m993a(view, strTrim);
                } else {
                    Toast.makeText(this.f989b, "请填写内容", 0).show();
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
        this.f988a = (MyApplication) getApplication();
        this.f989b = this;
        setContentView(R.layout.activity_upetyma);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f990c = (LinearLayout) findViewById(R.id.background);
        this.f990c.setBackgroundResource(myApplication.m759c().m1380a());
        this.f991d = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f991d.setBackgroundResource(myApplication.m759c().f2039b);
        this.f992e = (TextView) findViewById(R.id.titlebar_center);
        this.f992e.setText("意见与建议");
        this.f992e.setVisibility(0);
        this.f993f = (ImageButton) findViewById(R.id.titlebar_left);
        this.f993f.setVisibility(0);
        this.f993f.setOnClickListener(this);
        this.f994g = (Button) findViewById(R.id.titlebar_right);
        this.f994g.setBackgroundResource(myApplication.m759c().f2041d);
        this.f994g.setText(ConstantsUI.PREF_FILE_PATH);
        this.f994g.setVisibility(8);
        this.f994g.setOnClickListener(this);
        this.f995h = (EditText) findViewById(R.id.editText1);
        TextView textView = (TextView) findViewById(R.id.TextView1);
        switch (getIntent().getIntExtra("type", 0)) {
            case 1:
                this.f995h.setText(String.valueOf(getIntent().getStringExtra("word")) + "的词根应该是这样的：");
                textView.setText(getResources().getString(R.string.suggestion_word));
                break;
            case 2:
                this.f995h.setText(String.valueOf(getIntent().getStringExtra("word")) + "的例句应该是这样的：");
                textView.setText(getResources().getString(R.string.suggestion_word));
                break;
            default:
                textView.setText(getResources().getString(R.string.suggestion_default));
                break;
        }
        this.f996i = (Button) findViewById(R.id.button1);
        this.f996i.setBackgroundResource(myApplication.m759c().f2041d);
        this.f996i.setOnClickListener(this);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (MyApplication.f617n.gu_id <= 0) {
            AlertDialog.Builder builder = new AlertDialog.Builder(this.f989b);
            builder.setCancelable(true);
            builder.setTitle("未登录");
            builder.setMessage("是否登录？");
            builder.setPositiveButton("登录", new DialogInterfaceOnClickListenerC0288br(this));
            builder.setNegativeButton("取消", (DialogInterface.OnClickListener) null);
            builder.show();
        }
    }
}
