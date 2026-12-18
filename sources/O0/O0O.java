package O0;

import java.io.File;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class O0O extends AbstractC0004c implements IIlO0I {
    public final /* synthetic */ int Il;
    public static final O0O lI = new O0O(0);
    public static final O0O II = new O0O(1);
    public static final O0O ll = new O0O(2);

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public static final O0O f26O0 = new O0O(3);
    public static final O0O OO = new O0O(4);
    public static final O0O IlI = new O0O(5);
    public static final O0O lIl = new O0O(6);
    public static final O0O IIl = new O0O(7);
    public static final O0O llI = new O0O(8);
    public static final O0O Ill = new O0O(9);
    public static final O0O lII = new O0O(10);
    public static final O0O O0O = new O0O(11);
    public static final O0O OO0 = new O0O(12);
    public static final O0O O00 = new O0O(13);
    public static final O0O IlIl = new O0O(14);
    public static final O0O lIlI = new O0O(15);
    public static final O0O IIll = new O0O(16);
    public static final O0O llII = new O0O(17);
    public static final O0O IlII = new O0O(18);
    public static final O0O lIll = new O0O(19);
    public static final O0O O0O0 = new O0O(20);
    public static final O0O OO0O = new O0O(21);
    public static final O0O O0OO = new O0O(22);
    public static final O0O IlO0 = new O0O(23);
    public static final O0O lI0O = new O0O(24);

    public /* synthetic */ O0O(int i) {
        this.Il = i;
    }

    @Override // O0.IIlO0I
    public final Object lI(Object obj) {
        String str = null;
        byte b = 0;
        switch (this.Il) {
            case 0:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 1:
                IIO0 iio0 = (IIO0) obj;
                AbstractC0000a.OO0(iio0, "cur");
                lIlI lili = iio0.Ill;
                return IIO0.Il(iio0, false, false, false, 0, 0, 0, 0, null, null, null, lIlI.Il(lili, 0, false, IlO0l.Il(lili.OO.II(), false, 0, 0, 0L, 0L, null, 55), null, 95), null, null, 7167);
            case 2:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 3:
                String str2 = (String) obj;
                AbstractC0000a.OO0(str2, "line");
                try {
                    return new JSONObject(str2);
                } catch (Exception unused) {
                    return null;
                }
            case 4:
                File file = (File) obj;
                AbstractC0000a.OO0(file, "it");
                String name = file.getName();
                AbstractC0000a.O0O(name, "getName(...)");
                return name;
            case 5:
                IIO0 iio1 = (IIO0) obj;
                AbstractC0000a.OO0(iio1, "cur");
                return (iio1.Il || iio1.lI || iio1.II) ? IIO0.Il(iio1, false, false, false, 0, 0, 0, 0, "Sẵn sàng", null, null, null, null, null, 8056) : iio1;
            case 6:
                IIO0 iio2 = (IIO0) obj;
                AbstractC0000a.OO0(iio2, "cur");
                return IIO0.Il(iio2, false, false, false, 0, 0, 0, 0, null, null, null, null, null, null, 8071);
            case 7:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 8:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 9:
                return String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 10:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 11:
                IIO0 iio3 = (IIO0) obj;
                AbstractC0000a.OO0(iio3, "cur");
                return IIO0.Il(iio3, false, false, false, 0, 0, 0, 0, null, null, null, lIlI.Il(iio3.Ill, 0, false, null, "", 63), null, null, 7167);
            case 12:
                IIO0 iio4 = (IIO0) obj;
                AbstractC0000a.OO0(iio4, "cur");
                return IIO0.Il(iio4, false, false, false, 0, 0, 0, 0, null, null, null, null, new C0007d0(b == true ? 1 : 0, iio4.lII.lII, 6143, str), null, 6143);
            case 13:
                IIO0 iio5 = (IIO0) obj;
                AbstractC0000a.OO0(iio5, "cur");
                return IIO0.Il(iio5, false, false, false, 0, 0, 0, 0, null, "", null, null, null, null, 7935);
            case 14:
                IIO0 iio6 = (IIO0) obj;
                AbstractC0000a.OO0(iio6, "cur");
                return IIO0.Il(iio6, false, false, false, 0, 0, 0, 0, null, "", "", null, null, null, 7423);
            case 15:
                IIO0 iio7 = (IIO0) obj;
                AbstractC0000a.OO0(iio7, "cur");
                return IIO0.Il(iio7, false, false, false, 0, 0, 0, 0, null, null, "", null, null, null, 7679);
            case 16:
                IIO0 iio8 = (IIO0) obj;
                AbstractC0000a.OO0(iio8, "cur");
                return (iio8.Il || iio8.lI || iio8.II) ? IIO0.Il(iio8, false, false, false, 0, 0, 0, 0, "Sẵn sàng", null, null, null, null, null, 8056) : iio8;
            case 17:
                IIO0 iio9 = (IIO0) obj;
                AbstractC0000a.OO0(iio9, "cur");
                return IIO0.Il(iio9, false, false, false, 0, 0, 0, 0, "Sẵn sàng", "", "", null, null, null, 7288);
            case 18:
                IIO0 iio10 = (IIO0) obj;
                AbstractC0000a.OO0(iio10, "cur");
                return IIO0.Il(iio10, false, false, false, 0, 0, 0, 0, null, null, null, lIlI.Il(iio10.Ill, 0, false, null, null, 111), null, null, 7167);
            case 19:
                IIO0 iio11 = (IIO0) obj;
                AbstractC0000a.OO0(iio11, "cur");
                return IIO0.Il(iio11, false, false, false, 0, 0, 0, 0, null, null, null, lIlI.Il(iio11.Ill, 0, true, null, null, 111), null, null, 7167);
            case 20:
                return "echo -900 > /proc/" + ((Number) obj).intValue() + "/oom_score_adj";
            case 21:
                IIO0 iio12 = (IIO0) obj;
                AbstractC0000a.OO0(iio12, "cur");
                return IIO0.Il(iio12, true, false, false, 0, 0, 0, 0, "Đang khởi động...", null, null, null, null, null, 8056);
            case 22:
                IIO0 iio13 = (IIO0) obj;
                AbstractC0000a.OO0(iio13, "cur");
                return IIO0.Il(iio13, false, false, false, 0, 0, 0, 0, "Lỗi: thiếu libgoat_core.so", null, null, null, null, O0Il.O0O0OO(O0Il.IlIlII(iio13.O0O, "[ERR] Thiếu binary libgoat_core.so"), 40), 3960);
            case 23:
                String str3 = (String) obj;
                List list = H0.llII;
                AbstractC0000a.Ill(str3);
                return AbstractC0000a.OO0OO0(str3);
            default:
                return Boolean.valueOf(obj == null);
        }
    }
}
