package O0;

import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class IlO0l {
    public final int II;
    public final boolean Il;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final long f17O0;
    public final String OO;
    public final int lI;
    public final long ll;

    public IlO0l(boolean z, int i, int i2, long j, long j2, String str) {
        AbstractC0000a.OO0(str, "lastTriggeredSlotKey");
        this.Il = z;
        this.lI = i;
        this.II = i2;
        this.ll = j;
        this.f17O0 = j2;
        this.OO = str;
    }

    public static IlO0l Il(IlO0l ilO0l, boolean z, int i, int i2, long j, long j2, String str, int i3) {
        boolean z2 = (i3 & 1) != 0 ? ilO0l.Il : z;
        int i4 = (i3 & 2) != 0 ? ilO0l.lI : i;
        int i5 = (i3 & 4) != 0 ? ilO0l.II : i2;
        long j3 = (i3 & 8) != 0 ? ilO0l.ll : j;
        long j4 = (i3 & 16) != 0 ? ilO0l.f17O0 : j2;
        String str2 = (i3 & 32) != 0 ? ilO0l.OO : str;
        ilO0l.getClass();
        AbstractC0000a.OO0(str2, "lastTriggeredSlotKey");
        return new IlO0l(z2, i4, i5, j3, j4, str2);
    }

    public final IlO0l II() {
        return Il(this, false, AbstractC0000a.lIll(this.lI, 0, 23), AbstractC0000a.lIll(this.II, 0, 59), 0L, 0L, null, 57);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IlO0l)) {
            return false;
        }
        IlO0l ilO0l = (IlO0l) obj;
        return this.Il == ilO0l.Il && this.lI == ilO0l.lI && this.II == ilO0l.II && this.ll == ilO0l.ll && this.f17O0 == ilO0l.f17O0 && AbstractC0000a.lI(this.OO, ilO0l.OO);
    }

    public final int hashCode() {
        return this.OO.hashCode() + ((Long.hashCode(this.f17O0) + ((Long.hashCode(this.ll) + Ill.Il(this.II, Ill.Il(this.lI, Boolean.hashCode(this.Il) * 31, 31), 31)) * 31)) * 31);
    }

    public final String lI() {
        return String.format(Locale.US, "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(AbstractC0000a.lIll(this.lI, 0, 23)), Integer.valueOf(AbstractC0000a.lIll(this.II, 0, 59))}, 2));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DailyScheduleConfig(enabled=");
        sb.append(this.Il);
        sb.append(", hour=");
        sb.append(this.lI);
        sb.append(", minute=");
        sb.append(this.II);
        sb.append(", nextTriggerAtMs=");
        sb.append(this.ll);
        sb.append(", lastTriggeredAtMs=");
        sb.append(this.f17O0);
        sb.append(", lastTriggeredSlotKey=");
        return Ill.II(sb, this.OO, ")");
    }
}
