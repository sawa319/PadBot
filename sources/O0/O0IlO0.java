package O0;

import java.io.File;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class O0IlO0 extends llIIO0 {
    public File[] II;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public boolean f25O0;
    public final /* synthetic */ lIlIll OO;
    public boolean lI;
    public int ll;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O0IlO0(lIlIll lilill, File file) {
        super(file);
        AbstractC0000a.OO0(file, "rootDir");
        this.OO = lilill;
    }

    @Override // O0.IIllIl
    public final File Il() {
        boolean z = this.f25O0;
        File file = this.Il;
        lIlIll lilill = this.OO;
        if (!z && this.II == null) {
            lilill.ll.getClass();
            File[] fileArrListFiles = file.listFiles();
            this.II = fileArrListFiles;
            if (fileArrListFiles == null) {
                lilill.ll.getClass();
                this.f25O0 = true;
            }
        }
        File[] fileArr = this.II;
        if (fileArr != null) {
            int i = this.ll;
            AbstractC0000a.Ill(fileArr);
            if (i < fileArr.length) {
                File[] fileArr2 = this.II;
                AbstractC0000a.Ill(fileArr2);
                int i2 = this.ll;
                this.ll = i2 + 1;
                return fileArr2[i2];
            }
        }
        if (this.lI) {
            lilill.ll.getClass();
            return null;
        }
        this.lI = true;
        return file;
    }
}
