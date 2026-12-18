package O0;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public abstract class O0O0OO extends AbstractC0000a {
    public static void IIlIlI(File file, File file2) throws IIllO0 {
        if (!file.exists()) {
            throw new lIlIO0(file, null, "The source file doesn't exist.");
        }
        if (file2.exists() && !file2.delete()) {
            throw new lIlIO0(file, file2, "Tried to overwrite the destination, but failed to delete it.");
        }
        if (file.isDirectory()) {
            if (!file2.mkdirs()) {
                throw new IIllO0(file, file2, "Failed to create target directory.");
            }
            return;
        }
        File parentFile = file2.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                AbstractC0000a.O0OO(fileInputStream, fileOutputStream, 8192);
                AbstractC0000a.IIll(fileOutputStream, null);
                AbstractC0000a.IIll(fileInputStream, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC0000a.IIll(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                AbstractC0000a.IIll(fileInputStream, th3);
                throw th4;
            }
        }
    }

    public static void IIllO0(File file, byte[] bArr) {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(bArr);
            AbstractC0000a.IIll(fileOutputStream, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC0000a.IIll(fileOutputStream, th);
                throw th2;
            }
        }
    }

    public static byte[] IlIlO0(File file) {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new OutOfMemoryError("File " + file + " is too big (" + length + " bytes) to fit in memory.");
            }
            int i = (int) length;
            byte[] bArrCopyOf = new byte[i];
            int i2 = i;
            int i3 = 0;
            while (i2 > 0) {
                int i4 = fileInputStream.read(bArrCopyOf, i3, i2);
                if (i4 < 0) {
                    break;
                }
                i2 -= i4;
                i3 += i4;
            }
            if (i2 > 0) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i3);
                AbstractC0000a.O0O(bArrCopyOf, "copyOf(...)");
            } else {
                int i5 = fileInputStream.read();
                if (i5 != -1) {
                    IlIlO0 ilIlO0 = new IlIlO0(8193);
                    ilIlO0.write(i5);
                    AbstractC0000a.O0OO(fileInputStream, ilIlO0, 8192);
                    int size = ilIlO0.size() + i;
                    if (size < 0) {
                        throw new OutOfMemoryError("File " + file + " is too big to fit in memory.");
                    }
                    byte[] bArrIl = ilIlO0.Il();
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, size);
                    AbstractC0000a.O0O(bArrCopyOf, "copyOf(...)");
                    System.arraycopy(bArrIl, 0, bArrCopyOf, i, ilIlO0.size());
                }
            }
            AbstractC0000a.IIll(fileInputStream, null);
            return bArrCopyOf;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC0000a.IIll(fileInputStream, th);
                throw th2;
            }
        }
    }

    public static String O0O0Il(File file) {
        String name = file.getName();
        AbstractC0000a.O0O(name, "getName(...)");
        return X0.OO0OO0O(name, "");
    }

    public static String OO0OlI(File file) {
        String name = file.getName();
        AbstractC0000a.O0O(name, "getName(...)");
        int iLastIndexOf = name.lastIndexOf(".", X0.IIllIl(name));
        if (iLastIndexOf == -1) {
            return name;
        }
        String strSubstring = name.substring(0, iLastIndexOf);
        AbstractC0000a.O0O(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String lIlIO0(File file, Charset charset) {
        AbstractC0000a.OO0(file, "<this>");
        AbstractC0000a.OO0(charset, "charset");
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            String strIIlO0 = AbstractC0000a.IIlO0(inputStreamReader);
            AbstractC0000a.IIll(inputStreamReader, null);
            return strIIlO0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC0000a.IIll(inputStreamReader, th);
                throw th2;
            }
        }
    }

    public static void llIIO0(File file, String str, Charset charset) {
        AbstractC0000a.OO0(str, "text");
        AbstractC0000a.OO0(charset, "charset");
        byte[] bytes = str.getBytes(charset);
        AbstractC0000a.O0O(bytes, "getBytes(...)");
        IIllO0(file, bytes);
    }

    public static void llIlIl(File file) {
        llIIlI lliili = llIIlI.Il;
        lIlIll lilill = new lIlIll(new IlO0lI(file));
        while (true) {
            boolean z = true;
            while (lilill.hasNext()) {
                File file2 = (File) lilill.next();
                if (file2.delete() || !file2.exists()) {
                    if (z) {
                    }
                }
                z = false;
            }
            return;
        }
    }
}
