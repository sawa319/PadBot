package O0;

import com.goat.app.MainActivity;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class U extends AbstractC0004c implements lI0OIl {
    public final /* synthetic */ int Il;
    public final /* synthetic */ MainActivity lI;

    public /* synthetic */ U(MainActivity mainActivity, int i) {
        this.Il = i;
        this.lI = mainActivity;
    }

    @Override // O0.lI0OIl
    public final Object Il() {
        switch (this.Il) {
            case 0:
                MainActivity.Il(this.lI, -1);
                break;
            default:
                MainActivity.Il(this.lI, 1);
                break;
        }
        return lI0O.II;
    }
}
