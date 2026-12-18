package O0;

import java.io.File;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class lIlIll implements Iterator {
    public final ArrayDeque II;
    public W0 Il;
    public Object lI;
    public final /* synthetic */ IlO0lI ll;

    public lIlIll(IlO0lI ilO0lI) {
        this.ll = ilO0lI;
        this.Il = W0.lI;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.II = arrayDeque;
        if (((File) ilO0lI.lI).isDirectory()) {
            arrayDeque.push(Il((File) ilO0lI.lI));
        } else {
            if (!((File) ilO0lI.lI).isFile()) {
                this.Il = W0.II;
                return;
            }
            File file = (File) ilO0lI.lI;
            AbstractC0000a.OO0(file, "rootFile");
            arrayDeque.push(new OOlIO0(file));
        }
    }

    public final llIIO0 Il(File file) {
        int iOrdinal = ((llIIlI) this.ll.II).ordinal();
        if (iOrdinal == 0) {
            return new IlIlII(this, file);
        }
        if (iOrdinal == 1) {
            return new O0IlO0(this, file);
        }
        throw new C0019j0();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        File file;
        W0 w0 = this.Il;
        W0 w1 = W0.ll;
        if (w0 == w1) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int iOrdinal = w0.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 2) {
            this.Il = w1;
            while (true) {
                ArrayDeque arrayDeque = this.II;
                IIllIl iIllIl = (IIllIl) arrayDeque.peek();
                if (iIllIl != null) {
                    File fileIl = iIllIl.Il();
                    if (fileIl != null) {
                        if (!fileIl.equals(iIllIl.Il) && fileIl.isDirectory()) {
                            int size = arrayDeque.size();
                            this.ll.getClass();
                            if (size < Integer.MAX_VALUE) {
                                arrayDeque.push(Il(fileIl));
                            }
                        }
                        file = fileIl;
                        break;
                    }
                    arrayDeque.pop();
                } else {
                    file = null;
                    break;
                }
            }
            if (file != null) {
                this.lI = file;
                this.Il = W0.Il;
            } else {
                this.Il = W0.II;
            }
            if (this.Il == W0.Il) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.Il = W0.lI;
        return this.lI;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
