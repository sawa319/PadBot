package O0;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public abstract /* synthetic */ class Ill {
    public static String II(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static int Il(int i, int i2, int i3) {
        return (Integer.hashCode(i) + i2) * i3;
    }

    public static int lI(int i, int i2, String str) {
        return (str.hashCode() + i) * i2;
    }
}
