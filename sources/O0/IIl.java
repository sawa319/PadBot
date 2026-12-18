package O0;

import android.net.http.X509TrustManagerExtensions;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class IIl implements X509TrustManager {
    public final /* synthetic */ String II;
    public final /* synthetic */ X509TrustManager Il;
    public final /* synthetic */ X509TrustManagerExtensions lI;
    public final /* synthetic */ List ll;

    public IIl(X509TrustManager x509TrustManager, X509TrustManagerExtensions x509TrustManagerExtensions, String str, ArrayList arrayList) {
        this.Il = x509TrustManager;
        this.lI = x509TrustManagerExtensions;
        this.II = str;
        this.ll = arrayList;
    }

    @Override // javax.net.ssl.X509TrustManager
    public final void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        this.Il.checkClientTrusted(x509CertificateArr, str);
    }

    @Override // javax.net.ssl.X509TrustManager
    public final void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        if (x509CertificateArr == null || x509CertificateArr.length == 0) {
            throw new CertificateException("Empty server certificate chain");
        }
        int length = x509CertificateArr.length;
        X509Certificate[] x509CertificateArr2 = new X509Certificate[length];
        boolean z = false;
        for (int i = 0; i < length; i++) {
            x509CertificateArr2[i] = x509CertificateArr[i];
        }
        if (str == null) {
            str = "RSA";
        }
        X509TrustManagerExtensions x509TrustManagerExtensions = this.lI;
        String str2 = this.II;
        Iterator<X509Certificate> it = x509TrustManagerExtensions.checkServerTrusted(x509CertificateArr2, str, str2).iterator();
        while (it.hasNext()) {
            PublicKey publicKey = it.next().getPublicKey();
            byte[] encoded = publicKey != null ? publicKey.getEncoded() : null;
            if (encoded != null) {
                byte[] bArrIIl = llI.IIl(encoded);
                Iterator it2 = this.ll.iterator();
                while (it2.hasNext()) {
                    if (llI.II(bArrIIl, (byte[]) it2.next())) {
                        z = true;
                        break;
                    }
                }
                if (z) {
                    break;
                }
            }
        }
        if (z) {
            return;
        }
        throw new CertificateException("TLS certificate SPKI pin mismatch for " + str2);
    }

    @Override // javax.net.ssl.X509TrustManager
    public final X509Certificate[] getAcceptedIssuers() {
        X509Certificate[] acceptedIssuers = this.Il.getAcceptedIssuers();
        AbstractC0000a.O0O(acceptedIssuers, "getAcceptedIssuers(...)");
        return acceptedIssuers;
    }
}
