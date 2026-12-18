package O0;

import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import com.goat.app.GoatForegroundService;
import com.goat.app.MainActivity;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: renamed from: O0.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final /* synthetic */ class ViewOnClickListenerC0026n implements View.OnClickListener {
    public final /* synthetic */ int Il;
    public final /* synthetic */ Object lI;

    public /* synthetic */ ViewOnClickListenerC0026n(int i, Object obj) {
        this.Il = i;
        this.lI = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws NoSuchAlgorithmException {
        EditText editText;
        Editable text;
        String string;
        String string2;
        String string3;
        IlO0l ilO0lIIl;
        int i = 4;
        String string4 = null;
        string4 = null;
        string4 = null;
        int i2 = 1;
        Object obj = this.lI;
        switch (this.Il) {
            case 0:
                int i3 = MainActivity.IlIlIlI;
                MainActivity mainActivity = (MainActivity) obj;
                AbstractC0000a.OO0(mainActivity, "this$0");
                mainActivity.IIO0();
                break;
            case 1:
                int i4 = MainActivity.IlIlIlI;
                MainActivity mainActivity2 = (MainActivity) obj;
                AbstractC0000a.OO0(mainActivity2, "this$0");
                mainActivity2.IIl(mainActivity2.OOlIO0);
                EditText editText2 = mainActivity2.OOlIO0;
                if (editText2 != null) {
                    editText2.setText("");
                }
                IIO0 iio0O0 = lI0O.O0(mainActivity2, true, O0O.O0O);
                mainActivity2.OO0O = iio0O0;
                if (iio0O0.Il) {
                    int i5 = GoatForegroundService.lI0O;
                    AbstractC0000a.IlIIlI(mainActivity2, "");
                }
                mainActivity2.IlII();
                Toast.makeText(mainActivity2, "Đã tắt tự tìm & mua cầu thủ", 0).show();
                break;
            case 2:
                int i6 = MainActivity.IlIlIlI;
                MainActivity mainActivity3 = (MainActivity) obj;
                AbstractC0000a.OO0(mainActivity3, "this$0");
                new AlertDialog.Builder(mainActivity3).setTitle("Đồng bộ & đặt lại bộ đếm?").setMessage("Đặt lại bộ đếm Ví RAM cục bộ và tải lại kết quả trận đấu hôm nay chính xác từ máy chủ.").setPositiveButton("Đồng bộ lại", new DialogInterfaceOnClickListenerC0035s(mainActivity3, 4)).setNegativeButton("Hủy", (DialogInterface.OnClickListener) null).show();
                break;
            case 3:
                int i7 = MainActivity.IlIlIlI;
                MainActivity mainActivity4 = (MainActivity) obj;
                AbstractC0000a.OO0(mainActivity4, "this$0");
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (jElapsedRealtime - mainActivity4.IIlO0 >= 350) {
                    mainActivity4.IIlO0 = jElapsedRealtime;
                    if (!mainActivity4.IlIlI) {
                        IIO0 iio0 = mainActivity4.OO0O;
                        if (!iio0.II) {
                            if (!iio0.Il) {
                                View currentFocus = mainActivity4.getCurrentFocus();
                                EditText editText3 = mainActivity4.llIlIl;
                                if (editText3 != null) {
                                    editText3.clearFocus();
                                }
                                EditText editText4 = mainActivity4.O0O0Il;
                                if (editText4 != null) {
                                    editText4.clearFocus();
                                }
                                EditText editText5 = mainActivity4.OOlIO0;
                                if (editText5 != null) {
                                    editText5.clearFocus();
                                }
                                mainActivity4.IIl(currentFocus);
                                EditText editText6 = mainActivity4.OOlIO0;
                                if (editText6 != null) {
                                    Editable text2 = editText6.getText();
                                    String string5 = text2 != null ? text2.toString() : null;
                                    if (string5 == null) {
                                        string5 = "";
                                    }
                                    String strLIlI = MainActivity.lIlI(string5);
                                    if ((X0.llO0IlI(string5).toString().length() == 0 || strLIlI.length() > 0) && !strLIlI.equals(X0.llO0IlI(mainActivity4.OO0O.Ill.IlI).toString())) {
                                        mainActivity4.OO0O = lI0O.O0(mainActivity4, true, new O0O0(strLIlI, 3));
                                    }
                                }
                                IlO0l ilO0lII = mainActivity4.OO0O.Ill.OO.II();
                                if (ilO0lII.Il && (editText = mainActivity4.llIlIl) != null && mainActivity4.O0O0Il != null) {
                                    Editable text3 = editText.getText();
                                    Integer numOO0OlI = (text3 == null || (string2 = text3.toString()) == null || (string3 = X0.llO0IlI(string2).toString()) == null) ? null : e1.OO0OlI(string3);
                                    EditText editText7 = mainActivity4.O0O0Il;
                                    if (editText7 != null && (text = editText7.getText()) != null && (string = text.toString()) != null) {
                                        string4 = X0.llO0IlI(string).toString();
                                    }
                                    String str = string4 != null ? string4 : "";
                                    Integer numOO0OlI2 = str.length() == 0 ? 0 : e1.OO0OlI(str);
                                    if (numOO0OlI != null && new O0IlO0I(0, 23, 1).Il(numOO0OlI.intValue()) && numOO0OlI2 != null && new O0IlO0I(0, 59, 1).Il(numOO0OlI2.intValue()) && (numOO0OlI.intValue() != ilO0lII.lI || numOO0OlI2.intValue() != ilO0lII.II)) {
                                        lI0O.O0(mainActivity4, false, new llIlIlI(numOO0OlI, numOO0OlI2, i));
                                        IlIlIl.Il.IIl(mainActivity4, System.currentTimeMillis(), true);
                                        mainActivity4.OO0O = lI0O.lI(mainActivity4);
                                    }
                                }
                                mainActivity4.O0OO();
                            } else {
                                boolean z = !iio0.lI;
                                mainActivity4.OO0O = IIO0.Il(iio0, false, z, false, 0, 0, 0, 0, z ? "Đã tạm dừng" : "Đang tiếp tục...", null, null, null, null, null, 8061);
                                mainActivity4.IlII();
                                int i8 = GoatForegroundService.lI0O;
                                AbstractC0000a.llIIll(mainActivity4, z ? "com.goat.app.ACTION_PAUSE" : "com.goat.app.ACTION_RESUME");
                            }
                            break;
                        }
                    }
                }
                break;
            case 4:
                int i9 = MainActivity.IlIlIlI;
                MainActivity mainActivity5 = (MainActivity) obj;
                AbstractC0000a.OO0(mainActivity5, "this$0");
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                if (jElapsedRealtime2 - mainActivity5.IIlO0 >= 350) {
                    mainActivity5.IIlO0 = jElapsedRealtime2;
                    if (!mainActivity5.IlIlI) {
                        mainActivity5.OO0O = IIO0.Il(mainActivity5.OO0O, false, false, false, 0, 0, 0, 0, "Đã dừng", null, null, null, null, null, 8056);
                        mainActivity5.IlII();
                        int i10 = GoatForegroundService.lI0O;
                        AbstractC0000a.llIIll(mainActivity5, "com.goat.app.ACTION_STOP");
                        break;
                    }
                }
                break;
            case 5:
                int i11 = MainActivity.IlIlIlI;
                MainActivity mainActivity6 = (MainActivity) obj;
                AbstractC0000a.OO0(mainActivity6, "this$0");
                String strOO0 = mainActivity6.O0O0.f44O0;
                if (f1.lIlIO0(strOO0)) {
                    C0016i c0016i = C0016i.Il;
                    strOO0 = C0016i.OO0(mainActivity6.O0O0.ll);
                }
                if (!f1.lIlIO0(strOO0)) {
                    Object systemService = mainActivity6.getSystemService("clipboard");
                    ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
                    if (clipboardManager != null) {
                        clipboardManager.setPrimaryClip(ClipData.newPlainText("GOAT Support ID", strOO0));
                    }
                    Toast.makeText(mainActivity6, "Đã copy mã hỗ trợ ".concat(strOO0), 0).show();
                }
                break;
            case 6:
                int i12 = MainActivity.IlIlIlI;
                MainActivity mainActivity7 = (MainActivity) obj;
                AbstractC0000a.OO0(mainActivity7, "this$0");
                mainActivity7.llII.execute(new RunnableC0037t(mainActivity7, i2));
                break;
            case 7:
                int i13 = MainActivity.IlIlIlI;
                MainActivity mainActivity8 = (MainActivity) obj;
                AbstractC0000a.OO0(mainActivity8, "this$0");
                mainActivity8.lI();
                break;
            case 8:
                int i14 = MainActivity.IlIlIlI;
                MainActivity mainActivity9 = (MainActivity) obj;
                AbstractC0000a.OO0(mainActivity9, "this$0");
                boolean z2 = mainActivity9.OO0O.Ill.OO.II().Il;
                boolean z3 = !z2;
                if (z3) {
                    mainActivity9.OO0O();
                }
                lI0O.O0(mainActivity9, z2, new C0003b0(z3, 0));
                if (z3) {
                    ilO0lIIl = IlIlIl.Il.IIl(mainActivity9, System.currentTimeMillis(), true);
                } else {
                    IlIlIl ilIlIl = IlIlIl.Il;
                    IlIlIl.ll(mainActivity9);
                    ilO0lIIl = lI0O.lI(mainActivity9).Ill.OO;
                }
                mainActivity9.OO0O = lI0O.lI(mainActivity9);
                mainActivity9.IlII();
                (z3 ? Toast.makeText(mainActivity9, "Đã bật lặp lại hàng ngày: " + IlIlIl.OO(ilO0lIIl.ll) + " (" + mainActivity9.OO0O.Ill.lI + " trận)", 1) : Toast.makeText(mainActivity9, "Đã tắt lặp lại hàng ngày", 0)).show();
                break;
            case 9:
                int i15 = MainActivity.IlIlIlI;
                MainActivity mainActivity10 = (MainActivity) obj;
                AbstractC0000a.OO0(mainActivity10, "this$0");
                mainActivity10.lI0O();
                break;
            case 10:
                int i16 = MainActivity.IlIlIlI;
                MainActivity mainActivity11 = (MainActivity) obj;
                AbstractC0000a.OO0(mainActivity11, "this$0");
                if (Build.VERSION.SDK_INT >= 31) {
                    try {
                        mainActivity11.startActivity(new Intent("android.settings.REQUEST_SCHEDULE_EXACT_ALARM", Uri.parse("package:" + mainActivity11.getPackageName())));
                    } catch (Exception unused) {
                        Toast.makeText(mainActivity11, "Mở Cài đặt > Ứng dụng > GOAT > Báo thức & lời nhắc", 1).show();
                        return;
                    }
                }
                break;
            case 11:
                int i17 = MainActivity.IlIlIlI;
                MainActivity mainActivity12 = (MainActivity) obj;
                AbstractC0000a.OO0(mainActivity12, "this$0");
                mainActivity12.IIll();
                break;
            case 12:
                int i18 = MainActivity.IlIlIlI;
                MainActivity mainActivity13 = (MainActivity) obj;
                AbstractC0000a.OO0(mainActivity13, "this$0");
                mainActivity13.IIll();
                break;
            case 13:
                int i19 = MainActivity.IlIlIlI;
                MainActivity mainActivity14 = (MainActivity) obj;
                AbstractC0000a.OO0(mainActivity14, "this$0");
                lII lii = mainActivity14.O0OO;
                if (lii != null && lii.lI) {
                    mainActivity14.llIIl(lii);
                    break;
                }
                break;
            case 14:
                int i20 = MainActivity.IlIlIlI;
                MainActivity mainActivity15 = (MainActivity) obj;
                AbstractC0000a.OO0(mainActivity15, "this$0");
                lII lii2 = mainActivity15.O0OO;
                if (lii2 != null && lii2.lI) {
                    mainActivity15.llIIl(lii2);
                    break;
                }
                break;
            case 15:
                int i21 = MainActivity.IlIlIlI;
                MainActivity mainActivity16 = (MainActivity) obj;
                AbstractC0000a.OO0(mainActivity16, "this$0");
                if (mainActivity16.OO0O.Ill.f49O0 && Settings.canDrawOverlays(mainActivity16)) {
                    mainActivity16.OO0O = lI0O.O0(mainActivity16, false, O0O.IlII);
                    mainActivity16.O0Il = false;
                    int i22 = GoatForegroundService.lI0O;
                    AbstractC0000a.llIIll(mainActivity16, "com.goat.app.ACTION_HIDE_BUBBLE");
                } else {
                    mainActivity16.OO0O = lI0O.O0(mainActivity16, false, O0O.lIll);
                    if (mainActivity16.O0()) {
                        mainActivity16.O0Il = true;
                        int i23 = GoatForegroundService.lI0O;
                        lIlI lili = mainActivity16.OO0O.Ill;
                        AbstractC0000a.OO0(lili, "cfg");
                        Intent intentOO = AbstractC0000a.OO(mainActivity16, "com.goat.app.ACTION_SHOW_BUBBLE", lili);
                        try {
                            if (Build.VERSION.SDK_INT >= 26) {
                                mainActivity16.startForegroundService(intentOO);
                            } else {
                                mainActivity16.startService(intentOO);
                            }
                            break;
                        } catch (Exception unused2) {
                        }
                    }
                }
                mainActivity16.IlII();
                break;
            default:
                int i24 = MainActivity.IlIlIlI;
                lI0OIl li0oil = (lI0OIl) obj;
                AbstractC0000a.OO0(li0oil, "$onClick");
                li0oil.Il();
                break;
        }
    }
}
