package O0;

import android.content.DialogInterface;
import com.goat.app.MainActivity;

/* JADX INFO: renamed from: O0.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final /* synthetic */ class DialogInterfaceOnClickListenerC0035s implements DialogInterface.OnClickListener {
    public final /* synthetic */ int Il;
    public final /* synthetic */ MainActivity lI;

    public /* synthetic */ DialogInterfaceOnClickListenerC0035s(MainActivity mainActivity, int i) {
        this.Il = i;
        this.lI = mainActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = 0;
        MainActivity mainActivity = this.lI;
        switch (this.Il) {
            case 0:
                int i3 = MainActivity.IlIlIlI;
                AbstractC0000a.OO0(mainActivity, "this$0");
                mainActivity.IIllI = false;
                mainActivity.O0OO();
                break;
            case 1:
                int i4 = MainActivity.IlIlIlI;
                AbstractC0000a.OO0(mainActivity, "this$0");
                mainActivity.IIllI = false;
                break;
            case 2:
                int i5 = MainActivity.IlIlIlI;
                AbstractC0000a.OO0(mainActivity, "this$0");
                mainActivity.IIllI = false;
                mainActivity.O0OO();
                break;
            case 3:
                int i6 = MainActivity.IlIlIlI;
                AbstractC0000a.OO0(mainActivity, "this$0");
                mainActivity.IIllI = false;
                break;
            case 4:
                int i7 = MainActivity.IlIlIlI;
                AbstractC0000a.OO0(mainActivity, "this$0");
                boolean z = true;
                mainActivity.OO0O = lI0O.O0(mainActivity, true, O0O.OO0);
                mainActivity.IlII();
                if (mainActivity.O0O0.Il && !f1.lIlIO0(C0016i.lII(mainActivity))) {
                    C0016i.llIIl(new C0001a0(mainActivity, z, i2), mainActivity, true);
                }
                break;
            case 5:
                int i8 = MainActivity.IlIlIlI;
                AbstractC0000a.OO0(mainActivity, "this$0");
                mainActivity.lI();
                break;
            case 6:
                int i9 = MainActivity.IlIlIlI;
                AbstractC0000a.OO0(mainActivity, "this$0");
                mainActivity.O0();
                break;
            default:
                int i10 = MainActivity.IlIlIlI;
                AbstractC0000a.OO0(mainActivity, "this$0");
                mainActivity.llII();
                break;
        }
    }
}
