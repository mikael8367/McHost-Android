package com.google.android.gms.internal.ads;

import android.content.pm.ApkChecksum;
import android.content.pm.PackageManager$OnChecksumsReadyListener;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class cf implements PackageManager$OnChecksumsReadyListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6863b;

    public /* synthetic */ cf(Object obj, int i4) {
        this.f6862a = i4;
        this.f6863b = obj;
    }

    public final void onChecksumsReady(List list) {
        int i4 = this.f6862a;
        int i10 = 0;
        Object obj = this.f6863b;
        switch (i4) {
            case 0:
                if (list == null) {
                    ((za1) obj).d("");
                } else {
                    try {
                        int size = list.size();
                        while (i10 < size) {
                            ApkChecksum apkChecksumD = b2.v.d(list.get(i10));
                            if (apkChecksumD.getType() == 8) {
                                j81 j81VarF = j81.f9322f.f();
                                byte[] value = apkChecksumD.getValue();
                                ((za1) obj).d(j81VarF.g(value.length, value));
                            } else {
                                i10++;
                            }
                            break;
                        }
                    } catch (Throwable unused) {
                    }
                    ((za1) obj).d("");
                }
                break;
            case 1:
                za1 za1Var = (za1) obj;
                if (list == null) {
                    za1Var.d(null);
                } else {
                    try {
                        int size2 = list.size();
                        for (int i11 = 0; i11 < size2; i11++) {
                            ApkChecksum apkChecksumD2 = b2.v.d(list.get(i11));
                            if (apkChecksumD2.getType() == 8) {
                                byte[] value2 = apkChecksumD2.getValue();
                                char[] cArr = jg.f9393a;
                                int length = value2.length;
                                char[] cArr2 = new char[length + length];
                                while (i10 < value2.length) {
                                    byte b10 = value2[i10];
                                    char[] cArr3 = jg.f9393a;
                                    int i12 = i10 + i10;
                                    cArr2[i12] = cArr3[(b10 & 255) >>> 4];
                                    cArr2[i12 + 1] = cArr3[b10 & 15];
                                    i10++;
                                }
                                za1Var.d(new String(cArr2));
                            }
                            break;
                        }
                        za1Var.d(null);
                    } catch (Throwable unused2) {
                        za1Var.d(null);
                        return;
                    }
                }
                break;
            default:
                r2.h hVar = (r2.h) obj;
                if (list == null) {
                    hVar.a("");
                } else {
                    try {
                        int size3 = list.size();
                        while (i10 < size3) {
                            ApkChecksum apkChecksumD3 = b2.v.d(list.get(i10));
                            if (apkChecksumD3.getType() == 8) {
                                j81 j81VarF2 = j81.f9322f.f();
                                byte[] value3 = apkChecksumD3.getValue();
                                hVar.a(j81VarF2.g(value3.length, value3));
                            } else {
                                i10++;
                            }
                            break;
                        }
                    } catch (Throwable unused3) {
                    }
                    hVar.a("");
                }
                break;
        }
    }

    public cf() {
        this.f6862a = 0;
        this.f6863b = new za1();
    }
}
