package O0;

import java.io.File;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class IlO0Il {
    public final File II;
    public final File Il;
    public final int lI = 524288;

    public IlO0Il(File file) {
        this.Il = file;
        this.II = new File(file.getParentFile(), file.getName() + ".previous");
    }

    public final synchronized void Il(String str, boolean z) {
        try {
            if (!(!(X0.OO0O0O(str, '\n', false, 2) >= 0))) {
                throw new IllegalArgumentException("Journal records must be single-line JSON".toString());
            }
            String strConcat = str.concat("\n");
            Charset charset = StandardCharsets.UTF_8;
            AbstractC0000a.O0O(charset, "UTF_8");
            byte[] bytes = strConcat.getBytes(charset);
            AbstractC0000a.O0O(bytes, "getBytes(...)");
            if (bytes.length > this.lI) {
                throw new IllegalArgumentException("Diagnostic record exceeds segment size".toString());
            }
            File parentFile = this.Il.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            if (this.Il.length() + ((long) bytes.length) > this.lI) {
                if (this.II.exists() && !this.II.delete()) {
                    throw new IllegalStateException("Cannot rotate previous diagnostic journal".toString());
                }
                if (this.Il.exists() && !this.Il.renameTo(this.II)) {
                    throw new IllegalStateException("Cannot rotate diagnostic journal".toString());
                }
            }
            FileOutputStream fileOutputStream = new FileOutputStream(this.Il, true);
            try {
                fileOutputStream.write(bytes);
                if (z) {
                    fileOutputStream.getFD().sync();
                }
                AbstractC0000a.IIll(fileOutputStream, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC0000a.IIll(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }
}
