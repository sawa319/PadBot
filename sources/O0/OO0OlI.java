package O0;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class OO0OlI extends O0 implements O0O0Il, Serializable {
    public final Enum[] Il;

    public OO0OlI(Enum[] enumArr) {
        AbstractC0000a.OO0(enumArr, "entries");
        this.Il = enumArr;
    }

    @Override // O0.O0
    public final int Il() {
        return this.Il.length;
    }

    @Override // O0.O0, java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r6 = (Enum) obj;
        AbstractC0000a.OO0(r6, "element");
        int iOrdinal = r6.ordinal();
        Enum[] enumArr = this.Il;
        AbstractC0000a.OO0(enumArr, "<this>");
        return ((iOrdinal < 0 || iOrdinal > enumArr.length - 1) ? null : enumArr[iOrdinal]) == r6;
    }

    @Override // java.util.List
    public final Object get(int i) {
        Enum[] enumArr = this.Il;
        int length = enumArr.length;
        if (i >= 0 && i < length) {
            return enumArr[i];
        }
        throw new IndexOutOfBoundsException("index: " + i + ", size: " + length);
    }

    @Override // O0.O0, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r5 = (Enum) obj;
        AbstractC0000a.OO0(r5, "element");
        int iOrdinal = r5.ordinal();
        Enum[] enumArr = this.Il;
        AbstractC0000a.OO0(enumArr, "<this>");
        if (((iOrdinal < 0 || iOrdinal > enumArr.length + (-1)) ? null : enumArr[iOrdinal]) == r5) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // O0.O0, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r2 = (Enum) obj;
        AbstractC0000a.OO0(r2, "element");
        return indexOf(r2);
    }
}
