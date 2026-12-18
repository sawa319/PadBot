package O0;

import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class M0 {
    public final byte[] II;
    public final byte[] Il;
    public final byte[] lI;

    public M0(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.Il = bArr;
        this.lI = bArr2;
        this.II = bArr3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof M0)) {
            return false;
        }
        M0 m0 = (M0) obj;
        return AbstractC0000a.lI(this.Il, m0.Il) && AbstractC0000a.lI(this.lI, m0.lI) && AbstractC0000a.lI(this.II, m0.II);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.II) + ((Arrays.hashCode(this.lI) + (Arrays.hashCode(this.Il) * 31)) * 31);
    }

    public final String toString() {
        String string = Arrays.toString(this.Il);
        String string2 = Arrays.toString(this.lI);
        String string3 = Arrays.toString(this.II);
        StringBuilder sb = new StringBuilder("SealedAppEnvelope(wireBody=");
        sb.append(string);
        sb.append(", respKey=");
        sb.append(string2);
        sb.append(", aad=");
        return Ill.II(sb, string3, ")");
    }
}
