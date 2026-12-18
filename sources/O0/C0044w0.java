package O0;

import com.goat.app.RootStatus;
import java.io.IOException;

/* JADX INFO: renamed from: O0.w0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class C0044w0 {
    public final int II;
    public final RootStatus Il;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final IOException f55O0;
    public final String lI;
    public final long ll;

    public C0044w0(RootStatus rootStatus, String str, int i, long j, IOException iOException) {
        AbstractC0000a.OO0(rootStatus, "status");
        this.Il = rootStatus;
        this.lI = str;
        this.II = i;
        this.ll = j;
        this.f55O0 = iOException;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0044w0)) {
            return false;
        }
        C0044w0 c0044w0 = (C0044w0) obj;
        return this.Il == c0044w0.Il && AbstractC0000a.lI(this.lI, c0044w0.lI) && this.II == c0044w0.II && this.ll == c0044w0.ll && AbstractC0000a.lI(this.f55O0, c0044w0.f55O0);
    }

    public final int hashCode() {
        int iHashCode = (Long.hashCode(this.ll) + Ill.Il(this.II, Ill.lI(this.Il.hashCode() * 31, 31, this.lI), 31)) * 31;
        IOException iOException = this.f55O0;
        return iHashCode + (iOException == null ? 0 : iOException.hashCode());
    }

    public final String toString() {
        return "SingleProbeOutcome(status=" + this.Il + ", output=" + this.lI + ", exitCode=" + this.II + ", elapsedMs=" + this.ll + ", ioError=" + this.f55O0 + ")";
    }
}
