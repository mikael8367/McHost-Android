package com.google.android.gms.internal.consent_sdk;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import java.lang.reflect.Array;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements g2.o, t.f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f15881d;

    public a(Context context) {
        this.f15878a = 4;
        this.f15880c = 0;
        this.f15881d = context;
    }

    @Override // g2.o
    public int b(int i4) {
        int i10 = this.f15879b;
        int iB = ((g2.o) this.f15881d).b(i4);
        if (i4 < 0 || i4 > this.f15880c) {
            return iB;
        }
        if (iB >= 0 && iB <= i10) {
            return iB;
        }
        StringBuilder sb2 = new StringBuilder("OffsetMapping.transformedToOriginal returned invalid mapping: ");
        sb2.append(i4);
        sb2.append(" -> ");
        sb2.append(iB);
        sb2.append(" is not in range of original text [0, ");
        throw new IllegalStateException(com.google.android.recaptcha.internal.a.n(sb2, i10, ']').toString());
    }

    @Override // t.e1
    public t.n d(long j, t.n nVar, t.n nVar2, t.n nVar3) {
        return ((we.m) this.f15881d).d(j, nVar, nVar2, nVar3);
    }

    @Override // g2.o
    public int e(int i4) {
        int i10 = this.f15880c;
        int iE = ((g2.o) this.f15881d).e(i4);
        if (i4 < 0 || i4 > this.f15879b) {
            return iE;
        }
        if (iE >= 0 && iE <= i10) {
            return iE;
        }
        StringBuilder sb2 = new StringBuilder("OffsetMapping.originalToTransformed returned invalid mapping: ");
        sb2.append(i4);
        sb2.append(" -> ");
        sb2.append(iE);
        sb2.append(" is not in range of transformed text [0, ");
        throw new IllegalStateException(com.google.android.recaptcha.internal.a.n(sb2, i10, ']').toString());
    }

    public byte f(int i4, int i10) {
        return ((byte[][]) this.f15881d)[i10][i4];
    }

    @Override // t.e1
    public t.n h(long j, t.n nVar, t.n nVar2, t.n nVar3) {
        return ((we.m) this.f15881d).h(j, nVar, nVar2, nVar3);
    }

    @Override // t.f1
    public int i() {
        return this.f15880c;
    }

    public void j(int i4, int i10, int i11) {
        ((byte[][]) this.f15881d)[i10][i4] = (byte) i11;
    }

    @Override // t.f1
    public int k() {
        return this.f15879b;
    }

    public void l(int i4, int i10, boolean z2) {
        ((byte[][]) this.f15881d)[i10][i4] = z2 ? (byte) 1 : (byte) 0;
    }

    public synchronized int m() {
        int i4 = this.f15880c;
        if (i4 != 0) {
            return i4;
        }
        Context context = (Context) this.f15881d;
        PackageManager packageManager = context.getPackageManager();
        if (d9.b.a(context).f1976a.getPackageManager().checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            Log.e("Metadata", "Google Play services missing or without correct permission.");
            return 0;
        }
        Intent intent = new Intent("com.google.iid.TOKEN_REQUEST");
        intent.setPackage("com.google.android.gms");
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
        if (listQueryBroadcastReceivers != null && !listQueryBroadcastReceivers.isEmpty()) {
            this.f15880c = 2;
            return 2;
        }
        Log.w("Metadata", "Failed to resolve IID implementation package, falling back");
        this.f15880c = 2;
        return 2;
    }

    public synchronized int n() {
        PackageInfo packageInfoC;
        if (this.f15879b == 0) {
            try {
                packageInfoC = d9.b.a((Context) this.f15881d).c(0, "com.google.android.gms");
            } catch (PackageManager.NameNotFoundException e10) {
                Log.w("Metadata", "Failed to find package ".concat(e10.toString()));
                packageInfoC = null;
            }
            if (packageInfoC != null) {
                this.f15879b = packageInfoC.versionCode;
            }
        }
        return this.f15879b;
    }

    public String toString() {
        switch (this.f15878a) {
            case 2:
                int i4 = this.f15879b;
                int i10 = this.f15880c;
                StringBuilder sb2 = new StringBuilder((i4 * 2 * i10) + 2);
                for (int i11 = 0; i11 < i10; i11++) {
                    byte[] bArr = ((byte[][]) this.f15881d)[i11];
                    for (int i12 = 0; i12 < i4; i12++) {
                        byte b10 = bArr[i12];
                        if (b10 == 0) {
                            sb2.append(" 0");
                        } else if (b10 != 1) {
                            sb2.append("  ");
                        } else {
                            sb2.append(" 1");
                        }
                    }
                    sb2.append('\n');
                }
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ a(Object obj, int i4, int i10, int i11) {
        this.f15878a = i11;
        this.f15879b = i4;
        this.f15880c = i10;
        this.f15881d = obj;
    }

    public a(int i4, int i10) {
        this.f15878a = 2;
        this.f15881d = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i10, i4);
        this.f15879b = i4;
        this.f15880c = i10;
    }

    public a(g2.o oVar, int i4, int i10) {
        this.f15878a = 1;
        this.f15881d = oVar;
        this.f15879b = i4;
        this.f15880c = i10;
    }

    public a(int i4, int i10, t.t tVar) {
        this.f15878a = 3;
        this.f15879b = i4;
        this.f15880c = i10;
        this.f15881d = new we.m(new t.z(i4, i10, tVar));
    }
}
