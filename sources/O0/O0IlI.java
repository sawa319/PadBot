package O0;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class O0IlI extends AbstractC0004c implements IIlO0I, lI0OIl {
    public final /* synthetic */ Object II;
    public final /* synthetic */ long Il;
    public final /* synthetic */ Object lI;

    public O0IlI(long j, String str, Exception exc) {
        this.Il = j;
        this.lI = str;
        this.II = exc;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0185  */
    /* JADX WARN: Code duplicated, block: B:103:0x0189  */
    /* JADX WARN: Code duplicated, block: B:105:0x018e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0192  */
    /* JADX WARN: Code duplicated, block: B:137:0x0220 A[EDGE_INSN: B:137:0x0220->B:138:0x0222 BREAK  A[LOOP:4: B:123:0x01d6->B:183:?]] */
    /* JADX WARN: Code duplicated, block: B:140:0x0226  */
    /* JADX WARN: Code duplicated, block: B:30:0x009f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v11, types: [int] */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r15v7, types: [java.io.Closeable, java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r8v37, types: [int] */
    @Override // O0.lI0OIl
    public Object Il() {
        File[] fileArrListFiles;
        byte[] bArr;
        byte[] bArr2;
        boolean z;
        Object obj;
        int i;
        Throwable th;
        int i2;
        int i3 = 4;
        C0050z0 c0050z0 = C0050z0.Il;
        List<String> list = (List) this.lI;
        AbstractC0000a.OO0(list, "scanDirs");
        Set set = (Set) this.II;
        AbstractC0000a.OO0(set, "alreadyKnown");
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet(set);
        long nanos = TimeUnit.MILLISECONDS.toNanos(AbstractC0000a.llII(this.Il, 20L)) + System.nanoTime();
        for (String str : list) {
            if (System.nanoTime() >= nanos || arrayList.size() >= i3) {
                break;
            }
            if (!C0050z0.IlI(str)) {
                File file = new File(str);
                try {
                    fileArrListFiles = !file.isDirectory() ? null : file.listFiles();
                } catch (Throwable unused) {
                    fileArrListFiles = null;
                }
                if (fileArrListFiles == null) {
                    continue;
                } else {
                    int length = fileArrListFiles.length;
                    boolean z2 = false;
                    int i4 = 0;
                    while (true) {
                        if (i4 < length) {
                            File file2 = fileArrListFiles[i4];
                            if (System.nanoTime() < nanos) {
                                if (arrayList.size() >= i3) {
                                    break;
                                }
                                String name = file2.getName();
                                AbstractC0000a.Ill(name);
                                String lowerCase = name.toLowerCase(Locale.ROOT);
                                AbstractC0000a.O0O(lowerCase, "toLowerCase(...)");
                                if (name.length() == 0 || f1.O0IlO0(name, ".", z2)) {
                                    z = z2;
                                    i = 1;
                                } else {
                                    Set set2 = C0050z0.OO;
                                    if (set2.contains(name) || lowerCase.endsWith("daemon")) {
                                        z = z2;
                                        i = 1;
                                    } else {
                                        try {
                                            File canonicalFile = file2.getCanonicalFile();
                                            if (set2.contains(canonicalFile.getName())) {
                                                z = z2;
                                                i = 1;
                                            } else {
                                                String absolutePath = canonicalFile.getAbsolutePath();
                                                if (!hashSet.contains(absolutePath) && file2.isFile() && file2.canRead()) {
                                                    long length2 = file2.length();
                                                    if (length2 < 4096 || length2 > 768000) {
                                                        z = z2;
                                                    } else {
                                                        try {
                                                            ?? fileInputStream = new FileInputStream(file2);
                                                            try {
                                                                byte[] bArr3 = new byte[i3];
                                                                ?? r12 = z2;
                                                                while (true) {
                                                                    if (r12 < i3) {
                                                                        try {
                                                                            int i5 = fileInputStream.read(bArr3, r12, 4 - r12);
                                                                            if (i5 <= 0) {
                                                                                bArr = null;
                                                                                try {
                                                                                    AbstractC0000a.IIll(fileInputStream, null);
                                                                                    bArr2 = null;
                                                                                } catch (Throwable unused2) {
                                                                                    bArr2 = bArr;
                                                                                }
                                                                            } else {
                                                                                i3 = 4;
                                                                                r12 += i5;
                                                                            }
                                                                        } catch (Throwable th2) {
                                                                            th = th2;
                                                                            bArr = null;
                                                                            try {
                                                                                throw th;
                                                                            } catch (Throwable th3) {
                                                                                AbstractC0000a.IIll(fileInputStream, th);
                                                                                throw th3;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        if (bArr3[0] == 127 && bArr3[1] == 69 && bArr3[2] == 76 && bArr3[3] == 70) {
                                                                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.min(768000, 65536));
                                                                            byteArrayOutputStream.write(bArr3, 0, 4);
                                                                            byte[] bArr4 = new byte[8192];
                                                                            int i6 = 4;
                                                                            while (i6 < 768000 && (i2 = fileInputStream.read(bArr4, 0, Math.min(8192, 768000 - i6))) > 0) {
                                                                                byteArrayOutputStream.write(bArr4, 0, i2);
                                                                                i6 += i2;
                                                                            }
                                                                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                                                                            try {
                                                                                AbstractC0000a.IIll(fileInputStream, null);
                                                                                bArr2 = byteArray;
                                                                            } catch (Throwable unused3) {
                                                                                bArr = null;
                                                                                bArr2 = bArr;
                                                                            }
                                                                        } else {
                                                                            bArr = null;
                                                                            AbstractC0000a.IIll(fileInputStream, null);
                                                                        }
                                                                        bArr2 = bArr;
                                                                        if (bArr2 == null) {
                                                                            i = 1;
                                                                            z = false;
                                                                        } else {
                                                                            if (bArr2.length >= 64) {
                                                                                obj = bArr;
                                                                                z = false;
                                                                                break;
                                                                            }
                                                                            if (bArr2[0] != 127 || bArr2[1] != 69 || bArr2[2] != 76 || bArr2[3] != 70) {
                                                                                z = false;
                                                                                obj = null;
                                                                                break;
                                                                            }
                                                                            String str2 = new String(bArr2, llO0.lI);
                                                                            Iterator it = C0050z0.O00.iterator();
                                                                            while (true) {
                                                                                if (it.hasNext()) {
                                                                                    if (X0.IlIlII(str2, (String) it.next(), false)) {
                                                                                        obj = bArr;
                                                                                        z = false;
                                                                                        break;
                                                                                    }
                                                                                } else {
                                                                                    Iterator it2 = C0050z0.IlI.iterator();
                                                                                    while (true) {
                                                                                        if (it2.hasNext()) {
                                                                                            C0025m0 c0025m0 = (C0025m0) it2.next();
                                                                                            String str3 = (String) c0025m0.Il;
                                                                                            obj = (String) c0025m0.lI;
                                                                                            if (X0.IlIlII(str2, str3, false)) {
                                                                                                z = false;
                                                                                                break;
                                                                                            }
                                                                                        } else {
                                                                                            Iterator it3 = C0050z0.lIl.iterator();
                                                                                            while (true) {
                                                                                                if (!it3.hasNext()) {
                                                                                                    z = false;
                                                                                                    obj = null;
                                                                                                    break;
                                                                                                }
                                                                                                p1 p1Var = (p1) it3.next();
                                                                                                String str4 = (String) p1Var.Il;
                                                                                                String str5 = (String) p1Var.lI;
                                                                                                obj = (String) p1Var.II;
                                                                                                z = false;
                                                                                                if (X0.IlIlII(str2, str4, false) && X0.IlIlII(str2, str5, false)) {
                                                                                                    break;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            if (obj != null) {
                                                                                hashSet.add(absolutePath);
                                                                                arrayList.add(new C0025m0(file2.getAbsolutePath(), obj));
                                                                            }
                                                                        }
                                                                    }
                                                                    bArr = null;
                                                                    if (bArr2 == null) {
                                                                        i = 1;
                                                                        z = false;
                                                                    } else {
                                                                        if (bArr2.length >= 64) {
                                                                            obj = bArr;
                                                                            z = false;
                                                                            break;
                                                                        }
                                                                        if (bArr2[0] != 127) {
                                                                            z = false;
                                                                            obj = null;
                                                                            break;
                                                                        }
                                                                        z = false;
                                                                        obj = null;
                                                                        break;
                                                                        if (obj != null) {
                                                                            hashSet.add(absolutePath);
                                                                            arrayList.add(new C0025m0(file2.getAbsolutePath(), obj));
                                                                        }
                                                                    }
                                                                }
                                                            } catch (Throwable th4) {
                                                                bArr = null;
                                                                th = th4;
                                                            }
                                                        } catch (Throwable unused4) {
                                                            bArr = null;
                                                        }
                                                    }
                                                    i = 1;
                                                } else {
                                                    z = z2;
                                                    i = 1;
                                                }
                                            }
                                        } catch (Throwable unused5) {
                                        }
                                    }
                                }
                                i4 += i;
                                z2 = z;
                                i3 = 4;
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // O0.IIlO0I
    public Object lI(Object obj) {
        IIO0 iio0 = (IIO0) obj;
        AbstractC0000a.OO0(iio0, "cur");
        return IIO0.Il(iio0, false, false, false, 0, 0, 0, 0, "Hẹn giờ không mở được tiến trình nền — hãy cấp quyền Báo thức chính xác / Hiển thị trên ứng dụng khác", null, null, lIlI.Il(iio0.Ill, 0, false, IlO0l.Il(iio0.Ill.OO.II(), false, 0, 0, this.Il, 0L, (String) this.lI, 23), null, 95), null, O0Il.O0O0OO(O0Il.IlIlII(iio0.O0O, "[HẸN GIỜ] Không mở được tiến trình nền: " + ((Exception) this.II).getMessage()), 40), 2943);
    }

    public O0IlI(List list, Set set, long j) {
        this.lI = list;
        this.II = set;
        this.Il = j;
    }
}
