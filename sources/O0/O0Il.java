package O0;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public abstract class O0Il extends O0O0O {
    public static List IIllIl(ArrayList arrayList, Comparator comparator) {
        if (arrayList.size() <= 1) {
            return OO0O0O(arrayList);
        }
        Object[] array = arrayList.toArray(new Object[0]);
        AbstractC0000a.OO0(array, "<this>");
        if (array.length > 1) {
            Arrays.sort(array, comparator);
        }
        List listAsList = Arrays.asList(array);
        AbstractC0000a.O0O(listAsList, "asList(...)");
        return listAsList;
    }

    public static Object IIllO0(List list) {
        AbstractC0000a.OO0(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    public static ArrayList IlIlII(Collection collection, Object obj) {
        AbstractC0000a.OO0(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    public static List IlIlO0(ArrayList arrayList) {
        return OO0O0O(new LinkedHashSet(arrayList));
    }

    public static final void O0IlO0(Iterable iterable, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, IIlO0I iIlO0I) {
        AbstractC0000a.OO0(iterable, "<this>");
        AbstractC0000a.OO0(charSequence, "separator");
        AbstractC0000a.OO0(charSequence2, "prefix");
        AbstractC0000a.OO0(charSequence3, "postfix");
        AbstractC0000a.OO0(charSequence4, "truncated");
        sb.append(charSequence2);
        int i2 = 0;
        for (Object obj : iterable) {
            i2++;
            if (i2 > 1) {
                sb.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            } else {
                AbstractC0000a.Il(sb, obj, iIlO0I);
            }
        }
        if (i >= 0 && i2 > i) {
            sb.append(charSequence4);
        }
        sb.append(charSequence3);
    }

    public static List O0O0OO(List list, int i) {
        AbstractC0000a.OO0(list, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return lIllIl.Il;
        }
        int size = list.size();
        if (i >= size) {
            return OO0O0O(list);
        }
        if (i == 1) {
            if (list.isEmpty()) {
                throw new NoSuchElementException("List is empty.");
            }
            return AbstractC0000a.O0O0O(list.get(OOlI.IIlIlI(list)));
        }
        ArrayList arrayList = new ArrayList(i);
        if (list instanceof RandomAccess) {
            for (int i2 = size - i; i2 < size; i2++) {
                arrayList.add(list.get(i2));
            }
        } else {
            ListIterator listIterator = list.listIterator(size - i);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    public static List OO0O0O(Iterable iterable) {
        ArrayList arrayList;
        AbstractC0000a.OO0(iterable, "<this>");
        boolean z = iterable instanceof Collection;
        if (z) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size == 0) {
                return lIllIl.Il;
            }
            if (size != 1) {
                return new ArrayList(collection);
            }
            return AbstractC0000a.O0O0O(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
        }
        if (z) {
            arrayList = new ArrayList((Collection) iterable);
        } else {
            arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        return OOlI.O0O0Il(arrayList);
    }

    public static String OOlIO0(Iterable iterable, String str, String str2, String str3, IIlO0I iIlO0I, int i) {
        if ((i & 1) != 0) {
            str = ", ";
        }
        String str4 = str;
        String str5 = (i & 2) != 0 ? "" : str2;
        String str6 = (i & 4) != 0 ? "" : str3;
        if ((i & 32) != 0) {
            iIlO0I = null;
        }
        AbstractC0000a.OO0(iterable, "<this>");
        AbstractC0000a.OO0(str4, "separator");
        AbstractC0000a.OO0(str5, "prefix");
        AbstractC0000a.OO0(str6, "postfix");
        StringBuilder sb = new StringBuilder();
        O0IlO0(iterable, sb, str4, str5, str6, -1, "...", iIlO0I);
        String string = sb.toString();
        AbstractC0000a.O0O(string, "toString(...)");
        return string;
    }

    public static List lIlIO0(List list, int i) {
        AbstractC0000a.OO0(list, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return OO0O0O(list);
        }
        int size = list.size() - i;
        if (size <= 0) {
            return lIllIl.Il;
        }
        if (size == 1) {
            if (list.isEmpty()) {
                throw new NoSuchElementException("List is empty.");
            }
            return AbstractC0000a.O0O0O(list.get(OOlI.IIlIlI(list)));
        }
        ArrayList arrayList = new ArrayList(size);
        if (list instanceof RandomAccess) {
            int size2 = list.size();
            while (i < size2) {
                arrayList.add(list.get(i));
                i++;
            }
        } else {
            ListIterator listIterator = list.listIterator(i);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    public static ArrayList lIlIll(List list, Iterable iterable) {
        AbstractC0000a.OO0(iterable, "elements");
        boolean z = iterable instanceof Collection;
        if (z) {
            Collection collection = (Collection) iterable;
            ArrayList arrayList = new ArrayList(collection.size() + list.size());
            arrayList.addAll(list);
            arrayList.addAll(collection);
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(list);
        if (z) {
            arrayList2.addAll((Collection) iterable);
        } else {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList2.add(it.next());
            }
        }
        return arrayList2;
    }

    public static Object llIIO0(List list, int i) {
        if (i < 0 || i > OOlI.IIlIlI(list)) {
            return null;
        }
        return list.get(i);
    }

    public static List llIIlI(Iterable iterable, int i) {
        Object next;
        AbstractC0000a.OO0(iterable, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return lIllIl.Il;
        }
        if (iterable instanceof Collection) {
            if (i >= ((Collection) iterable).size()) {
                return OO0O0O(iterable);
            }
            if (i == 1) {
                if (iterable instanceof List) {
                    next = IIllO0((List) iterable);
                } else {
                    Iterator it = iterable.iterator();
                    if (!it.hasNext()) {
                        throw new NoSuchElementException("Collection is empty.");
                    }
                    next = it.next();
                }
                return AbstractC0000a.O0O0O(next);
            }
        }
        ArrayList arrayList = new ArrayList(i);
        Iterator it2 = iterable.iterator();
        int i2 = 0;
        while (it2.hasNext()) {
            arrayList.add(it2.next());
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return OOlI.O0O0Il(arrayList);
    }
}
