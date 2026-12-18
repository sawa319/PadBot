package com.goat.app;

import O0.A;
import O0.AbstractC0000a;
import O0.C0001a0;
import O0.C0005c0;
import O0.C0007d0;
import O0.C0016i;
import O0.C0019j0;
import O0.C0021k0;
import O0.C0025m0;
import O0.C0029o0;
import O0.C0036s0;
import O0.C0050z0;
import O0.DialogInterfaceOnClickListenerC0035s;
import O0.DialogInterfaceOnDismissListenerC0030p;
import O0.I0;
import O0.IIO0;
import O0.IlIlI;
import O0.IlIlIl;
import O0.IlO0l;
import O0.J0;
import O0.K0;
import O0.O0Il;
import O0.O0IlO0I;
import O0.O0O;
import O0.O0O0;
import O0.O0O0OO;
import O0.OO0OO0O;
import O0.OOlI;
import O0.OOlIO0l;
import O0.RunnableC0037t;
import O0.T;
import O0.U;
import O0.V;
import O0.ViewOnClickListenerC0026n;
import O0.ViewOnClickListenerC0043w;
import O0.X0;
import O0.e1;
import O0.f1;
import O0.i1;
import O0.j1;
import O0.lI0O;
import O0.lI0OIl;
import O0.lII;
import O0.lIlI;
import O0.lIlIlI;
import O0.lIll;
import O0.llI;
import O0.llO0;
import O0.llO0IlI;
import O0.r;
import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.Editable;
import android.text.InputFilter;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.goat.app.MainActivity;
import com.goat.app.RootStatus;
import java.io.File;
import java.net.Socket;
import java.nio.charset.Charset;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class MainActivity extends Activity {
    public static final /* synthetic */ int IlIlIlI = 0;
    public boolean IIO0;
    public LinearLayout IIlIlI;
    public long IIlO0;
    public LinearLayout IIlO0I;
    public TextView IIlO0l;
    public boolean IIllI;
    public TextView IIllII;
    public TextView IIllIl;
    public TextView IIllO0;
    public TextView IlIIlI;
    public boolean IlIlI;
    public TextView IlIlII;
    public TextView IlIlO0;
    public boolean IlO0;
    public View IlO0Il;
    public boolean IlO0l;
    public TextView IlO0lI;
    public boolean O0Il;
    public Button O0IlII;
    public TextView O0IlIl;
    public TextView O0IlO0;
    public EditText O0O0Il;
    public long O0O0O;
    public TextView O0O0O0;
    public TextView O0O0OO;
    public lII O0OO;
    public TextView OO0O0O;
    public long OO0OO;
    public TextView OO0OO0;
    public TextView OO0OlI;
    public boolean OOlI;
    public EditText OOlIO0;
    public TextView OOlIlI;
    public boolean lI0O;
    public boolean lI0OI;
    public LinearLayout lI0OIl;
    public TextView lI0OlI;
    public TextView lIlIO0;
    public long lIlIl;
    public TextView lIlIlI;
    public TextView lIlIll;
    public FrameLayout lIll;
    public TextView lIllIl;
    public TextView llIIO0;
    public boolean llIIl;
    public TextView llIIlI;
    public LinearLayout llIIll;
    public EditText llIlIl;
    public boolean llO0;
    public boolean llO0I;
    public TextView llO0Il;
    public Button llO0lI;
    public final int Il = Color.parseColor("#090B0A");
    public final int lI = Color.parseColor("#141716");
    public final int II = Color.parseColor("#1C211F");
    public final int ll = Color.parseColor("#0D100F");

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final int f61O0 = Color.parseColor("#262D2A");
    public final int OO = Color.parseColor("#237A4B");
    public final int IlI = Color.parseColor("#4ADE80");
    public final int lIl = Color.parseColor("#11261B");
    public final int IIl = Color.parseColor("#24573B");
    public final int llI = Color.parseColor("#C83E35");
    public final int Ill = Color.parseColor("#F87171");
    public final int lII = Color.parseColor("#2B1413");
    public final int O0O = Color.parseColor("#F3F6F4");
    public final int OO0 = Color.parseColor("#95A099");
    public final int O00 = Color.parseColor("#67726B");
    public final int IlIl = Color.parseColor("#2B210B");
    public final int lIlI = Color.parseColor("#FBBF24");
    public final int IIll = Color.parseColor("#5C4312");
    public final ExecutorService llII = Executors.newFixedThreadPool(3);
    public final Handler IlII = new Handler(Looper.getMainLooper());
    public j1 O0O0 = new j1();
    public IIO0 OO0O = new IIO0(8191, null, false);
    public final RunnableC0037t O0IlI = new RunnableC0037t(this, 4);
    public final ArrayList OOlIl = new ArrayList();
    public final AtomicBoolean IlIlIl = new AtomicBoolean(false);
    public final llO0IlI OOlIll = new llO0IlI(this, 1);

    public static final void Il(MainActivity mainActivity, int i) {
        IIO0 iio0 = mainActivity.OO0O;
        if (iio0.Il || iio0.II || mainActivity.IlIlI) {
            return;
        }
        mainActivity.OO0O = lI0O.O0(mainActivity, true, new T(AbstractC0000a.lIll(iio0.Ill.lI + i, 1, 100), 1));
        mainActivity.IlII();
    }

    public static final void IlIlI(final MainActivity mainActivity, LinearLayout linearLayout, final String str, String str2, final String str3, int i) {
        LinearLayout linearLayout2 = new LinearLayout(mainActivity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setBackground(mainActivity.IlO0(mainActivity.ll, 10, mainActivity.f61O0, 1));
        linearLayout2.setPadding(mainActivity.ll(10), mainActivity.ll(8), mainActivity.ll(8), mainActivity.ll(8));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = mainActivity.ll(8);
        linearLayout2.setLayoutParams(layoutParams);
        final int i2 = 0;
        linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: O0.Q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity mainActivity2 = mainActivity;
                String str4 = str3;
                String str5 = str;
                switch (i2) {
                    case 0:
                        int i3 = MainActivity.IlIlIlI;
                        AbstractC0000a.OO0(str5, "$label");
                        AbstractC0000a.OO0(str4, "$copyVal");
                        AbstractC0000a.OO0(mainActivity2, "this$0");
                        MainActivity.O0Il(mainActivity2, str5, str4);
                        break;
                    default:
                        int i4 = MainActivity.IlIlIlI;
                        AbstractC0000a.OO0(str5, "$label");
                        AbstractC0000a.OO0(str4, "$copyVal");
                        AbstractC0000a.OO0(mainActivity2, "this$0");
                        MainActivity.O0Il(mainActivity2, str5, str4);
                        break;
                }
            }
        });
        LinearLayout linearLayout3 = new LinearLayout(mainActivity);
        linearLayout3.setOrientation(1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams2.rightMargin = mainActivity.ll(8);
        linearLayout3.setLayoutParams(layoutParams2);
        TextView textView = new TextView(mainActivity);
        textView.setText(str);
        textView.setTextSize(11.0f);
        textView.setTextColor(mainActivity.OO0);
        linearLayout3.addView(textView);
        TextView textView2 = new TextView(mainActivity);
        textView2.setText(str2);
        textView2.setTextSize(14.5f);
        textView2.setTypeface(Typeface.MONOSPACE, 1);
        textView2.setTextColor(i);
        textView2.setPadding(0, mainActivity.ll(2), 0, 0);
        linearLayout3.addView(textView2);
        TextView textView3 = new TextView(mainActivity);
        textView3.setText("Copy");
        textView3.setTextSize(12.0f);
        textView3.setTypeface(null, 1);
        textView3.setTextColor(-1);
        textView3.setBackground(mainActivity.IlO0(mainActivity.OO, 8, 0, 0));
        textView3.setPadding(mainActivity.ll(10), mainActivity.ll(6), mainActivity.ll(10), mainActivity.ll(6));
        final int i3 = 1;
        textView3.setOnClickListener(new View.OnClickListener() { // from class: O0.Q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity mainActivity2 = mainActivity;
                String str4 = str3;
                String str5 = str;
                switch (i3) {
                    case 0:
                        int i4 = MainActivity.IlIlIlI;
                        AbstractC0000a.OO0(str5, "$label");
                        AbstractC0000a.OO0(str4, "$copyVal");
                        AbstractC0000a.OO0(mainActivity2, "this$0");
                        MainActivity.O0Il(mainActivity2, str5, str4);
                        break;
                    default:
                        int i5 = MainActivity.IlIlIlI;
                        AbstractC0000a.OO0(str5, "$label");
                        AbstractC0000a.OO0(str4, "$copyVal");
                        AbstractC0000a.OO0(mainActivity2, "this$0");
                        MainActivity.O0Il(mainActivity2, str5, str4);
                        break;
                }
            }
        });
        linearLayout2.addView(linearLayout3);
        linearLayout2.addView(textView3);
        linearLayout.addView(linearLayout2);
    }

    public static final void O0Il(MainActivity mainActivity, String str, String str2) {
        if (f1.lIlIO0(str2)) {
            return;
        }
        Object systemService = mainActivity.getSystemService("clipboard");
        ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(ClipData.newPlainText(str, str2));
        }
        Toast.makeText(mainActivity, "Đã sao chép ".concat(str), 0).show();
    }

    public static void O0O0O(MainActivity mainActivity) {
        if (mainActivity.O0O0.Il && !f1.lIlIO0(C0016i.lII(mainActivity))) {
            C0016i.llIIl(new C0001a0(mainActivity, false, 0), mainActivity, true);
        }
    }

    public static final void OOlI(EditText editText, MainActivity mainActivity, AlertDialog alertDialog) {
        editText.clearFocus();
        Object systemService = mainActivity.getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
        }
        View currentFocus = alertDialog.getCurrentFocus();
        if (currentFocus == null || inputMethodManager == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
    }

    public static String lIlI(String str) {
        List listLIlIlIl = X0.lIlIlIl(str, new String[]{",", ";", "\n"});
        ArrayList arrayList = new ArrayList(IlIlI.OO0OlI(listLIlIlIl));
        Iterator it = listLIlIlIl.iterator();
        while (it.hasNext()) {
            arrayList.add(X0.llO0IlI((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() >= 2) {
                arrayList2.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            Locale locale = Locale.US;
            AbstractC0000a.O0O(locale, "US");
            String lowerCase = ((String) obj2).toLowerCase(locale);
            AbstractC0000a.O0O(lowerCase, "toLowerCase(...)");
            if (hashSet.add(lowerCase)) {
                arrayList3.add(obj2);
            }
        }
        return O0Il.OOlIO0(arrayList3, ", ", null, null, null, 62);
    }

    public static final void lIlIl(C0036s0 c0036s0, TextView textView, MainActivity mainActivity, TextView textView2, TextView textView3, i1 i1Var, Button button, int i) {
        GradientDrawable gradientDrawableIlO0;
        if (AbstractC0000a.lI(c0036s0.lI, "binance_pay")) {
            textView.setBackground(mainActivity.IlO0(mainActivity.II, 10, mainActivity.f61O0, 1));
            textView.setTextColor(mainActivity.OO0);
            int i2 = mainActivity.IlIl;
            int i3 = mainActivity.lIlI;
            textView2.setBackground(mainActivity.IlO0(i2, 10, i3, 2));
            textView2.setTextColor(i3);
            textView3.setText(i1Var.Il + " — " + i1Var.Il() + " (Binance Pay · 0 phí)\nNhập Zalo / SĐT / Email để tạo đơn chuyển USDT nội bộ.");
            String strIl = i1Var.Il();
            StringBuilder sb = new StringBuilder("Tạo đơn Binance Pay (");
            sb.append(strIl);
            sb.append(")");
            button.setText(sb.toString());
            gradientDrawableIlO0 = mainActivity.IlO0(i, 10, 0, 0);
        } else {
            int i4 = mainActivity.lIl;
            int i5 = mainActivity.IlI;
            textView.setBackground(mainActivity.IlO0(i4, 10, i5, 2));
            textView.setTextColor(i5);
            textView2.setBackground(mainActivity.IlO0(mainActivity.II, 10, mainActivity.f61O0, 1));
            textView2.setTextColor(mainActivity.OO0);
            textView3.setText(i1Var.Il + " — " + i1Var.II + "\nNhập Zalo / SĐT / Email để tạo mã QR thanh toán.");
            button.setText("Tạo mã QR thanh toán");
            gradientDrawableIlO0 = mainActivity.IlO0(mainActivity.OO, 10, 0, 0);
        }
        button.setBackground(gradientDrawableIlO0);
    }

    public static final void llO0(C0036s0 c0036s0, final C0029o0 c0029o0, final C0029o0 c0029o1, final Button button, final MainActivity mainActivity, final C0036s0 c0036s1, final AlertDialog alertDialog, final TextView textView, final boolean z) {
        final C0021k0 c0021k0 = (C0021k0) c0036s0.lI;
        if (c0021k0 == null || c0029o0.Il || c0029o1.Il) {
            return;
        }
        c0029o1.Il = true;
        if (z) {
            button.setEnabled(false);
            button.setText("Đang kiểm tra...");
        }
        mainActivity.llII.execute(new Runnable() { // from class: O0.J
            /* JADX WARN: Code duplicated, block: B:28:0x011c  */
            @Override // java.lang.Runnable
            public final void run() {
                C0023l0 c0023l0;
                C0023l0 c0023l1;
                Runnable l;
                int i = MainActivity.IlIlIlI;
                C0021k0 c0021k1 = c0021k0;
                AbstractC0000a.OO0(c0021k1, "$ord");
                final MainActivity mainActivity2 = mainActivity;
                AbstractC0000a.OO0(mainActivity2, "this$0");
                final C0029o0 c0029o2 = c0029o1;
                AbstractC0000a.OO0(c0029o2, "$checkingPayment");
                final C0029o0 c0029o3 = c0029o0;
                AbstractC0000a.OO0(c0029o3, "$dialogDismissed");
                final C0036s0 c0036s2 = c0036s1;
                AbstractC0000a.OO0(c0036s2, "$pollRunnable");
                final Button button2 = button;
                AbstractC0000a.OO0(button2, "$btnAction");
                final TextView textView2 = textView;
                AbstractC0000a.OO0(textView2, "$tvStatus");
                C0016i c0016i = C0016i.Il;
                String strOptString = "";
                String str = c0021k1.lI;
                AbstractC0000a.OO0(str, "orderId");
                String str2 = c0021k1.II;
                AbstractC0000a.OO0(str2, "token");
                try {
                    C0025m0 c0025m0IlIl = C0016i.IlIl(c0016i, "/api/orders/lookup", new JSONObject().put("id", str).put("token", str2), null, 12);
                    int iIntValue = ((Number) c0025m0IlIl.Il).intValue();
                    JSONObject jSONObject = (JSONObject) c0025m0IlIl.lI;
                    if (200 > iIntValue || iIntValue >= 300) {
                        String strOptString2 = jSONObject.optString("error", "Lỗi tra cứu đơn");
                        AbstractC0000a.O0O(strOptString2, "optString(...)");
                        c0023l0 = new C0023l0(false, false, false, null, strOptString2, 14);
                        c0023l1 = c0023l0;
                    } else {
                        String strOptString3 = jSONObject.optString("status", "");
                        boolean zLI = AbstractC0000a.lI(strOptString3, "paid");
                        boolean zLI2 = AbstractC0000a.lI(strOptString3, "failed");
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("keys");
                        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                            strOptString = jSONArrayOptJSONArray.getJSONObject(0).optString("key", "");
                        }
                        String str3 = strOptString;
                        AbstractC0000a.Ill(str3);
                        c0023l1 = new C0023l0(true, zLI, zLI2, str3, null, 16);
                    }
                } catch (Exception e) {
                    c0023l0 = new C0023l0(false, false, false, null, "Không kết nối được server: " + e.getMessage(), 14);
                }
                Handler handler = mainActivity2.IlII;
                boolean z2 = c0023l1.Il;
                if (z2 && c0023l1.lI) {
                    String str4 = c0023l1.ll;
                    if (str4.length() > 0) {
                        l = new L(c0029o2, mainActivity2, c0029o3, c0036s2, C0016i.Il.Il(mainActivity2, str4, false), alertDialog, button2, textView2, c0023l1);
                    } else {
                        if (!z2) {
                        }
                        final boolean z3 = z;
                        final C0023l0 c0023l2 = c0023l1;
                        l = new Runnable() { // from class: O0.N
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i2 = MainActivity.IlIlIlI;
                                C0029o0 c0029o4 = c0029o2;
                                AbstractC0000a.OO0(c0029o4, "$checkingPayment");
                                MainActivity mainActivity3 = mainActivity2;
                                AbstractC0000a.OO0(mainActivity3, "this$0");
                                C0029o0 c0029o5 = c0029o3;
                                AbstractC0000a.OO0(c0029o5, "$dialogDismissed");
                                Button button3 = button2;
                                AbstractC0000a.OO0(button3, "$btnAction");
                                TextView textView3 = textView2;
                                AbstractC0000a.OO0(textView3, "$tvStatus");
                                C0023l0 c0023l3 = c0023l2;
                                AbstractC0000a.OO0(c0023l3, "$lk");
                                C0036s0 c0036s3 = c0036s2;
                                AbstractC0000a.OO0(c0036s3, "$pollRunnable");
                                c0029o4.Il = false;
                                if (mainActivity3.isFinishing() || mainActivity3.isDestroyed() || c0029o5.Il) {
                                    return;
                                }
                                if (z3) {
                                    button3.setEnabled(true);
                                    button3.setText("Kiểm tra thanh toán");
                                    textView3.setText(!c0023l3.Il ? c0023l3.f46O0 : "Chưa ghi nhận thanh toán. Hệ thống vẫn đang tự kiểm tra...");
                                    textView3.setTextColor(mainActivity3.Ill);
                                    textView3.setVisibility(0);
                                }
                                Handler handler2 = mainActivity3.IlII;
                                Object obj = c0036s3.lI;
                                if (obj != null) {
                                    handler2.postDelayed((Runnable) obj, 4000L);
                                } else {
                                    AbstractC0000a.llO0Il("pollRunnable");
                                    throw null;
                                }
                            }
                        };
                    }
                } else if (!z2 && c0023l1.II) {
                    handler.post(new M(c0029o2, mainActivity2, c0029o3, c0036s2, button2, textView2));
                    return;
                } else {
                    final boolean z4 = z;
                    final C0023l0 c0023l3 = c0023l1;
                    l = new Runnable() { // from class: O0.N
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i2 = MainActivity.IlIlIlI;
                            C0029o0 c0029o4 = c0029o2;
                            AbstractC0000a.OO0(c0029o4, "$checkingPayment");
                            MainActivity mainActivity3 = mainActivity2;
                            AbstractC0000a.OO0(mainActivity3, "this$0");
                            C0029o0 c0029o5 = c0029o3;
                            AbstractC0000a.OO0(c0029o5, "$dialogDismissed");
                            Button button3 = button2;
                            AbstractC0000a.OO0(button3, "$btnAction");
                            TextView textView3 = textView2;
                            AbstractC0000a.OO0(textView3, "$tvStatus");
                            C0023l0 c0023l4 = c0023l3;
                            AbstractC0000a.OO0(c0023l4, "$lk");
                            C0036s0 c0036s3 = c0036s2;
                            AbstractC0000a.OO0(c0036s3, "$pollRunnable");
                            c0029o4.Il = false;
                            if (mainActivity3.isFinishing() || mainActivity3.isDestroyed() || c0029o5.Il) {
                                return;
                            }
                            if (z4) {
                                button3.setEnabled(true);
                                button3.setText("Kiểm tra thanh toán");
                                textView3.setText(!c0023l4.Il ? c0023l4.f46O0 : "Chưa ghi nhận thanh toán. Hệ thống vẫn đang tự kiểm tra...");
                                textView3.setTextColor(mainActivity3.Ill);
                                textView3.setVisibility(0);
                            }
                            Handler handler2 = mainActivity3.IlII;
                            Object obj = c0036s3.lI;
                            if (obj != null) {
                                handler2.postDelayed((Runnable) obj, 4000L);
                            } else {
                                AbstractC0000a.llO0Il("pollRunnable");
                                throw null;
                            }
                        }
                    };
                }
                handler.post(l);
            }
        });
    }

    public final boolean II() {
        String string = X0.llO0IlI(this.OO0O.IIl).toString();
        if (string.length() == 0) {
            return false;
        }
        this.OO0O = lI0O.O0(this, false, O0O.O00);
        OO(string, true);
        return true;
    }

    public final void IIO0() {
        Editable text;
        EditText editText = this.OOlIO0;
        String string = (editText == null || (text = editText.getText()) == null) ? null : text.toString();
        if (string == null) {
            string = "";
        }
        String strLIlI = lIlI(string);
        if (X0.llO0IlI(string).toString().length() > 0 && strLIlI.length() == 0) {
            Toast.makeText(this, "Tên cầu thủ cần ít nhất 2 ký tự (VD: Haaland, Mbappe)", 0).show();
            return;
        }
        IIl(this.OOlIO0);
        IIO0 iio0O0 = lI0O.O0(this, true, new O0O0(strLIlI, 4));
        this.OO0O = iio0O0;
        if (iio0O0.Il) {
            int i = GoatForegroundService.lI0O;
            AbstractC0000a.IlIIlI(this, strLIlI);
        }
        IlII();
        Toast.makeText(this, strLIlI.length() > 0 ? "Đã lưu săn cầu thủ: ".concat(strLIlI) : "Đã tắt tự tìm & mua cầu thủ", 0).show();
    }

    public final void IIl(View view) {
        if (view == null && (view = getCurrentFocus()) == null) {
            return;
        }
        view.clearFocus();
        try {
            Object systemService = getSystemService("input_method");
            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
        } catch (Exception unused) {
        }
    }

    public final void IIll() {
        if (this.IlO0) {
            Toast.makeText(this, "Đang kiểm tra bản cập nhật...", 0).show();
            return;
        }
        this.IlO0 = true;
        System.currentTimeMillis();
        lIll();
        Toast.makeText(this, "Đang kiểm tra bản cập nhật...", 0).show();
        this.llII.execute(new RunnableC0037t(this, 2));
    }

    public final void IIllI(J0 j0) {
        final K0 k0;
        String str;
        String string;
        String str2;
        if (this.IIllI || isFinishing() || isDestroyed()) {
            return;
        }
        this.IIllI = true;
        C0050z0 c0050z0 = C0050z0.Il;
        PackageManager packageManager = getPackageManager();
        Iterator it = C0050z0.IIl.iterator();
        while (true) {
            if (!it.hasNext()) {
                k0 = null;
                break;
            }
            C0025m0 c0025m0 = (C0025m0) it.next();
            String str3 = (String) c0025m0.Il;
            String str4 = (String) c0025m0.lI;
            try {
                Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str3);
                if (launchIntentForPackage != null) {
                    launchIntentForPackage.addFlags(268435456);
                    k0 = new K0(str3, str4, launchIntentForPackage);
                    break;
                }
            } catch (Exception unused) {
            }
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        int[] iArr = I0.Il;
        RootStatus rootStatus = j0.Il;
        int i = iArr[rootStatus.ordinal()];
        if (i == 1) {
            str = "Đã cấp quyền Root";
        } else if (i == 2) {
            str = "Chưa được cấp quyền Root";
        } else if (i == 3) {
            str = "Chưa xác nhận quyền Root";
        } else {
            if (i != 4) {
                throw new C0019j0();
            }
            str = "Chưa bật Root trên thiết bị";
        }
        AlertDialog.Builder title = builder.setTitle(str);
        String str5 = k0 != null ? k0.lI : null;
        int i2 = iArr[rootStatus.ordinal()];
        if (i2 == 1) {
            string = "GOAT đã có quyền Root.";
        } else if (i2 == 2) {
            StringBuilder sb = new StringBuilder("Quyền Root cho GOAT đang bị từ chối (Superuser denied).\n\n");
            if (str5 == null || f1.lIlIO0(str5)) {
                str2 = "• Trên điện thoại: mở Magisk / KernelSU / APatch / SuperSU → vào mục Superuser → bật Cho phép cho GOAT.\n• Trên giả lập / Cloud Phone (LDPlayer, MuMu, VMOS, Redfinger, UGPhone...): vào Cài đặt → bật quyền Root cho GOAT (hoặc Root toàn cục) rồi khởi động lại máy nếu cần.\n\nSau khi bật xong, bấm «Yêu cầu lại».";
            } else {
                sb.append("1. Bấm «Mở " + str5 + "» → vào mục Superuser / Siêu người dùng → bật Cho phép cho GOAT.\n");
                str2 = "2. Quay lại đây và bấm «Yêu cầu lại» để chạy bot.";
            }
            sb.append(str2);
            string = sb.toString();
            AbstractC0000a.O0O(string, "toString(...)");
        } else if (i2 == 3) {
            string = "Hết thời gian chờ bấm «Cho phép (Grant)» trên hộp thoại Superuser.\n\nHãy bấm «Yêu cầu lại» và chọn «Cho phép mãi mãi / Forever» khi hộp thoại hiện lên.";
        } else {
            if (i2 != 4) {
                throw new C0019j0();
            }
            string = X0.IlIlII(j0.lI, "stale_mount_ns", false) ? "Thiết bị / VMOS Cloud đã bật quyền Root nhưng app GOAT được mở trước khi bật Root nên tiến trình cũ chưa nhận quyền.\n\nHãy vuốt đóng hẳn app GOAT khỏi đa nhiệm (hoặc Force Stop) rồi mở lại app và bấm «Bắt đầu»." : "Không tìm thấy quyền Root (su) trên máy.\n\n• Giả lập / Cloud Phone (LDPlayer, MuMu, VMOS, ArmCloud, Redfinger...): mở Cài đặt → bật quyền Root, sau đó đóng hẳn app GOAT rồi mở lại (hoặc khởi động lại máy ảo).\n• Điện thoại: cần cài Magisk / KernelSU / APatch và cấp quyền Superuser cho GOAT.";
        }
        AlertDialog.Builder onDismissListener = title.setMessage(string).setPositiveButton("Yêu cầu lại", new DialogInterfaceOnClickListenerC0035s(this, 2)).setNegativeButton("Đóng", new DialogInterfaceOnClickListenerC0035s(this, 3)).setOnDismissListener(new DialogInterfaceOnDismissListenerC0030p(this, 2));
        if (k0 != null) {
            onDismissListener.setNeutralButton("Mở " + k0.lI, new DialogInterface.OnClickListener() { // from class: O0.u
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i3) {
                    K0 k1 = k0;
                    int i4 = MainActivity.IlIlIlI;
                    MainActivity mainActivity = this.Il;
                    AbstractC0000a.OO0(mainActivity, "this$0");
                    mainActivity.IIllI = false;
                    try {
                        mainActivity.startActivity(k1.II);
                    } catch (Exception unused2) {
                        Toast.makeText(mainActivity, "Không mở được " + k1.lI, 0).show();
                    }
                }
            });
        }
        onDismissListener.show();
    }

    public final void IlI(Intent intent) {
        RootStatus rootStatusValueOf;
        if (intent == null) {
            return;
        }
        boolean booleanExtra = intent.getBooleanExtra("show_bridge_dialog", false);
        Handler handler = this.IlII;
        if (booleanExtra) {
            intent.removeExtra("show_bridge_dialog");
            handler.post(new RunnableC0037t(this, 0));
            return;
        }
        if (intent.getBooleanExtra("show_root_dialog", false)) {
            intent.removeExtra("show_root_dialog");
            String stringExtra = intent.getStringExtra("root_status");
            String stringExtra2 = intent.getStringExtra("root_detail");
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            if (stringExtra != null) {
                try {
                    rootStatusValueOf = f1.lIlIO0(stringExtra) ? RootStatus.DENIED : RootStatus.valueOf(stringExtra);
                } catch (Exception unused) {
                    rootStatusValueOf = RootStatus.DENIED;
                }
            }
            handler.post(new A(this, rootStatusValueOf, stringExtra2, 0));
        }
    }

    /* JADX WARN: Code duplicated, block: B:240:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:352:0x0685  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a2  */
    public final void IlII() {
        int i;
        String str;
        int i2;
        EditText editText;
        int i3;
        EditText editText2;
        Editable text;
        EditText editText3;
        Editable text2;
        EditText editText4;
        Editable text3;
        int i4;
        int i5;
        StringBuilder sb;
        int i6;
        int i7;
        String str2;
        String str3;
        int i8;
        int i9;
        GradientDrawable gradientDrawableIlO0;
        GradientDrawable gradientDrawableIlO1;
        int i10;
        int i11;
        int i12;
        int i13;
        String str4;
        boolean z;
        if (this.O0O0.Il) {
            TimeZone timeZone = lIlIlI.Il;
            if (!lIlIlI.Il(this.OO0O).equals(this.OO0O)) {
                this.OO0O = lI0O.lI(this);
            }
            TextView textView = this.O0O0O0;
            if (textView != null) {
                j1 j1Var = this.O0O0;
                textView.setText(j1Var.lI + " • Còn " + j1Var.II + " ngày");
            }
            boolean z2 = this.OO0O.Ill.f49O0 && Settings.canDrawOverlays(this);
            TextView textView2 = this.OO0OO0;
            int i14 = this.f61O0;
            int i15 = this.IIl;
            int i16 = this.lIl;
            int i17 = this.IlI;
            int i18 = this.OO0;
            if (textView2 != null) {
                textView2.setBackground(IlO0(z2 ? i16 : this.lI, 10, z2 ? i15 : i14, 1));
                textView2.setTextColor(z2 ? i17 : i18);
                textView2.setText(z2 ? "● Bong bóng" : "Bong bóng");
            }
            boolean z3 = this.IlIlI;
            int i19 = this.lIlI;
            if (z3) {
                i = i19;
            } else {
                IIO0 iio0 = this.OO0O;
                if (iio0.II || ((z = iio0.Il) && iio0.lI)) {
                    i = i19;
                } else {
                    i = z ? i17 : i18;
                }
            }
            View view = this.IlO0Il;
            if (view != null) {
                view.setBackground(IlO0(i, 10, 0, 0));
            }
            TextView textView3 = this.lI0OlI;
            if (textView3 != null) {
                textView3.setText(this.IlIlI ? "Đang yêu cầu quyền Root..." : this.OO0O.lIl);
            }
            String strOO0 = this.O0O0.f44O0;
            if (f1.lIlIO0(strOO0)) {
                C0016i c0016i = C0016i.Il;
                strOO0 = C0016i.OO0(this.O0O0.ll);
            }
            TextView textView4 = this.llO0Il;
            if (textView4 != null) {
                textView4.setText(f1.lIlIO0(strOO0) ^ true ? "Mã hỗ trợ: ".concat(strOO0) : "Mã hỗ trợ: —");
            }
            TextView textView5 = this.O0IlIl;
            if (textView5 != null) {
                if (!f1.lIlIO0(this.O0O0.ll)) {
                    C0016i c0016i2 = C0016i.Il;
                    str4 = "Key: " + C0016i.O0OO(this.O0O0.ll) + " · Gửi Mã hỗ trợ cho Admin khi báo lỗi";
                } else {
                    str4 = "";
                }
                textView5.setText(str4);
            }
            TextView textView6 = this.IIlO0l;
            int i20 = this.IIll;
            String str5 = "/";
            int i21 = this.II;
            if (textView6 != null) {
                IIO0 iio1 = this.OO0O;
                int i22 = iio1.f11O0;
                if (i22 <= 0) {
                    i22 = iio1.Ill.lI;
                }
                textView6.setText(iio1.ll + "/" + i22);
                IIO0 iio2 = this.OO0O;
                boolean z4 = iio2.Il;
                boolean z5 = iio2.lI;
                if (z4 && z5) {
                    i10 = this.IlIl;
                } else {
                    i10 = z4 ? i16 : i21;
                }
                if (z4 && z5) {
                    i11 = i19;
                    i12 = i20;
                } else {
                    i11 = i19;
                    i12 = z4 ? i15 : 0;
                }
                if (z4 && z5) {
                    i13 = i11;
                } else {
                    i13 = z4 ? i17 : i18;
                }
                textView6.setBackground(IlO0(i10, 8, i12, i12 != 0 ? 1 : 0));
                textView6.setTextColor(i13);
            }
            TextView textView7 = this.OOlIlI;
            if (textView7 != null) {
                textView7.setText(String.valueOf(this.OO0O.Ill.lI));
            }
            IlO0l ilO0lII = this.OO0O.Ill.OO.II();
            String strLI = ilO0lII.lI();
            TextView textView8 = this.IlIIlI;
            boolean z6 = ilO0lII.Il;
            if (textView8 == null) {
                str5 = "/";
            } else {
                if (z6) {
                    str = "Tự chạy " + this.OO0O.Ill.lI + " trận mỗi ngày lúc " + strLI;
                } else {
                    str = "Tắt — chỉ chạy thủ công khi bấm Bắt đầu";
                }
                textView8.setText(str);
            }
            LinearLayout linearLayout = this.IIlIlI;
            if (linearLayout != null) {
                linearLayout.setVisibility(z6 ? 0 : 8);
            }
            TextView textView9 = this.lIllIl;
            if (textView9 != null) {
                if (z6) {
                    textView9.setText("● Đang bật");
                    textView9.setTextColor(i17);
                    i2 = 1;
                    gradientDrawableIlO1 = IlO0(i16, 10, i15, 1);
                } else {
                    i2 = 1;
                    textView9.setText("Đang tắt");
                    textView9.setTextColor(i18);
                    gradientDrawableIlO1 = IlO0(i21, 10, i14, 1);
                }
                textView9.setBackground(gradientDrawableIlO1);
            } else {
                i2 = 1;
            }
            EditText editText5 = this.llIlIl;
            if ((editText5 == null || editText5.hasFocus() != i2) && ((editText = this.O0O0Il) == null || editText.hasFocus() != i2)) {
                Locale locale = Locale.US;
                String str6 = String.format(locale, "%02d", Arrays.copyOf(new Object[]{Integer.valueOf(ilO0lII.lI)}, i2));
                i3 = i20;
                String str7 = String.format(locale, "%02d", Arrays.copyOf(new Object[]{Integer.valueOf(ilO0lII.II)}, 1));
                EditText editText6 = this.llIlIl;
                if (!AbstractC0000a.lI((editText6 == null || (text2 = editText6.getText()) == null) ? null : text2.toString(), str6) && (editText3 = this.llIlIl) != null) {
                    editText3.setText(str6);
                }
                EditText editText7 = this.O0O0Il;
                if (!AbstractC0000a.lI((editText7 == null || (text = editText7.getText()) == null) ? null : text.toString(), str7) && (editText2 = this.O0O0Il) != null) {
                    editText2.setText(str7);
                }
            } else {
                i3 = i20;
            }
            String string = X0.llO0IlI(this.OO0O.Ill.IlI).toString();
            boolean z7 = string.length() > 0;
            TextView textView10 = this.llIIO0;
            if (textView10 != null) {
                textView10.setText(z7 ? "Đang săn: ".concat(string) : "Tắt — nhập tên cầu thủ để bot tự vào Transfers mua khi đủ xu");
            }
            TextView textView11 = this.llIIO0;
            if (textView11 != null) {
                textView11.setTextColor(z7 ? i17 : i18);
            }
            TextView textView12 = this.O0IlO0;
            if (textView12 != null) {
                if (z7) {
                    textView12.setText("● Đang săn");
                    textView12.setTextColor(i17);
                    gradientDrawableIlO0 = IlO0(i16, 10, i15, 1);
                } else {
                    textView12.setText("Đang tắt");
                    textView12.setTextColor(i18);
                    gradientDrawableIlO0 = IlO0(i21, 10, i14, 1);
                }
                textView12.setBackground(gradientDrawableIlO0);
            }
            TextView textView13 = this.IlIlII;
            if (textView13 != null) {
                textView13.setVisibility(z7 ? 0 : 8);
            }
            EditText editText8 = this.OOlIO0;
            if (editText8 == null || !editText8.hasFocus()) {
                EditText editText9 = this.OOlIO0;
                if (!AbstractC0000a.lI((editText9 == null || (text3 = editText9.getText()) == null) ? null : text3.toString(), string) && (editText4 = this.OOlIO0) != null) {
                    editText4.setText(string);
                }
            }
            TextView textView14 = this.OO0OlI;
            if (textView14 != null) {
                if (z6) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long jO0 = ilO0lII.ll;
                    if (jO0 <= jCurrentTimeMillis) {
                        jO0 = IlIlIl.O0(IlIlIl.Il, ilO0lII.lI, ilO0lII.II, 0L, ilO0lII.OO, 12);
                    }
                    textView14.setText("Lần chạy tiếp: " + IlIlIl.OO(jO0) + " · " + this.OO0O.Ill.lI + " trận");
                    textView14.setTypeface(null, 1);
                    textView14.setTextColor(i17);
                } else {
                    textView14.setText("Chưa bật — mặc định 08:00 sáng hàng ngày.");
                    textView14.setTypeface(null, 0);
                    textView14.setTextColor(i18);
                }
            }
            TextView textView15 = this.IlIlO0;
            if (textView15 != null) {
                long j = ilO0lII.f17O0;
                if (j > 0) {
                    textView15.setText("Chạy tự động gần nhất: " + IlIlIl.OO(j));
                    i9 = 0;
                } else {
                    i9 = 8;
                }
                textView15.setVisibility(i9);
            }
            TextView textView16 = this.IIllO0;
            if (textView16 != null) {
                if (!z6 || Build.VERSION.SDK_INT < 31) {
                    i8 = 8;
                } else {
                    IlIlIl ilIlIl = IlIlIl.Il;
                    if (IlIlIl.II(this)) {
                        i8 = 8;
                    } else {
                        i8 = 0;
                    }
                }
                textView16.setVisibility(i8);
            }
            TextView textView17 = this.lIlIO0;
            if (textView17 != null) {
                textView17.setVisibility(z6 ? 0 : 8);
            }
            C0007d0 c0007d0 = this.OO0O.lII;
            String str8 = String.format(Locale.US, "%02d:00", Arrays.copyOf(new Object[]{7}, 1));
            int i23 = c0007d0.lII;
            if (i23 <= 0) {
                i23 = 240;
            }
            TextView textView18 = this.llIIlI;
            if (textView18 != null) {
                int i24 = c0007d0.Ill;
                if (i24 > 0) {
                    str3 = "Hôm qua (trước " + str8 + "): " + i24 + " trận · Hôm nay (" + str8 + "→" + str8 + " VN, tối đa " + i23 + " trận/key)";
                } else {
                    str3 = "Hôm nay (" + str8 + "→" + str8 + " giờ VN): đếm lại từ 0 mỗi sáng · tối đa " + i23 + " trận/key";
                }
                textView18.setText(str3);
            }
            TextView textView19 = this.IIllIl;
            if (textView19 != null) {
                textView19.setText(String.valueOf(c0007d0.Il));
            }
            TextView textView20 = this.O0O0OO;
            if (textView20 != null) {
                textView20.setText(String.valueOf(c0007d0.lI));
            }
            TextView textView21 = this.OO0O0O;
            if (textView21 != null) {
                textView21.setText(String.valueOf(c0007d0.II));
            }
            TextView textView22 = this.IlO0lI;
            if (textView22 != null) {
                textView22.setText(String.valueOf(c0007d0.ll));
            }
            TextView textView23 = this.lIlIll;
            if (textView23 != null) {
                int i25 = c0007d0.OO;
                int i26 = c0007d0.f39O0;
                if (i26 > 0 || i25 > 0) {
                    int i27 = c0007d0.IlI;
                    String str9 = i27 >= 0 ? "+" : r12;
                    int i28 = c0007d0.lIl;
                    textView23.setText("Ví RAM: " + i26 + " Xu (" + str9 + i27 + ") • " + i25 + " Kim cương (" + (i28 < 0 ? "" : "+") + i28 + ")");
                    textView23.setVisibility(0);
                } else {
                    textView23.setVisibility(8);
                }
            }
            LinearLayout linearLayout2 = this.lI0OIl;
            if (linearLayout2 != null) {
                linearLayout2.removeAllViews();
                List listLlIIlI = O0Il.llIIlI(c0007d0.IIl, 6);
                int i29 = 4;
                if (listLlIIlI.isEmpty()) {
                    TextView textView24 = new TextView(this);
                    textView24.setText("Chưa có lịch sử trận đấu.");
                    textView24.setTextSize(12.0f);
                    textView24.setTextColor(i18);
                    textView24.setPadding(0, ll(4), 0, 0);
                    linearLayout2.addView(textView24);
                } else {
                    Iterator it = listLlIIlI.iterator();
                    while (it.hasNext()) {
                        C0005c0 c0005c0 = (C0005c0) it.next();
                        int i30 = c0005c0.II;
                        int i31 = c0005c0.ll;
                        if (i30 > i31) {
                            i7 = i17;
                        } else {
                            i7 = i30 < i31 ? this.Ill : i18;
                        }
                        if (i30 > i31) {
                            str2 = "THẮNG";
                        } else {
                            str2 = i30 < i31 ? "THUA" : "HÒA";
                        }
                        LinearLayout linearLayout3 = new LinearLayout(this);
                        linearLayout3.setOrientation(0);
                        linearLayout3.setGravity(16);
                        linearLayout3.setPadding(0, ll(i29), 0, ll(i29));
                        TextView textView25 = new TextView(this);
                        textView25.setText("Trận #" + c0005c0.Il + " (" + c0005c0.lI + ")");
                        textView25.setTextSize(12.5f);
                        textView25.setTextColor(this.O0O);
                        textView25.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
                        linearLayout3.addView(textView25);
                        TextView textView26 = new TextView(this);
                        textView26.setText(c0005c0.II + " - " + i31 + "  " + str2);
                        textView26.setTextSize(12.5f);
                        textView26.setTypeface(null, 1);
                        textView26.setTextColor(i7);
                        linearLayout3.addView(textView26);
                        linearLayout2.addView(linearLayout3);
                        it = it;
                        i29 = 4;
                    }
                }
            }
            LinearLayout linearLayout4 = this.IIlO0I;
            int i32 = 8;
            if (linearLayout4 != null) {
                linearLayout4.setVisibility(8);
            }
            boolean z8 = this.IlIlI || this.OO0O.II;
            Button button = this.llO0lI;
            if (button != null) {
                button.setEnabled(!z8);
                button.setAlpha(z8 ? 0.72f : 1.0f);
                if (this.IlIlI) {
                    button.setText("Đang yêu cầu quyền Root...");
                    i5 = i3;
                    i6 = 0;
                } else {
                    i5 = i3;
                    IIO0 iio3 = this.OO0O;
                    if (iio3.II) {
                        button.setText("Đang khởi động...");
                        i6 = 0;
                    } else {
                        i5 = this.OO;
                        boolean z9 = iio3.Il;
                        if (z9 && iio3.lI) {
                            button.setText("▶ Tiếp tục");
                            i6 = 0;
                        } else if (z9) {
                            button.setText("⏸ Tạm dừng");
                            button.setBackground(IlO0(Color.parseColor("#B4690E"), 14, 0, 0));
                            i4 = 0;
                        } else {
                            lIlI lili = iio3.Ill;
                            int i33 = lili.lI;
                            int i34 = iio3.OO;
                            if (1 > i34 || i34 >= i33 || iio3.IlI != i33) {
                                i34 = 0;
                            } else if (lili.Il != lIll.lI) {
                                i34 = 0;
                            }
                            if (i34 > 0) {
                                sb = new StringBuilder("▶ Tiếp tục (");
                                sb.append(i34 + 1);
                                sb.append(str5);
                            } else {
                                sb = new StringBuilder("▶ Bắt đầu (");
                            }
                            sb.append(i33);
                            sb.append(" trận)");
                            button.setText(sb.toString());
                            i4 = 0;
                            button.setBackground(IlO0(i5, 14, 0, 0));
                        }
                    }
                }
                button.setBackground(IlO0(i5, 14, i6, i6));
                i4 = 0;
            } else {
                i4 = 0;
            }
            Button button2 = this.O0IlII;
            if (button2 != null) {
                if (this.OO0O.Il && !z8) {
                    i32 = i4;
                }
                button2.setVisibility(i32);
                button2.setEnabled(true ^ z8);
            }
        }
    }

    public final TextView IlIl() {
        TextView textView = new TextView(this);
        String string = X0.llO0IlI("3.0.12").toString();
        if (string.length() <= 0) {
            string = "v86";
        } else if (!f1.O0IlO0(string, "v", true)) {
            string = "v".concat(string);
        }
        textView.setText(string);
        textView.setTextSize(11.0f);
        textView.setTypeface(null, 1);
        textView.setSingleLine(true);
        textView.setPadding(ll(8), ll(3), ll(8), ll(3));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = ll(8);
        textView.setLayoutParams(layoutParams);
        textView.setOnClickListener(new ViewOnClickListenerC0026n(12, this));
        this.lIlIlI = textView;
        return textView;
    }

    public final GradientDrawable IlO0(int i, int i2, int i3, int i4) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(ll(i2));
        gradientDrawable.setColor(i);
        if (i4 > 0 && i3 != 0) {
            gradientDrawable.setStroke(ll(i4), i3);
        }
        return gradientDrawable;
    }

    public final void IlO0l() {
    }

    public final LinearLayout Ill() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setBackground(IlO0(this.lI, 16, this.f61O0, 1));
        linearLayout.setPadding(ll(16), ll(14), ll(16), ll(14));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = ll(12);
        linearLayout.setLayoutParams(layoutParams);
        return linearLayout;
    }

    public final boolean O0() {
        if (Settings.canDrawOverlays(this)) {
            return true;
        }
        startActivity(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + getPackageName())));
        return false;
    }

    public final LinearLayout O00() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setBackground(IlO0(this.IlIl, 14, this.IIll, 1));
        linearLayout.setPadding(ll(14), ll(12), ll(14), ll(12));
        linearLayout.setVisibility(8);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = ll(12);
        linearLayout.setLayoutParams(layoutParams);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams2.rightMargin = ll(10);
        linearLayout3.setLayoutParams(layoutParams2);
        TextView textView = new TextView(this);
        textView.setTextSize(13.5f);
        textView.setTypeface(null, 1);
        textView.setTextColor(this.lIlI);
        TextView textView2 = new TextView(this);
        textView2.setTextSize(12.0f);
        textView2.setTextColor(this.O0O);
        textView2.setLineSpacing(ll(2), 1.0f);
        textView2.setPadding(0, ll(3), 0, 0);
        linearLayout3.addView(textView);
        linearLayout3.addView(textView2);
        linearLayout2.addView(linearLayout3);
        TextView textView3 = new TextView(this);
        textView3.setText("Cập nhật");
        textView3.setTextSize(12.5f);
        textView3.setTypeface(null, 1);
        textView3.setTextColor(-1);
        textView3.setBackground(IlO0(this.OO, 10, 0, 0));
        textView3.setPadding(ll(12), ll(8), ll(12), ll(8));
        textView3.setOnClickListener(new ViewOnClickListenerC0026n(13, this));
        linearLayout2.addView(textView3);
        linearLayout.addView(linearLayout2);
        linearLayout.setOnClickListener(new ViewOnClickListenerC0026n(14, this));
        this.llIIll = linearLayout;
        return linearLayout;
    }

    public final C0025m0 O0O(String str, int i) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setBackground(IlO0(this.II, 10, 0, 0));
        linearLayout.setPadding(ll(6), ll(8), ll(6), ll(8));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.rightMargin = ll(6);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(this);
        textView.setText("0");
        textView.setTextSize(18.0f);
        textView.setTypeface(null, 1);
        textView.setTextColor(i);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(this);
        textView2.setText(str);
        textView2.setTextSize(11.5f);
        textView2.setTextColor(this.OO0);
        linearLayout.addView(textView2);
        return new C0025m0(linearLayout, textView);
    }

    public final void O0O0() {
        int i;
        int i2 = this.IlIl;
        int i3 = this.llI;
        FrameLayout frameLayout = this.lIll;
        if (frameLayout == null) {
            AbstractC0000a.llO0Il("rootContainer");
            throw null;
        }
        frameLayout.removeAllViews();
        this.lIlIlI = null;
        this.IIllII = null;
        this.llIIll = null;
        this.llO0lI = null;
        this.O0IlII = null;
        this.IlIIlI = null;
        this.lIllIl = null;
        this.IIlIlI = null;
        this.llIlIl = null;
        this.O0O0Il = null;
        this.OO0OlI = null;
        this.IlIlO0 = null;
        this.lIlIO0 = null;
        this.IIllO0 = null;
        this.llIIO0 = null;
        this.O0IlO0 = null;
        this.OOlIO0 = null;
        this.IlIlII = null;
        boolean z = this.O0O0.Il;
        int i4 = this.IlI;
        int i5 = this.f61O0;
        int i6 = this.OO0;
        int i7 = this.O0O;
        int i8 = this.lIlI;
        int i9 = this.ll;
        int i10 = this.IIl;
        int i11 = this.lIl;
        int i12 = this.O00;
        if (z) {
            IlIlIl.Il.IIl(this, System.currentTimeMillis(), false);
            this.OO0O = lI0O.lI(this);
            FrameLayout frameLayout2 = this.lIll;
            if (frameLayout2 == null) {
                AbstractC0000a.llO0Il("rootContainer");
                throw null;
            }
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setOrientation(1);
            linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            ScrollView scrollView = new ScrollView(this);
            scrollView.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
            LinearLayout linearLayout2 = new LinearLayout(this);
            linearLayout2.setOrientation(1);
            linearLayout2.setFocusable(true);
            linearLayout2.setFocusableInTouchMode(true);
            linearLayout2.setPadding(ll(16), ll(18), ll(16), ll(16));
            LinearLayout linearLayout3 = new LinearLayout(this);
            linearLayout3.setOrientation(0);
            linearLayout3.setGravity(16);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.bottomMargin = ll(14);
            linearLayout3.setLayoutParams(layoutParams);
            ImageView imageView = new ImageView(this);
            imageView.setImageResource(2130771968);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(ll(42), ll(42));
            layoutParams2.rightMargin = ll(10);
            imageView.setLayoutParams(layoutParams2);
            linearLayout3.addView(imageView);
            LinearLayout linearLayout4 = new LinearLayout(this);
            linearLayout4.setOrientation(1);
            linearLayout4.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
            LinearLayout linearLayout5 = new LinearLayout(this);
            linearLayout5.setOrientation(0);
            linearLayout5.setGravity(16);
            TextView textView = new TextView(this);
            textView.setText("GOAT");
            textView.setTextSize(21.0f);
            textView.setTypeface(null, 1);
            textView.setTextColor(i7);
            linearLayout5.addView(textView);
            linearLayout5.addView(IlIl());
            linearLayout4.addView(linearLayout5);
            TextView textView2 = new TextView(this);
            textView2.setTextSize(12.5f);
            textView2.setTextColor(i6);
            this.O0O0O0 = textView2;
            linearLayout4.addView(textView2);
            linearLayout3.addView(linearLayout4);
            linearLayout3.addView(lII(6));
            TextView textView3 = new TextView(this);
            textView3.setText("Bong bóng");
            textView3.setTextSize(12.5f);
            textView3.setTypeface(null, 1);
            textView3.setPadding(ll(12), ll(8), ll(12), ll(8));
            textView3.setOnClickListener(new ViewOnClickListenerC0026n(15, this));
            this.OO0OO0 = textView3;
            linearLayout3.addView(textView3);
            linearLayout2.addView(linearLayout3);
            linearLayout2.addView(O00());
            LinearLayout linearLayoutIll = Ill();
            LinearLayout linearLayout6 = new LinearLayout(this);
            linearLayout6.setOrientation(0);
            linearLayout6.setGravity(16);
            View view = new View(this);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(ll(10), ll(10));
            layoutParams3.rightMargin = ll(10);
            view.setLayoutParams(layoutParams3);
            this.IlO0Il = view;
            linearLayout6.addView(view);
            TextView textView4 = new TextView(this);
            textView4.setTextSize(14.0f);
            textView4.setTypeface(null, 1);
            textView4.setTextColor(i7);
            textView4.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
            this.lI0OlI = textView4;
            linearLayout6.addView(textView4);
            TextView textView5 = new TextView(this);
            textView5.setTextSize(12.0f);
            textView5.setTypeface(null, 1);
            textView5.setPadding(ll(9), ll(4), ll(9), ll(4));
            this.IIlO0l = textView5;
            linearLayout6.addView(textView5);
            linearLayoutIll.addView(linearLayout6);
            View view2 = new View(this);
            view2.setBackgroundColor(i5);
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, ll(1));
            layoutParams4.topMargin = ll(10);
            layoutParams4.bottomMargin = ll(10);
            view2.setLayoutParams(layoutParams4);
            linearLayoutIll.addView(view2);
            LinearLayout linearLayout7 = new LinearLayout(this);
            linearLayout7.setOrientation(0);
            linearLayout7.setGravity(16);
            LinearLayout linearLayout8 = new LinearLayout(this);
            linearLayout8.setOrientation(1);
            linearLayout8.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
            TextView textView6 = new TextView(this);
            textView6.setTextSize(13.0f);
            Typeface typeface = Typeface.MONOSPACE;
            textView6.setTypeface(typeface);
            textView6.setTypeface(typeface, 1);
            textView6.setTextColor(i4);
            this.llO0Il = textView6;
            TextView textView7 = new TextView(this);
            textView7.setTextSize(11.0f);
            textView7.setTypeface(typeface);
            textView7.setTextColor(i6);
            this.O0IlIl = textView7;
            linearLayout8.addView(textView6);
            linearLayout8.addView(textView7);
            linearLayout7.addView(linearLayout8);
            TextView textView8 = new TextView(this);
            textView8.setText("Copy ID");
            textView8.setTextSize(11.5f);
            textView8.setTypeface(null, 1);
            textView8.setTextColor(i4);
            textView8.setBackground(IlO0(i11, 8, i10, 1));
            textView8.setPadding(ll(10), ll(6), ll(10), ll(6));
            textView8.setOnClickListener(new ViewOnClickListenerC0026n(5, this));
            linearLayout7.addView(textView8);
            linearLayoutIll.addView(linearLayout7);
            LinearLayout linearLayout9 = new LinearLayout(this);
            linearLayout9.setOrientation(0);
            linearLayout9.setGravity(16);
            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams5.topMargin = ll(10);
            linearLayout9.setLayoutParams(layoutParams5);
            TextView textView9 = new TextView(this);
            textView9.setText("Xuất báo cáo lỗi");
            textView9.setTextSize(12.0f);
            textView9.setTextColor(i4);
            textView9.setPadding(0, ll(4), ll(8), ll(4));
            textView9.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
            textView9.setOnClickListener(new ViewOnClickListenerC0026n(6, this));
            linearLayout9.addView(textView9);
            TextView textView10 = new TextView(this);
            textView10.setText("Gỡ key");
            textView10.setTextSize(11.5f);
            textView10.setTypeface(null, 1);
            int i13 = this.Ill;
            textView10.setTextColor(i13);
            int i14 = this.lII;
            textView10.setBackground(IlO0(i14, 8, i3, 1));
            textView10.setPadding(ll(10), ll(6), ll(10), ll(6));
            textView10.setOnClickListener(new ViewOnClickListenerC0026n(7, this));
            linearLayout9.addView(textView10);
            linearLayoutIll.addView(linearLayout9);
            linearLayout2.addView(linearLayoutIll);
            LinearLayout linearLayoutIll2 = Ill();
            LinearLayout linearLayout10 = new LinearLayout(this);
            linearLayout10.setOrientation(0);
            linearLayout10.setGravity(16);
            LinearLayout linearLayout11 = new LinearLayout(this);
            linearLayout11.setOrientation(1);
            linearLayout11.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
            TextView textView11 = new TextView(this);
            textView11.setText("Chế độ tự động");
            textView11.setTextSize(14.5f);
            textView11.setTypeface(null, 1);
            textView11.setTextColor(i7);
            linearLayout11.addView(textView11);
            TextView textView12 = new TextView(this);
            textView12.setText("Tự động đá giải Career liên tục");
            textView12.setTextSize(12.0f);
            textView12.setTextColor(i6);
            textView12.setPadding(0, ll(2), 0, 0);
            linearLayout11.addView(textView12);
            linearLayout10.addView(linearLayout11);
            TextView textView13 = new TextView(this);
            textView13.setText("Career");
            textView13.setTextSize(12.5f);
            textView13.setTypeface(null, 1);
            textView13.setTextColor(i4);
            textView13.setBackground(IlO0(i11, 8, i10, 1));
            textView13.setPadding(ll(12), ll(6), ll(12), ll(6));
            linearLayout10.addView(textView13);
            linearLayoutIll2.addView(linearLayout10);
            linearLayout2.addView(linearLayoutIll2);
            LinearLayout linearLayoutIll3 = Ill();
            LinearLayout linearLayout12 = new LinearLayout(this);
            linearLayout12.setOrientation(0);
            linearLayout12.setGravity(16);
            TextView textView14 = new TextView(this);
            textView14.setText("Số trận chạy");
            textView14.setTextSize(14.5f);
            textView14.setTypeface(null, 1);
            textView14.setTextColor(i7);
            textView14.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
            linearLayout12.addView(textView14);
            TextView textViewOO0 = OO0("−", new U(this, 0));
            TextView textView15 = new TextView(this);
            textView15.setTextSize(16.0f);
            textView15.setTypeface(null, 1);
            textView15.setTextColor(i7);
            textView15.setGravity(17);
            textView15.setLayoutParams(new LinearLayout.LayoutParams(ll(64), -2));
            this.OOlIlI = textView15;
            TextView textViewOO1 = OO0("+", new U(this, 1));
            linearLayout12.addView(textViewOO0);
            linearLayout12.addView(textView15);
            linearLayout12.addView(textViewOO1);
            linearLayoutIll3.addView(linearLayout12);
            LinearLayout linearLayout13 = new LinearLayout(this);
            linearLayout13.setOrientation(0);
            LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams6.topMargin = ll(10);
            linearLayout13.setLayoutParams(layoutParams6);
            Iterator it = OOlI.llIlIl(5, 10, 25, 50, 100).iterator();
            while (it.hasNext()) {
                final int iIntValue = ((Number) it.next()).intValue();
                TextView textView16 = new TextView(this);
                textView16.setText(String.valueOf(iIntValue));
                textView16.setTextSize(12.5f);
                textView16.setTypeface(null, 1);
                textView16.setTextColor(i6);
                textView16.setGravity(17);
                textView16.setBackground(IlO0(this.II, 8, i5, 1));
                textView16.setPadding(0, ll(6), 0, ll(6));
                Iterator it2 = it;
                LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                layoutParams7.rightMargin = iIntValue == 100 ? 0 : ll(6);
                textView16.setLayoutParams(layoutParams7);
                textView16.setOnClickListener(new View.OnClickListener() { // from class: O0.o
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        int i15 = MainActivity.IlIlIlI;
                        MainActivity mainActivity = this.Il;
                        AbstractC0000a.OO0(mainActivity, "this$0");
                        IIO0 iio0 = mainActivity.OO0O;
                        if (iio0.Il || iio0.II || mainActivity.IlIlI) {
                            return;
                        }
                        mainActivity.OO0O = lI0O.O0(mainActivity, true, new T(iIntValue, 0));
                        mainActivity.IlII();
                    }
                });
                linearLayout13.addView(textView16);
                it = it2;
            }
            linearLayoutIll3.addView(linearLayout13);
            linearLayout2.addView(linearLayoutIll3);
            LinearLayout linearLayoutIll4 = Ill();
            LinearLayout linearLayout14 = new LinearLayout(this);
            linearLayout14.setOrientation(0);
            linearLayout14.setGravity(16);
            LinearLayout linearLayout15 = new LinearLayout(this);
            linearLayout15.setOrientation(1);
            LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(0, -2, 1.0f);
            layoutParams8.rightMargin = ll(10);
            linearLayout15.setLayoutParams(layoutParams8);
            TextView textView17 = new TextView(this);
            textView17.setText("Lặp lại hàng ngày");
            textView17.setTextSize(14.5f);
            textView17.setTypeface(null, 1);
            textView17.setTextColor(i7);
            linearLayout15.addView(textView17);
            TextView textView18 = new TextView(this);
            textView18.setTextSize(12.0f);
            textView18.setTextColor(i6);
            textView18.setPadding(0, ll(2), 0, 0);
            this.IlIIlI = textView18;
            linearLayout15.addView(textView18);
            linearLayout14.addView(linearLayout15);
            TextView textView19 = new TextView(this);
            textView19.setTextSize(12.5f);
            textView19.setTypeface(null, 1);
            textView19.setPadding(ll(12), ll(7), ll(12), ll(7));
            textView19.setOnClickListener(new ViewOnClickListenerC0026n(8, this));
            this.lIllIl = textView19;
            linearLayout14.addView(textView19);
            linearLayoutIll4.addView(linearLayout14);
            LinearLayout linearLayout16 = new LinearLayout(this);
            linearLayout16.setOrientation(1);
            linearLayout16.setVisibility(8);
            this.IIlIlI = linearLayout16;
            LinearLayout linearLayout17 = new LinearLayout(this);
            linearLayout17.setOrientation(0);
            linearLayout17.setGravity(16);
            LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams9.topMargin = ll(12);
            linearLayout17.setLayoutParams(layoutParams9);
            TextView textView20 = new TextView(this);
            textView20.setText("Giờ tự động chạy");
            textView20.setTextSize(13.0f);
            textView20.setTextColor(i6);
            LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(0, -2, 1.0f);
            layoutParams10.rightMargin = ll(8);
            textView20.setLayoutParams(layoutParams10);
            linearLayout17.addView(textView20);
            EditText editText = new EditText(this);
            editText.setHint("08");
            editText.setTextColor(i7);
            editText.setHintTextColor(i12);
            editText.setTextSize(15.0f);
            Typeface typeface2 = Typeface.MONOSPACE;
            editText.setTypeface(typeface2);
            editText.setTypeface(typeface2, 1);
            editText.setGravity(17);
            editText.setInputType(2);
            editText.setSingleLine(true);
            editText.setImeOptions(5);
            editText.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(2)});
            editText.setBackground(IlO0(i9, 10, i5, 1));
            editText.setPadding(ll(6), ll(8), ll(6), ll(8));
            editText.setLayoutParams(new LinearLayout.LayoutParams(ll(52), ll(40)));
            this.llIlIl = editText;
            linearLayout17.addView(editText);
            TextView textView21 = new TextView(this);
            textView21.setText(":");
            textView21.setTextSize(16.0f);
            textView21.setTypeface(typeface2);
            textView21.setTypeface(typeface2, 1);
            textView21.setTextColor(i7);
            textView21.setGravity(17);
            textView21.setPadding(ll(6), 0, ll(6), 0);
            linearLayout17.addView(textView21);
            EditText editText2 = new EditText(this);
            editText2.setHint("00");
            editText2.setTextColor(i7);
            editText2.setHintTextColor(i12);
            editText2.setTextSize(15.0f);
            editText2.setTypeface(typeface2);
            editText2.setTypeface(typeface2, 1);
            editText2.setGravity(17);
            editText2.setInputType(2);
            editText2.setSingleLine(true);
            editText2.setImeOptions(6);
            editText2.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(2)});
            editText2.setBackground(IlO0(i9, 10, i5, 1));
            editText2.setPadding(ll(6), ll(8), ll(6), ll(8));
            editText2.setLayoutParams(new LinearLayout.LayoutParams(ll(52), ll(40)));
            final int i15 = 0;
            editText2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: O0.q
                public final /* synthetic */ MainActivity lI;

                {
                    this.lI = this;
                }

                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView22, int i16, KeyEvent keyEvent) {
                    MainActivity mainActivity = this.lI;
                    switch (i15) {
                        case 0:
                            int i17 = MainActivity.IlIlIlI;
                            AbstractC0000a.OO0(mainActivity, "this$0");
                            if (i16 != 6) {
                                return false;
                            }
                            mainActivity.lI0O();
                            return true;
                        default:
                            int i18 = MainActivity.IlIlIlI;
                            AbstractC0000a.OO0(mainActivity, "this$0");
                            if (i16 != 6) {
                                return false;
                            }
                            mainActivity.IIO0();
                            return true;
                    }
                }
            });
            this.O0O0Il = editText2;
            linearLayout17.addView(editText2);
            TextView textView22 = new TextView(this);
            textView22.setText("Lưu");
            textView22.setTextSize(13.0f);
            textView22.setTypeface(null, 1);
            textView22.setTextColor(i4);
            textView22.setGravity(17);
            textView22.setBackground(IlO0(i11, 10, i10, 1));
            textView22.setPadding(ll(14), 0, ll(14), 0);
            LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(-2, ll(40));
            layoutParams11.leftMargin = ll(8);
            textView22.setLayoutParams(layoutParams11);
            textView22.setOnClickListener(new ViewOnClickListenerC0026n(9, this));
            linearLayout17.addView(textView22);
            linearLayout16.addView(linearLayout17);
            TextView textView23 = new TextView(this);
            textView23.setTextSize(12.5f);
            textView23.setPadding(0, ll(10), 0, 0);
            this.OO0OlI = textView23;
            linearLayout16.addView(textView23);
            TextView textView24 = new TextView(this);
            textView24.setTextSize(11.5f);
            textView24.setTextColor(i6);
            textView24.setPadding(0, ll(3), 0, 0);
            textView24.setVisibility(8);
            this.IlIlO0 = textView24;
            linearLayout16.addView(textView24);
            TextView textView25 = new TextView(this);
            textView25.setText("⚠ Cấp quyền báo thức chính xác để chạy đúng giờ");
            textView25.setTextSize(12.0f);
            textView25.setTypeface(null, 1);
            textView25.setTextColor(i8);
            textView25.setBackground(IlO0(i2, 10, this.IIll, 1));
            textView25.setPadding(ll(10), ll(8), ll(10), ll(8));
            textView25.setVisibility(8);
            LinearLayout.LayoutParams layoutParams12 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams12.topMargin = ll(8);
            textView25.setLayoutParams(layoutParams12);
            textView25.setOnClickListener(new ViewOnClickListenerC0026n(10, this));
            this.IIllO0 = textView25;
            linearLayout16.addView(textView25);
            TextView textView26 = new TextView(this);
            textView26.setText("Lưu ý: Cấp quyền Root vĩnh viễn và không đặt khóa PIN để bot tự mở game đúng giờ.");
            textView26.setTextSize(11.5f);
            textView26.setTextColor(i12);
            textView26.setLineSpacing(ll(2), 1.0f);
            textView26.setPadding(0, ll(6), 0, 0);
            textView26.setVisibility(8);
            this.lIlIO0 = textView26;
            linearLayout16.addView(textView26);
            linearLayoutIll4.addView(linearLayout16);
            linearLayout2.addView(linearLayoutIll4);
            LinearLayout linearLayoutIll5 = Ill();
            LinearLayout linearLayout18 = new LinearLayout(this);
            linearLayout18.setOrientation(0);
            linearLayout18.setGravity(16);
            LinearLayout linearLayout19 = new LinearLayout(this);
            linearLayout19.setOrientation(1);
            LinearLayout.LayoutParams layoutParams13 = new LinearLayout.LayoutParams(0, -2, 1.0f);
            layoutParams13.rightMargin = ll(10);
            linearLayout19.setLayoutParams(layoutParams13);
            TextView textView27 = new TextView(this);
            textView27.setText("Tìm & tự mua cầu thủ");
            textView27.setTextSize(14.5f);
            textView27.setTypeface(null, 1);
            textView27.setTextColor(i7);
            linearLayout19.addView(textView27);
            TextView textView28 = new TextView(this);
            textView28.setTextSize(12.0f);
            textView28.setTextColor(i6);
            textView28.setPadding(0, ll(2), 0, 0);
            this.llIIO0 = textView28;
            linearLayout19.addView(textView28);
            linearLayout18.addView(linearLayout19);
            TextView textView29 = new TextView(this);
            textView29.setTextSize(12.0f);
            textView29.setTypeface(null, 1);
            textView29.setPadding(ll(10), ll(6), ll(10), ll(6));
            this.O0IlO0 = textView29;
            linearLayout18.addView(textView29);
            linearLayoutIll5.addView(linearLayout18);
            LinearLayout linearLayout20 = new LinearLayout(this);
            linearLayout20.setOrientation(0);
            linearLayout20.setGravity(16);
            LinearLayout.LayoutParams layoutParams14 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams14.topMargin = ll(10);
            linearLayout20.setLayoutParams(layoutParams14);
            EditText editText3 = new EditText(this);
            editText3.setHint("Nhập tên cầu thủ (VD: Haaland, Mbappe)");
            editText3.setTextColor(i7);
            editText3.setHintTextColor(i12);
            editText3.setTextSize(13.5f);
            editText3.setInputType(8193);
            editText3.setSingleLine(true);
            editText3.setImeOptions(6);
            editText3.setBackground(IlO0(i9, 10, i5, 1));
            editText3.setPadding(ll(12), ll(9), ll(12), ll(9));
            editText3.setLayoutParams(new LinearLayout.LayoutParams(0, ll(42), 1.0f));
            final int i16 = 1;
            editText3.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: O0.q
                public final /* synthetic */ MainActivity lI;

                {
                    this.lI = this;
                }

                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView210, int i17, KeyEvent keyEvent) {
                    MainActivity mainActivity = this.lI;
                    switch (i16) {
                        case 0:
                            int i18 = MainActivity.IlIlIlI;
                            AbstractC0000a.OO0(mainActivity, "this$0");
                            if (i17 != 6) {
                                return false;
                            }
                            mainActivity.lI0O();
                            return true;
                        default:
                            int i19 = MainActivity.IlIlIlI;
                            AbstractC0000a.OO0(mainActivity, "this$0");
                            if (i17 != 6) {
                                return false;
                            }
                            mainActivity.IIO0();
                            return true;
                    }
                }
            });
            this.OOlIO0 = editText3;
            linearLayout20.addView(editText3);
            TextView textView30 = new TextView(this);
            textView30.setText("Lưu");
            textView30.setTextSize(13.0f);
            textView30.setTypeface(null, 1);
            textView30.setTextColor(i4);
            textView30.setGravity(17);
            textView30.setBackground(IlO0(i11, 10, i10, 1));
            textView30.setPadding(ll(14), 0, ll(14), 0);
            LinearLayout.LayoutParams layoutParams15 = new LinearLayout.LayoutParams(-2, ll(42));
            layoutParams15.leftMargin = ll(8);
            textView30.setLayoutParams(layoutParams15);
            textView30.setOnClickListener(new ViewOnClickListenerC0026n(0, this));
            linearLayout20.addView(textView30);
            TextView textView31 = new TextView(this);
            textView31.setText("Xóa");
            textView31.setTextSize(12.5f);
            textView31.setTypeface(null, 1);
            textView31.setTextColor(i13);
            textView31.setGravity(17);
            textView31.setBackground(IlO0(i14, 10, i5, 1));
            textView31.setPadding(ll(11), 0, ll(11), 0);
            textView31.setVisibility(8);
            LinearLayout.LayoutParams layoutParams16 = new LinearLayout.LayoutParams(-2, ll(42));
            layoutParams16.leftMargin = ll(6);
            textView31.setLayoutParams(layoutParams16);
            textView31.setOnClickListener(new ViewOnClickListenerC0026n(1, this));
            this.IlIlII = textView31;
            linearLayout20.addView(textView31);
            linearLayoutIll5.addView(linearLayout20);
            TextView textView32 = new TextView(this);
            textView32.setText("Nhập nhiều tên cách nhau bằng dấu phẩy (,). Sau mỗi trận bot tự vào Transfers, gặp đúng tên & đủ Xu sẽ tự mua (không tiêu Kim cương).");
            textView32.setTextSize(11.5f);
            textView32.setTextColor(i12);
            textView32.setLineSpacing(ll(2), 1.0f);
            textView32.setPadding(0, ll(7), 0, 0);
            linearLayoutIll5.addView(textView32);
            linearLayout2.addView(linearLayoutIll5);
            LinearLayout linearLayoutIll6 = Ill();
            LinearLayout linearLayout21 = new LinearLayout(this);
            linearLayout21.setOrientation(0);
            linearLayout21.setGravity(16);
            TextView textView33 = new TextView(this);
            textView33.setText("Kết quả trận đấu");
            textView33.setTextSize(14.5f);
            textView33.setTypeface(null, 1);
            textView33.setTextColor(i7);
            textView33.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
            linearLayout21.addView(textView33);
            TextView textView34 = new TextView(this);
            textView34.setText("Đặt lại");
            textView34.setTextSize(12.5f);
            textView34.setTextColor(i13);
            textView34.setPadding(ll(8), ll(4), ll(4), ll(4));
            textView34.setOnClickListener(new ViewOnClickListenerC0026n(2, this));
            linearLayout21.addView(textView34);
            linearLayoutIll6.addView(linearLayout21);
            TextView textView35 = new TextView(this);
            textView35.setTextSize(11.5f);
            textView35.setTextColor(i12);
            textView35.setPadding(0, ll(4), 0, 0);
            this.llIIlI = textView35;
            linearLayoutIll6.addView(textView35);
            LinearLayout linearLayout22 = new LinearLayout(this);
            linearLayout22.setOrientation(0);
            LinearLayout.LayoutParams layoutParams17 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams17.topMargin = ll(10);
            linearLayout22.setLayoutParams(layoutParams17);
            C0025m0 c0025m0O0O = O0O("Đã đá", i7);
            LinearLayout linearLayout23 = (LinearLayout) c0025m0O0O.Il;
            TextView textView36 = (TextView) c0025m0O0O.lI;
            C0025m0 c0025m0O0O2 = O0O("Thắng", i4);
            LinearLayout linearLayout24 = (LinearLayout) c0025m0O0O2.Il;
            TextView textView37 = (TextView) c0025m0O0O2.lI;
            C0025m0 c0025m0O0O3 = O0O("Hòa", i6);
            LinearLayout linearLayout25 = (LinearLayout) c0025m0O0O3.Il;
            TextView textView38 = (TextView) c0025m0O0O3.lI;
            C0025m0 c0025m0O0O4 = O0O("Thua", i13);
            LinearLayout linearLayout26 = (LinearLayout) c0025m0O0O4.Il;
            TextView textView39 = (TextView) c0025m0O0O4.lI;
            this.IIllIl = textView36;
            this.O0O0OO = textView37;
            this.OO0O0O = textView38;
            this.IlO0lI = textView39;
            linearLayout22.addView(linearLayout23);
            linearLayout22.addView(linearLayout24);
            linearLayout22.addView(linearLayout25);
            linearLayout22.addView(linearLayout26);
            linearLayoutIll6.addView(linearLayout22);
            TextView textView40 = new TextView(this);
            textView40.setTextSize(12.0f);
            textView40.setTextColor(i6);
            textView40.setPadding(0, ll(8), 0, 0);
            textView40.setVisibility(8);
            this.lIlIll = textView40;
            linearLayoutIll6.addView(textView40);
            LinearLayout linearLayout27 = new LinearLayout(this);
            linearLayout27.setOrientation(1);
            LinearLayout.LayoutParams layoutParams18 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams18.topMargin = ll(8);
            linearLayout27.setLayoutParams(layoutParams18);
            this.lI0OIl = linearLayout27;
            linearLayoutIll6.addView(linearLayout27);
            linearLayout2.addView(linearLayoutIll6);
            LinearLayout linearLayoutIll7 = Ill();
            linearLayoutIll7.setVisibility(8);
            TextView textView41 = new TextView(this);
            textView41.setText("Nhật ký gần đây");
            textView41.setTextSize(13.5f);
            textView41.setTypeface(null, 1);
            textView41.setTextColor(i7);
            textView41.setPadding(0, 0, 0, ll(6));
            linearLayoutIll7.addView(textView41);
            TextView textView42 = new TextView(this);
            textView42.setTextSize(11.5f);
            textView42.setTypeface(typeface2);
            textView42.setTextColor(i6);
            textView42.setLineSpacing(ll(2), 1.0f);
            linearLayoutIll7.addView(textView42);
            this.IIlO0I = linearLayoutIll7;
            linearLayout2.addView(linearLayoutIll7);
            scrollView.addView(linearLayout2);
            linearLayout.addView(scrollView);
            LinearLayout linearLayout28 = new LinearLayout(this);
            linearLayout28.setOrientation(1);
            linearLayout28.setBackgroundColor(this.Il);
            linearLayout28.setPadding(ll(16), ll(6), ll(16), ll(16));
            TextView textView43 = new TextView(this);
            textView43.setText("Giả lập nhẹ nhất: 640×360 (120–160 DPI) · Đá chuẩn tối đa: 960×540 (160 DPI)");
            textView43.setTextSize(11.5f);
            textView43.setTextColor(i6);
            textView43.setGravity(17);
            textView43.setPadding(0, 0, 0, ll(8));
            linearLayout28.addView(textView43);
            LinearLayout linearLayout29 = new LinearLayout(this);
            linearLayout29.setOrientation(0);
            linearLayout29.setGravity(16);
            linearLayout29.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            Button button = new Button(this);
            button.setAllCaps(false);
            button.setTextSize(15.5f);
            button.setTypeface(null, 1);
            button.setTextColor(-1);
            button.setLayoutParams(new LinearLayout.LayoutParams(0, ll(52), 1.0f));
            button.setOnClickListener(new ViewOnClickListenerC0026n(3, this));
            Button button2 = new Button(this);
            button2.setAllCaps(false);
            button2.setTextSize(14.5f);
            button2.setTypeface(null, 1);
            button2.setTextColor(-1);
            button2.setText("■ Dừng hẳn");
            button2.setBackground(IlO0(i3, 14, 0, 0));
            button2.setVisibility(8);
            LinearLayout.LayoutParams layoutParams19 = new LinearLayout.LayoutParams(-2, ll(52));
            layoutParams19.leftMargin = ll(8);
            button2.setLayoutParams(layoutParams19);
            button2.setPadding(ll(16), 0, ll(16), 0);
            button2.setOnClickListener(new ViewOnClickListenerC0026n(4, this));
            this.llO0lI = button;
            this.O0IlII = button2;
            linearLayout29.addView(button);
            linearLayout29.addView(button2);
            linearLayout28.addView(linearLayout29);
            linearLayout.addView(linearLayout28);
            frameLayout2.addView(linearLayout);
            IlII();
            if (this.IIO0) {
                OO0OO();
            }
        } else {
            int i17 = i7;
            FrameLayout frameLayout3 = this.lIll;
            if (frameLayout3 == null) {
                AbstractC0000a.llO0Il("rootContainer");
                throw null;
            }
            ScrollView scrollView2 = new ScrollView(this);
            scrollView2.setFillViewport(true);
            LinearLayout linearLayout30 = new LinearLayout(this);
            linearLayout30.setOrientation(1);
            int i18 = i2;
            linearLayout30.setPadding(ll(18), ll(24), ll(18), ll(28));
            LinearLayout linearLayout31 = new LinearLayout(this);
            linearLayout31.setOrientation(0);
            linearLayout31.setGravity(16);
            linearLayout31.setPadding(0, 0, 0, ll(18));
            ImageView imageView2 = new ImageView(this);
            imageView2.setImageResource(2130771968);
            imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
            int i19 = i8;
            LinearLayout.LayoutParams layoutParams20 = new LinearLayout.LayoutParams(ll(48), ll(48));
            layoutParams20.rightMargin = ll(12);
            imageView2.setLayoutParams(layoutParams20);
            linearLayout31.addView(imageView2);
            LinearLayout linearLayout32 = new LinearLayout(this);
            linearLayout32.setOrientation(1);
            linearLayout32.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
            LinearLayout linearLayout33 = new LinearLayout(this);
            linearLayout33.setOrientation(0);
            linearLayout33.setGravity(16);
            TextView textView44 = new TextView(this);
            textView44.setText("GOAT");
            textView44.setTextSize(24.0f);
            textView44.setTypeface(null, 1);
            textView44.setTextColor(i17);
            linearLayout33.addView(textView44);
            linearLayout33.addView(IlIl());
            linearLayout32.addView(linearLayout33);
            TextView textView45 = new TextView(this);
            textView45.setText("Bản Root · Tự động đá DLS27 trên điện thoại");
            textView45.setTextSize(13.0f);
            textView45.setTextColor(i6);
            linearLayout32.addView(textView45);
            linearLayout31.addView(linearLayout32);
            linearLayout31.addView(lII(0));
            linearLayout30.addView(linearLayout31);
            linearLayout30.addView(O00());
            LinearLayout linearLayout34 = new LinearLayout(this);
            linearLayout34.setOrientation(1);
            linearLayout34.setBackground(IlO0(i11, 14, i10, 1));
            linearLayout34.setPadding(ll(14), ll(12), ll(14), ll(12));
            LinearLayout.LayoutParams layoutParams21 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams21.bottomMargin = ll(12);
            linearLayout34.setLayoutParams(layoutParams21);
            TextView textView46 = new TextView(this);
            textView46.setText("Gợi ý cấu hình giả lập");
            textView46.setTextSize(13.0f);
            textView46.setTypeface(null, 1);
            textView46.setTextColor(i4);
            linearLayout34.addView(textView46);
            TextView textView47 = new TextView(this);
            textView47.setText("Bé nhất & nhẹ nhất: 640 × 360 · 120–160 DPI\nVừa nhẹ vừa đá chuẩn tối đa: 960 × 540 · 160 DPI");
            textView47.setTextSize(12.0f);
            textView47.setTextColor(i17);
            textView47.setLineSpacing(ll(2), 1.0f);
            textView47.setPadding(0, ll(4), 0, 0);
            linearLayout34.addView(textView47);
            linearLayout30.addView(linearLayout34);
            LinearLayout linearLayoutIll8 = Ill();
            TextView textView48 = new TextView(this);
            textView48.setText("Kích hoạt bằng License Key");
            textView48.setTextSize(15.0f);
            textView48.setTypeface(null, 1);
            textView48.setTextColor(i17);
            linearLayoutIll8.addView(textView48);
            TextView textView49 = new TextView(this);
            textView49.setText("Nhập mã bản quyền đã mua để mở khóa toàn bộ tính năng.");
            textView49.setTextSize(12.5f);
            textView49.setTextColor(i6);
            textView49.setPadding(0, ll(3), 0, ll(10));
            linearLayoutIll8.addView(textView49);
            final EditText editText4 = new EditText(this);
            editText4.setHint("DLS-XXXX-XXXX-XXXX-XXXX");
            C0016i c0016i = C0016i.Il;
            editText4.setText(C0016i.lII(this));
            editText4.setTextColor(i17);
            editText4.setHintTextColor(i12);
            editText4.setTextSize(14.0f);
            editText4.setInputType(4097);
            editText4.setSingleLine(true);
            editText4.setBackground(IlO0(i9, 10, i5, 1));
            editText4.setPadding(ll(12), ll(11), ll(12), ll(11));
            editText4.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            linearLayoutIll8.addView(editText4);
            final TextView textView50 = new TextView(this);
            textView50.setTextSize(12.5f);
            textView50.setPadding(0, ll(8), 0, 0);
            textView50.setVisibility(8);
            linearLayoutIll8.addView(textView50);
            final Button button3 = new Button(this);
            button3.setText("Kích hoạt Key");
            button3.setAllCaps(false);
            button3.setTextSize(15.0f);
            button3.setTypeface(null, 1);
            button3.setTextColor(-1);
            button3.setBackground(IlO0(this.OO, 12, 0, 0));
            LinearLayout.LayoutParams layoutParams22 = new LinearLayout.LayoutParams(-1, ll(46));
            layoutParams22.topMargin = ll(12);
            button3.setLayoutParams(layoutParams22);
            button3.setOnClickListener(new View.OnClickListener() { // from class: O0.v
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    int i20 = MainActivity.IlIlIlI;
                    EditText editText5 = editText4;
                    AbstractC0000a.OO0(editText5, "$etKey");
                    Button button4 = button3;
                    AbstractC0000a.OO0(button4, "$btnActivate");
                    TextView textView51 = textView50;
                    AbstractC0000a.OO0(textView51, "$tvKeyMsg");
                    MainActivity mainActivity = this;
                    AbstractC0000a.OO0(mainActivity, "this$0");
                    String upperCase = X0.llO0IlI(editText5.getText().toString()).toString().toUpperCase(Locale.ROOT);
                    AbstractC0000a.O0O(upperCase, "toUpperCase(...)");
                    button4.setEnabled(false);
                    button4.setText("Đang kiểm tra...");
                    textView51.setVisibility(8);
                    mainActivity.llII.execute(new C(mainActivity, upperCase, button4, textView51));
                }
            });
            linearLayoutIll8.addView(button3);
            linearLayout30.addView(linearLayoutIll8);
            TextView textView51 = new TextView(this);
            textView51.setText("Hoặc mua gói bản quyền trực tiếp");
            textView51.setTextSize(14.0f);
            textView51.setTypeface(null, 1);
            textView51.setTextColor(i17);
            int i20 = 0;
            textView51.setPadding(ll(2), ll(6), 0, ll(10));
            linearLayout30.addView(textView51);
            i1[] i1VarArrValues = i1.values();
            int length = i1VarArrValues.length;
            int i21 = 0;
            while (i21 < length) {
                i1 i1Var = i1VarArrValues[i21];
                LinearLayout linearLayoutIll9 = Ill();
                LinearLayout linearLayout35 = new LinearLayout(this);
                linearLayout35.setOrientation(i20);
                linearLayout35.setGravity(16);
                LinearLayout linearLayout36 = new LinearLayout(this);
                linearLayout36.setOrientation(i20);
                linearLayout36.setGravity(16);
                linearLayout36.setLayoutParams(new LinearLayout.LayoutParams(i20, -2, 1.0f));
                TextView textView52 = new TextView(this);
                textView52.setText(i1Var.Il);
                textView52.setTextSize(16.0f);
                textView52.setTypeface(null, 1);
                textView52.setTextColor(i17);
                linearLayout36.addView(textView52);
                if (i1Var.f43O0 != null) {
                    TextView textView53 = new TextView(this);
                    textView53.setText(i1Var.f43O0);
                    textView53.setTextSize(11.0f);
                    textView53.setTypeface(null, 1);
                    i = i19;
                    textView53.setTextColor(i);
                    int i22 = i18;
                    textView53.setBackground(IlO0(i22, 8, 0, 0));
                    i18 = i22;
                    textView53.setPadding(ll(8), ll(3), ll(8), ll(3));
                    LinearLayout.LayoutParams layoutParams23 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams23.leftMargin = ll(8);
                    textView53.setLayoutParams(layoutParams23);
                    linearLayout36.addView(textView53);
                } else {
                    i = i19;
                }
                linearLayout35.addView(linearLayout36);
                LinearLayout linearLayout37 = new LinearLayout(this);
                linearLayout37.setOrientation(1);
                linearLayout37.setGravity(8388613);
                TextView textView54 = new TextView(this);
                textView54.setText(i1Var.II);
                textView54.setTextSize(16.5f);
                textView54.setTypeface(null, 1);
                textView54.setTextColor(i4);
                textView54.setGravity(8388613);
                linearLayout37.addView(textView54);
                TextView textView55 = new TextView(this);
                textView55.setText(i1Var.Il() + " · Binance");
                textView55.setTextSize(11.0f);
                textView55.setTypeface(null, 1);
                textView55.setTextColor(i);
                textView55.setGravity(8388613);
                linearLayout37.addView(textView55);
                linearLayout35.addView(linearLayout37);
                linearLayoutIll9.addView(linearLayout35);
                TextView textView56 = new TextView(this);
                textView56.setText(i1Var.OO);
                textView56.setTextSize(12.5f);
                textView56.setTextColor(i6);
                textView56.setPadding(0, ll(4), 0, 0);
                linearLayoutIll9.addView(textView56);
                linearLayoutIll9.setOnClickListener(new ViewOnClickListenerC0043w(this, i1Var));
                linearLayout30.addView(linearLayoutIll9);
                i21++;
                i19 = i;
                i20 = 0;
                i1VarArrValues = i1VarArrValues;
                length = length;
                i17 = i17;
            }
            scrollView2.addView(linearLayout30);
            frameLayout3.addView(scrollView2);
        }
        lIll();
    }

    public final void O0OO() {
        if (this.IlIlI) {
            return;
        }
        IIO0 iio0LI = lI0O.lI(this);
        if (iio0LI.Il && llI()) {
            this.OO0O = iio0LI;
            IlII();
            return;
        }
        final long j = this.lIlIl + 1;
        this.lIlIl = j;
        this.IlIlI = true;
        IlII();
        Runnable runnable = new Runnable() { // from class: O0.D
            @Override // java.lang.Runnable
            public final void run() {
                int i = MainActivity.IlIlIlI;
                MainActivity mainActivity = this.Il;
                AbstractC0000a.OO0(mainActivity, "this$0");
                if (mainActivity.lIlIl == j && mainActivity.IlIlI) {
                    mainActivity.IlIlI = false;
                    if (mainActivity.isFinishing() || mainActivity.isDestroyed()) {
                        return;
                    }
                    IIO0 iio0LI2 = lI0O.lI(mainActivity);
                    if (iio0LI2.Il && mainActivity.llI()) {
                        mainActivity.OO0O = iio0LI2;
                        mainActivity.IlII();
                        return;
                    }
                    J0 j0 = new J0(RootStatus.TIMED_OUT, "Quá thời gian kiểm tra quyền Root (watchdog 28s)");
                    mainActivity.OO0O = lI0O.O0(mainActivity, true, new lIllIlI(j0, 2));
                    mainActivity.IlII();
                    if (mainActivity.OO0O.Il) {
                        return;
                    }
                    mainActivity.IIllI(j0);
                }
            }
        };
        Handler handler = this.IlII;
        handler.postDelayed(runnable, 28000L);
        try {
            this.llII.execute(new OO0OO0O(this, runnable, j, 4));
        } catch (Throwable unused) {
            handler.removeCallbacks(runnable);
            if (this.lIlIl == j) {
                this.IlIlI = false;
                IlII();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x005d  */
    public final void OO(String str, boolean z) {
        String string = str != null ? X0.llO0IlI(str).toString() : null;
        if (!(!(string == null || string.length() == 0))) {
            string = null;
        }
        if (string == null) {
            string = "Gói bản quyền đã hết hạn";
        }
        if (this.OO0O.IIl.length() > 0 || this.OO0O.llI.length() > 0) {
            this.OO0O = lI0O.O0(this, false, O0O.IlIl);
        }
        if (z) {
            this.O0Il = false;
        } else {
            if (!this.O0Il) {
                IIO0 iio0 = this.OO0O;
                if (!iio0.Il && !iio0.II) {
                    this.O0Il = false;
                }
            }
            this.O0Il = false;
            int i = GoatForegroundService.lI0O;
            AbstractC0000a.llIIll(this, "com.goat.app.ACTION_SVC_LICENSE_EXPIRED");
        }
        IlIlIl ilIlIl = IlIlIl.Il;
        IlIlIl.ll(this);
        C0016i c0016i = C0016i.Il;
        C0016i.lI0O(this, false);
        boolean z2 = this.O0O0.Il;
        this.O0O0 = new j1();
        if (z2 && this.lIll != null) {
            O0O0();
        }
        if (isFinishing() || isDestroyed() || this.IlO0l) {
            return;
        }
        this.IlO0l = true;
        try {
            new AlertDialog.Builder(this).setTitle("Gói bản quyền đã kết thúc").setMessage(string.concat(".\n\nVui lòng chọn gói mới để gia hạn hoặc nhập key bản quyền khác để tiếp tục sử dụng GOAT.")).setPositiveButton("Chọn gói ngay", (DialogInterface.OnClickListener) null).setOnDismissListener(new DialogInterfaceOnDismissListenerC0030p(this, 0)).show();
        } catch (Throwable unused) {
            this.IlO0l = false;
            Toast.makeText(this, string.concat(" — vui lòng chọn gói để gia hạn"), 1).show();
        }
    }

    public final TextView OO0(String str, lI0OIl li0oil) {
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextSize(20.0f);
        textView.setTypeface(null, 1);
        textView.setTextColor(this.O0O);
        textView.setGravity(17);
        textView.setBackground(IlO0(this.II, 10, this.f61O0, 1));
        textView.setLayoutParams(new LinearLayout.LayoutParams(ll(40), ll(40)));
        textView.setOnClickListener(new ViewOnClickListenerC0026n(16, li0oil));
        return textView;
    }

    public final boolean OO0O() {
        if (Build.VERSION.SDK_INT < 33 || checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
            return false;
        }
        requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 1001);
        return true;
    }

    public final void OO0OO() {
        if (this.O0O0.Il && this.OO0O.Ill.f49O0) {
            if (!Settings.canDrawOverlays(this)) {
                if (this.llO0) {
                    return;
                }
                this.llO0 = true;
                new AlertDialog.Builder(this).setTitle("Bật quyền Bong bóng nổi").setMessage("GOAT mặc định luôn bật bong bóng nổi để bạn Bắt đầu / Dừng nhanh ngay trong game. Cấp quyền \"Hiển thị trên ứng dụng khác\"?").setPositiveButton("Cấp quyền", new DialogInterfaceOnClickListenerC0035s(this, 6)).setNegativeButton("Để sau", (DialogInterface.OnClickListener) null).show();
                return;
            }
            this.O0Il = true;
            int i = GoatForegroundService.lI0O;
            lIlI lili = this.OO0O.Ill;
            AbstractC0000a.OO0(lili, "cfg");
            Intent intentOO = AbstractC0000a.OO(this, "com.goat.app.ACTION_SHOW_BUBBLE", lili);
            try {
                if (Build.VERSION.SDK_INT >= 26) {
                    startForegroundService(intentOO);
                } else {
                    startService(intentOO);
                }
            } catch (Exception unused) {
            }
            IlII();
        }
    }

    public final void lI() {
        if (!this.O0O0.Il || isFinishing() || isDestroyed()) {
            return;
        }
        C0016i c0016i = C0016i.Il;
        String strO0OO = C0016i.O0OO(this.O0O0.ll);
        String strOO0 = this.O0O0.f44O0;
        if (f1.lIlIO0(strOO0)) {
            strOO0 = C0016i.OO0(this.O0O0.ll);
        }
        StringBuilder sb = new StringBuilder();
        if (!f1.lIlIO0(strO0OO)) {
            sb.append("Key hiện tại: ".concat(strO0OO));
        }
        if (!f1.lIlIO0(strOO0)) {
            if (sb.length() > 0) {
                sb.append("\n");
            }
            sb.append("Mã hỗ trợ: ".concat(strOO0));
        }
        String string = sb.toString();
        AbstractC0000a.O0O(string, "toString(...)");
        StringBuilder sb2 = new StringBuilder();
        if (string.length() > 0) {
            sb2.append(string);
            sb2.append("\n\n");
        }
        sb2.append("Gỡ key khỏi ứng dụng trên thiết bị này để nhập key khác? Nếu bot đang chạy hoặc có bong bóng nổi, bot sẽ tự dừng lại.\n\nLưu ý: Gỡ key chỉ xóa trên thiết bị này, không tự đặt lại ràng buộc máy chủ.");
        String string2 = sb2.toString();
        AbstractC0000a.O0O(string2, "toString(...)");
        try {
            AlertDialog alertDialogShow = new AlertDialog.Builder(this).setTitle("Gỡ key khỏi thiết bị?").setMessage(string2).setNegativeButton("Hủy", (DialogInterface.OnClickListener) null).setPositiveButton("Gỡ key", new DialogInterfaceOnClickListenerC0035s(this, 7)).show();
            AbstractC0000a.Ill(alertDialogShow);
            this.OOlIl.add(alertDialogShow);
        } catch (Throwable unused) {
            llII();
        }
    }

    public final void lI0O() {
        Editable text;
        String string;
        Editable text2;
        String string2;
        EditText editText = this.llIlIl;
        String string3 = null;
        String string4 = (editText == null || (text2 = editText.getText()) == null || (string2 = text2.toString()) == null) ? null : X0.llO0IlI(string2).toString();
        if (string4 == null) {
            string4 = "";
        }
        EditText editText2 = this.O0O0Il;
        if (editText2 != null && (text = editText2.getText()) != null && (string = text.toString()) != null) {
            string3 = X0.llO0IlI(string).toString();
        }
        String str = string3 != null ? string3 : "";
        Integer numOO0OlI = e1.OO0OlI(string4);
        Integer numOO0OlI2 = str.length() == 0 ? 0 : e1.OO0OlI(str);
        if (numOO0OlI == null || !new O0IlO0I(0, 23, 1).Il(numOO0OlI.intValue()) || numOO0OlI2 == null || !new O0IlO0I(0, 59, 1).Il(numOO0OlI2.intValue())) {
            Toast.makeText(this, "Vui lòng nhập Giờ (00–23) và Phút (00–59) hợp lệ", 0).show();
            return;
        }
        View currentFocus = getCurrentFocus();
        EditText editText3 = this.llIlIl;
        if (editText3 != null) {
            editText3.clearFocus();
        }
        EditText editText4 = this.O0O0Il;
        if (editText4 != null) {
            editText4.clearFocus();
        }
        if (currentFocus == null && (currentFocus = this.O0O0Il) == null) {
            currentFocus = this.llIlIl;
        }
        IIl(currentFocus);
        EditText editText5 = this.llIlIl;
        if (editText5 != null) {
            editText5.setText(String.format(Locale.US, "%02d", Arrays.copyOf(new Object[]{numOO0OlI}, 1)));
        }
        EditText editText6 = this.O0O0Il;
        if (editText6 != null) {
            editText6.setText(String.format(Locale.US, "%02d", Arrays.copyOf(new Object[]{numOO0OlI2}, 1)));
        }
        lI0O.O0(this, false, new V(AbstractC0000a.lIll(numOO0OlI.intValue(), 0, 23), AbstractC0000a.lIll(numOO0OlI2.intValue(), 0, 59)));
        IlO0l ilO0lIIl = IlIlIl.Il.IIl(this, System.currentTimeMillis(), true);
        this.OO0O = lI0O.lI(this);
        IlII();
        if (ilO0lIIl.Il) {
            Toast.makeText(this, "Đã đổi giờ chạy hàng ngày: " + IlIlIl.OO(ilO0lIIl.ll) + " (" + this.OO0O.Ill.lI + " trận)", 0).show();
        }
    }

    public final void lI0OI(boolean z) {
        C0016i c0016i = C0016i.Il;
        String strLII = C0016i.lII(this);
        if (f1.lIlIO0(strLII) || this.llIIl) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z || jCurrentTimeMillis - this.OO0OO >= 60000) {
            this.llIIl = true;
            this.OO0OO = jCurrentTimeMillis;
            this.llII.execute(new OO0OO0O(this, strLII, this.O0O0O, 2));
        }
    }

    public final TextView lII(int i) {
        TextView textView = new TextView(this);
        textView.setText("Cập nhật");
        textView.setTextSize(12.5f);
        textView.setTypeface(null, 1);
        textView.setSingleLine(true);
        textView.setPadding(ll(10), ll(8), ll(10), ll(8));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        if (i > 0) {
            layoutParams.rightMargin = ll(i);
        }
        textView.setLayoutParams(layoutParams);
        textView.setOnClickListener(new ViewOnClickListenerC0026n(11, this));
        this.IIllII = textView;
        return textView;
    }

    public final void lIl(String str) {
        String string;
        String string2 = str != null ? X0.llO0IlI(str).toString() : null;
        if (!(!(string2 == null || string2.length() == 0))) {
            string2 = null;
        }
        if (string2 == null) {
            string2 = X0.llO0IlI(this.OO0O.llI).toString();
            if (string2.length() == 0) {
                string2 = "Phiên bản quyền đã dừng";
            }
        }
        this.OO0O = this.OO0O.llI.length() > 0 ? lI0O.O0(this, false, O0O.lIlI) : lI0O.lI(this);
        if (this.O0O0.Il) {
            IlII();
        }
        if (isFinishing() || isDestroyed() || this.lI0OI) {
            return;
        }
        this.lI0OI = true;
        C0016i c0016i = C0016i.Il;
        boolean zLIll = C0016i.lIll(string2);
        String str2 = zLIll ? "Trùng key — Phiên đã tự dừng" : "Phiên bot đã dừng";
        if (zLIll) {
            String strO0OO = C0016i.O0OO(this.O0O0.ll);
            StringBuilder sb = new StringBuilder();
            sb.append(string2);
            if (!f1.lIlIO0(strO0OO)) {
                sb.append("\n\nKey hiện tại: ".concat(strO0OO));
            }
            sb.append("\n\nMỗi key chỉ chạy được trên 1 tab/thiết bị tại cùng một thời điểm. Bạn có thể đóng thông báo này hoặc bấm \"Gỡ key / Đổi key\" để nhập key khác cho tab này.");
            string = sb.toString();
            AbstractC0000a.O0O(string, "toString(...)");
        } else {
            string = string2;
        }
        try {
            AlertDialog.Builder onDismissListener = new AlertDialog.Builder(this).setTitle(str2).setMessage(string).setPositiveButton("Đóng", (DialogInterface.OnClickListener) null).setOnDismissListener(new DialogInterfaceOnDismissListenerC0030p(this, 3));
            if (zLIll && this.O0O0.Il) {
                onDismissListener.setNegativeButton("Gỡ key / Đổi key", new DialogInterfaceOnClickListenerC0035s(this, 5));
            }
            AlertDialog alertDialogShow = onDismissListener.show();
            AbstractC0000a.Ill(alertDialogShow);
            this.OOlIl.add(alertDialogShow);
        } catch (Throwable unused) {
            this.lI0OI = false;
            Toast.makeText(this, str2 + ": " + string2, 1).show();
        }
    }

    public final void lIll() {
        String string = X0.llO0IlI("3.0.12").toString();
        if (string.length() <= 0) {
            string = "v86";
        } else if (!f1.O0IlO0(string, "v", true)) {
            string = "v".concat(string);
        }
        TextView textView = this.lIlIlI;
        int i = this.OO0;
        int i2 = this.f61O0;
        if (textView != null) {
            textView.setText(string);
            textView.setTextColor(i);
            textView.setBackground(IlO0(this.II, 8, i2, 1));
        }
        TextView textView2 = this.IIllII;
        if (textView2 != null) {
            boolean z = this.IlO0;
            int i3 = this.lI;
            if (z) {
                textView2.setText("Đang kiểm tra...");
                textView2.setTextColor(i);
            } else {
                textView2.setText("Cập nhật");
                textView2.setTextColor(this.O0O);
            }
            textView2.setBackground(IlO0(i3, 10, i2, 1));
        }
        LinearLayout linearLayout = this.llIIll;
        if (linearLayout == null) {
            return;
        }
        linearLayout.setVisibility(8);
    }

    public final int ll(int i) {
        return (int) (i * getResources().getDisplayMetrics().density);
    }

    public final boolean llI() {
        try {
            Object systemService = getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            if (activityManager == null) {
                return false;
            }
            String str = getPackageName() + ":svc";
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
            if (runningAppProcesses != null && !runningAppProcesses.isEmpty()) {
                Iterator<T> it = runningAppProcesses.iterator();
                while (it.hasNext()) {
                    if (AbstractC0000a.lI(((ActivityManager.RunningAppProcessInfo) it.next()).processName, str)) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0032  */
    public final void llII() {
        boolean z;
        this.O0O0O++;
        this.lIlIl++;
        this.IlIlI = false;
        this.llIIl = false;
        this.llO0I = false;
        this.IlII.removeCallbacks(this.O0IlI);
        if (this.O0Il) {
            z = true;
        } else {
            IIO0 iio0 = this.OO0O;
            if (iio0.Il || iio0.II || llI()) {
                z = true;
            } else {
                z = false;
            }
        }
        this.O0Il = false;
        IlIlIl ilIlIl = IlIlIl.Il;
        IlIlIl.ll(this);
        C0016i c0016i = C0016i.Il;
        C0016i.lI(this, true);
        this.OO0O = lI0O.O0(this, false, O0O.llII);
        if (z) {
            int i = GoatForegroundService.lI0O;
            AbstractC0000a.llIIll(this, "com.goat.app.ACTION_SVC_LOGOUT_KEY");
        }
        this.O0O0 = new j1();
        if (this.lIll != null) {
            O0O0();
        }
        Toast.makeText(this, "Đã gỡ key khỏi ứng dụng", 0).show();
    }

    public final void llIIl(final lII lii) {
        if (isFinishing() || isDestroyed() || this.lI0O) {
            return;
        }
        this.lI0O = true;
        String strIlIlI = AbstractC0000a.IlIlI("3.0.12", 86);
        final String strIlIlI2 = AbstractC0000a.IlIlI(lii.f48O0, lii.ll);
        String strOOlI = AbstractC0000a.OOlI(lii.OO);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(ll(20), ll(14), ll(20), ll(10));
        TextView textView = new TextView(this);
        StringBuilder sb = new StringBuilder();
        sb.append("Phiên bản hiện tại: " + strIlIlI);
        sb.append('\n');
        sb.append("Phiên bản mới: " + strIlIlI2);
        if (strOOlI.length() > 0) {
            sb.append(" (" + strOOlI + ")");
        }
        String str = lii.llI;
        if (str.length() > 0) {
            sb.append("\n\nThay đổi:\n");
            sb.append(str);
        }
        sb.append("\n\nApp sẽ tự tải về và cài đè bằng quyền Root (bản quyền và dữ liệu được giữ nguyên).");
        String string = sb.toString();
        AbstractC0000a.O0O(string, "toString(...)");
        textView.setText(string);
        textView.setTextSize(13.5f);
        textView.setTextColor(this.O0O);
        textView.setLineSpacing(ll(2), 1.0f);
        linearLayout.addView(textView);
        final ProgressBar progressBar = new ProgressBar(this, null, R.attr.progressBarStyleHorizontal);
        progressBar.setMax(100);
        progressBar.setProgress(0);
        progressBar.setVisibility(8);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = ll(12);
        progressBar.setLayoutParams(layoutParams);
        linearLayout.addView(progressBar);
        final TextView textView2 = new TextView(this);
        textView2.setTextSize(12.5f);
        textView2.setTextColor(this.OO0);
        textView2.setPadding(0, ll(8), 0, 0);
        textView2.setVisibility(8);
        linearLayout.addView(textView2);
        final Button button = new Button(this);
        button.setText("Cập nhật ngay (" + strIlIlI2 + ")");
        button.setAllCaps(false);
        button.setTextSize(15.0f);
        button.setTypeface(null, 1);
        button.setTextColor(-1);
        button.setBackground(IlO0(this.OO, 12, 0, 0));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, ll(46));
        layoutParams2.topMargin = ll(14);
        button.setLayoutParams(layoutParams2);
        linearLayout.addView(button);
        final TextView textView3 = new TextView(this);
        textView3.setText("Mở link tải bằng trình duyệt");
        textView3.setTextSize(12.5f);
        textView3.setTypeface(null, 1);
        textView3.setTextColor(this.IlI);
        textView3.setGravity(17);
        textView3.setBackground(IlO0(this.lIl, 10, this.IIl, 1));
        textView3.setPadding(ll(12), ll(9), ll(12), ll(9));
        textView3.setVisibility(8);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = ll(8);
        textView3.setLayoutParams(layoutParams3);
        linearLayout.addView(textView3);
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final AtomicReference atomicReference = new AtomicReference(null);
        final C0029o0 c0029o0 = new C0029o0();
        final C0029o0 c0029o1 = new C0029o0();
        final AlertDialog alertDialogCreate = new AlertDialog.Builder(this).setTitle("Cập nhật GOAT " + strIlIlI2).setView(linearLayout).setNegativeButton("Để sau", (DialogInterface.OnClickListener) null).create();
        AbstractC0000a.Ill(alertDialogCreate);
        this.OOlIl.add(alertDialogCreate);
        textView3.setOnClickListener(new ViewOnClickListenerC0043w(lii, this));
        alertDialogCreate.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: O0.F
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                int i = MainActivity.IlIlIlI;
                AtomicBoolean atomicBoolean2 = atomicBoolean;
                AbstractC0000a.OO0(atomicBoolean2, "$cancelled");
                MainActivity mainActivity = this;
                AbstractC0000a.OO0(mainActivity, "this$0");
                AtomicReference atomicReference2 = atomicReference;
                AbstractC0000a.OO0(atomicReference2, "$activeBridgeSocket");
                atomicBoolean2.set(true);
                Socket socket = (Socket) atomicReference2.getAndSet(null);
                if (socket != null) {
                    Thread thread = new Thread(new RunnableC0012g(1, socket));
                    thread.setDaemon(true);
                    thread.start();
                }
                mainActivity.lI0O = false;
                mainActivity.OOlIl.remove(alertDialogCreate);
            }
        });
        button.setOnClickListener(new View.OnClickListener() { // from class: O0.G
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i = MainActivity.IlIlIlI;
                final C0029o0 c0029o2 = c0029o0;
                AbstractC0000a.OO0(c0029o2, "$inProgress");
                final MainActivity mainActivity = this;
                AbstractC0000a.OO0(mainActivity, "this$0");
                final C0029o0 c0029o3 = c0029o1;
                AbstractC0000a.OO0(c0029o3, "$installing");
                final AtomicBoolean atomicBoolean2 = atomicBoolean;
                AbstractC0000a.OO0(atomicBoolean2, "$cancelled");
                final Button button2 = button;
                AbstractC0000a.OO0(button2, "$btnUpdate");
                final TextView textView4 = textView3;
                AbstractC0000a.OO0(textView4, "$btnBrowser");
                final ProgressBar progressBar2 = progressBar;
                AbstractC0000a.OO0(progressBar2, "$progressBar");
                final TextView textView5 = textView2;
                AbstractC0000a.OO0(textView5, "$tvProgress");
                final lII lii2 = lii;
                AbstractC0000a.OO0(lii2, "$info");
                final AtomicReference atomicReference2 = atomicReference;
                AbstractC0000a.OO0(atomicReference2, "$activeBridgeSocket");
                final String str2 = strIlIlI2;
                AbstractC0000a.OO0(str2, "$newVer");
                if (c0029o2.Il || !mainActivity.IlIlIl.compareAndSet(false, true)) {
                    return;
                }
                c0029o2.Il = true;
                c0029o3.Il = false;
                atomicBoolean2.set(false);
                button2.setEnabled(false);
                button2.setText("Đang tải...");
                textView4.setVisibility(8);
                progressBar2.setVisibility(0);
                progressBar2.setIndeterminate(false);
                progressBar2.setProgress(0);
                textView5.setVisibility(0);
                textView5.setTextColor(mainActivity.OO0);
                textView5.setText("Đang kết nối máy chủ tải bản cập nhật...");
                final AlertDialog alertDialog = alertDialogCreate;
                Button button3 = alertDialog.getButton(-2);
                if (button3 != null) {
                    button3.setText("Hủy");
                }
                mainActivity.llII.execute(new Runnable() { // from class: O0.O
                    /* JADX WARN: Code duplicated, block: B:35:0x00cd  */
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        boolean z;
                        AtomicBoolean atomicBoolean3;
                        boolean z2;
                        boolean z3;
                        boolean z4;
                        AtomicBoolean atomicBoolean4;
                        AtomicBoolean atomicBoolean5;
                        final AlertDialog alertDialog2 = alertDialog;
                        int i2 = MainActivity.IlIlIlI;
                        final MainActivity mainActivity2 = mainActivity;
                        AbstractC0000a.OO0(mainActivity2, "this$0");
                        AtomicBoolean atomicBoolean6 = mainActivity2.IlIlIl;
                        lII lii3 = lii2;
                        AbstractC0000a.OO0(lii3, "$info");
                        AtomicBoolean atomicBoolean7 = atomicBoolean2;
                        AbstractC0000a.OO0(atomicBoolean7, "$cancelled");
                        AbstractC0000a.OO0(atomicReference2, "$activeBridgeSocket");
                        final ProgressBar progressBar3 = progressBar2;
                        AbstractC0000a.OO0(progressBar3, "$progressBar");
                        final TextView textView6 = textView5;
                        AbstractC0000a.OO0(textView6, "$tvProgress");
                        final C0029o0 c0029o4 = c0029o2;
                        AbstractC0000a.OO0(c0029o4, "$inProgress");
                        C0029o0 c0029o5 = c0029o3;
                        AbstractC0000a.OO0(c0029o5, "$installing");
                        final Button button4 = button2;
                        AbstractC0000a.OO0(button4, "$btnUpdate");
                        final String str3 = str2;
                        AbstractC0000a.OO0(str3, "$newVer");
                        TextView textView7 = textView4;
                        AbstractC0000a.OO0(textView7, "$btnBrowser");
                        try {
                            AbstractC0000a abstractC0000aLlO0 = AbstractC0000a.llO0(mainActivity2, lii3, new llIlIlI(atomicBoolean7, mainActivity2, 5), new X(mainActivity2, alertDialog2, progressBar3, textView6));
                            boolean z5 = abstractC0000aLlO0 instanceof llO0Il;
                            Handler handler = mainActivity2.IlII;
                            if (!z5) {
                                try {
                                    if (abstractC0000aLlO0 instanceof O0IlIl) {
                                        try {
                                            z3 = false;
                                            try {
                                                handler.post(new RunnableC0047y(c0029o4, mainActivity2, alertDialog2, button4, progressBar3, textView6, abstractC0000aLlO0, textView7));
                                                atomicBoolean6.set(false);
                                                return;
                                            } catch (Throwable th) {
                                                th = th;
                                                atomicBoolean3 = atomicBoolean6;
                                                z = z3;
                                                atomicBoolean3.set(z);
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            z3 = false;
                                        }
                                    } else {
                                        try {
                                            if (abstractC0000aLlO0 instanceof OOlIlI) {
                                                try {
                                                    if (atomicBoolean7.get()) {
                                                        atomicBoolean5 = atomicBoolean6;
                                                        handler.post(new RunnableC0012g(2, c0029o4));
                                                        atomicBoolean4 = atomicBoolean5;
                                                        z4 = false;
                                                    } else {
                                                        try {
                                                            if (mainActivity2.isFinishing() || mainActivity2.isDestroyed()) {
                                                                atomicBoolean5 = atomicBoolean6;
                                                                handler.post(new RunnableC0012g(2, c0029o4));
                                                                atomicBoolean4 = atomicBoolean5;
                                                                z4 = false;
                                                            } else {
                                                                atomicBoolean5 = atomicBoolean6;
                                                                handler.post(new M(mainActivity2, alertDialog2, c0029o5, progressBar3, button4, textView6));
                                                                handler.post(new L(c0029o4, c0029o5, mainActivity2, alertDialog2, AbstractC0000a.IIllI(mainActivity2, ((OOlIlI) abstractC0000aLlO0).O0O0, new C0014h(mainActivity2, alertDialog2, textView6, 1)), textView6, progressBar3, button4, textView7));
                                                                atomicBoolean4 = atomicBoolean5;
                                                                z4 = false;
                                                            }
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            atomicBoolean5 = atomicBoolean6;
                                                            atomicBoolean3 = atomicBoolean5;
                                                            z = false;
                                                            atomicBoolean3.set(z);
                                                            throw th;
                                                        }
                                                    }
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                }
                                            } else {
                                                z4 = false;
                                                atomicBoolean4 = atomicBoolean6;
                                            }
                                            atomicBoolean4.set(z4);
                                            return;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            z = false;
                                            atomicBoolean3 = atomicBoolean6;
                                        }
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    z = false;
                                }
                                atomicBoolean3.set(z);
                                throw th;
                            }
                            try {
                                z2 = false;
                                try {
                                    handler.post(new Runnable() { // from class: O0.P
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            int i3 = MainActivity.IlIlIlI;
                                            C0029o0 c0029o6 = c0029o4;
                                            AbstractC0000a.OO0(c0029o6, "$inProgress");
                                            MainActivity mainActivity3 = mainActivity2;
                                            AbstractC0000a.OO0(mainActivity3, "this$0");
                                            Button button5 = button4;
                                            AbstractC0000a.OO0(button5, "$btnUpdate");
                                            String str4 = str3;
                                            AbstractC0000a.OO0(str4, "$newVer");
                                            ProgressBar progressBar4 = progressBar3;
                                            AbstractC0000a.OO0(progressBar4, "$progressBar");
                                            TextView textView8 = textView6;
                                            AbstractC0000a.OO0(textView8, "$tvProgress");
                                            c0029o6.Il = false;
                                            if (mainActivity3.isFinishing() || mainActivity3.isDestroyed()) {
                                                return;
                                            }
                                            AlertDialog alertDialog3 = alertDialog2;
                                            if (alertDialog3.isShowing()) {
                                                button5.setEnabled(true);
                                                button5.setText("Cập nhật ngay (" + str4 + ")");
                                                progressBar4.setVisibility(8);
                                                textView8.setText("Đã hủy tải xuống.");
                                                textView8.setTextColor(mainActivity3.OO0);
                                                Button button6 = alertDialog3.getButton(-2);
                                                if (button6 == null) {
                                                    return;
                                                }
                                                button6.setText("Để sau");
                                            }
                                        }
                                    });
                                    atomicBoolean6.set(false);
                                    return;
                                } catch (Throwable th7) {
                                    th = th7;
                                    z = z2;
                                    atomicBoolean3 = atomicBoolean6;
                                    atomicBoolean3.set(z);
                                    throw th;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                z2 = false;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            z = false;
                        }
                        atomicBoolean3 = atomicBoolean6;
                        atomicBoolean3.set(z);
                        throw th;
                    }
                });
            }
        });
        alertDialogCreate.show();
        Button button2 = alertDialogCreate.getButton(-2);
        if (button2 != null) {
            button2.setOnClickListener(new View.OnClickListener() { // from class: O0.H
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i = MainActivity.IlIlIlI;
                    C0029o0 c0029o2 = c0029o1;
                    AbstractC0000a.OO0(c0029o2, "$installing");
                    C0029o0 c0029o3 = c0029o0;
                    AbstractC0000a.OO0(c0029o3, "$inProgress");
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    AbstractC0000a.OO0(atomicBoolean2, "$cancelled");
                    MainActivity mainActivity = this;
                    AbstractC0000a.OO0(mainActivity, "this$0");
                    lII lii2 = lii;
                    AbstractC0000a.OO0(lii2, "$info");
                    AtomicReference atomicReference2 = atomicReference;
                    AbstractC0000a.OO0(atomicReference2, "$activeBridgeSocket");
                    if (c0029o2.Il) {
                        return;
                    }
                    if (!c0029o3.Il) {
                        mainActivity.getSharedPreferences("goat_updater", 0).edit().putInt("dismissed_version_code", lii2.ll).putLong("dismissed_at_ms", System.currentTimeMillis()).apply();
                        alertDialogCreate.dismiss();
                        return;
                    }
                    atomicBoolean2.set(true);
                    Socket socket = (Socket) atomicReference2.getAndSet(null);
                    if (socket == null) {
                        return;
                    }
                    Thread thread = new Thread(new RunnableC0012g(1, socket));
                    thread.setDaemon(true);
                    thread.start();
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:39:0x014e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0168  */
    /* JADX WARN: Code duplicated, block: B:48:0x017b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0180  */
    /* JADX WARN: Code duplicated, block: B:52:0x018a  */
    /* JADX WARN: Code duplicated, block: B:54:0x019a  */
    /* JADX WARN: Code duplicated, block: B:58:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:67:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:69:0x0203  */
    /* JADX WARN: Code duplicated, block: B:70:0x0207  */
    /* JADX WARN: Code duplicated, block: B:72:0x0211  */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:50:0x0180, please report this as an issue */
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) throws NoSuchAlgorithmException {
        boolean z;
        boolean z2;
        SharedPreferences sharedPreferences;
        int i;
        File file;
        String strIlIlI;
        String strConcat;
        Intent intent;
        String string;
        super.onCreate(bundle);
        OOlIO0l oOlIO0lLII = llI.lII(this);
        boolean z3 = true;
        if (oOlIO0lLII != null) {
            C0016i c0016i = C0016i.Il;
            C0016i.lIlIl(this, "security", oOlIO0lLII.Il, oOlIO0lLII.lI, null, 0, null, null, null, null, 4064);
            Toast.makeText(this, oOlIO0lLII.lI, 1).show();
            finishAffinity();
            return;
        }
        C0016i c0016i2 = C0016i.Il;
        C0016i.IIll(this, "ui");
        C0016i.O0(this, "ui");
        C0050z0 c0050z0 = C0050z0.Il;
        C0050z0.O0(this);
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setBackgroundColor(this.Il);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.lIll = frameLayout;
        setContentView(frameLayout);
        File file2 = new File(getFilesDir(), "legacy_migration.json");
        if (file2.isFile()) {
            try {
                try {
                    Charset charset = llO0.Il;
                    JSONObject jSONObject = new JSONObject(O0O0OO.lIlIO0(file2, charset));
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("license");
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString = jSONObjectOptJSONObject.optString("device_id", "");
                        AbstractC0000a.O0O(strOptString, "optString(...)");
                        String strOptString2 = jSONObjectOptJSONObject.optString("hw_fp", "");
                        AbstractC0000a.O0O(strOptString2, "optString(...)");
                        String strOptString3 = jSONObjectOptJSONObject.optString("license_key", "");
                        AbstractC0000a.O0O(strOptString3, "optString(...)");
                        String strOptString4 = jSONObjectOptJSONObject.optString("expires_at", "");
                        AbstractC0000a.O0O(strOptString4, "optString(...)");
                        if (C0016i.lIlI(this, strOptString, strOptString2, strOptString3, strOptString4, jSONObjectOptJSONObject.optInt("months", 0), jSONObjectOptJSONObject.optInt("remaining_days", 0), jSONObjectOptJSONObject.optBoolean("manual_logout", false))) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    try {
                        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("state");
                        File file3 = new File(getFilesDir(), "goat_state_v2.json");
                        if (jSONObjectOptJSONObject2 != null && !file3.isFile()) {
                            jSONObjectOptJSONObject2.put("running", false);
                            jSONObjectOptJSONObject2.put("paused", false);
                            jSONObjectOptJSONObject2.put("busy", false);
                            jSONObjectOptJSONObject2.put("status", "Sẵn sàng");
                            String string2 = jSONObjectOptJSONObject2.toString();
                            AbstractC0000a.O0O(string2, "toString(...)");
                            O0O0OO.llIIO0(file3, string2, charset);
                            z = true;
                        }
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                    z = false;
                }
                try {
                    file2.delete();
                } catch (Exception unused3) {
                }
            } catch (Throwable th) {
                try {
                    file2.delete();
                } catch (Exception unused4) {
                }
                throw th;
            }
        } else {
            z = false;
        }
        this.OO0O = lI0O.lI(this);
        C0016i c0016i3 = C0016i.Il;
        this.O0O0 = C0016i.O0O(this);
        O0O0();
        IlI(getIntent());
        Intent intent2 = getIntent();
        if (intent2 == null || !intent2.getBooleanExtra("license_expired", false)) {
            if (!II()) {
                z2 = false;
            }
            if (!z2) {
                intent = getIntent();
                if (intent == null && intent.getBooleanExtra("session_notice", false)) {
                    intent.removeExtra("session_notice");
                    lIl(intent.getStringExtra("license_reason"));
                } else {
                    string = X0.llO0IlI(this.OO0O.llI).toString();
                    if (string.length() != 0) {
                        lIl(string);
                    }
                }
            }
            if (z) {
                sharedPreferences = getSharedPreferences("goat_updater", 0);
                i = sharedPreferences.getInt("last_version_code", 0);
                if (i != 86) {
                    sharedPreferences.edit().putInt("last_version_code", 86).remove("dismissed_version_code").remove("dismissed_at_ms").apply();
                    AbstractC0000a.lIlI(this);
                    if (i <= 0 && 86 > i) {
                        strIlIlI = AbstractC0000a.IlIlI("3.0.12", 86);
                    }
                    strConcat = strIlIlI != null ? "Đã cập nhật thành công lên phiên bản ".concat(strIlIlI) : "Đã chuyển bản quyền & dữ liệu sang GOAT mới thành công!";
                    if (z2) {
                    }
                    if (!f1.lIlIO0(C0016i.lII(this))) {
                        lI0OI(true);
                    } else {
                        if (C0016i.O0Il(this).optBoolean("manual_logout", false)) {
                        }
                        this.llII.execute(new r(this, z3));
                    }
                }
                int i2 = ApkFileProvider.Il;
                file = new File(new File(getCacheDir(), "updates"), "goat.apk");
                if (file.isFile() && System.currentTimeMillis() - file.lastModified() > 600000) {
                    AbstractC0000a.lIlI(this);
                }
                strIlIlI = null;
                if (strIlIlI != null) {
                }
                if (z2) {
                    if (!f1.lIlIO0(C0016i.lII(this))) {
                        lI0OI(true);
                    } else if (C0016i.O0Il(this).optBoolean("manual_logout", false)) {
                        this.llII.execute(new r(this, z3));
                    }
                }
            }
            Toast.makeText(this, strConcat, 1).show();
            if (z2) {
                if (!f1.lIlIO0(C0016i.lII(this))) {
                    lI0OI(true);
                } else if (C0016i.O0Il(this).optBoolean("manual_logout", false)) {
                    this.llII.execute(new r(this, z3));
                }
            }
        }
        intent2.removeExtra("license_expired");
        OO(intent2.getStringExtra("license_reason"), true);
        z2 = true;
        if (!z2) {
            intent = getIntent();
            if (intent == null) {
                string = X0.llO0IlI(this.OO0O.llI).toString();
                if (string.length() != 0) {
                    lIl(string);
                }
            } else {
                string = X0.llO0IlI(this.OO0O.llI).toString();
                if (string.length() != 0) {
                    lIl(string);
                }
            }
        }
        if (z) {
            sharedPreferences = getSharedPreferences("goat_updater", 0);
            i = sharedPreferences.getInt("last_version_code", 0);
            if (i != 86) {
                sharedPreferences.edit().putInt("last_version_code", 86).remove("dismissed_version_code").remove("dismissed_at_ms").apply();
                AbstractC0000a.lIlI(this);
                if (i <= 0) {
                }
                if (strIlIlI != null) {
                }
                if (z2) {
                    if (!f1.lIlIO0(C0016i.lII(this))) {
                        lI0OI(true);
                    } else if (C0016i.O0Il(this).optBoolean("manual_logout", false)) {
                        this.llII.execute(new r(this, z3));
                    }
                }
            }
            int i3 = ApkFileProvider.Il;
            file = new File(new File(getCacheDir(), "updates"), "goat.apk");
            if (file.isFile()) {
                AbstractC0000a.lIlI(this);
            }
            strIlIlI = null;
            if (strIlIlI != null) {
            }
            if (z2) {
                if (!f1.lIlIO0(C0016i.lII(this))) {
                    lI0OI(true);
                } else if (C0016i.O0Il(this).optBoolean("manual_logout", false)) {
                    this.llII.execute(new r(this, z3));
                }
            }
        }
        Toast.makeText(this, strConcat, 1).show();
        if (z2) {
            if (!f1.lIlIO0(C0016i.lII(this))) {
                lI0OI(true);
            } else if (C0016i.O0Il(this).optBoolean("manual_logout", false)) {
                this.llII.execute(new r(this, z3));
            }
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        this.lIlIl++;
        this.llO0I = false;
        this.IlII.removeCallbacksAndMessages(null);
        ArrayList arrayList = this.OOlIl;
        for (Dialog dialog : O0Il.OO0O0O(arrayList)) {
            try {
                if (dialog.isShowing()) {
                    dialog.dismiss();
                }
            } catch (Exception unused) {
            }
        }
        arrayList.clear();
        this.llII.shutdownNow();
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent != null) {
            setIntent(intent);
            IlI(intent);
            if (intent.getBooleanExtra("license_expired", false)) {
                intent.removeExtra("license_expired");
                OO(intent.getStringExtra("license_reason"), true);
            } else if (intent.getBooleanExtra("session_notice", false)) {
                intent.removeExtra("session_notice");
                lIl(intent.getStringExtra("license_reason"));
            }
        }
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        if (isFinishing() || this.lIll == null) {
            return;
        }
        this.IIO0 = true;
        boolean z = false;
        if (this.O0O0.Il) {
            IlIlIl.Il.IIl(this, System.currentTimeMillis(), false);
        }
        IIO0 iio0LI = lI0O.lI(this);
        this.OO0O = iio0LI;
        if (iio0LI.Il && this.IlIlI && llI()) {
            this.lIlIl++;
            this.IlIlI = false;
        }
        IIO0 iio0 = this.OO0O;
        if ((iio0.Il || iio0.II) && !this.IlIlI && !llI()) {
            this.OO0O = lI0O.O0(this, true, O0O.IIll);
        }
        if (!II()) {
            IlII();
            OO0OO();
            String string = X0.llO0IlI(this.OO0O.llI).toString();
            if (string.length() != 0) {
                lIl(string);
            }
        }
        if (this.O0O0.Il) {
            C0016i c0016i = C0016i.Il;
            String strOptString = C0016i.O0Il(this).optString("expires_at", "");
            AbstractC0000a.Ill(strOptString);
            Long lIlO0 = C0016i.IlO0(strOptString);
            if (lIlO0 != null) {
                if (System.currentTimeMillis() >= lIlO0.longValue()) {
                    z = true;
                }
            }
            lI0OI(z);
            if (!this.llIIl) {
                O0O0O(this);
            }
        }
        if (this.OOlI) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.goat.app.ACTION_STATE_UPDATED");
        intentFilter.addAction("com.goat.app.ACTION_LICENSE_EXPIRED");
        intentFilter.addAction("com.goat.app.ACTION_SESSION_NOTICE");
        int i = Build.VERSION.SDK_INT;
        llO0IlI llo0ili = this.OOlIll;
        if (i >= 33) {
            registerReceiver(llo0ili, intentFilter, 4);
        } else {
            registerReceiver(llo0ili, intentFilter);
        }
        this.OOlI = true;
    }

    @Override // android.app.Activity
    public final void onStop() {
        this.IIO0 = false;
        this.IlII.removeCallbacks(this.O0IlI);
        boolean z = this.llO0I;
        this.llO0I = false;
        if (this.OOlI) {
            try {
                unregisterReceiver(this.OOlIll);
            } catch (Exception unused) {
            }
            this.OOlI = false;
        }
        if (z && !isFinishing() && !isDestroyed()) {
            finish();
        }
        super.onStop();
    }
}
