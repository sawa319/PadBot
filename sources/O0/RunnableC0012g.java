package O0;

import android.content.Context;
import com.goat.app.MainActivity;
import java.net.Socket;

/* JADX INFO: renamed from: O0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final /* synthetic */ class RunnableC0012g implements Runnable {
    public final /* synthetic */ int Il;
    public final /* synthetic */ Object lI;

    public /* synthetic */ RunnableC0012g(int i, Object obj) {
        this.Il = i;
        this.lI = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.lI;
        switch (this.Il) {
            case 0:
                C0016i c0016i = C0016i.Il;
                Context context = (Context) obj;
                AbstractC0000a.Ill(context);
                C0016i.OO(context);
                break;
            case 1:
                int i = MainActivity.IlIlIlI;
                Socket socket = (Socket) obj;
                AbstractC0000a.OO0(socket, "$s");
                try {
                    socket.close();
                } catch (Exception unused) {
                    return;
                }
                break;
            default:
                int i2 = MainActivity.IlIlIlI;
                C0029o0 c0029o0 = (C0029o0) obj;
                AbstractC0000a.OO0(c0029o0, "$inProgress");
                c0029o0.Il = false;
                break;
        }
    }
}
