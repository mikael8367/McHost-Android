package com.google.android.gms.internal.ads;

import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class sy0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12996b;

    public static void a(String str) {
        if (str.equalsIgnoreCase(":memory:")) {
            return;
        }
        int length = str.length() - 1;
        int i4 = 0;
        boolean z2 = false;
        while (i4 <= length) {
            boolean z8 = kotlin.jvm.internal.m.g(str.charAt(!z2 ? i4 : length), 32) <= 0;
            if (z2) {
                if (!z8) {
                    break;
                } else {
                    length--;
                }
            } else if (z8) {
                i4++;
            } else {
                z2 = true;
            }
        }
        if (str.subSequence(i4, length + 1).toString().length() == 0) {
            return;
        }
        Log.w("SupportSQLite", "deleting the database file: ".concat(str));
        try {
            SQLiteDatabase.deleteDatabase(new File(str));
        } catch (Exception e10) {
            Log.w("SupportSQLite", "delete failed: ", e10);
        }
    }

    public static String h(int i4) {
        char c10 = (char) ((i4 >> 24) & 255);
        char c11 = (char) ((i4 >> 16) & 255);
        char c12 = (char) ((i4 >> 8) & 255);
        char c13 = (char) (i4 & 255);
        StringBuilder sb2 = new StringBuilder(l.c.b(String.valueOf(c10).length(), String.valueOf(c11).length(), String.valueOf(c12).length(), String.valueOf(c13).length()));
        sb2.append(c10);
        sb2.append(c11);
        sb2.append(c12);
        sb2.append(c13);
        return sb2.toString();
    }

    public abstract void c(i5.c cVar);

    public abstract void d(i5.c cVar, int i4, int i10);

    public abstract void e(i5.c cVar);

    public abstract void f(i5.c cVar, int i4, int i10);

    public boolean g() {
        return i(1);
    }

    public boolean i(int i4) {
        return (this.f12996b & i4) == i4;
    }

    public String toString() {
        switch (this.f12995a) {
            case 0:
                return h(this.f12996b);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ sy0(int i4, int i10) {
        this.f12995a = i10;
        this.f12996b = i4;
    }

    public void b(i5.c cVar) {
    }
}
