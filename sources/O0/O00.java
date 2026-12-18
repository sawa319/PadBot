package O0;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class O00 extends OO {
    public static final Object[] ll = new Object[0];
    public int II;
    public int Il;
    public Object[] lI = ll;

    public final void II(Object obj) {
        O0(Il() + 1);
        this.lI[IlI(Il() + this.Il)] = obj;
        this.II = Il() + 1;
    }

    @Override // O0.OO
    public final int Il() {
        return this.II;
    }

    public final int IlI(int i) {
        Object[] objArr = this.lI;
        return i >= objArr.length ? i - objArr.length : i;
    }

    public final void O0(int i) {
        if (i < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.lI;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == ll) {
            if (i < 10) {
                i = 10;
            }
            this.lI = new Object[i];
            return;
        }
        int length = objArr.length;
        int i2 = length + (length >> 1);
        if (i2 - i < 0) {
            i2 = i;
        }
        if (i2 - 2147483639 > 0) {
            i2 = i > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i2];
        IlIl.IIlIlI(objArr, objArr2, 0, this.Il, objArr.length);
        Object[] objArr3 = this.lI;
        int length2 = objArr3.length;
        int i3 = this.Il;
        IlIl.IIlIlI(objArr3, objArr2, length2 - i3, 0, i3);
        this.Il = 0;
        this.lI = objArr2;
    }

    public final int OO(int i) {
        Object[] objArr = this.lI;
        AbstractC0000a.OO0(objArr, "<this>");
        if (i == objArr.length - 1) {
            return 0;
        }
        return i + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int length;
        int i2 = this.II;
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException("index: " + i + ", size: " + i2);
        }
        if (i == i2) {
            II(obj);
            return;
        }
        int i3 = i2 + 1;
        if (i == 0) {
            O0(i3);
            int length2 = this.Il;
            if (length2 == 0) {
                Object[] objArr = this.lI;
                AbstractC0000a.OO0(objArr, "<this>");
                length2 = objArr.length;
            }
            int i4 = length2 - 1;
            this.Il = i4;
            this.lI[i4] = obj;
            this.II++;
            return;
        }
        O0(i3);
        int iIlI = IlI(this.Il + i);
        int i5 = this.II;
        if (i < ((i5 + 1) >> 1)) {
            if (iIlI == 0) {
                Object[] objArr2 = this.lI;
                AbstractC0000a.OO0(objArr2, "<this>");
                length = objArr2.length - 1;
            } else {
                length = iIlI - 1;
            }
            int length3 = this.Il;
            if (length3 == 0) {
                Object[] objArr3 = this.lI;
                AbstractC0000a.OO0(objArr3, "<this>");
                length3 = objArr3.length;
            }
            int i6 = length3 - 1;
            int i7 = this.Il;
            Object[] objArr4 = this.lI;
            if (length >= i7) {
                objArr4[i6] = objArr4[i7];
                IlIl.IIlIlI(objArr4, objArr4, i7, i7 + 1, length + 1);
            } else {
                IlIl.IIlIlI(objArr4, objArr4, i7 - 1, i7, objArr4.length);
                Object[] objArr5 = this.lI;
                objArr5[objArr5.length - 1] = objArr5[0];
                IlIl.IIlIlI(objArr5, objArr5, 0, 1, length + 1);
            }
            this.lI[length] = obj;
            this.Il = i6;
        } else {
            int iIlI2 = IlI(i5 + this.Il);
            Object[] objArr6 = this.lI;
            if (iIlI < iIlI2) {
                IlIl.IIlIlI(objArr6, objArr6, iIlI + 1, iIlI, iIlI2);
            } else {
                IlIl.IIlIlI(objArr6, objArr6, 1, 0, iIlI2);
                Object[] objArr7 = this.lI;
                objArr7[0] = objArr7[objArr7.length - 1];
                IlIl.IIlIlI(objArr7, objArr7, iIlI + 1, iIlI, objArr7.length - 1);
            }
            this.lI[iIlI] = obj;
        }
        this.II++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        AbstractC0000a.OO0(collection, "elements");
        int i2 = this.II;
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException("index: " + i + ", size: " + i2);
        }
        if (collection.isEmpty()) {
            return false;
        }
        int i3 = this.II;
        if (i == i3) {
            return addAll(collection);
        }
        O0(collection.size() + i3);
        int iIlI = IlI(this.II + this.Il);
        int iIlI2 = IlI(this.Il + i);
        int size = collection.size();
        if (i < ((this.II + 1) >> 1)) {
            int i4 = this.Il;
            int length = i4 - size;
            if (iIlI2 < i4) {
                Object[] objArr = this.lI;
                IlIl.IIlIlI(objArr, objArr, length, i4, objArr.length);
                Object[] objArr2 = this.lI;
                if (size >= iIlI2) {
                    IlIl.IIlIlI(objArr2, objArr2, objArr2.length - size, 0, iIlI2);
                } else {
                    IlIl.IIlIlI(objArr2, objArr2, objArr2.length - size, 0, size);
                    Object[] objArr3 = this.lI;
                    IlIl.IIlIlI(objArr3, objArr3, 0, size, iIlI2);
                }
            } else if (length >= 0) {
                Object[] objArr4 = this.lI;
                IlIl.IIlIlI(objArr4, objArr4, length, i4, iIlI2);
            } else {
                Object[] objArr5 = this.lI;
                length += objArr5.length;
                int i5 = iIlI2 - i4;
                int length2 = objArr5.length - length;
                if (length2 >= i5) {
                    IlIl.IIlIlI(objArr5, objArr5, length, i4, iIlI2);
                } else {
                    IlIl.IIlIlI(objArr5, objArr5, length, i4, i4 + length2);
                    Object[] objArr6 = this.lI;
                    IlIl.IIlIlI(objArr6, objArr6, 0, this.Il + length2, iIlI2);
                }
            }
            this.Il = length;
            iIlI2 -= size;
            if (iIlI2 < 0) {
                iIlI2 += this.lI.length;
            }
        } else {
            int length3 = iIlI2 + size;
            if (iIlI2 < iIlI) {
                int i6 = size + iIlI;
                Object[] objArr7 = this.lI;
                if (i6 <= objArr7.length) {
                    IlIl.IIlIlI(objArr7, objArr7, length3, iIlI2, iIlI);
                } else if (length3 >= objArr7.length) {
                    length3 -= objArr7.length;
                    IlIl.IIlIlI(objArr7, objArr7, length3, iIlI2, iIlI);
                } else {
                    int length4 = iIlI - (i6 - objArr7.length);
                    IlIl.IIlIlI(objArr7, objArr7, 0, length4, iIlI);
                    Object[] objArr8 = this.lI;
                    IlIl.IIlIlI(objArr8, objArr8, length3, iIlI2, length4);
                }
            } else {
                Object[] objArr9 = this.lI;
                IlIl.IIlIlI(objArr9, objArr9, size, 0, iIlI);
                Object[] objArr10 = this.lI;
                if (length3 >= objArr10.length) {
                    IlIl.IIlIlI(objArr10, objArr10, length3 - objArr10.length, iIlI2, objArr10.length);
                } else {
                    IlIl.IIlIlI(objArr10, objArr10, 0, objArr10.length - size, objArr10.length);
                    Object[] objArr11 = this.lI;
                    IlIl.IIlIlI(objArr11, objArr11, length3, iIlI2, objArr11.length - size);
                }
            }
        }
        ll(iIlI2, collection);
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        int iIlI = IlI(this.II + this.Il);
        int i = this.Il;
        if (i < iIlI) {
            Object[] objArr = this.lI;
            AbstractC0000a.OO0(objArr, "<this>");
            Arrays.fill(objArr, i, iIlI, (Object) null);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.lI;
            Arrays.fill(objArr2, this.Il, objArr2.length, (Object) null);
            Object[] objArr3 = this.lI;
            AbstractC0000a.OO0(objArr3, "<this>");
            Arrays.fill(objArr3, 0, iIlI, (Object) null);
        }
        this.Il = 0;
        this.II = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int iIl = Il();
        if (i >= 0 && i < iIl) {
            return this.lI[IlI(this.Il + i)];
        }
        throw new IndexOutOfBoundsException("index: " + i + ", size: " + iIl);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int iIlI = IlI(Il() + this.Il);
        int length = this.Il;
        if (length < iIlI) {
            while (length < iIlI) {
                if (!AbstractC0000a.lI(obj, this.lI[length])) {
                    length++;
                }
            }
            return -1;
        }
        if (length < iIlI) {
            return -1;
        }
        int length2 = this.lI.length;
        while (length < length2) {
            if (!AbstractC0000a.lI(obj, this.lI[length])) {
                length++;
            }
        }
        for (int i = 0; i < iIlI; i++) {
            if (AbstractC0000a.lI(obj, this.lI[i])) {
                length = i + this.lI.length;
            }
        }
        return -1;
        return length - this.Il;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return Il() == 0;
    }

    @Override // O0.OO
    public final Object lI(int i) {
        int i2 = this.II;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException("index: " + i + ", size: " + i2);
        }
        if (i == OOlI.IIlIlI(this)) {
            if (isEmpty()) {
                throw new NoSuchElementException("ArrayDeque is empty.");
            }
            int iIlI = IlI(OOlI.IIlIlI(this) + this.Il);
            Object[] objArr = this.lI;
            Object obj = objArr[iIlI];
            objArr[iIlI] = null;
            this.II--;
            return obj;
        }
        if (i == 0) {
            return lIl();
        }
        int iIlI2 = IlI(this.Il + i);
        Object[] objArr2 = this.lI;
        Object obj2 = objArr2[iIlI2];
        if (i < (this.II >> 1)) {
            int i3 = this.Il;
            if (iIlI2 >= i3) {
                IlIl.IIlIlI(objArr2, objArr2, i3 + 1, i3, iIlI2);
            } else {
                IlIl.IIlIlI(objArr2, objArr2, 1, 0, iIlI2);
                Object[] objArr3 = this.lI;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i4 = this.Il;
                IlIl.IIlIlI(objArr3, objArr3, i4 + 1, i4, objArr3.length - 1);
            }
            Object[] objArr4 = this.lI;
            int i5 = this.Il;
            objArr4[i5] = null;
            this.Il = OO(i5);
        } else {
            int iIlI3 = IlI(OOlI.IIlIlI(this) + this.Il);
            Object[] objArr5 = this.lI;
            int i6 = iIlI2 + 1;
            if (iIlI2 <= iIlI3) {
                IlIl.IIlIlI(objArr5, objArr5, iIlI2, i6, iIlI3 + 1);
            } else {
                IlIl.IIlIlI(objArr5, objArr5, iIlI2, i6, objArr5.length);
                Object[] objArr6 = this.lI;
                objArr6[objArr6.length - 1] = objArr6[0];
                IlIl.IIlIlI(objArr6, objArr6, 0, 1, iIlI3 + 1);
            }
            this.lI[iIlI3] = null;
        }
        this.II--;
        return obj2;
    }

    public final Object lIl() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        Object[] objArr = this.lI;
        int i = this.Il;
        Object obj = objArr[i];
        objArr[i] = null;
        this.Il = OO(i);
        this.II = Il() - 1;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int iIlI = IlI(this.II + this.Il);
        int i = this.Il;
        if (i < iIlI) {
            length = iIlI - 1;
            if (i <= length) {
                while (!AbstractC0000a.lI(obj, this.lI[length])) {
                    if (length != i) {
                        length--;
                    }
                }
                return length - this.Il;
            }
            return -1;
        }
        if (i > iIlI) {
            for (int i2 = iIlI - 1; -1 < i2; i2--) {
                if (AbstractC0000a.lI(obj, this.lI[i2])) {
                    length = i2 + this.lI.length;
                    return length - this.Il;
                }
            }
            Object[] objArr = this.lI;
            AbstractC0000a.OO0(objArr, "<this>");
            length = objArr.length - 1;
            int i3 = this.Il;
            if (i3 <= length) {
                while (!AbstractC0000a.lI(obj, this.lI[length])) {
                    if (length != i3) {
                        length--;
                    }
                }
                return length - this.Il;
            }
        }
        return -1;
    }

    public final void ll(int i, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.lI.length;
        while (i < length && it.hasNext()) {
            this.lI[i] = it.next();
            i++;
        }
        int i2 = this.Il;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.lI[i3] = it.next();
        }
        this.II = collection.size() + Il();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        lI(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int iIlI;
        AbstractC0000a.OO0(collection, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.lI.length != 0) {
            int iIlI2 = IlI(this.II + this.Il);
            int i = this.Il;
            if (i < iIlI2) {
                iIlI = i;
                while (i < iIlI2) {
                    Object obj = this.lI[i];
                    if (!collection.contains(obj)) {
                        this.lI[iIlI] = obj;
                        iIlI++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                Object[] objArr = this.lI;
                AbstractC0000a.OO0(objArr, "<this>");
                Arrays.fill(objArr, iIlI, iIlI2, (Object) null);
            } else {
                int length = this.lI.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.lI;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (!collection.contains(obj2)) {
                        this.lI[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                iIlI = IlI(i2);
                for (int i3 = 0; i3 < iIlI2; i3++) {
                    Object[] objArr3 = this.lI;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (!collection.contains(obj3)) {
                        this.lI[iIlI] = obj3;
                        iIlI = OO(iIlI);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                int length2 = iIlI - this.Il;
                if (length2 < 0) {
                    length2 += this.lI.length;
                }
                this.II = length2;
            }
        }
        return z;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int iIlI;
        AbstractC0000a.OO0(collection, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.lI.length != 0) {
            int iIlI2 = IlI(this.II + this.Il);
            int i = this.Il;
            if (i < iIlI2) {
                iIlI = i;
                while (i < iIlI2) {
                    Object obj = this.lI[i];
                    if (collection.contains(obj)) {
                        this.lI[iIlI] = obj;
                        iIlI++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                Object[] objArr = this.lI;
                AbstractC0000a.OO0(objArr, "<this>");
                Arrays.fill(objArr, iIlI, iIlI2, (Object) null);
            } else {
                int length = this.lI.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.lI;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        this.lI[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                iIlI = IlI(i2);
                for (int i3 = 0; i3 < iIlI2; i3++) {
                    Object[] objArr3 = this.lI;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        this.lI[iIlI] = obj3;
                        iIlI = OO(iIlI);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                int length2 = iIlI - this.Il;
                if (length2 < 0) {
                    length2 += this.lI.length;
                }
                this.II = length2;
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        int iIl = Il();
        if (i < 0 || i >= iIl) {
            throw new IndexOutOfBoundsException("index: " + i + ", size: " + iIl);
        }
        int iIlI = IlI(this.Il + i);
        Object[] objArr = this.lI;
        Object obj2 = objArr[iIlI];
        objArr[iIlI] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[Il()]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        AbstractC0000a.OO0(objArr, "array");
        int length = objArr.length;
        int i = this.II;
        if (length < i) {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i);
            AbstractC0000a.lII(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            objArr = (Object[]) objNewInstance;
        }
        int iIlI = IlI(this.II + this.Il);
        int i2 = this.Il;
        if (i2 < iIlI) {
            IlIl.IIlIlI(this.lI, objArr, 0, i2, iIlI);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.lI;
            IlIl.IIlIlI(objArr2, objArr, 0, this.Il, objArr2.length);
            Object[] objArr3 = this.lI;
            IlIl.IIlIlI(objArr3, objArr, objArr3.length - this.Il, 0, iIlI);
        }
        int i3 = this.II;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        AbstractC0000a.OO0(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        O0(collection.size() + Il());
        ll(IlI(Il() + this.Il), collection);
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        II(obj);
        return true;
    }
}
