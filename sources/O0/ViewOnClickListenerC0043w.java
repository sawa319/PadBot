package O0;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.goat.app.MainActivity;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: renamed from: O0.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final /* synthetic */ class ViewOnClickListenerC0043w implements View.OnClickListener {
    public final /* synthetic */ Object II;
    public final /* synthetic */ int Il = 1;
    public final /* synthetic */ MainActivity lI;

    public /* synthetic */ ViewOnClickListenerC0043w(lII lii, MainActivity mainActivity) {
        this.II = lii;
        this.lI = mainActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.II;
        switch (this.Il) {
            case 0:
                int i = MainActivity.IlIlIlI;
                final MainActivity mainActivity = this.lI;
                AbstractC0000a.OO0(mainActivity, "this$0");
                final i1 i1Var = (i1) obj;
                AbstractC0000a.OO0(i1Var, "$plan");
                ScrollView scrollView = new ScrollView(mainActivity);
                LinearLayout linearLayout = new LinearLayout(mainActivity);
                linearLayout.setOrientation(1);
                linearLayout.setPadding(mainActivity.ll(20), mainActivity.ll(14), mainActivity.ll(20), mainActivity.ll(8));
                final int color = Color.parseColor("#B4690E");
                final C0036s0 c0036s0 = new C0036s0(false);
                c0036s0.lI = "sepay";
                final LinearLayout linearLayout2 = new LinearLayout(mainActivity);
                linearLayout2.setOrientation(0);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                layoutParams.bottomMargin = mainActivity.ll(10);
                linearLayout2.setLayoutParams(layoutParams);
                final TextView textView = new TextView(mainActivity);
                textView.setText("Ngân hàng (QR)\n" + i1Var.II);
                textView.setTextSize(12.0f);
                textView.setTypeface(null, 1);
                textView.setGravity(17);
                textView.setPadding(mainActivity.ll(8), mainActivity.ll(9), mainActivity.ll(8), mainActivity.ll(9));
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                layoutParams2.rightMargin = mainActivity.ll(6);
                textView.setLayoutParams(layoutParams2);
                final TextView textView2 = new TextView(mainActivity);
                textView2.setText("Binance Pay\n" + i1Var.Il() + " · 0 phí");
                textView2.setTextSize(12.0f);
                textView2.setTypeface(null, 1);
                textView2.setGravity(17);
                textView2.setPadding(mainActivity.ll(8), mainActivity.ll(9), mainActivity.ll(8), mainActivity.ll(9));
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                layoutParams3.leftMargin = mainActivity.ll(6);
                textView2.setLayoutParams(layoutParams3);
                linearLayout2.addView(textView);
                linearLayout2.addView(textView2);
                final TextView textView3 = new TextView(mainActivity);
                textView3.setTextSize(13.5f);
                int i2 = mainActivity.O0O;
                textView3.setTextColor(i2);
                textView3.setPadding(0, 0, 0, mainActivity.ll(10));
                final ImageView imageView = new ImageView(mainActivity);
                imageView.setVisibility(8);
                imageView.setAdjustViewBounds(true);
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                int i3 = mainActivity.f61O0;
                imageView.setBackground(mainActivity.IlO0(-1, 12, i3, 1));
                imageView.setPadding(mainActivity.ll(8), mainActivity.ll(8), mainActivity.ll(8), mainActivity.ll(8));
                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(mainActivity.ll(240), mainActivity.ll(240));
                layoutParams4.gravity = 1;
                layoutParams4.bottomMargin = mainActivity.ll(10);
                imageView.setLayoutParams(layoutParams4);
                final LinearLayout linearLayout3 = new LinearLayout(mainActivity);
                linearLayout3.setOrientation(1);
                linearLayout3.setBackground(mainActivity.IlO0(mainActivity.IlIl, 12, mainActivity.IIll, 1));
                linearLayout3.setPadding(mainActivity.ll(12), mainActivity.ll(10), mainActivity.ll(12), mainActivity.ll(10));
                linearLayout3.setVisibility(8);
                LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams5.bottomMargin = mainActivity.ll(10);
                linearLayout3.setLayoutParams(layoutParams5);
                final EditText editText = new EditText(mainActivity);
                editText.setHint("Số Zalo hoặc Email");
                editText.setSingleLine(true);
                editText.setTextColor(i2);
                editText.setHintTextColor(mainActivity.O00);
                editText.setBackground(mainActivity.IlO0(mainActivity.ll, 10, i3, 1));
                editText.setPadding(mainActivity.ll(12), mainActivity.ll(10), mainActivity.ll(12), mainActivity.ll(10));
                final TextView textView4 = new TextView(mainActivity);
                textView4.setTextSize(13.0f);
                textView4.setTextColor(mainActivity.OO0);
                textView4.setGravity(1);
                textView4.setPadding(0, mainActivity.ll(10), 0, 0);
                textView4.setVisibility(8);
                final Button button = new Button(mainActivity);
                button.setAllCaps(false);
                button.setTextColor(-1);
                LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, mainActivity.ll(44));
                layoutParams6.topMargin = mainActivity.ll(12);
                button.setLayoutParams(layoutParams6);
                MainActivity.lIlIl(c0036s0, textView, mainActivity, textView2, textView3, i1Var, button, color);
                linearLayout.addView(linearLayout2);
                linearLayout.addView(textView3);
                linearLayout.addView(imageView);
                linearLayout.addView(linearLayout3);
                linearLayout.addView(editText);
                linearLayout.addView(textView4);
                linearLayout.addView(button);
                scrollView.addView(linearLayout);
                final C0036s0 c0036s1 = new C0036s0(false);
                final C0029o0 c0029o0 = new C0029o0();
                final C0029o0 c0029o1 = new C0029o0();
                final int i4 = 0;
                textView.setOnClickListener(new View.OnClickListener() { // from class: O0.x
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        TextView textView5 = textView4;
                        C0036s0 c0036s2 = c0036s1;
                        switch (i4) {
                            case 0:
                                int i5 = MainActivity.IlIlIlI;
                                AbstractC0000a.OO0(c0036s2, "$createdOrder");
                                C0036s0 c0036s3 = c0036s0;
                                AbstractC0000a.OO0(c0036s3, "$selectedMethod");
                                AbstractC0000a.OO0(textView5, "$tvStatus");
                                TextView textView6 = textView;
                                AbstractC0000a.OO0(textView6, "$btnMethodBank");
                                MainActivity mainActivity2 = mainActivity;
                                AbstractC0000a.OO0(mainActivity2, "this$0");
                                TextView textView7 = textView2;
                                AbstractC0000a.OO0(textView7, "$btnMethodBinance");
                                TextView textView8 = textView3;
                                AbstractC0000a.OO0(textView8, "$tvSummary");
                                i1 i1Var2 = i1Var;
                                AbstractC0000a.OO0(i1Var2, "$plan");
                                Button button2 = button;
                                AbstractC0000a.OO0(button2, "$btnAction");
                                if (c0036s2.lI == null) {
                                    c0036s3.lI = "sepay";
                                    textView5.setVisibility(8);
                                    MainActivity.lIlIl(c0036s3, textView6, mainActivity2, textView7, textView8, i1Var2, button2, color);
                                    break;
                                }
                                break;
                            default:
                                int i6 = MainActivity.IlIlIlI;
                                AbstractC0000a.OO0(c0036s2, "$createdOrder");
                                C0036s0 c0036s4 = c0036s0;
                                AbstractC0000a.OO0(c0036s4, "$selectedMethod");
                                AbstractC0000a.OO0(textView5, "$tvStatus");
                                TextView textView9 = textView;
                                AbstractC0000a.OO0(textView9, "$btnMethodBank");
                                MainActivity mainActivity3 = mainActivity;
                                AbstractC0000a.OO0(mainActivity3, "this$0");
                                TextView textView10 = textView2;
                                AbstractC0000a.OO0(textView10, "$btnMethodBinance");
                                TextView textView11 = textView3;
                                AbstractC0000a.OO0(textView11, "$tvSummary");
                                i1 i1Var3 = i1Var;
                                AbstractC0000a.OO0(i1Var3, "$plan");
                                Button button3 = button;
                                AbstractC0000a.OO0(button3, "$btnAction");
                                if (c0036s2.lI == null) {
                                    c0036s4.lI = "binance_pay";
                                    textView5.setVisibility(8);
                                    MainActivity.lIlIl(c0036s4, textView9, mainActivity3, textView10, textView11, i1Var3, button3, color);
                                    break;
                                }
                                break;
                        }
                    }
                });
                final int i5 = 1;
                textView2.setOnClickListener(new View.OnClickListener() { // from class: O0.x
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        TextView textView5 = textView4;
                        C0036s0 c0036s2 = c0036s1;
                        switch (i5) {
                            case 0:
                                int i6 = MainActivity.IlIlIlI;
                                AbstractC0000a.OO0(c0036s2, "$createdOrder");
                                C0036s0 c0036s3 = c0036s0;
                                AbstractC0000a.OO0(c0036s3, "$selectedMethod");
                                AbstractC0000a.OO0(textView5, "$tvStatus");
                                TextView textView6 = textView;
                                AbstractC0000a.OO0(textView6, "$btnMethodBank");
                                MainActivity mainActivity2 = mainActivity;
                                AbstractC0000a.OO0(mainActivity2, "this$0");
                                TextView textView7 = textView2;
                                AbstractC0000a.OO0(textView7, "$btnMethodBinance");
                                TextView textView8 = textView3;
                                AbstractC0000a.OO0(textView8, "$tvSummary");
                                i1 i1Var2 = i1Var;
                                AbstractC0000a.OO0(i1Var2, "$plan");
                                Button button2 = button;
                                AbstractC0000a.OO0(button2, "$btnAction");
                                if (c0036s2.lI == null) {
                                    c0036s3.lI = "sepay";
                                    textView5.setVisibility(8);
                                    MainActivity.lIlIl(c0036s3, textView6, mainActivity2, textView7, textView8, i1Var2, button2, color);
                                    break;
                                }
                                break;
                            default:
                                int i7 = MainActivity.IlIlIlI;
                                AbstractC0000a.OO0(c0036s2, "$createdOrder");
                                C0036s0 c0036s4 = c0036s0;
                                AbstractC0000a.OO0(c0036s4, "$selectedMethod");
                                AbstractC0000a.OO0(textView5, "$tvStatus");
                                TextView textView9 = textView;
                                AbstractC0000a.OO0(textView9, "$btnMethodBank");
                                MainActivity mainActivity3 = mainActivity;
                                AbstractC0000a.OO0(mainActivity3, "this$0");
                                TextView textView10 = textView2;
                                AbstractC0000a.OO0(textView10, "$btnMethodBinance");
                                TextView textView11 = textView3;
                                AbstractC0000a.OO0(textView11, "$tvSummary");
                                i1 i1Var3 = i1Var;
                                AbstractC0000a.OO0(i1Var3, "$plan");
                                Button button3 = button;
                                AbstractC0000a.OO0(button3, "$btnAction");
                                if (c0036s2.lI == null) {
                                    c0036s4.lI = "binance_pay";
                                    textView5.setVisibility(8);
                                    MainActivity.lIlIl(c0036s4, textView9, mainActivity3, textView10, textView11, i1Var3, button3, color);
                                    break;
                                }
                                break;
                        }
                    }
                });
                final AlertDialog alertDialogCreate = new AlertDialog.Builder(mainActivity).setTitle("Mua " + i1Var.Il).setView(scrollView).setNegativeButton("Đóng", (DialogInterface.OnClickListener) null).create();
                final C0036s0 c0036s2 = new C0036s0(false);
                c0036s2.lI = new RunnableC0047y(c0036s1, c0029o0, c0029o1, button, mainActivity, c0036s2, alertDialogCreate, textView4);
                alertDialogCreate.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: O0.z
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        int i6 = MainActivity.IlIlIlI;
                        C0029o0 c0029o2 = c0029o0;
                        AbstractC0000a.OO0(c0029o2, "$dialogDismissed");
                        MainActivity mainActivity2 = mainActivity;
                        AbstractC0000a.OO0(mainActivity2, "this$0");
                        C0036s0 c0036s3 = c0036s2;
                        AbstractC0000a.OO0(c0036s3, "$pollRunnable");
                        EditText editText2 = editText;
                        AbstractC0000a.OO0(editText2, "$etContact");
                        c0029o2.Il = true;
                        Handler handler = mainActivity2.IlII;
                        Object obj2 = c0036s3.lI;
                        if (obj2 == null) {
                            AbstractC0000a.llO0Il("pollRunnable");
                            throw null;
                        }
                        handler.removeCallbacks((Runnable) obj2);
                        MainActivity.OOlI(editText2, mainActivity2, alertDialogCreate);
                    }
                });
                button.setOnClickListener(new View.OnClickListener() { // from class: O0.B
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i6 = MainActivity.IlIlIlI;
                        final C0036s0 c0036s3 = c0036s1;
                        AbstractC0000a.OO0(c0036s3, "$createdOrder");
                        final EditText editText2 = editText;
                        AbstractC0000a.OO0(editText2, "$etContact");
                        final TextView textView5 = textView4;
                        AbstractC0000a.OO0(textView5, "$tvStatus");
                        final MainActivity mainActivity2 = mainActivity;
                        AbstractC0000a.OO0(mainActivity2, "this$0");
                        final C0036s0 c0036s4 = c0036s0;
                        AbstractC0000a.OO0(c0036s4, "$selectedMethod");
                        final Button button2 = button;
                        AbstractC0000a.OO0(button2, "$btnAction");
                        final C0036s0 c0036s5 = c0036s2;
                        AbstractC0000a.OO0(c0036s5, "$pollRunnable");
                        final i1 i1Var2 = i1Var;
                        AbstractC0000a.OO0(i1Var2, "$plan");
                        final C0029o0 c0029o2 = c0029o0;
                        AbstractC0000a.OO0(c0029o2, "$dialogDismissed");
                        final LinearLayout linearLayout4 = linearLayout2;
                        AbstractC0000a.OO0(linearLayout4, "$methodRow");
                        final TextView textView6 = textView3;
                        AbstractC0000a.OO0(textView6, "$tvSummary");
                        final ImageView imageView2 = imageView;
                        AbstractC0000a.OO0(imageView2, "$ivQr");
                        final LinearLayout linearLayout5 = linearLayout3;
                        AbstractC0000a.OO0(linearLayout5, "$binanceBox");
                        final TextView textView7 = textView;
                        AbstractC0000a.OO0(textView7, "$btnMethodBank");
                        final TextView textView8 = textView2;
                        AbstractC0000a.OO0(textView8, "$btnMethodBinance");
                        C0029o0 c0029o3 = c0029o1;
                        AbstractC0000a.OO0(c0029o3, "$checkingPayment");
                        C0021k0 c0021k0 = (C0021k0) c0036s3.lI;
                        final AlertDialog alertDialog = alertDialogCreate;
                        if (c0021k0 != null) {
                            Handler handler = mainActivity2.IlII;
                            Object obj2 = c0036s5.lI;
                            if (obj2 == null) {
                                AbstractC0000a.llO0Il("pollRunnable");
                                throw null;
                            }
                            handler.removeCallbacks((Runnable) obj2);
                            MainActivity.llO0(c0036s3, c0029o2, c0029o3, button2, mainActivity2, c0036s5, alertDialog, textView5, true);
                            return;
                        }
                        final String string = X0.llO0IlI(editText2.getText().toString()).toString();
                        if (string.length() == 0) {
                            textView5.setText("Vui lòng nhập thông tin liên hệ.");
                            textView5.setTextColor(mainActivity2.Ill);
                            textView5.setVisibility(0);
                            return;
                        }
                        final String str = (String) c0036s4.lI;
                        MainActivity.OOlI(editText2, mainActivity2, alertDialog);
                        button2.setEnabled(false);
                        button2.setText("Đang tạo đơn...");
                        final int i7 = color;
                        mainActivity2.llII.execute(new Runnable() { // from class: O0.I
                            /* JADX WARN: Unreachable blocks removed: 2, instructions: 6 */
                            @Override // java.lang.Runnable
                            public final void run() {
                                Button button3;
                                LinearLayout linearLayout6;
                                final C0021k0 c0021k1;
                                String strOptString;
                                String strOptString2;
                                String strOptString3;
                                C0021k0 c0021k2;
                                String str2;
                                String str3;
                                int i8 = MainActivity.IlIlIlI;
                                final i1 i1Var3 = i1Var2;
                                AbstractC0000a.OO0(i1Var3, "$plan");
                                String str4 = string;
                                AbstractC0000a.OO0(str4, "$contact");
                                String str5 = str;
                                AbstractC0000a.OO0(str5, "$methodToUse");
                                final MainActivity mainActivity3 = mainActivity2;
                                AbstractC0000a.OO0(mainActivity3, "this$0");
                                final C0029o0 c0029o4 = c0029o2;
                                AbstractC0000a.OO0(c0029o4, "$dialogDismissed");
                                Button button4 = button2;
                                AbstractC0000a.OO0(button4, "$btnAction");
                                C0036s0 c0036s6 = c0036s3;
                                AbstractC0000a.OO0(c0036s6, "$createdOrder");
                                LinearLayout linearLayout7 = linearLayout4;
                                AbstractC0000a.OO0(linearLayout7, "$methodRow");
                                final EditText editText3 = editText2;
                                AbstractC0000a.OO0(editText3, "$etContact");
                                final TextView textView9 = textView6;
                                AbstractC0000a.OO0(textView9, "$tvSummary");
                                final ImageView imageView3 = imageView2;
                                AbstractC0000a.OO0(imageView3, "$ivQr");
                                final LinearLayout linearLayout8 = linearLayout5;
                                AbstractC0000a.OO0(linearLayout8, "$binanceBox");
                                final TextView textView10 = textView5;
                                AbstractC0000a.OO0(textView10, "$tvStatus");
                                final C0036s0 c0036s7 = c0036s5;
                                AbstractC0000a.OO0(c0036s7, "$pollRunnable");
                                final C0036s0 c0036s8 = c0036s4;
                                AbstractC0000a.OO0(c0036s8, "$selectedMethod");
                                final TextView textView11 = textView7;
                                AbstractC0000a.OO0(textView11, "$btnMethodBank");
                                final TextView textView12 = textView8;
                                AbstractC0000a.OO0(textView12, "$btnMethodBinance");
                                C0016i c0016i = C0016i.Il;
                                int i9 = i1Var3.lI;
                                try {
                                    C0025m0 c0025m0IlIl = C0016i.IlIl(c0016i, "/api/config", null, null, 14);
                                    int iIntValue = ((Number) c0025m0IlIl.Il).intValue();
                                    JSONObject jSONObject = (JSONObject) c0025m0IlIl.lI;
                                    linearLayout6 = linearLayout7;
                                    if (200 > iIntValue || iIntValue >= 300) {
                                        strOptString = "";
                                    } else {
                                        try {
                                            strOptString = jSONObject.optString("bank", "");
                                        } catch (Exception e) {
                                            e = e;
                                            button3 = button4;
                                            c0036s6 = c0036s6;
                                            c0021k1 = new C0021k0(false, null, null, null, null, null, null, null, null, null, 0.0d, null, "Không kết nối được server: " + e.getMessage(), 4094);
                                            Handler handler2 = mainActivity3.IlII;
                                            final AlertDialog alertDialog2 = alertDialog;
                                            final int i10 = i7;
                                            final Button button5 = button3;
                                            final C0036s0 c0036s9 = c0036s6;
                                            final LinearLayout linearLayout9 = linearLayout6;
                                            handler2.post(new Runnable() { // from class: O0.K
                                                /* JADX WARN: Code duplicated, block: B:46:0x0258  */
                                                /* JADX WARN: Code duplicated, block: B:47:0x0260  */
                                                @Override // java.lang.Runnable
                                                public final void run() throws Throwable {
                                                    Throwable th;
                                                    String string2;
                                                    StringBuilder sb;
                                                    String str6;
                                                    Handler handler3;
                                                    Object obj3;
                                                    int i11 = MainActivity.IlIlIlI;
                                                    MainActivity mainActivity4 = mainActivity3;
                                                    AbstractC0000a.OO0(mainActivity4, "this$0");
                                                    C0029o0 c0029o5 = c0029o4;
                                                    AbstractC0000a.OO0(c0029o5, "$dialogDismissed");
                                                    Button button6 = button5;
                                                    AbstractC0000a.OO0(button6, "$btnAction");
                                                    C0021k0 c0021k3 = c0021k1;
                                                    AbstractC0000a.OO0(c0021k3, "$res");
                                                    C0036s0 c0036s10 = c0036s9;
                                                    AbstractC0000a.OO0(c0036s10, "$createdOrder");
                                                    LinearLayout linearLayout10 = linearLayout9;
                                                    AbstractC0000a.OO0(linearLayout10, "$methodRow");
                                                    EditText editText4 = editText3;
                                                    AbstractC0000a.OO0(editText4, "$etContact");
                                                    TextView textView13 = textView9;
                                                    AbstractC0000a.OO0(textView13, "$tvSummary");
                                                    ImageView imageView4 = imageView3;
                                                    AbstractC0000a.OO0(imageView4, "$ivQr");
                                                    LinearLayout linearLayout11 = linearLayout8;
                                                    AbstractC0000a.OO0(linearLayout11, "$binanceBox");
                                                    TextView textView14 = textView10;
                                                    AbstractC0000a.OO0(textView14, "$tvStatus");
                                                    C0036s0 c0036s11 = c0036s7;
                                                    AbstractC0000a.OO0(c0036s11, "$pollRunnable");
                                                    i1 i1Var4 = i1Var3;
                                                    AbstractC0000a.OO0(i1Var4, "$plan");
                                                    C0036s0 c0036s12 = c0036s8;
                                                    AbstractC0000a.OO0(c0036s12, "$selectedMethod");
                                                    TextView textView15 = textView11;
                                                    AbstractC0000a.OO0(textView15, "$btnMethodBank");
                                                    TextView textView16 = textView12;
                                                    AbstractC0000a.OO0(textView16, "$btnMethodBinance");
                                                    if (mainActivity4.isFinishing() || mainActivity4.isDestroyed() || c0029o5.Il) {
                                                        return;
                                                    }
                                                    button6.setEnabled(true);
                                                    if (!c0021k3.Il) {
                                                        MainActivity.lIlIl(c0036s12, textView15, mainActivity4, textView16, textView13, i1Var4, button6, i10);
                                                        textView14.setText(c0021k3.O0O);
                                                        textView14.setTextColor(mainActivity4.Ill);
                                                        textView14.setVisibility(0);
                                                        return;
                                                    }
                                                    c0036s10.lI = c0021k3;
                                                    MainActivity.OOlI(editText4, mainActivity4, alertDialog2);
                                                    linearLayout10.setVisibility(8);
                                                    editText4.setVisibility(8);
                                                    textView13.setVisibility(8);
                                                    if (!AbstractC0000a.lI(c0021k3.ll, "binance_pay")) {
                                                        th = null;
                                                        linearLayout11.setVisibility(8);
                                                        StringBuilder sb2 = new StringBuilder();
                                                        String str7 = c0021k3.f45O0;
                                                        if (!f1.lIlIO0(str7)) {
                                                            String str8 = c0021k3.OO;
                                                            if (!f1.lIlIO0(str8)) {
                                                                sb2.append("Chuyển khoản: " + str7 + " • " + str8);
                                                                String str9 = c0021k3.IlI;
                                                                if (!f1.lIlIO0(str9)) {
                                                                    sb2.append(" (" + str9 + ")");
                                                                }
                                                                sb2.append("\nSố tiền: " + i1Var4.II);
                                                                String str10 = c0021k3.lIl;
                                                                if (!f1.lIlIO0(str10)) {
                                                                    sb2.append("\nNội dung CK: ".concat(str10));
                                                                }
                                                            }
                                                        }
                                                        String string3 = sb2.toString();
                                                        AbstractC0000a.O0O(string3, "toString(...)");
                                                        if (c0021k3.IIl.length() > 0) {
                                                            mainActivity4.llII.execute(new M(c0021k3, mainActivity4, c0029o5, imageView4, string3, textView14));
                                                        }
                                                        if (!f1.lIlIO0(string3)) {
                                                            sb = new StringBuilder("Quét mã QR hoặc chuyển khoản:\n");
                                                            sb.append(string3);
                                                            str6 = "\nHệ thống tự kích hoạt sau vài giây...";
                                                        } else {
                                                            string2 = "Quét mã QR để thanh toán. Hệ thống tự kích hoạt sau vài giây...";
                                                        }
                                                        textView14.setText(string2);
                                                        textView14.setTextColor(mainActivity4.OO0);
                                                        textView14.setVisibility(0);
                                                        button6.setBackground(mainActivity4.IlO0(mainActivity4.OO, 10, 0, 0));
                                                        button6.setText("Kiểm tra thanh toán");
                                                        handler3 = mainActivity4.IlII;
                                                        obj3 = c0036s11.lI;
                                                        if (obj3 != null) {
                                                            handler3.postDelayed((Runnable) obj3, 4000L);
                                                        } else {
                                                            AbstractC0000a.llO0Il("pollRunnable");
                                                            throw th;
                                                        }
                                                    }
                                                    imageView4.setVisibility(8);
                                                    linearLayout11.removeAllViews();
                                                    TextView textView17 = new TextView(mainActivity4);
                                                    textView17.setText("Binance Pay · Chuyển nội bộ (0 phí)");
                                                    textView17.setTextSize(13.5f);
                                                    textView17.setTypeface(null, 1);
                                                    textView17.setTextColor(mainActivity4.lIlI);
                                                    linearLayout11.addView(textView17);
                                                    String str11 = c0021k3.lII;
                                                    boolean zLIlIO0 = f1.lIlIO0(str11);
                                                    int i12 = i1Var4.ll;
                                                    String strValueOf = zLIlIO0 ? String.valueOf(i12) : str11;
                                                    String str12 = c0021k3.llI;
                                                    if (f1.lIlIO0(str12)) {
                                                        str12 = "—";
                                                    }
                                                    String str13 = strValueOf;
                                                    th = null;
                                                    MainActivity.IlIlI(mainActivity4, linearLayout11, "Binance Pay ID (UID)", str12, c0021k3.llI, mainActivity4.lIlI);
                                                    MainActivity.IlIlI(mainActivity4, linearLayout11, "Số tiền USDT chính xác", str13 + " USDT", str13, mainActivity4.IlI);
                                                    String str14 = c0021k3.lIl;
                                                    MainActivity.IlIlI(mainActivity4, linearLayout11, "Ghi chú (Note)", str14, str14, mainActivity4.O0O);
                                                    TextView textView18 = new TextView(mainActivity4);
                                                    textView18.setText("Mở Binance → Pay → Gửi → chọn Binance ID (0 phí).\nChuyển ĐÚNG số tiền USDT ở trên (hoặc dán Ghi chú), app sẽ tự kích hoạt sau vài giây.");
                                                    textView18.setTextSize(11.5f);
                                                    textView18.setTextColor(mainActivity4.O0O);
                                                    textView18.setLineSpacing(mainActivity4.ll(2), 1.0f);
                                                    textView18.setPadding(0, mainActivity4.ll(8), 0, 0);
                                                    linearLayout11.addView(textView18);
                                                    linearLayout11.setVisibility(0);
                                                    String strValueOf2 = f1.lIlIO0(str11) ? String.valueOf(i12) : str11;
                                                    sb = new StringBuilder("Đang chờ nhận ");
                                                    sb.append(strValueOf2);
                                                    str6 = " USDT qua Binance Pay. Hệ thống tự kích hoạt sau vài giây...";
                                                    sb.append(str6);
                                                    string2 = sb.toString();
                                                    textView14.setText(string2);
                                                    textView14.setTextColor(mainActivity4.OO0);
                                                    textView14.setVisibility(0);
                                                    button6.setBackground(mainActivity4.IlO0(mainActivity4.OO, 10, 0, 0));
                                                    button6.setText("Kiểm tra thanh toán");
                                                    handler3 = mainActivity4.IlII;
                                                    obj3 = c0036s11.lI;
                                                    if (obj3 != null) {
                                                        handler3.postDelayed((Runnable) obj3, 4000L);
                                                    } else {
                                                        AbstractC0000a.llO0Il("pollRunnable");
                                                        throw th;
                                                    }
                                                }
                                            });
                                        }
                                    }
                                    if (200 > iIntValue || iIntValue >= 300) {
                                        strOptString2 = "";
                                    } else {
                                        try {
                                            strOptString2 = jSONObject.optString("account", "");
                                        } catch (Exception e2) {
                                            e = e2;
                                            button3 = button4;
                                            c0021k1 = new C0021k0(false, null, null, null, null, null, null, null, null, null, 0.0d, null, "Không kết nối được server: " + e.getMessage(), 4094);
                                            Handler handler3 = mainActivity3.IlII;
                                            final AlertDialog alertDialog3 = alertDialog;
                                            final int i11 = i7;
                                            final Button button6 = button3;
                                            final C0036s0 c0036s10 = c0036s6;
                                            final LinearLayout linearLayout10 = linearLayout6;
                                            handler3.post(new Runnable() { // from class: O0.K
                                                /* JADX WARN: Code duplicated, block: B:46:0x0258  */
                                                /* JADX WARN: Code duplicated, block: B:47:0x0260  */
                                                @Override // java.lang.Runnable
                                                public final void run() throws Throwable {
                                                    Throwable th;
                                                    String string2;
                                                    StringBuilder sb;
                                                    String str6;
                                                    Handler handler4;
                                                    Object obj3;
                                                    int i12 = MainActivity.IlIlIlI;
                                                    MainActivity mainActivity4 = mainActivity3;
                                                    AbstractC0000a.OO0(mainActivity4, "this$0");
                                                    C0029o0 c0029o5 = c0029o4;
                                                    AbstractC0000a.OO0(c0029o5, "$dialogDismissed");
                                                    Button button7 = button6;
                                                    AbstractC0000a.OO0(button7, "$btnAction");
                                                    C0021k0 c0021k3 = c0021k1;
                                                    AbstractC0000a.OO0(c0021k3, "$res");
                                                    C0036s0 c0036s11 = c0036s10;
                                                    AbstractC0000a.OO0(c0036s11, "$createdOrder");
                                                    LinearLayout linearLayout11 = linearLayout10;
                                                    AbstractC0000a.OO0(linearLayout11, "$methodRow");
                                                    EditText editText4 = editText3;
                                                    AbstractC0000a.OO0(editText4, "$etContact");
                                                    TextView textView13 = textView9;
                                                    AbstractC0000a.OO0(textView13, "$tvSummary");
                                                    ImageView imageView4 = imageView3;
                                                    AbstractC0000a.OO0(imageView4, "$ivQr");
                                                    LinearLayout linearLayout12 = linearLayout8;
                                                    AbstractC0000a.OO0(linearLayout12, "$binanceBox");
                                                    TextView textView14 = textView10;
                                                    AbstractC0000a.OO0(textView14, "$tvStatus");
                                                    C0036s0 c0036s12 = c0036s7;
                                                    AbstractC0000a.OO0(c0036s12, "$pollRunnable");
                                                    i1 i1Var4 = i1Var3;
                                                    AbstractC0000a.OO0(i1Var4, "$plan");
                                                    C0036s0 c0036s13 = c0036s8;
                                                    AbstractC0000a.OO0(c0036s13, "$selectedMethod");
                                                    TextView textView15 = textView11;
                                                    AbstractC0000a.OO0(textView15, "$btnMethodBank");
                                                    TextView textView16 = textView12;
                                                    AbstractC0000a.OO0(textView16, "$btnMethodBinance");
                                                    if (mainActivity4.isFinishing() || mainActivity4.isDestroyed() || c0029o5.Il) {
                                                        return;
                                                    }
                                                    button7.setEnabled(true);
                                                    if (!c0021k3.Il) {
                                                        MainActivity.lIlIl(c0036s13, textView15, mainActivity4, textView16, textView13, i1Var4, button7, i11);
                                                        textView14.setText(c0021k3.O0O);
                                                        textView14.setTextColor(mainActivity4.Ill);
                                                        textView14.setVisibility(0);
                                                        return;
                                                    }
                                                    c0036s11.lI = c0021k3;
                                                    MainActivity.OOlI(editText4, mainActivity4, alertDialog3);
                                                    linearLayout11.setVisibility(8);
                                                    editText4.setVisibility(8);
                                                    textView13.setVisibility(8);
                                                    if (!AbstractC0000a.lI(c0021k3.ll, "binance_pay")) {
                                                        th = null;
                                                        linearLayout12.setVisibility(8);
                                                        StringBuilder sb2 = new StringBuilder();
                                                        String str7 = c0021k3.f45O0;
                                                        if (!f1.lIlIO0(str7)) {
                                                            String str8 = c0021k3.OO;
                                                            if (!f1.lIlIO0(str8)) {
                                                                sb2.append("Chuyển khoản: " + str7 + " • " + str8);
                                                                String str9 = c0021k3.IlI;
                                                                if (!f1.lIlIO0(str9)) {
                                                                    sb2.append(" (" + str9 + ")");
                                                                }
                                                                sb2.append("\nSố tiền: " + i1Var4.II);
                                                                String str10 = c0021k3.lIl;
                                                                if (!f1.lIlIO0(str10)) {
                                                                    sb2.append("\nNội dung CK: ".concat(str10));
                                                                }
                                                            }
                                                        }
                                                        String string3 = sb2.toString();
                                                        AbstractC0000a.O0O(string3, "toString(...)");
                                                        if (c0021k3.IIl.length() > 0) {
                                                            mainActivity4.llII.execute(new M(c0021k3, mainActivity4, c0029o5, imageView4, string3, textView14));
                                                        }
                                                        if (!f1.lIlIO0(string3)) {
                                                            sb = new StringBuilder("Quét mã QR hoặc chuyển khoản:\n");
                                                            sb.append(string3);
                                                            str6 = "\nHệ thống tự kích hoạt sau vài giây...";
                                                        } else {
                                                            string2 = "Quét mã QR để thanh toán. Hệ thống tự kích hoạt sau vài giây...";
                                                        }
                                                        textView14.setText(string2);
                                                        textView14.setTextColor(mainActivity4.OO0);
                                                        textView14.setVisibility(0);
                                                        button7.setBackground(mainActivity4.IlO0(mainActivity4.OO, 10, 0, 0));
                                                        button7.setText("Kiểm tra thanh toán");
                                                        handler4 = mainActivity4.IlII;
                                                        obj3 = c0036s12.lI;
                                                        if (obj3 != null) {
                                                            handler4.postDelayed((Runnable) obj3, 4000L);
                                                        } else {
                                                            AbstractC0000a.llO0Il("pollRunnable");
                                                            throw th;
                                                        }
                                                    }
                                                    imageView4.setVisibility(8);
                                                    linearLayout12.removeAllViews();
                                                    TextView textView17 = new TextView(mainActivity4);
                                                    textView17.setText("Binance Pay · Chuyển nội bộ (0 phí)");
                                                    textView17.setTextSize(13.5f);
                                                    textView17.setTypeface(null, 1);
                                                    textView17.setTextColor(mainActivity4.lIlI);
                                                    linearLayout12.addView(textView17);
                                                    String str11 = c0021k3.lII;
                                                    boolean zLIlIO0 = f1.lIlIO0(str11);
                                                    int i13 = i1Var4.ll;
                                                    String strValueOf = zLIlIO0 ? String.valueOf(i13) : str11;
                                                    String str12 = c0021k3.llI;
                                                    if (f1.lIlIO0(str12)) {
                                                        str12 = "—";
                                                    }
                                                    String str13 = strValueOf;
                                                    th = null;
                                                    MainActivity.IlIlI(mainActivity4, linearLayout12, "Binance Pay ID (UID)", str12, c0021k3.llI, mainActivity4.lIlI);
                                                    MainActivity.IlIlI(mainActivity4, linearLayout12, "Số tiền USDT chính xác", str13 + " USDT", str13, mainActivity4.IlI);
                                                    String str14 = c0021k3.lIl;
                                                    MainActivity.IlIlI(mainActivity4, linearLayout12, "Ghi chú (Note)", str14, str14, mainActivity4.O0O);
                                                    TextView textView18 = new TextView(mainActivity4);
                                                    textView18.setText("Mở Binance → Pay → Gửi → chọn Binance ID (0 phí).\nChuyển ĐÚNG số tiền USDT ở trên (hoặc dán Ghi chú), app sẽ tự kích hoạt sau vài giây.");
                                                    textView18.setTextSize(11.5f);
                                                    textView18.setTextColor(mainActivity4.O0O);
                                                    textView18.setLineSpacing(mainActivity4.ll(2), 1.0f);
                                                    textView18.setPadding(0, mainActivity4.ll(8), 0, 0);
                                                    linearLayout12.addView(textView18);
                                                    linearLayout12.setVisibility(0);
                                                    String strValueOf2 = f1.lIlIO0(str11) ? String.valueOf(i13) : str11;
                                                    sb = new StringBuilder("Đang chờ nhận ");
                                                    sb.append(strValueOf2);
                                                    str6 = " USDT qua Binance Pay. Hệ thống tự kích hoạt sau vài giây...";
                                                    sb.append(str6);
                                                    string2 = sb.toString();
                                                    textView14.setText(string2);
                                                    textView14.setTextColor(mainActivity4.OO0);
                                                    textView14.setVisibility(0);
                                                    button7.setBackground(mainActivity4.IlO0(mainActivity4.OO, 10, 0, 0));
                                                    button7.setText("Kiểm tra thanh toán");
                                                    handler4 = mainActivity4.IlII;
                                                    obj3 = c0036s12.lI;
                                                    if (obj3 != null) {
                                                        handler4.postDelayed((Runnable) obj3, 4000L);
                                                    } else {
                                                        AbstractC0000a.llO0Il("pollRunnable");
                                                        throw th;
                                                    }
                                                }
                                            });
                                        }
                                    }
                                    String strOptString4 = (200 > iIntValue || iIntValue >= 300) ? "" : jSONObject.optString("holder", "");
                                    button3 = button4;
                                    if (200 > iIntValue || iIntValue >= 300) {
                                        strOptString3 = "";
                                    } else {
                                        try {
                                            strOptString3 = jSONObject.optString("binance_pay_id", "");
                                        } catch (Exception e3) {
                                            e = e3;
                                            c0021k1 = new C0021k0(false, null, null, null, null, null, null, null, null, null, 0.0d, null, "Không kết nối được server: " + e.getMessage(), 4094);
                                        }
                                    }
                                    String str6 = strOptString3;
                                    C0025m0 c0025m0IlIl2 = C0016i.IlIl(c0016i, "/api/orders", new JSONObject().put("months", i9).put("quantity", 1).put("contact", X0.llO0IlI(str4).toString()).put("payment_method", str5), null, 8);
                                    int iIntValue2 = ((Number) c0025m0IlIl2.Il).intValue();
                                    JSONObject jSONObject2 = (JSONObject) c0025m0IlIl2.lI;
                                    if (200 > iIntValue2 || iIntValue2 >= 300) {
                                        String strOptString5 = jSONObject2.optString("error", "Không tạo được đơn (HTTP " + iIntValue2 + ")");
                                        AbstractC0000a.O0O(strOptString5, "optString(...)");
                                        c0021k2 = new C0021k0(false, null, null, null, null, null, null, null, null, null, 0.0d, null, strOptString5, 4094);
                                    } else {
                                        String strOptString6 = jSONObject2.optString("id", "");
                                        String strOptString7 = jSONObject2.optString("payment_method", str5);
                                        if (!f1.lIlIO0(strOptString7)) {
                                            str5 = strOptString7;
                                        }
                                        AbstractC0000a.Ill(strOptString);
                                        String lowerCase = strOptString.toLowerCase(Locale.ROOT);
                                        AbstractC0000a.O0O(lowerCase, "toLowerCase(...)");
                                        String str7 = (X0.IlIlII(lowerCase, "vietin", false) || strOptString.equalsIgnoreCase("ICB")) ? "SEVQR " : "";
                                        String strOptString8 = jSONObject2.optString("transfer_content", "");
                                        if (f1.lIlIO0(strOptString8)) {
                                            if (str5.equals("binance_pay")) {
                                                str3 = strOptString6;
                                            } else {
                                                str3 = str7 + strOptString6;
                                            }
                                            str2 = str3;
                                        } else {
                                            str2 = strOptString8;
                                        }
                                        String strOptString9 = jSONObject2.optString("qr_url", "");
                                        String strOptString10 = jSONObject2.optString("binance_pay_id", "");
                                        String str8 = f1.lIlIO0(strOptString10) ? str6 : strOptString10;
                                        double dOptDouble = jSONObject2.optDouble("usdt_amount", 0.0d);
                                        String strOptString11 = jSONObject2.optString("usdt_exact_str", "");
                                        AbstractC0000a.Ill(strOptString6);
                                        String strOptString12 = jSONObject2.optString("token", "");
                                        AbstractC0000a.O0O(strOptString12, "optString(...)");
                                        AbstractC0000a.Ill(strOptString2);
                                        AbstractC0000a.Ill(strOptString4);
                                        AbstractC0000a.Ill(str2);
                                        AbstractC0000a.Ill(strOptString9);
                                        AbstractC0000a.Ill(str8);
                                        AbstractC0000a.Ill(strOptString11);
                                        c0021k2 = new C0021k0(true, strOptString6, strOptString12, str5, strOptString, strOptString2, strOptString4, str2, strOptString9, str8, dOptDouble, strOptString11, null, 4096);
                                    }
                                    c0021k1 = c0021k2;
                                } catch (Exception e4) {
                                    e = e4;
                                    button3 = button4;
                                    c0036s6 = c0036s6;
                                    linearLayout6 = linearLayout7;
                                }
                                Handler handler4 = mainActivity3.IlII;
                                final AlertDialog alertDialog4 = alertDialog;
                                final int i12 = i7;
                                final Button button7 = button3;
                                final C0036s0 c0036s11 = c0036s6;
                                final LinearLayout linearLayout11 = linearLayout6;
                                handler4.post(new Runnable() { // from class: O0.K
                                    /* JADX WARN: Code duplicated, block: B:46:0x0258  */
                                    /* JADX WARN: Code duplicated, block: B:47:0x0260  */
                                    @Override // java.lang.Runnable
                                    public final void run() throws Throwable {
                                        Throwable th;
                                        String string2;
                                        StringBuilder sb;
                                        String str9;
                                        Handler handler5;
                                        Object obj3;
                                        int i13 = MainActivity.IlIlIlI;
                                        MainActivity mainActivity4 = mainActivity3;
                                        AbstractC0000a.OO0(mainActivity4, "this$0");
                                        C0029o0 c0029o5 = c0029o4;
                                        AbstractC0000a.OO0(c0029o5, "$dialogDismissed");
                                        Button button8 = button7;
                                        AbstractC0000a.OO0(button8, "$btnAction");
                                        C0021k0 c0021k3 = c0021k1;
                                        AbstractC0000a.OO0(c0021k3, "$res");
                                        C0036s0 c0036s12 = c0036s11;
                                        AbstractC0000a.OO0(c0036s12, "$createdOrder");
                                        LinearLayout linearLayout12 = linearLayout11;
                                        AbstractC0000a.OO0(linearLayout12, "$methodRow");
                                        EditText editText4 = editText3;
                                        AbstractC0000a.OO0(editText4, "$etContact");
                                        TextView textView13 = textView9;
                                        AbstractC0000a.OO0(textView13, "$tvSummary");
                                        ImageView imageView4 = imageView3;
                                        AbstractC0000a.OO0(imageView4, "$ivQr");
                                        LinearLayout linearLayout13 = linearLayout8;
                                        AbstractC0000a.OO0(linearLayout13, "$binanceBox");
                                        TextView textView14 = textView10;
                                        AbstractC0000a.OO0(textView14, "$tvStatus");
                                        C0036s0 c0036s13 = c0036s7;
                                        AbstractC0000a.OO0(c0036s13, "$pollRunnable");
                                        i1 i1Var4 = i1Var3;
                                        AbstractC0000a.OO0(i1Var4, "$plan");
                                        C0036s0 c0036s14 = c0036s8;
                                        AbstractC0000a.OO0(c0036s14, "$selectedMethod");
                                        TextView textView15 = textView11;
                                        AbstractC0000a.OO0(textView15, "$btnMethodBank");
                                        TextView textView16 = textView12;
                                        AbstractC0000a.OO0(textView16, "$btnMethodBinance");
                                        if (mainActivity4.isFinishing() || mainActivity4.isDestroyed() || c0029o5.Il) {
                                            return;
                                        }
                                        button8.setEnabled(true);
                                        if (!c0021k3.Il) {
                                            MainActivity.lIlIl(c0036s14, textView15, mainActivity4, textView16, textView13, i1Var4, button8, i12);
                                            textView14.setText(c0021k3.O0O);
                                            textView14.setTextColor(mainActivity4.Ill);
                                            textView14.setVisibility(0);
                                            return;
                                        }
                                        c0036s12.lI = c0021k3;
                                        MainActivity.OOlI(editText4, mainActivity4, alertDialog4);
                                        linearLayout12.setVisibility(8);
                                        editText4.setVisibility(8);
                                        textView13.setVisibility(8);
                                        if (!AbstractC0000a.lI(c0021k3.ll, "binance_pay")) {
                                            th = null;
                                            linearLayout13.setVisibility(8);
                                            StringBuilder sb2 = new StringBuilder();
                                            String str10 = c0021k3.f45O0;
                                            if (!f1.lIlIO0(str10)) {
                                                String str11 = c0021k3.OO;
                                                if (!f1.lIlIO0(str11)) {
                                                    sb2.append("Chuyển khoản: " + str10 + " • " + str11);
                                                    String str12 = c0021k3.IlI;
                                                    if (!f1.lIlIO0(str12)) {
                                                        sb2.append(" (" + str12 + ")");
                                                    }
                                                    sb2.append("\nSố tiền: " + i1Var4.II);
                                                    String str13 = c0021k3.lIl;
                                                    if (!f1.lIlIO0(str13)) {
                                                        sb2.append("\nNội dung CK: ".concat(str13));
                                                    }
                                                }
                                            }
                                            String string3 = sb2.toString();
                                            AbstractC0000a.O0O(string3, "toString(...)");
                                            if (c0021k3.IIl.length() > 0) {
                                                mainActivity4.llII.execute(new M(c0021k3, mainActivity4, c0029o5, imageView4, string3, textView14));
                                            }
                                            if (!f1.lIlIO0(string3)) {
                                                sb = new StringBuilder("Quét mã QR hoặc chuyển khoản:\n");
                                                sb.append(string3);
                                                str9 = "\nHệ thống tự kích hoạt sau vài giây...";
                                            } else {
                                                string2 = "Quét mã QR để thanh toán. Hệ thống tự kích hoạt sau vài giây...";
                                            }
                                            textView14.setText(string2);
                                            textView14.setTextColor(mainActivity4.OO0);
                                            textView14.setVisibility(0);
                                            button8.setBackground(mainActivity4.IlO0(mainActivity4.OO, 10, 0, 0));
                                            button8.setText("Kiểm tra thanh toán");
                                            handler5 = mainActivity4.IlII;
                                            obj3 = c0036s13.lI;
                                            if (obj3 != null) {
                                                handler5.postDelayed((Runnable) obj3, 4000L);
                                            } else {
                                                AbstractC0000a.llO0Il("pollRunnable");
                                                throw th;
                                            }
                                        }
                                        imageView4.setVisibility(8);
                                        linearLayout13.removeAllViews();
                                        TextView textView17 = new TextView(mainActivity4);
                                        textView17.setText("Binance Pay · Chuyển nội bộ (0 phí)");
                                        textView17.setTextSize(13.5f);
                                        textView17.setTypeface(null, 1);
                                        textView17.setTextColor(mainActivity4.lIlI);
                                        linearLayout13.addView(textView17);
                                        String str14 = c0021k3.lII;
                                        boolean zLIlIO0 = f1.lIlIO0(str14);
                                        int i14 = i1Var4.ll;
                                        String strValueOf = zLIlIO0 ? String.valueOf(i14) : str14;
                                        String str15 = c0021k3.llI;
                                        if (f1.lIlIO0(str15)) {
                                            str15 = "—";
                                        }
                                        String str16 = strValueOf;
                                        th = null;
                                        MainActivity.IlIlI(mainActivity4, linearLayout13, "Binance Pay ID (UID)", str15, c0021k3.llI, mainActivity4.lIlI);
                                        MainActivity.IlIlI(mainActivity4, linearLayout13, "Số tiền USDT chính xác", str16 + " USDT", str16, mainActivity4.IlI);
                                        String str17 = c0021k3.lIl;
                                        MainActivity.IlIlI(mainActivity4, linearLayout13, "Ghi chú (Note)", str17, str17, mainActivity4.O0O);
                                        TextView textView18 = new TextView(mainActivity4);
                                        textView18.setText("Mở Binance → Pay → Gửi → chọn Binance ID (0 phí).\nChuyển ĐÚNG số tiền USDT ở trên (hoặc dán Ghi chú), app sẽ tự kích hoạt sau vài giây.");
                                        textView18.setTextSize(11.5f);
                                        textView18.setTextColor(mainActivity4.O0O);
                                        textView18.setLineSpacing(mainActivity4.ll(2), 1.0f);
                                        textView18.setPadding(0, mainActivity4.ll(8), 0, 0);
                                        linearLayout13.addView(textView18);
                                        linearLayout13.setVisibility(0);
                                        String strValueOf2 = f1.lIlIO0(str14) ? String.valueOf(i14) : str14;
                                        sb = new StringBuilder("Đang chờ nhận ");
                                        sb.append(strValueOf2);
                                        str9 = " USDT qua Binance Pay. Hệ thống tự kích hoạt sau vài giây...";
                                        sb.append(str9);
                                        string2 = sb.toString();
                                        textView14.setText(string2);
                                        textView14.setTextColor(mainActivity4.OO0);
                                        textView14.setVisibility(0);
                                        button8.setBackground(mainActivity4.IlO0(mainActivity4.OO, 10, 0, 0));
                                        button8.setText("Kiểm tra thanh toán");
                                        handler5 = mainActivity4.IlII;
                                        obj3 = c0036s13.lI;
                                        if (obj3 != null) {
                                            handler5.postDelayed((Runnable) obj3, 4000L);
                                        } else {
                                            AbstractC0000a.llO0Il("pollRunnable");
                                            throw th;
                                        }
                                    }
                                });
                            }
                        });
                    }
                });
                alertDialogCreate.show();
                break;
            default:
                int i6 = MainActivity.IlIlIlI;
                lII lii = (lII) obj;
                AbstractC0000a.OO0(lii, "$info");
                MainActivity mainActivity2 = this.lI;
                AbstractC0000a.OO0(mainActivity2, "this$0");
                try {
                    mainActivity2.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(AbstractC0000a.O0IlI(lii))));
                } catch (Exception e) {
                    Toast.makeText(mainActivity2, "Không mở được trình duyệt: " + e.getMessage(), 0).show();
                }
                break;
        }
    }

    public /* synthetic */ ViewOnClickListenerC0043w(MainActivity mainActivity, i1 i1Var) {
        this.lI = mainActivity;
        this.II = i1Var;
    }
}
