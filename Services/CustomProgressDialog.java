package Services;

import Runtime.MMFRuntime;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

/* JADX INFO: loaded from: classes7.dex */
public class CustomProgressDialog extends Dialog {
    Context context;

    public CustomProgressDialog(Context context, String msg) {
        super(context);
        this.context = context;
        init(msg);
    }

    private void init(String msg) {
        boolean z;
        boolean z2 = true;
        requestWindowFeature(1);
        setContentView(MMFRuntime.inst.getResources().getIdentifier("custom_progress_layout", "layout", MMFRuntime.packageName));
        setCancelable(false);
        LinearLayout linearlayout = (LinearLayout) findViewById(MMFRuntime.inst.getIDsByName("progress_layout"));
        ProgressBar progressBar = (ProgressBar) findViewById(MMFRuntime.inst.getIDsByName("progress_bar"));
        TextView textview = (TextView) findViewById(MMFRuntime.inst.getIDsByName("progress_text"));
        if (progressBar != null) {
            progressBar.setIndeterminate(true);
        }
        if (textview == null) {
            return;
        }
        if (msg == null) {
            z = true;
        } else {
            z = false;
        }
        if (msg.length() != 0) {
            z2 = false;
        }
        if (z2 | z) {
            textview.setVisibility(8);
            getWindow().setBackgroundDrawable(new ColorDrawable(0));
        } else {
            linearlayout.setBackground(new ColorDrawable(-1));
            textview.setText(msg);
        }
    }

    public void showProgressDialog() {
        if (!isShowing()) {
            show();
        }
    }

    public void hideProgressDialog() {
        if (isShowing()) {
            dismiss();
        }
    }
}
