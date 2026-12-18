package O0;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.os.Debug;
import java.io.File;
import java.io.IOException;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.net.NetworkInterface;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public abstract class llI {
    public static final byte[] IlI;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public static final BigInteger f51O0;
    public static final BigInteger OO;
    public static final String[] lIl;
    public static final BigInteger ll;
    public static final ConcurrentHashMap Il = new ConcurrentHashMap();
    public static final SecureRandom lI = new SecureRandom();
    public static final AtomicLong II = new AtomicLong(0);

    static {
        BigInteger bigIntegerSubtract = BigInteger.ONE.shiftLeft(255).subtract(BigInteger.valueOf(19L));
        AbstractC0000a.O0O(bigIntegerSubtract, "subtract(...)");
        ll = bigIntegerSubtract;
        BigInteger bigIntegerSubtract2 = bigIntegerSubtract.subtract(BigInteger.valueOf(2L));
        AbstractC0000a.O0O(bigIntegerSubtract2, "subtract(...)");
        f51O0 = bigIntegerSubtract2;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(121665L);
        AbstractC0000a.O0O(bigIntegerValueOf, "valueOf(...)");
        OO = bigIntegerValueOf;
        byte[] bArr = new byte[32];
        bArr[0] = 9;
        IlI = bArr;
        lIl = new String[]{"com.guoshi.httpcanary", "com.guoshi.httpcanary.premium", "com.reqable.android", "app.greyshirts.sslcapture", "com.emanuelef.remote_capture", "com.minhui.networkcapture", "com.egorovandreyrm.pcapremote", "com.xk72.charles", "org.proxydroid", "com.telerik.fiddler"};
    }

    public static boolean II(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return false;
        }
        int length = bArr.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            i |= (bArr[i2] & 255) ^ (bArr2[i2] & 255);
        }
        return i == 0;
    }

    public static byte[] IIl(byte[] bArr) {
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArr);
        AbstractC0000a.O0O(bArrDigest, "digest(...)");
        return bArrDigest;
    }

    public static Map Il(String str, String str2, byte[] bArr) throws NoSuchAlgorithmException, InvalidKeyException {
        AbstractC0000a.OO0(str2, "reqPath");
        AbstractC0000a.OO0(bArr, "rawBody");
        byte[] bArrLl = ll();
        if (bArrLl == null) {
            return IIlIlI.Il;
        }
        byte[] bArr2 = new byte[16];
        lI.nextBytes(bArr2);
        String strLI = lI(bArr2);
        String strValueOf = String.valueOf(II.get() + (System.currentTimeMillis() / 1000));
        AbstractC0000a.OO0(strValueOf, "tsStr");
        String strLI2 = lI(IIl(bArr));
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(bArrLl, "HmacSHA256"));
        String string = X0.llO0IlI(str).toString();
        Locale locale = Locale.US;
        AbstractC0000a.O0O(locale, "US");
        String upperCase = string.toUpperCase(locale);
        AbstractC0000a.O0O(upperCase, "toUpperCase(...)");
        String string2 = X0.llO0IlI(strValueOf).toString();
        String lowerCase = X0.llO0IlI(strLI).toString().toLowerCase(locale);
        AbstractC0000a.O0O(lowerCase, "toLowerCase(...)");
        byte[] bytes = ("goat-req-v1|" + upperCase + "|" + str2 + "|" + string2 + "|" + lowerCase + "|" + strLI2).getBytes(llO0.Il);
        AbstractC0000a.O0O(bytes, "getBytes(...)");
        byte[] bArrDoFinal = mac.doFinal(bytes);
        AbstractC0000a.O0O(bArrDoFinal, "doFinal(...)");
        C0025m0[] c0025m0Arr = {new C0025m0("X-App-Ts", strValueOf), new C0025m0("X-App-Nonce", strLI), new C0025m0("X-App-Proof", lI(bArrDoFinal))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC0000a.OO0OO(3));
        for (int i = 0; i < 3; i++) {
            C0025m0 c0025m0 = c0025m0Arr[i];
            linkedHashMap.put(c0025m0.Il, c0025m0.lI);
        }
        return linkedHashMap;
    }

    public static HttpURLConnection IlI(URL url) throws NoSuchAlgorithmException, IOException, KeyStoreException, KeyManagementException {
        String protocol = url.getProtocol();
        if (!(protocol == null ? false : protocol.equalsIgnoreCase("https"))) {
            throw new SecurityException("Kết nối bắt buộc sử dụng HTTPS");
        }
        OOlIO0l oOlIO0lO0O = O0O();
        if (oOlIO0lO0O != null) {
            throw new SecurityException(oOlIO0lO0O.lI);
        }
        URLConnection uRLConnectionOpenConnection = url.openConnection(Proxy.NO_PROXY);
        AbstractC0000a.lII(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        if (httpURLConnection instanceof HttpsURLConnection) {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
            String host = url.getHost();
            AbstractC0000a.O0O(host, "getHost(...)");
            String lowerCase = host.toLowerCase(Locale.ROOT);
            AbstractC0000a.O0O(lowerCase, "toLowerCase(...)");
            ConcurrentHashMap concurrentHashMap = Il;
            SSLSocketFactory socketFactory = (SSLSocketFactory) concurrentHashMap.get(lowerCase);
            if (socketFactory == null) {
                ArrayList arrayListO0 = O0();
                if (arrayListO0 == null) {
                    throw new SecurityException("Cấu hình chứng chỉ bảo mật bị hỏng");
                }
                TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                trustManagerFactory.init((KeyStore) null);
                TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                AbstractC0000a.O0O(trustManagers, "getTrustManagers(...)");
                ArrayList arrayList = new ArrayList();
                for (TrustManager trustManager : trustManagers) {
                    if (trustManager instanceof X509TrustManager) {
                        arrayList.add(trustManager);
                    }
                }
                X509TrustManager x509TrustManager = (X509TrustManager) (arrayList.isEmpty() ? null : arrayList.get(0));
                if (x509TrustManager == null) {
                    throw new IllegalStateException("System X509TrustManager unavailable");
                }
                IIl iIl = new IIl(x509TrustManager, new X509TrustManagerExtensions(x509TrustManager), host, arrayListO0);
                SSLContext sSLContext = SSLContext.getInstance("TLS");
                sSLContext.init(null, new TrustManager[]{iIl}, null);
                socketFactory = sSLContext.getSocketFactory();
                concurrentHashMap.putIfAbsent(lowerCase, socketFactory);
                AbstractC0000a.Ill(socketFactory);
            }
            httpsURLConnection.setSSLSocketFactory(socketFactory);
        }
        return httpURLConnection;
    }

    public static byte[] Ill(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return null;
        }
        int length = bArr.length;
        byte[] bArr3 = new byte[length];
        for (int i = 0; i < length; i++) {
            bArr3[i] = (byte) (bArr[i] ^ bArr2[i]);
        }
        return bArr3;
    }

    public static ArrayList O0() throws NoSuchAlgorithmException {
        byte[][] bArr = AbstractC0000a.Il;
        byte[][] bArr2 = AbstractC0000a.lI;
        byte[] bArrIll = Ill(AbstractC0000a.II, AbstractC0000a.ll);
        if (bArrIll == null || bArrIll.length != 16) {
            return null;
        }
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = "goat-spki-v1|".getBytes(llO0.Il);
        AbstractC0000a.O0O(bytes, "getBytes(...)");
        messageDigest.update(bytes);
        ArrayList arrayList = new ArrayList(4);
        for (int i = 0; i < 4; i++) {
            byte[] bArrIll2 = Ill(bArr[i], bArr2[i]);
            if (bArrIll2 == null || bArrIll2.length != 32) {
                return null;
            }
            messageDigest.update(bArrIll2);
            arrayList.add(bArrIll2);
        }
        byte[] bArrDigest = messageDigest.digest();
        AbstractC0000a.O0O(bArrDigest, "digest(...)");
        byte[] bArrCopyOf = Arrays.copyOf(bArrDigest, 16);
        AbstractC0000a.O0O(bArrCopyOf, "copyOf(...)");
        if (II(bArrCopyOf, bArrIll)) {
            return arrayList;
        }
        return null;
    }

    public static OOlIO0l O0O() {
        int iIntValue;
        List listO0O0O;
        Integer numOO0OlI;
        if (Debug.isDebuggerConnected() || Debug.waitingForDebugger()) {
            return new OOlIO0l("apk_debugger", "Phát hiện trình gỡ lỗi đang gắn vào ứng dụng");
        }
        boolean z = false;
        try {
            IlO0lI ilO0lIIIlO0I = X0.IIlO0I(O0O0OO.lIlIO0(new File("/proc/self/status"), llO0.Il));
            Iterator it = ((N0) ilO0lIIIlO0I.lI).iterator();
            while (true) {
                if (it.hasNext()) {
                    String str = (String) ((IIlO0I) ilO0lIIIlO0I.II).lI(it.next());
                    if (f1.O0IlO0(str, "TracerPid:", false)) {
                        String strSubstring = str.substring(10);
                        AbstractC0000a.O0O(strSubstring, "substring(...)");
                        String string = X0.llO0IlI(strSubstring).toString();
                        Pattern patternCompile = Pattern.compile("\\s+");
                        AbstractC0000a.O0O(patternCompile, "compile(...)");
                        AbstractC0000a.OO0(string, "input");
                        X0.OOlIll(0);
                        Matcher matcher = patternCompile.matcher(string);
                        if (matcher.find()) {
                            ArrayList arrayList = new ArrayList(10);
                            int iEnd = 0;
                            do {
                                arrayList.add(string.subSequence(iEnd, matcher.start()).toString());
                                iEnd = matcher.end();
                            } while (matcher.find());
                            arrayList.add(string.subSequence(iEnd, string.length()).toString());
                            listO0O0O = arrayList;
                        } else {
                            listO0O0O = AbstractC0000a.O0O0O(string.toString());
                        }
                        String str2 = (String) (listO0O0O.isEmpty() ? null : listO0O0O.get(0));
                        if (str2 != null && (numOO0OlI = e1.OO0OlI(str2)) != null) {
                            iIntValue = numOO0OlI.intValue();
                            break;
                        }
                        break;
                    }
                }
                iIntValue = 0;
                break;
            }
        } catch (Throwable unused) {
        }
        if (iIntValue > 0) {
            return new OOlIO0l("apk_tracer", "Phát hiện công cụ theo dõi tiến trình (debugger)");
        }
        try {
            String lowerCase = O0O0OO.lIlIO0(new File("/proc/self/maps"), llO0.Il).toLowerCase(Locale.ROOT);
            AbstractC0000a.O0O(lowerCase, "toLowerCase(...)");
            String[] strArr = {"frida-agent", "frida-gadget", "frida-server", "re.frida.server", "libfrida", "gum-js-loop", "linjector"};
            for (int i = 0; i < 7; i++) {
                if (X0.IlIlII(lowerCase, strArr[i], false)) {
                    z = true;
                    break;
                }
            }
        } catch (Throwable unused2) {
        }
        if (z) {
            return new OOlIO0l("apk_frida", "Phát hiện công cụ can thiệp bộ nhớ (Frida)");
        }
        return null;
    }

    public static byte[] OO(byte[] bArr, byte[] bArr2, byte[] bArr3) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (bArr3.length < 29 || bArr3[0] != 1) {
            throw new SecurityException("Phản hồi mã hóa không hợp lệ");
        }
        AbstractC0000a.OO0O(13, bArr3.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr3, 1, 13);
        AbstractC0000a.O0O(bArrCopyOfRange, "copyOfRange(...)");
        int length = bArr3.length;
        AbstractC0000a.OO0O(length, bArr3.length);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr3, 13, length);
        AbstractC0000a.O0O(bArrCopyOfRange2, "copyOfRange(...)");
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, new SecretKeySpec(bArr, "AES"), new GCMParameterSpec(128, bArrCopyOfRange));
        cipher.updateAAD(bArr2);
        byte[] bArrDoFinal = cipher.doFinal(bArrCopyOfRange2);
        AbstractC0000a.O0O(bArrDoFinal, "doFinal(...)");
        return bArrDoFinal;
    }

    public static byte[] OO0(byte[] bArr, byte[] bArr2) {
        AbstractC0000a.OO0(bArr2, "uIn");
        if (bArr.length != 32 || bArr2.length != 32) {
            throw new IllegalArgumentException("X25519 inputs must be 32 bytes".toString());
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        AbstractC0000a.O0O(bArrCopyOf, "copyOf(...)");
        bArrCopyOf[0] = (byte) (bArrCopyOf[0] & 248);
        bArrCopyOf[31] = (byte) ((bArrCopyOf[31] & 127) | 64);
        byte[] bArrCopyOf2 = Arrays.copyOf(bArr2, bArr2.length);
        AbstractC0000a.O0O(bArrCopyOf2, "copyOf(...)");
        bArrCopyOf2[31] = (byte) (bArrCopyOf2[31] & 127);
        byte[] bArr3 = new byte[32];
        for (int i = 0; i < 32; i++) {
            bArr3[i] = bArrCopyOf2[31 - i];
        }
        BigInteger bigInteger = new BigInteger(1, bArr3);
        BigInteger bigInteger2 = ll;
        BigInteger bigIntegerMod = bigInteger.mod(bigInteger2);
        BigInteger bigInteger3 = BigInteger.ONE;
        BigInteger bigIntegerMod2 = bigIntegerMod;
        int i2 = 0;
        int i3 = 254;
        BigInteger bigIntegerMod3 = BigInteger.ZERO;
        BigInteger bigInteger4 = bigInteger3;
        while (-1 < i3) {
            int i4 = (bArrCopyOf[i3 >>> 3] >>> (i3 & 7)) & 1;
            if ((i2 ^ i4) != 0) {
                BigInteger bigInteger5 = bigIntegerMod2;
                bigIntegerMod2 = bigInteger3;
                bigInteger3 = bigInteger5;
            } else {
                BigInteger bigInteger6 = bigIntegerMod3;
                bigIntegerMod3 = bigInteger4;
                bigInteger4 = bigInteger6;
            }
            BigInteger bigIntegerMod4 = bigInteger3.add(bigInteger4).mod(bigInteger2);
            BigInteger bigIntegerMod5 = bigIntegerMod4.multiply(bigIntegerMod4).mod(bigInteger2);
            BigInteger bigIntegerMod6 = bigInteger3.subtract(bigInteger4).mod(bigInteger2);
            BigInteger bigIntegerMod7 = bigIntegerMod6.multiply(bigIntegerMod6).mod(bigInteger2);
            BigInteger bigIntegerMod8 = bigIntegerMod5.subtract(bigIntegerMod7).mod(bigInteger2);
            BigInteger bigIntegerMod9 = bigIntegerMod2.add(bigIntegerMod3).mod(bigInteger2);
            BigInteger bigIntegerMod10 = bigIntegerMod2.subtract(bigIntegerMod3).mod(bigInteger2).multiply(bigIntegerMod4).mod(bigInteger2);
            BigInteger bigIntegerMod11 = bigIntegerMod9.multiply(bigIntegerMod6).mod(bigInteger2);
            BigInteger bigIntegerMod12 = bigIntegerMod10.add(bigIntegerMod11).mod(bigInteger2);
            BigInteger bigIntegerMod13 = bigIntegerMod10.subtract(bigIntegerMod11).mod(bigInteger2);
            bigIntegerMod2 = bigIntegerMod12.multiply(bigIntegerMod12).mod(bigInteger2);
            BigInteger bigIntegerMod14 = bigIntegerMod.multiply(bigIntegerMod13.multiply(bigIntegerMod13).mod(bigInteger2)).mod(bigInteger2);
            BigInteger bigIntegerMod15 = bigIntegerMod5.multiply(bigIntegerMod7).mod(bigInteger2);
            bigIntegerMod3 = bigIntegerMod8.multiply(bigIntegerMod5.add(OO.multiply(bigIntegerMod8)).mod(bigInteger2)).mod(bigInteger2);
            i3--;
            i2 = i4;
            bigInteger4 = bigIntegerMod14;
            bigInteger3 = bigIntegerMod15;
        }
        if (i2 != 0) {
            bigInteger3 = bigIntegerMod2;
        } else {
            bigInteger4 = bigIntegerMod3;
        }
        byte[] byteArray = bigInteger3.multiply(bigInteger4.modPow(f51O0, bigInteger2)).mod(bigInteger2).toByteArray();
        byte[] bArr4 = new byte[32];
        int length = byteArray.length - 1;
        for (int i5 = 0; -1 < length && i5 < 32; i5++) {
            bArr4[i5] = byteArray[length];
            length--;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < 32; i7++) {
            i6 |= bArr4[i7] & 255;
        }
        if (i6 != 0) {
            return bArr4;
        }
        throw new SecurityException("X25519 low-order point rejected");
    }

    public static String lI(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            byte b = bArr[i];
            int i2 = i * 2;
            cArr[i2] = "0123456789abcdef".charAt((b & 255) >>> 4);
            cArr[i2 + 1] = "0123456789abcdef".charAt(b & 15);
        }
        return new String(cArr);
    }

    /* JADX INFO: Removed unreachable split cross block B:120:0x00bf */
    /* JADX WARN: Code duplicated, block: B:104:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:107:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:118:0x0060 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x01f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:? A[LOOP:1: B:105:0x01da->B:127:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x0079 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x00c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x0067 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0066  */
    /* JADX WARN: Code duplicated, block: B:30:0x0067 A[Catch: all -> 0x00c1, LOOP:4: B:30:0x0067->B:135:0x0067, LOOP_START, TryCatch #1 {all -> 0x00c1, blocks: (B:27:0x0060, B:30:0x0067, B:32:0x006d, B:34:0x0079, B:36:0x008f, B:38:0x0097), top: B:118:0x0060 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x006d A[Catch: all -> 0x00c1, TryCatch #1 {all -> 0x00c1, blocks: (B:27:0x0060, B:30:0x0067, B:32:0x006d, B:34:0x0079, B:36:0x008f, B:38:0x0097), top: B:118:0x0060 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00af A[Catch: all -> 0x00bb, EDGE_INSN: B:45:0x00af->B:50:0x00bf BREAK  A[LOOP:0: B:41:0x00a7->B:48:0x00bb], TryCatch #2 {all -> 0x00bb, blocks: (B:43:0x00ab, B:45:0x00af, B:46:0x00b7), top: B:121:0x00ab }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b7 A[Catch: all -> 0x00bb, EDGE_INSN: B:46:0x00b7->B:50:0x00bf BREAK  A[LOOP:0: B:41:0x00a7->B:48:0x00bb], TRY_LEAVE, TryCatch #2 {all -> 0x00bb, blocks: (B:43:0x00ab, B:45:0x00af, B:46:0x00b7), top: B:121:0x00ab }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00df A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:62:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:72:0x0141  */
    /* JADX WARN: Code duplicated, block: B:74:0x014b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0150  */
    /* JADX WARN: Code duplicated, block: B:80:0x0162 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x0164 A[Catch: all -> 0x01cf, TRY_ENTER, TryCatch #3 {all -> 0x01cf, blocks: (B:77:0x015a, B:81:0x0164, B:83:0x0173, B:86:0x017a, B:88:0x0180, B:91:0x018b, B:93:0x0194, B:89:0x0185, B:82:0x016d, B:95:0x01a9, B:97:0x01b3, B:99:0x01bc), top: B:123:0x015a }] */
    /* JADX WARN: Code duplicated, block: B:82:0x016d A[Catch: all -> 0x01cf, TryCatch #3 {all -> 0x01cf, blocks: (B:77:0x015a, B:81:0x0164, B:83:0x0173, B:86:0x017a, B:88:0x0180, B:91:0x018b, B:93:0x0194, B:89:0x0185, B:82:0x016d, B:95:0x01a9, B:97:0x01b3, B:99:0x01bc), top: B:123:0x015a }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0179  */
    /* JADX WARN: Code duplicated, block: B:86:0x017a A[Catch: all -> 0x01cf, TryCatch #3 {all -> 0x01cf, blocks: (B:77:0x015a, B:81:0x0164, B:83:0x0173, B:86:0x017a, B:88:0x0180, B:91:0x018b, B:93:0x0194, B:89:0x0185, B:82:0x016d, B:95:0x01a9, B:97:0x01b3, B:99:0x01bc), top: B:123:0x015a }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0180 A[Catch: all -> 0x01cf, TryCatch #3 {all -> 0x01cf, blocks: (B:77:0x015a, B:81:0x0164, B:83:0x0173, B:86:0x017a, B:88:0x0180, B:91:0x018b, B:93:0x0194, B:89:0x0185, B:82:0x016d, B:95:0x01a9, B:97:0x01b3, B:99:0x01bc), top: B:123:0x015a }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0185 A[Catch: all -> 0x01cf, TryCatch #3 {all -> 0x01cf, blocks: (B:77:0x015a, B:81:0x0164, B:83:0x0173, B:86:0x017a, B:88:0x0180, B:91:0x018b, B:93:0x0194, B:89:0x0185, B:82:0x016d, B:95:0x01a9, B:97:0x01b3, B:99:0x01bc), top: B:123:0x015a }] */
    /* JADX WARN: Code duplicated, block: B:91:0x018b A[Catch: all -> 0x01cf, TryCatch #3 {all -> 0x01cf, blocks: (B:77:0x015a, B:81:0x0164, B:83:0x0173, B:86:0x017a, B:88:0x0180, B:91:0x018b, B:93:0x0194, B:89:0x0185, B:82:0x016d, B:95:0x01a9, B:97:0x01b3, B:99:0x01bc), top: B:123:0x015a }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0194 A[Catch: all -> 0x01cf, LOOP:2: B:92:0x0192->B:93:0x0194, LOOP_END, TryCatch #3 {all -> 0x01cf, blocks: (B:77:0x015a, B:81:0x0164, B:83:0x0173, B:86:0x017a, B:88:0x0180, B:91:0x018b, B:93:0x0194, B:89:0x0185, B:82:0x016d, B:95:0x01a9, B:97:0x01b3, B:99:0x01bc), top: B:123:0x015a }] */
    /* JADX WARN: Code duplicated, block: B:95:0x01a9 A[Catch: all -> 0x01cf, TryCatch #3 {all -> 0x01cf, blocks: (B:77:0x015a, B:81:0x0164, B:83:0x0173, B:86:0x017a, B:88:0x0180, B:91:0x018b, B:93:0x0194, B:89:0x0185, B:82:0x016d, B:95:0x01a9, B:97:0x01b3, B:99:0x01bc), top: B:123:0x015a }] */
    /* JADX WARN: Code duplicated, block: B:97:0x01b3 A[Catch: all -> 0x01cf, TryCatch #3 {all -> 0x01cf, blocks: (B:77:0x015a, B:81:0x0164, B:83:0x0173, B:86:0x017a, B:88:0x0180, B:91:0x018b, B:93:0x0194, B:89:0x0185, B:82:0x016d, B:95:0x01a9, B:97:0x01b3, B:99:0x01bc), top: B:123:0x015a }] */
    /* JADX WARN: Code duplicated, block: B:99:0x01bc A[Catch: all -> 0x01cf, TRY_LEAVE, TryCatch #3 {all -> 0x01cf, blocks: (B:77:0x015a, B:81:0x0164, B:83:0x0173, B:86:0x017a, B:88:0x0180, B:91:0x018b, B:93:0x0194, B:89:0x0185, B:82:0x016d, B:95:0x01a9, B:97:0x01b3, B:99:0x01bc), top: B:123:0x015a }] */
    /* JADX WARN: Instruction removed from duplicated block: B:52:0x00c3, please report this as an issue */
    public static OOlIO0l lII(Context context) throws NoSuchAlgorithmException {
        Enumeration<NetworkInterface> networkInterfaces;
        NetworkInterface networkInterfaceNextElement;
        String name;
        OOlIO0l oOlIO0l;
        byte[] bArrIll;
        byte[] bArrIll2;
        byte[] bArrCopyOf;
        List list;
        PackageManager packageManager;
        String packageName;
        Iterator it;
        int i;
        Signature[] signatureArr;
        ArrayList arrayList;
        int length;
        PackageInfo packageInfo;
        SigningInfo signingInfo;
        Signature[] signingCertificateHistory;
        int length2;
        PackageManager packageManager2;
        String[] strArr;
        int length3;
        int i2;
        String str;
        AbstractC0000a.OO0(context, "context");
        if (!AbstractC0000a.lI(context.getPackageName(), "com.goat.app")) {
            return new OOlIO0l("apk_bad_package", "Gói ứng dụng không hợp lệ — vui lòng cài bản GOAT chính thức");
        }
        if ((context.getApplicationInfo().flags & 2) != 0) {
            return new OOlIO0l("apk_debuggable", "Phát hiện bản cài đặt đã bị bật chế độ gỡ lỗi — vui lòng tải bản GOAT chính thức");
        }
        OOlIO0l oOlIO0lO0O = O0O();
        if (oOlIO0lO0O != null) {
            return oOlIO0lO0O;
        }
        int i3 = 0;
        try {
            Object systemService = context.getSystemService("connectivity");
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            if (connectivityManager != null) {
                Network activeNetwork = connectivityManager.getActiveNetwork();
                NetworkCapabilities networkCapabilities = activeNetwork != null ? connectivityManager.getNetworkCapabilities(activeNetwork) : null;
                if (networkCapabilities == null || !networkCapabilities.hasTransport(4)) {
                    networkInterfaces = NetworkInterface.getNetworkInterfaces();
                    if (networkInterfaces == null) {
                        while (true) {
                            if (!networkInterfaces.hasMoreElements()) {
                                networkInterfaceNextElement = networkInterfaces.nextElement();
                                name = networkInterfaceNextElement.getName();
                                if (name != null) {
                                    Locale locale = Locale.US;
                                    AbstractC0000a.O0O(locale, "US");
                                    String lowerCase = name.toLowerCase(locale);
                                    AbstractC0000a.O0O(lowerCase, "toLowerCase(...)");
                                    if (networkInterfaceNextElement.isUp()) {
                                        continue;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    packageManager2 = context.getPackageManager();
                    strArr = lIl;
                    length3 = strArr.length;
                    i2 = 0;
                    while (true) {
                        if (i2 < length3) {
                            str = null;
                            break;
                        }
                        str = strArr[i2];
                        if (Build.VERSION.SDK_INT >= 33) {
                            packageManager2.getPackageInfo(str, 0);
                            break;
                        }
                        packageManager2.getPackageInfo(str, PackageManager.PackageInfoFlags.of(0L));
                        break;
                    }
                    if (str == null) {
                        oOlIO0l = new OOlIO0l("apk_packet_sniffer", "Phát hiện công cụ bắt gói mạng đang chạy (" + str + ") — vui lòng tắt trước khi dùng GOAT");
                    }
                }
                if (oOlIO0l != null) {
                    return oOlIO0l;
                }
                if (O0() == null) {
                    return new OOlIO0l("apk_pins_missing", "Cấu hình bảo mật ứng dụng bị hỏng — vui lòng cài lại bản chính thức");
                }
                bArrIll = Ill(AbstractC0000a.f37O0, AbstractC0000a.OO);
                if (bArrIll == null) {
                    bArrIll = null;
                } else {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                    byte[] bytes = "goat-cert-v1|".getBytes(llO0.Il);
                    AbstractC0000a.O0O(bytes, "getBytes(...)");
                    messageDigest.update(bytes);
                    messageDigest.update(bArrIll);
                    byte[] bArrDigest = messageDigest.digest();
                    AbstractC0000a.O0O(bArrDigest, "digest(...)");
                    bArrCopyOf = Arrays.copyOf(bArrDigest, 16);
                    AbstractC0000a.O0O(bArrCopyOf, "copyOf(...)");
                    if (!II(bArrCopyOf, bArrIll2)) {
                        bArrIll = null;
                    }
                }
                if (bArrIll == null) {
                    return new OOlIO0l("apk_cert_config_missing", "Cấu hình chữ ký ứng dụng bị hỏng — vui lòng cài lại bản chính thức");
                }
                if (bArrIll.length == 32) {
                    list = lIllIl.Il;
                    packageManager = context.getPackageManager();
                    packageName = context.getPackageName();
                    i = Build.VERSION.SDK_INT;
                    if (i >= 28) {
                        if (i >= 33) {
                            packageInfo = packageManager.getPackageInfo(packageName, PackageManager.PackageInfoFlags.of(134217728L));
                        } else {
                            packageInfo = packageManager.getPackageInfo(packageName, 134217728);
                        }
                        signingInfo = packageInfo.signingInfo;
                        if (signingInfo != null) {
                            if (signingInfo.hasMultipleSigners()) {
                                signingCertificateHistory = signingInfo.getApkContentsSigners();
                            } else {
                                signingCertificateHistory = signingInfo.getSigningCertificateHistory();
                            }
                            if (signingCertificateHistory != null) {
                                arrayList = new ArrayList(signingCertificateHistory.length);
                                length2 = signingCertificateHistory.length;
                                while (i3 < length2) {
                                    byte[] byteArray = signingCertificateHistory[i3].toByteArray();
                                    AbstractC0000a.O0O(byteArray, "toByteArray(...)");
                                    arrayList.add(IIl(byteArray));
                                    i3++;
                                }
                                list = arrayList;
                            }
                        }
                    } else {
                        signatureArr = packageManager.getPackageInfo(packageName, 64).signatures;
                        if (signatureArr != null) {
                            arrayList = new ArrayList(signatureArr.length);
                            length = signatureArr.length;
                            while (i3 < length) {
                                byte[] byteArray2 = signatureArr[i3].toByteArray();
                                AbstractC0000a.O0O(byteArray2, "toByteArray(...)");
                                arrayList.add(IIl(byteArray2));
                                i3++;
                            }
                            list = arrayList;
                        }
                    }
                    if (!list.isEmpty()) {
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (II((byte[]) it.next(), bArrIll)) {
                            }
                        }
                    }
                    return new OOlIO0l("apk_bad_signature", "Chữ ký ứng dụng không hợp lệ (APK đã bị chỉnh sửa/đóng gói lại) — vui lòng tải bản GOAT chính thức");
                }
                return null;
            }
            try {
                networkInterfaces = NetworkInterface.getNetworkInterfaces();
                if (networkInterfaces == null) {
                    while (true) {
                        if (!networkInterfaces.hasMoreElements()) {
                            networkInterfaceNextElement = networkInterfaces.nextElement();
                            name = networkInterfaceNextElement.getName();
                            if (name != null) {
                                Locale locale2 = Locale.US;
                                AbstractC0000a.O0O(locale2, "US");
                                String lowerCase2 = name.toLowerCase(locale2);
                                AbstractC0000a.O0O(lowerCase2, "toLowerCase(...)");
                                if (networkInterfaceNextElement.isUp() && (f1.O0IlO0(lowerCase2, "tun", false) || f1.O0IlO0(lowerCase2, "ppp", false))) {
                                    packageManager2 = context.getPackageManager();
                                    strArr = lIl;
                                    length3 = strArr.length;
                                    i2 = 0;
                                    while (true) {
                                        if (i2 < length3) {
                                            str = null;
                                            break;
                                        }
                                        str = strArr[i2];
                                        try {
                                            if (Build.VERSION.SDK_INT >= 33) {
                                                packageManager2.getPackageInfo(str, 0);
                                                break;
                                            }
                                            packageManager2.getPackageInfo(str, PackageManager.PackageInfoFlags.of(0L));
                                            break;
                                        } catch (Throwable unused) {
                                            i2++;
                                        }
                                    }
                                    if (str == null) {
                                        oOlIO0l = new OOlIO0l("apk_packet_sniffer", "Phát hiện công cụ bắt gói mạng đang chạy (" + str + ") — vui lòng tắt trước khi dùng GOAT");
                                    }
                                    if (oOlIO0l != null) {
                                        return oOlIO0l;
                                    }
                                    if (O0() == null) {
                                        return new OOlIO0l("apk_pins_missing", "Cấu hình bảo mật ứng dụng bị hỏng — vui lòng cài lại bản chính thức");
                                    }
                                    bArrIll = Ill(AbstractC0000a.f37O0, AbstractC0000a.OO);
                                    if (bArrIll == null && (bArrIll2 = Ill(AbstractC0000a.IlI, AbstractC0000a.lIl)) != null && bArrIll2.length == 16) {
                                        MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-256");
                                        byte[] bytes2 = "goat-cert-v1|".getBytes(llO0.Il);
                                        AbstractC0000a.O0O(bytes2, "getBytes(...)");
                                        messageDigest2.update(bytes2);
                                        messageDigest2.update(bArrIll);
                                        byte[] bArrDigest2 = messageDigest2.digest();
                                        AbstractC0000a.O0O(bArrDigest2, "digest(...)");
                                        bArrCopyOf = Arrays.copyOf(bArrDigest2, 16);
                                        AbstractC0000a.O0O(bArrCopyOf, "copyOf(...)");
                                        if (!II(bArrCopyOf, bArrIll2)) {
                                            bArrIll = null;
                                        }
                                    } else {
                                        bArrIll = null;
                                    }
                                    if (bArrIll == null) {
                                        return new OOlIO0l("apk_cert_config_missing", "Cấu hình chữ ký ứng dụng bị hỏng — vui lòng cài lại bản chính thức");
                                    }
                                    if (bArrIll.length == 32) {
                                        list = lIllIl.Il;
                                        packageManager = context.getPackageManager();
                                        packageName = context.getPackageName();
                                        try {
                                            i = Build.VERSION.SDK_INT;
                                            if (i >= 28) {
                                                if (i >= 33) {
                                                    packageInfo = packageManager.getPackageInfo(packageName, PackageManager.PackageInfoFlags.of(134217728L));
                                                } else {
                                                    packageInfo = packageManager.getPackageInfo(packageName, 134217728);
                                                }
                                                signingInfo = packageInfo.signingInfo;
                                                if (signingInfo != null) {
                                                    if (signingInfo.hasMultipleSigners()) {
                                                        signingCertificateHistory = signingInfo.getApkContentsSigners();
                                                    } else {
                                                        signingCertificateHistory = signingInfo.getSigningCertificateHistory();
                                                    }
                                                    if (signingCertificateHistory != null) {
                                                        arrayList = new ArrayList(signingCertificateHistory.length);
                                                        length2 = signingCertificateHistory.length;
                                                        while (i3 < length2) {
                                                            byte[] byteArray3 = signingCertificateHistory[i3].toByteArray();
                                                            AbstractC0000a.O0O(byteArray3, "toByteArray(...)");
                                                            arrayList.add(IIl(byteArray3));
                                                            i3++;
                                                        }
                                                        list = arrayList;
                                                    }
                                                }
                                            } else {
                                                signatureArr = packageManager.getPackageInfo(packageName, 64).signatures;
                                                if (signatureArr != null) {
                                                    arrayList = new ArrayList(signatureArr.length);
                                                    length = signatureArr.length;
                                                    while (i3 < length) {
                                                        byte[] byteArray4 = signatureArr[i3].toByteArray();
                                                        AbstractC0000a.O0O(byteArray4, "toByteArray(...)");
                                                        arrayList.add(IIl(byteArray4));
                                                        i3++;
                                                    }
                                                    list = arrayList;
                                                }
                                            }
                                        } catch (Throwable unused2) {
                                        }
                                        if (!list.isEmpty()) {
                                            it = list.iterator();
                                            while (it.hasNext()) {
                                                if (II((byte[]) it.next(), bArrIll)) {
                                                }
                                            }
                                        }
                                        return new OOlIO0l("apk_bad_signature", "Chữ ký ứng dụng không hợp lệ (APK đã bị chỉnh sửa/đóng gói lại) — vui lòng tải bản GOAT chính thức");
                                    }
                                    return null;
                                }
                            }
                        }
                    }
                }
            } catch (Throwable unused3) {
            }
        } catch (Throwable unused4) {
        }
        oOlIO0l = null;
        if (oOlIO0l != null) {
            return oOlIO0l;
        }
        if (O0() == null) {
            return new OOlIO0l("apk_pins_missing", "Cấu hình bảo mật ứng dụng bị hỏng — vui lòng cài lại bản chính thức");
        }
        bArrIll = Ill(AbstractC0000a.f37O0, AbstractC0000a.OO);
        if (bArrIll == null) {
            bArrIll = null;
        } else {
            MessageDigest messageDigest3 = MessageDigest.getInstance("SHA-256");
            byte[] bytes3 = "goat-cert-v1|".getBytes(llO0.Il);
            AbstractC0000a.O0O(bytes3, "getBytes(...)");
            messageDigest3.update(bytes3);
            messageDigest3.update(bArrIll);
            byte[] bArrDigest3 = messageDigest3.digest();
            AbstractC0000a.O0O(bArrDigest3, "digest(...)");
            bArrCopyOf = Arrays.copyOf(bArrDigest3, 16);
            AbstractC0000a.O0O(bArrCopyOf, "copyOf(...)");
            if (!II(bArrCopyOf, bArrIll2)) {
                bArrIll = null;
            }
        }
        if (bArrIll == null) {
            return new OOlIO0l("apk_cert_config_missing", "Cấu hình chữ ký ứng dụng bị hỏng — vui lòng cài lại bản chính thức");
        }
        if (bArrIll.length == 32) {
            list = lIllIl.Il;
            packageManager = context.getPackageManager();
            packageName = context.getPackageName();
            i = Build.VERSION.SDK_INT;
            if (i >= 28) {
                if (i >= 33) {
                    packageInfo = packageManager.getPackageInfo(packageName, PackageManager.PackageInfoFlags.of(134217728L));
                } else {
                    packageInfo = packageManager.getPackageInfo(packageName, 134217728);
                }
                signingInfo = packageInfo.signingInfo;
                if (signingInfo != null) {
                    if (signingInfo.hasMultipleSigners()) {
                        signingCertificateHistory = signingInfo.getApkContentsSigners();
                    } else {
                        signingCertificateHistory = signingInfo.getSigningCertificateHistory();
                    }
                    if (signingCertificateHistory != null) {
                        arrayList = new ArrayList(signingCertificateHistory.length);
                        length2 = signingCertificateHistory.length;
                        while (i3 < length2) {
                            byte[] byteArray5 = signingCertificateHistory[i3].toByteArray();
                            AbstractC0000a.O0O(byteArray5, "toByteArray(...)");
                            arrayList.add(IIl(byteArray5));
                            i3++;
                        }
                        list = arrayList;
                    }
                }
            } else {
                signatureArr = packageManager.getPackageInfo(packageName, 64).signatures;
                if (signatureArr != null) {
                    arrayList = new ArrayList(signatureArr.length);
                    length = signatureArr.length;
                    while (i3 < length) {
                        byte[] byteArray6 = signatureArr[i3].toByteArray();
                        AbstractC0000a.O0O(byteArray6, "toByteArray(...)");
                        arrayList.add(IIl(byteArray6));
                        i3++;
                    }
                    list = arrayList;
                }
            }
            if (!list.isEmpty()) {
                it = list.iterator();
                while (it.hasNext()) {
                    if (II((byte[]) it.next(), bArrIll)) {
                    }
                }
            }
            return new OOlIO0l("apk_bad_signature", "Chữ ký ứng dụng không hợp lệ (APK đã bị chỉnh sửa/đóng gói lại) — vui lòng tải bản GOAT chính thức");
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public static M0 lIl(String str, byte[] bArr) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArrIll;
        byte[] bArrLl = ll();
        if (bArrLl == null) {
            return null;
        }
        byte[] bArrIll2 = Ill(AbstractC0000a.lIlI, AbstractC0000a.IIll);
        if (bArrIll2 == null || (bArrIll = Ill(AbstractC0000a.llII, AbstractC0000a.IlII)) == null || bArrIll.length != 16) {
            bArrIll2 = null;
        } else {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = "goat-box-pub-v1|".getBytes(llO0.Il);
            AbstractC0000a.O0O(bytes, "getBytes(...)");
            messageDigest.update(bytes);
            messageDigest.update(bArrIll2);
            byte[] bArrDigest = messageDigest.digest();
            AbstractC0000a.O0O(bArrDigest, "digest(...)");
            byte[] bArrCopyOf = Arrays.copyOf(bArrDigest, 16);
            AbstractC0000a.O0O(bArrCopyOf, "copyOf(...)");
            if (!II(bArrCopyOf, bArrIll) || bArrIll2.length != 32) {
                bArrIll2 = null;
            }
        }
        if (bArrIll2 == null) {
            return null;
        }
        long jCurrentTimeMillis = II.get() + (System.currentTimeMillis() / 1000);
        byte[] bArr2 = new byte[32];
        SecureRandom secureRandom = lI;
        secureRandom.nextBytes(bArr2);
        byte[] bArrOO0 = OO0(bArr2, IlI);
        byte[] bArrOO1 = OO0(bArr2, bArrIll2);
        String string = X0.llO0IlI("POST").toString();
        Locale locale = Locale.US;
        AbstractC0000a.O0O(locale, "US");
        String upperCase = string.toUpperCase(locale);
        AbstractC0000a.O0O(upperCase, "toUpperCase(...)");
        String strValueOf = String.valueOf(jCurrentTimeMillis);
        MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-256");
        Charset charset = llO0.Il;
        byte[] bytes2 = "goat-box-req-v1|".getBytes(charset);
        AbstractC0000a.O0O(bytes2, "getBytes(...)");
        messageDigest2.update(bytes2);
        messageDigest2.update(bArrOO1);
        messageDigest2.update(bArrLl);
        byte[] bytes3 = (upperCase + "|" + str + "|" + strValueOf).getBytes(charset);
        AbstractC0000a.O0O(bytes3, "getBytes(...)");
        messageDigest2.update(bytes3);
        byte[] bArrDigest2 = messageDigest2.digest();
        MessageDigest messageDigest3 = MessageDigest.getInstance("SHA-256");
        byte[] bytes4 = "goat-box-resp-v1|".getBytes(charset);
        AbstractC0000a.O0O(bytes4, "getBytes(...)");
        messageDigest3.update(bytes4);
        messageDigest3.update(bArrOO1);
        messageDigest3.update(bArrLl);
        byte[] bytes5 = (upperCase + "|" + str + "|" + strValueOf).getBytes(charset);
        AbstractC0000a.O0O(bytes5, "getBytes(...)");
        messageDigest3.update(bytes5);
        byte[] bArrDigest3 = messageDigest3.digest();
        byte[] bytes6 = ("goat-enc-v1|" + upperCase + "|" + str + "|" + strValueOf + "|" + lI(bArrOO0)).getBytes(charset);
        AbstractC0000a.O0O(bytes6, "getBytes(...)");
        byte[] bArr3 = new byte[12];
        secureRandom.nextBytes(bArr3);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, new SecretKeySpec(bArrDigest2, "AES"), new GCMParameterSpec(128, bArr3));
        cipher.updateAAD(bytes6);
        byte[] bArrDoFinal = cipher.doFinal(bArr);
        byte[] bArrArray = ByteBuffer.allocate(bArrDoFinal.length + 53).put((byte) 1).putLong(jCurrentTimeMillis).put(bArrOO0).put(bArr3).put(bArrDoFinal).array();
        AbstractC0000a.Ill(bArrArray);
        AbstractC0000a.Ill(bArrDigest3);
        return new M0(bArrArray, bArrDigest3, bytes6);
    }

    public static byte[] ll() throws NoSuchAlgorithmException {
        byte[] bArrIll;
        byte[] bArrIll2 = Ill(AbstractC0000a.O0O, AbstractC0000a.OO0);
        if (bArrIll2 == null || (bArrIll = Ill(AbstractC0000a.O00, AbstractC0000a.IlIl)) == null || bArrIll.length != 16) {
            return null;
        }
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = "goat-app-proof-v1|".getBytes(llO0.Il);
        AbstractC0000a.O0O(bytes, "getBytes(...)");
        messageDigest.update(bytes);
        messageDigest.update(bArrIll2);
        byte[] bArrDigest = messageDigest.digest();
        AbstractC0000a.O0O(bArrDigest, "digest(...)");
        byte[] bArrCopyOf = Arrays.copyOf(bArrDigest, 16);
        AbstractC0000a.O0O(bArrCopyOf, "copyOf(...)");
        if (II(bArrCopyOf, bArrIll) && bArrIll2.length == 32) {
            return bArrIll2;
        }
        return null;
    }

    public static void llI(long j, String str) {
        String string;
        Long lIlIlO0;
        long jLongValue = (str == null || (string = X0.llO0IlI(str).toString()) == null || (lIlIlO0 = e1.IlIlO0(string)) == null) ? 0L : lIlIlO0.longValue();
        if (jLongValue >= 1700000000) {
            j = jLongValue;
        }
        if (j >= 1700000000) {
            II.set(j - (System.currentTimeMillis() / 1000));
        }
    }
}
