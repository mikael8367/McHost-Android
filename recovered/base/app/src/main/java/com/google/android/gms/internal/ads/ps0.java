package com.google.android.gms.internal.ads;

import com.google.android.gms.tasks.OnFailureListener;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.Objects;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ps0 implements vr0, OnFailureListener, uz0, ja1, cn1, j51, ve0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f11737b;

    public /* synthetic */ ps0(fw1 fw1Var, jy1 jy1Var, fu1 fu1Var) {
        this.f11736a = 13;
        this.f11737b = jy1Var;
    }

    public static ps0 a(int i4) {
        return new ps0(pn1.a(dg1.a(i4)), 9);
    }

    @Override // com.google.android.gms.internal.ads.uz0
    public /* synthetic */ void c(Object obj, FileOutputStream fileOutputStream) throws IOException {
        fileOutputStream.write((byte[]) obj);
    }

    @Override // com.google.android.gms.internal.ads.ja1
    public void g(Throwable th2) {
        z31 z31Var = (z31) this.f11737b;
        z31Var.b(th2);
        z31Var.c();
    }

    @Override // com.google.android.gms.internal.ads.uz0
    public Object h(FileInputStream fileInputStream) {
        try {
            return l81.a(fileInputStream);
        } catch (IOException e10) {
            throw new tz0("Cannot read bytes.", e10);
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public /* synthetic */ void onFailure(Exception exc) {
        hx hxVar = (hx) this.f11737b;
        if (exc instanceof InterruptedException) {
            Thread.currentThread().interrupt();
        }
        ((kw0) hxVar.f8823d).c(2025, -1L, exc);
    }

    @Override // com.google.android.gms.internal.ads.j51
    /* JADX INFO: renamed from: zza */
    public /* synthetic */ Object mo48zza() {
        int i4 = lu1.A;
        return (f00) this.f11737b;
    }

    @Override // com.google.android.gms.internal.ads.ja1
    /* JADX INFO: renamed from: zzb */
    public void mo41zzb(Object obj) {
        ((z31) this.f11737b).c();
    }

    @Override // com.google.android.gms.internal.ads.uz0
    public /* synthetic */ Object zzc() {
        return (byte[]) this.f11737b;
    }

    public /* synthetic */ ps0(fw1 fw1Var, Object obj, long j) {
        this.f11736a = 12;
        this.f11737b = obj;
    }

    @Override // com.google.android.gms.internal.ads.vr0
    public /* synthetic */ Object zza(Object obj) {
        if (((Boolean) xm.f14593c.o()).booleanValue()) {
            ((ms0) this.f11737b).zza();
        }
        return obj;
    }

    public /* synthetic */ ps0(Object obj, int i4) {
        this.f11736a = i4;
        this.f11737b = obj;
    }

    public ps0(Matcher matcher) {
        this.f11736a = 6;
        matcher.getClass();
        this.f11737b = matcher;
    }

    @Override // com.google.android.gms.internal.ads.cn1
    public Object zza(String str) {
        fn1 fn1Var = (fn1) this.f11737b;
        String[] strArr = {"GmsCore_OpenSSL", "AndroidOpenSSL"};
        ArrayList arrayList = new ArrayList();
        int i4 = 0;
        for (int i10 = 0; i10 < 2; i10++) {
            Provider provider = Security.getProvider(strArr[i10]);
            if (provider != null) {
                arrayList.add(provider);
            }
        }
        int size = arrayList.size();
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            try {
                return fn1Var.d(str, (Provider) obj);
            } catch (Exception unused) {
            }
        }
        return fn1Var.d(str, null);
    }

    public ps0(a41 a41Var, z31 z31Var) {
        this.f11736a = 5;
        this.f11737b = z31Var;
        Objects.requireNonNull(a41Var);
    }

    @Override // com.google.android.gms.internal.ads.ve0
    /* JADX INFO: renamed from: zza */
    public /* synthetic */ void mo33zza(Object obj) {
        gw1 gw1Var = (gw1) obj;
        switch (this.f11736a) {
            case 12:
                gw1Var.zzo();
                break;
            default:
                gw1Var.k((jy1) this.f11737b);
                break;
        }
    }
}
