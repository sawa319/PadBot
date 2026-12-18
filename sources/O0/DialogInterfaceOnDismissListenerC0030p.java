package O0;

import android.content.DialogInterface;
import com.goat.app.MainActivity;

/* JADX INFO: renamed from: O0.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final /* synthetic */ class DialogInterfaceOnDismissListenerC0030p implements DialogInterface.OnDismissListener {
    public final /* synthetic */ int Il;
    public final /* synthetic */ MainActivity lI;

    public /* synthetic */ DialogInterfaceOnDismissListenerC0030p(MainActivity mainActivity, int i) {
        this.Il = i;
        this.lI = mainActivity;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        MainActivity mainActivity = this.lI;
        switch (this.Il) {
            case 0:
                int i = MainActivity.IlIlIlI;
                AbstractC0000a.OO0(mainActivity, "this$0");
                mainActivity.IlO0l = false;
                break;
            case 1:
                int i2 = MainActivity.IlIlIlI;
                AbstractC0000a.OO0(mainActivity, "this$0");
                mainActivity.IIllI = false;
                break;
            case 2:
                int i3 = MainActivity.IlIlIlI;
                AbstractC0000a.OO0(mainActivity, "this$0");
                mainActivity.IIllI = false;
                break;
            default:
                int i4 = MainActivity.IlIlIlI;
                AbstractC0000a.OO0(mainActivity, "this$0");
                mainActivity.lI0OI = false;
                break;
        }
    }
}
