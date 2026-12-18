package O0;

import java.io.BufferedReader;
import java.util.Iterator;

/* JADX INFO: renamed from: O0.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class C0020k implements N0 {
    public final BufferedReader Il;

    public C0020k(BufferedReader bufferedReader) {
        this.Il = bufferedReader;
    }

    @Override // O0.N0
    public final Iterator iterator() {
        return new C0018j(this);
    }
}
