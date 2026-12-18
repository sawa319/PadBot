package com.goat.app;

import O0.AbstractC0000a;
import O0.O0O0OO;
import O0.X0;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class ApkFileProvider extends ContentProvider {
    public static final /* synthetic */ int Il = 0;

    public final File Il(Uri uri) {
        String path;
        String strOOlIlIl;
        File file;
        Context context = getContext();
        if (context == null || !AbstractC0000a.lI(uri.getAuthority(), AbstractC0000a.II(context)) || (path = uri.getPath()) == null || (strOOlIlIl = X0.OOlIlIl(path, '/')) == null) {
            return null;
        }
        if (strOOlIlIl.equals("goat.apk")) {
            file = new File(new File(context.getCacheDir(), "updates"), "goat.apk");
        } else {
            Pattern patternCompile = Pattern.compile("reports/incident-[a-f0-9-]{36}\\.zip");
            AbstractC0000a.O0O(patternCompile, "compile(...)");
            if (!patternCompile.matcher(strOOlIlIl).matches()) {
                return null;
            }
            file = new File(new File(context.getCacheDir(), "diagnostic-reports"), X0.O0O0O0O(strOOlIlIl, '/'));
        }
        if (file.isFile()) {
            return file;
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        AbstractC0000a.OO0(uri, "uri");
        throw new UnsupportedOperationException("Read-only provider");
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        AbstractC0000a.OO0(uri, "uri");
        File fileIl = Il(uri);
        if (fileIl == null) {
            return null;
        }
        return O0O0OO.O0O0Il(fileIl).equals("zip") ? "application/zip" : "application/vnd.android.package-archive";
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        AbstractC0000a.OO0(uri, "uri");
        throw new UnsupportedOperationException("Read-only provider");
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public final ParcelFileDescriptor openFile(Uri uri, String str) throws FileNotFoundException {
        AbstractC0000a.OO0(uri, "uri");
        AbstractC0000a.OO0(str, "mode");
        if (!str.equals("r")) {
            throw new SecurityException("Read-only provider");
        }
        File fileIl = Il(uri);
        if (fileIl != null) {
            ParcelFileDescriptor parcelFileDescriptorOpen = ParcelFileDescriptor.open(fileIl, 268435456);
            AbstractC0000a.O0O(parcelFileDescriptorOpen, "open(...)");
            return parcelFileDescriptorOpen;
        }
        throw new FileNotFoundException("APK not found: " + uri);
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        AbstractC0000a.OO0(uri, "uri");
        File fileIl = Il(uri);
        if (fileIl == null) {
            return null;
        }
        if (strArr == null) {
            strArr = new String[]{"_display_name", "_size"};
        }
        MatrixCursor matrixCursor = new MatrixCursor(strArr, 1);
        int length = strArr.length;
        Object[] objArr = new Object[length];
        for (int i = 0; i < length; i++) {
            String str3 = strArr[i];
            objArr[i] = AbstractC0000a.lI(str3, "_display_name") ? fileIl.getName() : AbstractC0000a.lI(str3, "_size") ? Long.valueOf(fileIl.length()) : null;
        }
        matrixCursor.addRow(objArr);
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        AbstractC0000a.OO0(uri, "uri");
        throw new UnsupportedOperationException("Read-only provider");
    }
}
