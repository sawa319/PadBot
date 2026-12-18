package O0;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public abstract class llO0 {
    public static final Charset Il;
    public static final Charset lI;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        AbstractC0000a.O0O(charsetForName, "forName(...)");
        Il = charsetForName;
        AbstractC0000a.O0O(Charset.forName("UTF-16"), "forName(...)");
        AbstractC0000a.O0O(Charset.forName("UTF-16BE"), "forName(...)");
        AbstractC0000a.O0O(Charset.forName("UTF-16LE"), "forName(...)");
        AbstractC0000a.O0O(Charset.forName("US-ASCII"), "forName(...)");
        Charset charsetForName2 = Charset.forName("ISO-8859-1");
        AbstractC0000a.O0O(charsetForName2, "forName(...)");
        lI = charsetForName2;
    }
}
