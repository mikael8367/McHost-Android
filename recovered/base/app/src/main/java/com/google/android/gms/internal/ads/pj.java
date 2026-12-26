package com.google.android.gms.internal.ads;

import android.os.Environment;
import android.os.SystemClock;
import android.util.Base64;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class pj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b1.p f11663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ll f11664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f11665c;

    public pj() {
        this.f11664b = ml.K();
        this.f11665c = false;
        this.f11663a = new b1.p(4);
    }

    public final synchronized void a(oj ojVar) {
        if (this.f11665c) {
            try {
                ojVar.a(this.f11664b);
            } catch (NullPointerException e10) {
                u7.k.C.f33314h.d("AdMobClearcutLogger.modify", e10);
            }
        }
    }

    public final synchronized void b(int i4) {
        if (this.f11665c) {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15198s6)).booleanValue()) {
                d(i4);
            } else {
                c(i4);
            }
        }
    }

    public final synchronized void c(int i4) {
        ll llVar = this.f11664b;
        llVar.c();
        ((ml) llVar.f6964b).E();
        ArrayList arrayListH = z7.d0.H();
        llVar.c();
        ((ml) llVar.f6964b).D(arrayListH);
        byte[] bArrB = ((ml) llVar.e()).b();
        b1.p pVar = this.f11663a;
        ob obVar = new ob();
        Objects.requireNonNull(pVar);
        obVar.f11264c = pVar;
        obVar.f11263b = bArrB;
        int i10 = i4 - 1;
        obVar.f11262a = i10;
        synchronized (obVar) {
            ((ExecutorService) ((b1.p) obVar.f11264c).f1848c).execute(new g(obVar, 12));
        }
        z7.z.k("Logging Event with event code : ".concat(String.valueOf(Integer.toString(i10, 10))));
    }

    public final synchronized void d(int i4) {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (externalStorageDirectory == null) {
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(new File(externalStorageDirectory, "clearcut_events.txt").getPath()), true);
            try {
                fileOutputStream.write(e(i4).getBytes());
            } catch (IOException unused) {
                z7.z.k("Could not write Clearcut to file.");
            } finally {
                try {
                    fileOutputStream.close();
                } catch (IOException unused2) {
                    z7.z.k("Could not close Clearcut output stream.");
                }
            }
        } catch (FileNotFoundException unused3) {
            z7.z.k("Could not find file for Clearcut");
        }
    }

    public final synchronized String e(int i4) {
        StringBuilder sb2;
        ll llVar = this.f11664b;
        String strJ = ((ml) llVar.f6964b).J();
        u7.k.C.f33316k.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String strEncodeToString = Base64.encodeToString(((ml) llVar.e()).b(), 3);
        sb2 = new StringBuilder("id=");
        sb2.append(strJ);
        sb2.append(",timestamp=");
        sb2.append(jElapsedRealtime);
        sb2.append(",event=");
        sb2.append(i4 - 1);
        sb2.append(",data=");
        sb2.append(strEncodeToString);
        sb2.append("\n");
        return sb2.toString();
    }

    public pj(b1.p pVar) {
        this.f11664b = ml.K();
        this.f11663a = pVar;
        this.f11665c = ((Boolean) v7.r.f34166e.f34169c.a(yl.f15183r6)).booleanValue();
    }
}
