package O0;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: O0.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class C0009e0 extends O0 {
    public final /* synthetic */ int Il = 0;
    public final Object lI;

    public C0009e0(C0011f0 c0011f0) {
        this.lI = c0011f0;
    }

    @Override // O0.O0
    public final int Il() {
        switch (this.Il) {
            case 0:
                return ((C0011f0) this.lI).Il.groupCount() + 1;
            default:
                return ((List) this.lI).size();
        }
    }

    @Override // O0.O0, java.util.List, java.util.Collection
    public /* bridge */ boolean contains(Object obj) {
        switch (this.Il) {
            case 0:
                if (obj instanceof String) {
                    return super.contains((String) obj);
                }
                return false;
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        switch (this.Il) {
            case 0:
                String strGroup = ((C0011f0) this.lI).Il.group(i);
                return strGroup == null ? "" : strGroup;
            default:
                if (new O0IlO0I(0, OOlI.IIlIlI(this), 1).Il(i)) {
                    return ((List) this.lI).get(OOlI.IIlIlI(this) - i);
                }
                throw new IndexOutOfBoundsException("Element index " + i + " must be in range [" + new O0IlO0I(0, OOlI.IIlIlI(this), 1) + "].");
        }
    }

    @Override // O0.O0, java.util.List
    public /* bridge */ int indexOf(Object obj) {
        switch (this.Il) {
            case 0:
                if (obj instanceof String) {
                    return super.indexOf((String) obj);
                }
                return -1;
            default:
                return super.indexOf(obj);
        }
    }

    @Override // O0.O0, java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        switch (this.Il) {
            case 1:
                return new C0042v0(this, 0);
            default:
                return super.iterator();
        }
    }

    @Override // O0.O0, java.util.List
    public /* bridge */ int lastIndexOf(Object obj) {
        switch (this.Il) {
            case 0:
                if (obj instanceof String) {
                    return super.lastIndexOf((String) obj);
                }
                return -1;
            default:
                return super.lastIndexOf(obj);
        }
    }

    @Override // O0.O0, java.util.List
    public ListIterator listIterator() {
        switch (this.Il) {
            case 1:
                return new C0042v0(this, 0);
            default:
                return super.listIterator();
        }
    }

    public C0009e0(List list) {
        this.lI = list;
    }

    @Override // O0.O0, java.util.List
    public ListIterator listIterator(int i) {
        switch (this.Il) {
            case 1:
                return new C0042v0(this, i);
            default:
                return super.listIterator(i);
        }
    }
}
