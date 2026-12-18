package O0;

import java.io.File;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class IIlO0l {
    public final File Il;
    public final int lI = 32;

    public IIlO0l(File file) {
        this.Il = file;
    }

    public final List II() {
        List listIIllIl;
        File[] fileArrListFiles = this.Il.listFiles();
        if (fileArrListFiles != null) {
            ArrayList arrayList = new ArrayList();
            for (File file : fileArrListFiles) {
                AbstractC0000a.Ill(file);
                if (O0O0OO.O0O0Il(file).equals("json")) {
                    arrayList.add(file);
                }
            }
            listIIllIl = O0Il.IIllIl(arrayList, new lI0OlI(new O0O0O0(2)));
        } else {
            listIIllIl = null;
        }
        return listIIllIl == null ? lIllIl.Il : listIIllIl;
    }

    public final synchronized void Il(String str, String str2) {
        AbstractC0000a.OO0(str, "id");
        Charset charset = StandardCharsets.UTF_8;
        AbstractC0000a.O0O(charset, "UTF_8");
        byte[] bytes = str2.getBytes(charset);
        AbstractC0000a.O0O(bytes, "getBytes(...)");
        if (bytes.length > 65536) {
            throw new IllegalArgumentException("Incident exceeds 64 KB".toString());
        }
        this.Il.mkdirs();
        File fileLI = lI(str);
        if (fileLI.exists()) {
            return;
        }
        File file = new File(this.Il, str.concat(".tmp"));
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(bytes);
            fileOutputStream.getFD().sync();
            AbstractC0000a.IIll(fileOutputStream, null);
            if (!file.renameTo(fileLI)) {
                file.delete();
                throw new IllegalStateException("Cannot save pending incident".toString());
            }
            List listLIlIO0 = O0Il.lIlIO0(II(), this.lI);
            if (!listLIlIO0.isEmpty()) {
                O0O0OO.llIIO0(new File(this.Il, "overflow.txt"), System.currentTimeMillis() + ": dropped pending events " + O0Il.OOlIO0(listLIlIO0, null, null, null, O0O.OO, 31), llO0.Il);
                Iterator it = listLIlIO0.iterator();
                while (it.hasNext()) {
                    ((File) it.next()).delete();
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC0000a.IIll(fileOutputStream, th);
                throw th2;
            }
        }
    }

    public final File lI(String str) {
        Pattern patternCompile = Pattern.compile("[A-Za-z0-9_-]{8,64}");
        AbstractC0000a.O0O(patternCompile, "compile(...)");
        AbstractC0000a.OO0(str, "input");
        if (!patternCompile.matcher(str).matches()) {
            throw new IllegalArgumentException("Invalid incident id".toString());
        }
        return new File(this.Il, str + ".json");
    }
}
