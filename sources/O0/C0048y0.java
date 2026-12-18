package O0;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/* JADX INFO: renamed from: O0.y0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class C0048y0 extends AbstractC0004c implements lI0OIl {
    public final /* synthetic */ StringBuilder II;
    public final /* synthetic */ int Il;
    public final /* synthetic */ Process lI;

    public /* synthetic */ C0048y0(Process process, StringBuilder sb, int i) {
        this.Il = i;
        this.lI = process;
        this.II = sb;
    }

    @Override // O0.lI0OIl
    public final Object Il() {
        int i;
        int i2;
        int i3;
        switch (this.Il) {
            case 0:
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.lI.getInputStream(), llO0.Il));
                    StringBuilder sb = this.II;
                    try {
                        char[] cArr = new char[256];
                        while (sb.length() < 512 && (i3 = bufferedReader.read(cArr)) > 0) {
                            sb.append(cArr, 0, i3);
                        }
                        AbstractC0000a.IIll(bufferedReader, null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC0000a.IIll(bufferedReader, th);
                            throw th2;
                        }
                    }
                } catch (Throwable unused) {
                }
                return lI0O.II;
            case 1:
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(this.lI.getInputStream(), llO0.Il));
                    StringBuilder sb2 = this.II;
                    try {
                        char[] cArr2 = new char[512];
                        while (sb2.length() < 4096 && (i = bufferedReader2.read(cArr2)) > 0) {
                            sb2.append(cArr2, 0, i);
                        }
                        AbstractC0000a.IIll(bufferedReader2, null);
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            AbstractC0000a.IIll(bufferedReader2, th3);
                            throw th4;
                        }
                    }
                } catch (Exception unused2) {
                }
                return lI0O.II;
            default:
                try {
                    BufferedReader bufferedReader3 = new BufferedReader(new InputStreamReader(this.lI.getInputStream(), llO0.Il));
                    StringBuilder sb3 = this.II;
                    try {
                        char[] cArr3 = new char[512];
                        while (sb3.length() < 4096 && (i2 = bufferedReader3.read(cArr3)) > 0) {
                            sb3.append(cArr3, 0, i2);
                        }
                        AbstractC0000a.IIll(bufferedReader3, null);
                        return lI0O.II;
                    } catch (Throwable th5) {
                        try {
                            throw th5;
                        } catch (Throwable th6) {
                            AbstractC0000a.IIll(bufferedReader3, th5);
                            throw th6;
                        }
                    }
                } catch (Exception unused3) {
                }
                break;
        }
    }
}
