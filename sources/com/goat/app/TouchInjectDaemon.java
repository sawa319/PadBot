package com.goat.app;

import O0.AbstractC0000a;
import O0.O0Il;
import O0.X0;
import O0.d1;
import O0.e1;
import O0.l1;
import O0.llO0;
import O0.m1;
import O0.n1;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.view.KeyEvent;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class TouchInjectDaemon {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void main(String[] strArr) {
        Integer numOO0OlI;
        m1 m1VarOO;
        Integer numOO0OlI2;
        Float fO0O0Il;
        Float fO0O0Il2;
        String str;
        Integer numOO0OlI3;
        Integer numOO0OlI4;
        Float fO0O0Il3;
        Float fO0O0Il4;
        AbstractC0000a.OO0(strArr, "args");
        try {
            if (Looper.getMainLooper() == null) {
                Looper.prepareMainLooper();
            }
        } catch (Throwable unused) {
        }
        try {
            l1 l1VarOOlIl = AbstractC0000a.OOlIl();
            n1 n1Var = new n1();
            PrintStream printStream = System.out;
            printStream.println("OK READY uid=" + Process.myUid());
            printStream.flush();
            try {
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in, llO0.Il));
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line != null) {
                                String string = X0.llO0IlI(line).toString();
                                if (string.length() != 0) {
                                    List listIIllIIl = X0.IIllIIl(string, new char[]{' '}, 0, 6);
                                    String str2 = (String) listIIllIIl.get(0);
                                    int iHashCode = str2.hashCode();
                                    float fFloatValue = 0.35f;
                                    int i = 4;
                                    if (iHashCode != 68) {
                                        if (iHashCode != 75) {
                                            if (iHashCode != 77) {
                                                if (iHashCode != 85) {
                                                    switch (iHashCode) {
                                                        case 80:
                                                            if (str2.equals("P")) {
                                                                PrintStream printStream2 = System.out;
                                                                printStream2.println("OK");
                                                                printStream2.flush();
                                                                continue;
                                                            }
                                                            break;
                                                        case 81:
                                                            if (!str2.equals("Q")) {
                                                            }
                                                            break;
                                                        case 82:
                                                            if (str2.equals("R")) {
                                                                Iterator it = n1Var.O0(SystemClock.uptimeMillis()).iterator();
                                                                while (it.hasNext()) {
                                                                    AbstractC0000a.lIlIl(l1VarOOlIl, (m1) it.next());
                                                                }
                                                                continue;
                                                            }
                                                            break;
                                                        default:
                                                            continue;
                                                    }
                                                } else if (str2.equals("U") && listIIllIIl.size() >= 2 && (numOO0OlI = e1.OO0OlI((String) listIIllIIl.get(1))) != null && (m1VarOO = n1Var.OO(numOO0OlI.intValue(), SystemClock.uptimeMillis())) != null) {
                                                    AbstractC0000a.lIlIl(l1VarOOlIl, m1VarOO);
                                                }
                                            } else if (str2.equals("M") && listIIllIIl.size() >= 4 && (numOO0OlI2 = e1.OO0OlI((String) listIIllIIl.get(1))) != null) {
                                                int iIntValue = numOO0OlI2.intValue();
                                                Float fO0O0Il5 = d1.O0O0Il((String) listIIllIIl.get(2));
                                                if (fO0O0Il5 != null) {
                                                    float fFloatValue2 = fO0O0Il5.floatValue();
                                                    Float fO0O0Il6 = d1.O0O0Il((String) listIIllIIl.get(3));
                                                    if (fO0O0Il6 != null) {
                                                        float fFloatValue3 = fO0O0Il6.floatValue();
                                                        String str3 = (String) O0Il.llIIO0(listIIllIIl, 4);
                                                        if (str3 != null && (fO0O0Il2 = d1.O0O0Il(str3)) != null) {
                                                            fFloatValue = fO0O0Il2.floatValue();
                                                        }
                                                        String str4 = (String) O0Il.llIIO0(listIIllIIl, 5);
                                                        m1VarOO = n1Var.ll(iIntValue, fFloatValue2, fFloatValue3, fFloatValue, (str4 == null || (fO0O0Il = d1.O0O0Il(str4)) == null) ? 14.0f : fO0O0Il.floatValue(), SystemClock.uptimeMillis());
                                                        if (m1VarOO != null) {
                                                            AbstractC0000a.lIlIl(l1VarOOlIl, m1VarOO);
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (str2.equals("K") && (str = (String) O0Il.llIIO0(listIIllIIl, 1)) != null && (numOO0OlI3 = e1.OO0OlI(str)) != null) {
                                            int iIntValue2 = numOO0OlI3.intValue();
                                            if (iIntValue2 != 158) {
                                                i = iIntValue2;
                                            }
                                            if (i > 0) {
                                                long jUptimeMillis = SystemClock.uptimeMillis();
                                                l1VarOOlIl.Il(new KeyEvent(jUptimeMillis, jUptimeMillis, 0, i, 0, 0, -1, 0, 0, 257));
                                                try {
                                                    Thread.sleep(28L);
                                                } catch (InterruptedException unused2) {
                                                }
                                                l1VarOOlIl.Il(new KeyEvent(jUptimeMillis, SystemClock.uptimeMillis(), 1, i, 0, 0, -1, 0, 0, 257));
                                            }
                                        }
                                    } else if (str2.equals("D") && listIIllIIl.size() >= 4 && (numOO0OlI4 = e1.OO0OlI((String) listIIllIIl.get(1))) != null) {
                                        int iIntValue3 = numOO0OlI4.intValue();
                                        Float fO0O0Il7 = d1.O0O0Il((String) listIIllIIl.get(2));
                                        if (fO0O0Il7 != null) {
                                            float fFloatValue4 = fO0O0Il7.floatValue();
                                            Float fO0O0Il8 = d1.O0O0Il((String) listIIllIIl.get(3));
                                            if (fO0O0Il8 != null) {
                                                float fFloatValue5 = fO0O0Il8.floatValue();
                                                String str5 = (String) O0Il.llIIO0(listIIllIIl, 4);
                                                if (str5 != null && (fO0O0Il4 = d1.O0O0Il(str5)) != null) {
                                                    fFloatValue = fO0O0Il4.floatValue();
                                                }
                                                String str6 = (String) O0Il.llIIO0(listIIllIIl, 5);
                                                m1 m1VarII = n1Var.II(iIntValue3, fFloatValue4, fFloatValue5, fFloatValue, (str6 == null || (fO0O0Il3 = d1.O0O0Il(str6)) == null) ? 14.0f : fO0O0Il3.floatValue(), SystemClock.uptimeMillis());
                                                if (m1VarII != null) {
                                                    AbstractC0000a.lIlIl(l1VarOOlIl, m1VarII);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                AbstractC0000a.IIll(bufferedReader, th);
                                throw th2;
                            }
                        }
                    }
                    AbstractC0000a.IIll(bufferedReader, null);
                    Iterator it2 = n1Var.O0(SystemClock.uptimeMillis()).iterator();
                    while (it2.hasNext()) {
                        AbstractC0000a.lIlIl(l1VarOOlIl, (m1) it2.next());
                    }
                } catch (Throwable th3) {
                    try {
                        PrintStream printStream3 = System.err;
                        printStream3.println("ERR_LOOP: " + th3.getClass().getSimpleName() + ": " + th3.getMessage());
                        printStream3.flush();
                        Iterator it3 = n1Var.O0(SystemClock.uptimeMillis()).iterator();
                        while (it3.hasNext()) {
                            AbstractC0000a.lIlIl(l1VarOOlIl, (m1) it3.next());
                        }
                    } catch (Throwable th4) {
                        try {
                            Iterator it4 = n1Var.O0(SystemClock.uptimeMillis()).iterator();
                            while (it4.hasNext()) {
                                AbstractC0000a.lIlIl(l1VarOOlIl, (m1) it4.next());
                            }
                        } catch (Throwable unused3) {
                        }
                        throw th4;
                    }
                }
            } catch (Throwable unused4) {
            }
            System.exit(0);
        } catch (Throwable th5) {
            System.err.println("ERR_INIT: " + th5.getClass().getSimpleName() + ": " + th5.getMessage());
            System.err.flush();
            System.exit(2);
        }
    }
}
