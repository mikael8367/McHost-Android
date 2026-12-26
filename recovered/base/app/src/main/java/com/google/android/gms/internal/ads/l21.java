package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.io.File;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l21 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f10016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f10017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f10018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final jt1 f10019d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a41 f10020e;

    public l21(Context context, SharedPreferences sharedPreferences, jt1 jt1Var, a41 a41Var) {
        this.f10018c = sharedPreferences;
        File dir = context.getDir("pccache2", 0);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        this.f10016a = dir;
        File dir2 = context.getDir("tmppccache2", 0);
        if (dir2.exists() && !dir2.isDirectory()) {
            dir2.delete();
        }
        if (!dir2.exists()) {
            dir2.mkdirs();
        }
        this.f10017b = dir2;
        this.f10019d = jt1Var;
        this.f10020e = a41Var;
    }

    public final void a(h01 h01Var, byte[] bArr, byte[] bArr2) {
        String strZ = h01Var.z().z();
        boolean zIsEmpty = TextUtils.isEmpty(strZ);
        a41 a41Var = this.f10020e;
        if (!zIsEmpty && bArr2.length != 0) {
            File file = this.f10017b;
            bp1.Q(file);
            file.mkdirs();
            File fileG = bp1.G(file, strZ);
            fileG.getClass();
            fileG.mkdirs();
            File fileK = bp1.k(file, strZ, "pcam.jar");
            fileK.getClass();
            if (bArr == null || bArr.length <= 0 || bp1.B(fileK, bArr)) {
                File fileK2 = bp1.k(file, strZ, "pcbc");
                fileK2.getClass();
                if (bp1.B(fileK2, bArr2)) {
                    String strZ2 = h01Var.z().z();
                    if (!TextUtils.isEmpty(strZ2)) {
                        File fileK3 = bp1.k(file, strZ2, "pcam.jar");
                        fileK3.getClass();
                        File fileK4 = bp1.k(file, strZ2, "pcbc");
                        fileK4.getClass();
                        File fileK5 = bp1.k(c(), strZ2, "pcam.jar");
                        fileK5.getClass();
                        File fileK6 = bp1.k(c(), strZ2, "pcbc");
                        fileK6.getClass();
                        if (fileK3.exists() && !fileK3.renameTo(fileK5)) {
                            a41Var.b(15318);
                        } else if (fileK4.exists() && fileK4.renameTo(fileK6)) {
                            h01 h01VarB = b(1);
                            SharedPreferences.Editor editorEdit = this.f10018c.edit();
                            if (h01VarB != null && !h01Var.z().z().equals(h01VarB.z().z())) {
                                editorEdit.putString(d(), b9.b.b(h01VarB.b()));
                            }
                            editorEdit.putString(e(), b9.b.b(h01Var.b()));
                            if (!editorEdit.commit()) {
                                a41Var.b(15320);
                            }
                        } else {
                            a41Var.b(15319);
                        }
                    }
                    HashSet hashSet = new HashSet();
                    h01 h01VarB2 = b(1);
                    if (h01VarB2 != null) {
                        hashSet.add(h01VarB2.z().z());
                    }
                    h01 h01VarB3 = b(2);
                    if (h01VarB3 != null) {
                        hashSet.add(h01VarB3.z().z());
                    }
                    File[] fileArrListFiles = c().listFiles();
                    if (fileArrListFiles != null) {
                        for (File file2 : fileArrListFiles) {
                            String name = file2.getName();
                            if (!hashSet.contains(name)) {
                                File fileG2 = bp1.G(c(), name);
                                fileG2.getClass();
                                bp1.Q(fileG2);
                            }
                        }
                        return;
                    }
                    return;
                }
            }
        }
        a41Var.b(15316);
    }

    public final h01 b(int i4) {
        SharedPreferences sharedPreferences = this.f10018c;
        String string = i4 == 1 ? sharedPreferences.getString(e(), null) : sharedPreferences.getString(d(), null);
        if (!TextUtils.isEmpty(string)) {
            try {
                byte[] bArrN = b9.b.n(string);
                h01 h01VarD = h01.D(qo1.t(bArrN, 0, bArrN.length));
                String strZ = h01VarD.z().z();
                File fileK = bp1.k(c(), strZ, "pcam.jar");
                if (fileK == null) {
                    throw null;
                }
                if (!fileK.exists() && (fileK = bp1.k(c(), strZ, "pcam")) == null) {
                    throw null;
                }
                File fileK2 = bp1.k(c(), strZ, "pcbc");
                if (fileK2 == null) {
                    throw null;
                }
                if (fileK.exists() && fileK2.exists()) {
                    return h01VarD;
                }
            } catch (qp1 unused) {
                this.f10020e.b(15317);
                return null;
            }
        }
        return null;
    }

    public final File c() {
        File file = new File(this.f10016a, Integer.toString(((lh) this.f10019d.zzb()).f10224a));
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }

    public final String d() {
        int i4 = ((lh) this.f10019d.zzb()).f10224a;
        return s.f0.m(i4, "FBAMTD", new StringBuilder(String.valueOf(i4).length() + 6));
    }

    public final String e() {
        int i4 = ((lh) this.f10019d.zzb()).f10224a;
        return s.f0.m(i4, "LATMTD", new StringBuilder(String.valueOf(i4).length() + 6));
    }
}
