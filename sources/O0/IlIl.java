package O0;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public abstract class IlIl extends AbstractC0000a {
    public static void IIlIlI(Object[] objArr, Object[] objArr2, int i, int i2, int i3) {
        AbstractC0000a.OO0(objArr, "<this>");
        AbstractC0000a.OO0(objArr2, "destination");
        System.arraycopy(objArr, i2, objArr2, i, i3 - i2);
    }

    public static String llIlIl(byte[] bArr, IIlO0I iIlO0I) {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i = 0;
        for (byte b : bArr) {
            i++;
            if (i > 1) {
                sb.append((CharSequence) "");
            }
            sb.append((CharSequence) iIlO0I.lI(Byte.valueOf(b)));
        }
        sb.append((CharSequence) "");
        String string = sb.toString();
        AbstractC0000a.O0O(string, "toString(...)");
        return string;
    }
}
