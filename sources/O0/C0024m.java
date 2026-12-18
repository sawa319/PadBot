package O0;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: renamed from: O0.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class C0024m extends OO implements RandomAccess, Serializable {
    public static final C0024m IlI;
    public int II;
    public Object[] Il;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final C0024m f52O0;
    public final C0024m OO;
    public final int lI;
    public boolean ll;

    static {
        C0024m c0024m = new C0024m(0);
        c0024m.ll = true;
        IlI = c0024m;
    }

    public C0024m() {
        this(10);
    }

    public final Object IIl(int i) {
        ((AbstractList) this).modCount++;
        C0024m c0024m = this.f52O0;
        if (c0024m != null) {
            Object objIIl = c0024m.IIl(i);
            this.II--;
            return objIIl;
        }
        Object[] objArr = this.Il;
        Object obj = objArr[i];
        int i2 = this.II;
        int i3 = this.lI;
        IlIl.IIlIlI(objArr, objArr, i, i + 1, i2 + i3);
        Object[] objArr2 = this.Il;
        int i4 = (i3 + this.II) - 1;
        AbstractC0000a.OO0(objArr2, "<this>");
        objArr2[i4] = null;
        this.II--;
        return obj;
    }

    @Override // O0.OO
    public final int Il() {
        OO();
        return this.II;
    }

    public final void IlI() {
        C0024m c0024m;
        if (this.ll || ((c0024m = this.OO) != null && c0024m.ll)) {
            throw new UnsupportedOperationException();
        }
    }

    public final int Ill(int i, int i2, Collection collection, boolean z) {
        int iIll;
        C0024m c0024m = this.f52O0;
        if (c0024m != null) {
            iIll = c0024m.Ill(i, i2, collection, z);
        } else {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i2) {
                int i5 = i + i3;
                if (collection.contains(this.Il[i5]) == z) {
                    Object[] objArr = this.Il;
                    i3++;
                    objArr[i4 + i] = objArr[i5];
                    i4++;
                } else {
                    i3++;
                }
            }
            int i6 = i2 - i4;
            Object[] objArr2 = this.Il;
            IlIl.IIlIlI(objArr2, objArr2, i + i4, i2 + i, this.II);
            Object[] objArr3 = this.Il;
            int i7 = this.II;
            AbstractC0000a.OO0(objArr3, "<this>");
            for (int i8 = i7 - i6; i8 < i7; i8++) {
                objArr3[i8] = null;
            }
            iIll = i6;
        }
        if (iIll > 0) {
            ((AbstractList) this).modCount++;
        }
        this.II -= iIll;
        return iIll;
    }

    public final void O0(int i, Object obj) {
        ((AbstractList) this).modCount++;
        C0024m c0024m = this.f52O0;
        if (c0024m == null) {
            lIl(i, 1);
            this.Il[i] = obj;
        } else {
            c0024m.O0(i, obj);
            this.Il = c0024m.Il;
            this.II++;
        }
    }

    public final void OO() {
        C0024m c0024m = this.OO;
        if (c0024m != null && ((AbstractList) c0024m).modCount != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        IlI();
        OO();
        int i2 = this.II;
        if (i >= 0 && i <= i2) {
            O0(this.lI + i, obj);
            return;
        }
        throw new IndexOutOfBoundsException("index: " + i + ", size: " + i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        AbstractC0000a.OO0(collection, "elements");
        IlI();
        OO();
        int i2 = this.II;
        if (i >= 0 && i <= i2) {
            int size = collection.size();
            ll(this.lI + i, collection, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException("index: " + i + ", size: " + i2);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        IlI();
        OO();
        llI(this.lI, this.II);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        OO();
        if (obj != this) {
            if (!(obj instanceof List)) {
                return false;
            }
            List list = (List) obj;
            Object[] objArr = this.Il;
            int i = this.II;
            if (i != list.size()) {
                return false;
            }
            for (int i2 = 0; i2 < i; i2++) {
                if (!AbstractC0000a.lI(objArr[this.lI + i2], list.get(i2))) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        OO();
        int i2 = this.II;
        if (i >= 0 && i < i2) {
            return this.Il[this.lI + i];
        }
        throw new IndexOutOfBoundsException("index: " + i + ", size: " + i2);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        OO();
        Object[] objArr = this.Il;
        int i = this.II;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[this.lI + i2];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        OO();
        for (int i = 0; i < this.II; i++) {
            if (AbstractC0000a.lI(this.Il[this.lI + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        OO();
        return this.II == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // O0.OO
    public final Object lI(int i) {
        IlI();
        OO();
        int i2 = this.II;
        if (i >= 0 && i < i2) {
            return IIl(this.lI + i);
        }
        throw new IndexOutOfBoundsException("index: " + i + ", size: " + i2);
    }

    public final void lIl(int i, int i2) {
        int i3 = this.II + i2;
        if (i3 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.Il;
        if (i3 > objArr.length) {
            int length = objArr.length;
            int i4 = length + (length >> 1);
            if (i4 - i3 < 0) {
                i4 = i3;
            }
            if (i4 - 2147483639 > 0) {
                i4 = i3 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            Object[] objArrCopyOf = Arrays.copyOf(objArr, i4);
            AbstractC0000a.O0O(objArrCopyOf, "copyOf(...)");
            this.Il = objArrCopyOf;
        }
        Object[] objArr2 = this.Il;
        IlIl.IIlIlI(objArr2, objArr2, i + i2, i, this.lI + this.II);
        this.II += i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        OO();
        for (int i = this.II - 1; i >= 0; i--) {
            if (AbstractC0000a.lI(this.Il[this.lI + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    public final void ll(int i, Collection collection, int i2) {
        ((AbstractList) this).modCount++;
        C0024m c0024m = this.f52O0;
        if (c0024m != null) {
            c0024m.ll(i, collection, i2);
            this.Il = c0024m.Il;
            this.II += i2;
        } else {
            lIl(i, i2);
            Iterator it = collection.iterator();
            for (int i3 = 0; i3 < i2; i3++) {
                this.Il[i + i3] = it.next();
            }
        }
    }

    public final void llI(int i, int i2) {
        if (i2 > 0) {
            ((AbstractList) this).modCount++;
        }
        C0024m c0024m = this.f52O0;
        if (c0024m != null) {
            c0024m.llI(i, i2);
        } else {
            Object[] objArr = this.Il;
            IlIl.IIlIlI(objArr, objArr, i, i + i2, this.II);
            Object[] objArr2 = this.Il;
            int i3 = this.II;
            AbstractC0000a.OO0(objArr2, "<this>");
            for (int i4 = i3 - i2; i4 < i3; i4++) {
                objArr2[i4] = null;
            }
        }
        this.II -= i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        IlI();
        OO();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            lI(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        AbstractC0000a.OO0(collection, "elements");
        IlI();
        OO();
        return Ill(this.lI, this.II, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        AbstractC0000a.OO0(collection, "elements");
        IlI();
        OO();
        return Ill(this.lI, this.II, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        IlI();
        OO();
        int i2 = this.II;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException("index: " + i + ", size: " + i2);
        }
        Object[] objArr = this.Il;
        int i3 = this.lI;
        Object obj2 = objArr[i3 + i];
        objArr[i3 + i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        AbstractC0000a.IlIl(i, i2, this.II);
        Object[] objArr = this.Il;
        int i3 = this.lI + i;
        int i4 = i2 - i;
        boolean z = this.ll;
        C0024m c0024m = this.OO;
        return new C0024m(objArr, i3, i4, z, this, c0024m == null ? this : c0024m);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        OO();
        Object[] objArr = this.Il;
        int i = this.II;
        int i2 = this.lI;
        int i3 = i + i2;
        AbstractC0000a.OO0(objArr, "<this>");
        AbstractC0000a.OO0O(i3, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i2, i3);
        AbstractC0000a.O0O(objArrCopyOfRange, "copyOfRange(...)");
        return objArrCopyOfRange;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        OO();
        Object[] objArr = this.Il;
        int i = this.II;
        StringBuilder sb = new StringBuilder((i * 3) + 2);
        sb.append("[");
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[this.lI + i2];
            if (obj == this) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        String string = sb.toString();
        AbstractC0000a.O0O(string, "toString(...)");
        return string;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0024m(int i) {
        this(new Object[i], 0, 0, false, null, null);
        if (i < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.".toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        OO();
        int i2 = this.II;
        if (i >= 0 && i <= i2) {
            return new C0022l(this, i);
        }
        throw new IndexOutOfBoundsException("index: " + i + ", size: " + i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        AbstractC0000a.OO0(objArr, "destination");
        OO();
        int length = objArr.length;
        int i = this.II;
        int i2 = this.lI;
        if (length < i) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(this.Il, i2, i + i2, objArr.getClass());
            AbstractC0000a.O0O(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }
        IlIl.IIlIlI(this.Il, objArr, 0, i2, i + i2);
        int i3 = this.II;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        IlI();
        OO();
        O0(this.lI + this.II, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        AbstractC0000a.OO0(collection, "elements");
        IlI();
        OO();
        int size = collection.size();
        ll(this.lI + this.II, collection, size);
        return size > 0;
    }

    public C0024m(Object[] objArr, int i, int i2, boolean z, C0024m c0024m, C0024m c0024m2) {
        this.Il = objArr;
        this.lI = i;
        this.II = i2;
        this.ll = z;
        this.f52O0 = c0024m;
        this.OO = c0024m2;
        if (c0024m != null) {
            ((AbstractList) this).modCount = ((AbstractList) c0024m).modCount;
        }
    }
}
