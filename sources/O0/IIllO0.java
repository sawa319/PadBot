package O0;

import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public class IIllO0 extends IOException {
    public IIllO0(File file, File file2, String str) {
        StringBuilder sb = new StringBuilder(file.toString());
        if (file2 != null) {
            sb.append(" -> " + file2);
        }
        if (str != null) {
            sb.append(": ".concat(str));
        }
        String string = sb.toString();
        AbstractC0000a.O0O(string, "toString(...)");
        super(string);
    }
}
