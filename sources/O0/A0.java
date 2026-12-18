package O0;

import org.json.JSONException;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final /* synthetic */ class A0 implements Runnable {
    public final /* synthetic */ C0036s0 II;
    public final /* synthetic */ int Il;
    public final /* synthetic */ H0 lI;
    public final /* synthetic */ C0034r0 ll;

    public /* synthetic */ A0(H0 h0, C0036s0 c0036s0, C0034r0 c0034r0, int i) {
        this.Il = i;
        this.lI = h0;
        this.II = c0036s0;
        this.ll = c0034r0;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        switch (this.Il) {
            case 0:
                H0 h0 = this.lI;
                C0036s0 c0036s0 = this.II;
                C0034r0 c0034r0 = this.ll;
                AbstractC0000a.OO0(h0, "this$0");
                AbstractC0000a.OO0(c0036s0, "$session");
                AbstractC0000a.OO0(c0034r0, "$reqSeq");
                if (!h0.O00) {
                    long j = ((C0) c0036s0.lI).IlIlI;
                    long j2 = c0034r0.Il;
                    if (j < j2) {
                        ((C0) c0036s0.lI).IlIlI = j2;
                        h0.OO0O(true);
                    }
                    break;
                }
                break;
            default:
                H0 h1 = this.lI;
                AbstractC0000a.OO0(h1, "this$0");
                C0036s0 c0036s1 = this.II;
                AbstractC0000a.OO0(c0036s1, "$oldSession");
                C0034r0 c0034r1 = this.ll;
                AbstractC0000a.OO0(c0034r1, "$stopGen");
                h1.O0OO((C0) c0036s1.lI, c0034r1.Il);
                h1.OO0O(true);
                break;
        }
    }
}
