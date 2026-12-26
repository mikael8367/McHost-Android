package com.google.android.gms.internal.ads;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.database.sqlite.SQLiteDatabase;
import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.PowerManager;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.Surface;
import android.view.View;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u50 implements ja1, q10, vr0, as0, rp0, f90, r2.i, bg1, ve0, ry1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static u50 f13489d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f13491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f13492c;

    public u50(int i4) {
        this.f13490a = i4;
        switch (i4) {
            case 17:
                this(17, (Object) new ju0(8), (Object) new long[10], false);
                break;
            case 20:
                this.f13491b = null;
                this.f13492c = null;
                break;
            case 21:
                this.f13491b = new HashMap();
                break;
            case 23:
                break;
            case 27:
                this.f13491b = new HashSet();
                break;
            default:
                sq0 sq0Var = new sq0(3, (byte) 0);
                this.f13491b = sq0Var;
                this.f13492c = new fl0(sq0Var, 7);
                break;
        }
    }

    public static void w(u50 u50Var, bc0 bc0Var) {
        ju0 ju0Var = (ju0) bc0Var.f6535b;
        ju0 ju0Var2 = (ju0) u50Var.f13491b;
        long[] jArr = (long[]) ju0Var2.f9494b;
        long[] jArr2 = (long[]) ju0Var.f9494b;
        long[] jArr3 = (long[]) bc0Var.f6536c;
        bp1.P(jArr, jArr2, jArr3);
        long[] jArr4 = (long[]) ju0Var2.f9495c;
        long[] jArr5 = (long[]) ju0Var.f9495c;
        long[] jArr6 = (long[]) ju0Var.f9496d;
        bp1.P(jArr4, jArr5, jArr6);
        bp1.P((long[]) ju0Var2.f9496d, jArr6, jArr3);
        bp1.P((long[]) u50Var.f13492c, jArr2, jArr5);
    }

    public Object A(xi1 xi1Var) throws GeneralSecurityException {
        Object obj = ((Map) this.f13491b).get(xi1Var);
        if (obj != null) {
            return obj;
        }
        throw new GeneralSecurityException("Unable to convert proto enum: ".concat(Integer.toString(xi1Var.f14583a)));
    }

    public void B(MediaCodec mediaCodec) {
        LoudnessCodecController loudnessCodecController;
        if (!((HashSet) this.f13491b).remove(mediaCodec) || (loudnessCodecController = (LoudnessCodecController) this.f13492c) == null) {
            return;
        }
        loudnessCodecController.removeMediaCodec(mediaCodec);
    }

    public void C(String str) throws IOException {
        if (((SharedPreferences) this.f13492c).edit().remove(str).commit()) {
            return;
        }
        String str2 = (String) this.f13491b;
        throw new IOException(s.f0.q(new StringBuilder(str.length() + 26 + String.valueOf(str2).length()), "Failed to remove ", str, " for app ", str2));
    }

    public void D(nc0 nc0Var) {
        for (xz1 xz1Var : (CopyOnWriteArrayList) this.f13492c) {
            Object obj = xz1Var.f14681b;
            Handler handler = xz1Var.f14680a;
            yo0 yo0Var = new yo0(17, nc0Var, obj);
            String str = zr0.f15760a;
            Looper looper = handler.getLooper();
            if (looper.getThread().isAlive()) {
                if (looper == Looper.myLooper()) {
                    yo0Var.run();
                } else {
                    handler.post(yo0Var);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ry1
    public void a(ArrayList arrayList) {
        ((MediaCodec) this.f13491b).subscribeToVendorParameters(arrayList);
    }

    @Override // com.google.android.gms.internal.ads.ry1
    public ByteBuffer b(int i4) {
        return ((MediaCodec) this.f13491b).getOutputBuffer(i4);
    }

    @Override // com.google.android.gms.internal.ads.ry1
    public void c(Bundle bundle) {
        ((MediaCodec) this.f13491b).setParameters(bundle);
    }

    @Override // com.google.android.gms.internal.ads.ry1
    public void d(Surface surface) {
        ((MediaCodec) this.f13491b).setOutputSurface(surface);
    }

    @Override // com.google.android.gms.internal.ads.rp0
    public /* bridge */ /* synthetic */ ListenableFuture e(bc0 bc0Var, qp0 qp0Var) {
        return u(bc0Var, qp0Var, null);
    }

    @Override // com.google.android.gms.internal.ads.bg1
    public Object f(qb1 qb1Var) {
        return ((ag1) this.f13491b).a(qb1Var.f11979a, ((cg1) this.f13492c).zzb());
    }

    @Override // com.google.android.gms.internal.ads.ja1
    public void g(Throwable th2) {
        switch (this.f13490a) {
            case 0:
                x50 x50Var = (x50) this.f13492c;
                x50Var.getClass();
                ky.f9968f.execute(new g40(x50Var, 3));
                ((n8) this.f13491b).g(th2);
                return;
            case 1:
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.F6)).booleanValue()) {
                    u7.k.C.f33314h.e("omid native display exp", th2);
                    return;
                }
                return;
            case 2:
            case 4:
            case 5:
            default:
                u uVar = (u) this.f13492c;
                synchronized (uVar) {
                    uVar.f13386e = null;
                    break;
                }
                return;
            case 3:
                return;
            case 6:
                try {
                    nv nvVar = (nv) this.f13492c;
                    v7.z1 z1VarK = s80.k(th2);
                    nvVar.b2(new z7.m(tt.n(th2.getMessage()) ? z1VarK.f34186b : th2.getMessage(), z1VarK.f34185a));
                    return;
                } catch (RemoteException e10) {
                    z7.z.l("Service can't call client", e10);
                    return;
                }
        }
    }

    @Override // com.google.android.gms.internal.ads.ry1
    public void h(int i4) {
        ((MediaCodec) this.f13491b).releaseOutputBuffer(i4, false);
    }

    @Override // com.google.android.gms.internal.ads.ry1
    public int i(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = ((MediaCodec) this.f13491b).dequeueOutputBuffer(bufferInfo, 0L);
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // com.google.android.gms.internal.ads.ry1
    public void j(int i4) {
        ((MediaCodec) this.f13491b).setVideoScalingMode(i4);
    }

    @Override // r2.i
    public Object k(r2.h hVar) {
        String str;
        String str2;
        Context context = (Context) this.f13491b;
        bz0 bz0Var = (bz0) this.f13492c;
        if (Build.VERSION.SDK_INT < 31) {
            hVar.a("");
            return "";
        }
        try {
            String packageName = context.getPackageName();
            CertificateFactory certificateFactory = CertificateFactory.getInstance(AndroidStaticDeviceInfoDataSource.CERTIFICATE_TYPE_X509);
            String[] strArr = {bz0Var.e0(), "308204433082032ba003020102020900c2e08746644a308d300d06092a864886f70d01010405003074310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e205669657731143012060355040a130b476f6f676c6520496e632e3110300e060355040b1307416e64726f69643110300e06035504031307416e64726f6964301e170d3038303832313233313333345a170d3336303130373233313333345a3074310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e205669657731143012060355040a130b476f6f676c6520496e632e3110300e060355040b1307416e64726f69643110300e06035504031307416e64726f696430820120300d06092a864886f70d01010105000382010d00308201080282010100ab562e00d83ba208ae0a966f124e29da11f2ab56d08f58e2cca91303e9b754d372f640a71b1dcb130967624e4656a7776a92193db2e5bfb724a91e77188b0e6a47a43b33d9609b77183145ccdf7b2e586674c9e1565b1f4c6a5955bff251a63dabf9c55c27222252e875e4f8154a645f897168c0b1bfc612eabf785769bb34aa7984dc7e2ea2764cae8307d8c17154d7ee5f64a51a44a602c249054157dc02cd5f5c0e55fbef8519fbe327f0b1511692c5a06f19d18385f5c4dbc2d6b93f68cc2979c70e18ab93866b3bd5db8999552a0e3b4c99df58fb918bedc182ba35e003c1b4b10dd244a8ee24fffd333872ab5221985edab0fc0d0b145b6aa192858e79020103a381d93081d6301d0603551d0e04160414c77d8cc2211756259a7fd382df6be398e4d786a53081a60603551d2304819e30819b8014c77d8cc2211756259a7fd382df6be398e4d786a5a178a4763074310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e205669657731143012060355040a130b476f6f676c6520496e632e3110300e060355040b1307416e64726f69643110300e06035504031307416e64726f6964820900c2e08746644a308d300c0603551d13040530030101ff300d06092a864886f70d010104050003820101006dd252ceef85302c360aaace939bcff2cca904bb5d7a1661f8ae46b2994204d0ff4a68c7ed1a531ec4595a623ce60763b167297a7ae35712c407f208f0cb109429124d7b106219c084ca3eb3f9ad5fb871ef92269a8be28bf16d44c8d9a08e6cb2f005bb3fe2cb96447e868e731076ad45b33f6009ea19c161e62641aa99271dfd5228c5c587875ddb7f452758d661f6cc0cccb7352e424cc4365c523532f7325137593c4ae341f4db41edda0d0b1071a7c440f0fe9ea01cb627ca674369d084bd2fd911ff06cdbf2cfa10dc0f893ae35762919048c7efc64c7144178342f70581c9de573af55b390dd7fdb9418631895d5f759f30112687ff621410c069308a"};
            int i4 = 0;
            int i10 = 0;
            while (true) {
                if (i10 >= 2) {
                    str = "";
                    break;
                }
                str = strArr[i10];
                if (!TextUtils.isEmpty(str)) {
                    break;
                }
                i10++;
            }
            g81 g81Var = j81.f9322f;
            byte[] bArrH = g81Var.f().h(str);
            ArrayList arrayList = new ArrayList();
            arrayList.add(certificateFactory.generateCertificate(new ByteArrayInputStream(bArrH)));
            if (!Build.TYPE.equals("user")) {
                String[] strArr2 = {bz0Var.f0(), "308204a830820390a003020102020900d585b86c7dd34ef5300d06092a864886f70d0101040500308194310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e20566965773110300e060355040a1307416e64726f69643110300e060355040b1307416e64726f69643110300e06035504031307416e64726f69643122302006092a864886f70d0109011613616e64726f696440616e64726f69642e636f6d301e170d3038303431353233333635365a170d3335303930313233333635365a308194310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e20566965773110300e060355040a1307416e64726f69643110300e060355040b1307416e64726f69643110300e06035504031307416e64726f69643122302006092a864886f70d0109011613616e64726f696440616e64726f69642e636f6d30820120300d06092a864886f70d01010105000382010d00308201080282010100d6ce2e080abfe2314dd18db3cfd3185cb43d33fa0c74e1bdb6d1db8913f62c5c39df56f846813d65bec0f3ca426b07c5a8ed5a3990c167e76bc999b927894b8f0b22001994a92915e572c56d2a301ba36fc5fc113ad6cb9e7435a16d23ab7dfaeee165e4df1f0a8dbda70a869d516c4e9d051196ca7c0c557f175bc375f948c56aae86089ba44f8aa6a4dd9a7dbf2c0a352282ad06b8cc185eb15579eef86d080b1d6189c0f9af98b1c2ebd107ea45abdb68a3c7838a5e5488c76c53d40b121de7bbd30e620c188ae1aa61dbbc87dd3c645f2f55f3d4c375ec4070a93f7151d83670c16a971abe5ef2d11890e1b8aef3298cf066bf9e6ce144ac9ae86d1c1b0f020103a381fc3081f9301d0603551d0e041604148d1cc5be954c433c61863a15b04cbc03f24fe0b23081c90603551d230481c13081be80148d1cc5be954c433c61863a15b04cbc03f24fe0b2a1819aa48197308194310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e20566965773110300e060355040a1307416e64726f69643110300e060355040b1307416e64726f69643110300e06035504031307416e64726f69643122302006092a864886f70d0109011613616e64726f696440616e64726f69642e636f6d820900d585b86c7dd34ef5300c0603551d13040530030101ff300d06092a864886f70d0101040500038201010019d30cf105fb78923f4c0d7dd223233d40967acfce00081d5bd7c6e9d6ed206b0e11209506416ca244939913d26b4aa0e0f524cad2bb5c6e4ca1016a15916ea1ec5dc95a5e3a010036f49248d5109bbf2e1e618186673a3be56daf0b77b1c229e3c255e3e84c905d2387efba09cbf13b202b4e5a22c93263484a23d2fc29fa9f1939759733afd8aa160f4296c2d0163e8182859c6643e9c1962fa0c18333335bc090ff9a6b22ded1ad444229a539a94eefadabd065ced24b3e51e5dd7b66787bef12fe97fba484c423fb4ff8cc494c02f0f5051612ff6529393e8e46eac5bb21f277c151aa5f2aa627d1e89da70ab6033569de3b9897bfff7ca9da3e1243f60b"};
                while (true) {
                    if (i4 >= 2) {
                        str2 = "";
                        break;
                    }
                    str2 = strArr2[i4];
                    if (!TextUtils.isEmpty(str2)) {
                        break;
                    }
                    i4++;
                }
                arrayList.add(certificateFactory.generateCertificate(new ByteArrayInputStream(g81Var.f().h(str2))));
            }
            context.getPackageManager().requestChecksums(packageName, false, 8, arrayList, new cf(hVar, 2));
            return "";
        } catch (PackageManager.NameNotFoundException | NoClassDefFoundError | CertificateException unused) {
            hVar.a("");
            return "";
        }
    }

    @Override // com.google.android.gms.internal.ads.ry1
    public void n(int i4, int i10, int i11, long j) {
        ((MediaCodec) this.f13491b).queueInputBuffer(i4, 0, i10, j, i11);
    }

    @Override // com.google.android.gms.internal.ads.ry1
    public void o(int i4, long j) {
        ((MediaCodec) this.f13491b).releaseOutputBuffer(i4, j);
    }

    @Override // com.google.android.gms.internal.ads.ry1
    public void p(int i4, yt1 yt1Var, long j, int i10) {
        ((MediaCodec) this.f13491b).queueSecureInputBuffer(i4, 0, yt1Var.f15388i, j, i10);
    }

    @Override // com.google.android.gms.internal.ads.q10
    public void q(String str, int i4, String str2, boolean z2) {
        switch (this.f13490a) {
            case 2:
                yb0 yb0Var = (yb0) this.f13491b;
                Map map = (Map) this.f13492c;
                HashMap map2 = new HashMap();
                map2.put("messageType", "htmlLoaded");
                map2.put("id", (String) map.get("id"));
                yb0Var.f14824b.d(map2);
                break;
            default:
                my myVar = (my) this.f13492c;
                if (!z2) {
                    int length = String.valueOf(i4).length();
                    StringBuilder sb2 = new StringBuilder(length + 55 + String.valueOf(str).length() + 15 + String.valueOf(str2).length());
                    sb2.append("Ad Web View failed to load. Error code: ");
                    sb2.append(i4);
                    sb2.append(", Description: ");
                    sb2.append(str);
                    myVar.c(new Exception(l.c.n(sb2, ", Failing URL: ", str2)));
                } else {
                    if (((Boolean) v7.r.f34166e.f34169c.a(yl.Y2)).booleanValue()) {
                        hc.u(u7.k.C.f33316k, (qe0) this.f13491b, "rendering-webview-load-html-end");
                    }
                    myVar.b(null);
                }
                break;
        }
    }

    public synchronized Map r() {
        try {
            if (((Map) this.f13492c) == null) {
                this.f13492c = Collections.unmodifiableMap(new HashMap((HashMap) this.f13491b));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (Map) this.f13492c;
    }

    public void s(int i4) {
        LoudnessCodecController loudnessCodecController = (LoudnessCodecController) this.f13492c;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
            this.f13492c = null;
        }
        LoudnessCodecController loudnessCodecControllerCreate = LoudnessCodecController.create(i4, da1.f7227a, new qy1());
        this.f13492c = loudnessCodecControllerCreate;
        Iterator it = ((HashSet) this.f13491b).iterator();
        while (it.hasNext()) {
            if (!loudnessCodecControllerCreate.addMediaCodec((MediaCodec) it.next())) {
                it.remove();
            }
        }
    }

    public synchronized ListenableFuture u(bc0 bc0Var, qp0 qp0Var, c70 c70Var) {
        qv qvVar;
        this.f13492c = c70Var;
        if (c70Var == null || (qvVar = (qv) bc0Var.f6535b) == null) {
            return ((ry0) this.f13491b).k(bc0Var, qp0Var, c70Var);
        }
        c60 c60VarZza = c70Var.zza();
        return c60VarZza.c(c60VarZza.a(r41.f(qvVar)));
    }

    public Enum v(Object obj) throws GeneralSecurityException {
        Enum r7 = (Enum) ((Map) this.f13492c).get(obj);
        if (r7 != null) {
            return r7;
        }
        throw new GeneralSecurityException("Unable to convert object enum: ".concat(String.valueOf(obj)));
    }

    public void x(Object obj, String str) throws IOException {
        boolean zCommit;
        String str2 = (String) this.f13491b;
        SharedPreferences sharedPreferences = (SharedPreferences) this.f13492c;
        if (obj instanceof String) {
            zCommit = sharedPreferences.edit().putString(str, (String) obj).commit();
        } else if (obj instanceof Long) {
            zCommit = sharedPreferences.edit().putLong(str, ((Long) obj).longValue()).commit();
        } else {
            if (!(obj instanceof Boolean)) {
                if (obj instanceof Integer) {
                    zCommit = sharedPreferences.edit().putInt(str, ((Integer) obj).intValue()).commit();
                } else {
                    String strValueOf = String.valueOf(obj.getClass());
                    Log.e("GpidLifecycleSPHandler", s.f0.q(new StringBuilder(strValueOf.length() + 33 + String.valueOf(str2).length()), "Unexpected object class ", strValueOf, " for app ", str2));
                }
                throw new IOException(s.f0.q(new StringBuilder(str.length() + 25 + String.valueOf(str2).length()), "Failed to store ", str, " for app ", str2));
            }
            zCommit = sharedPreferences.edit().putBoolean(str, ((Boolean) obj).booleanValue()).commit();
        }
        if (zCommit) {
            return;
        }
        throw new IOException(s.f0.q(new StringBuilder(str.length() + 25 + String.valueOf(str2).length()), "Failed to store ", str, " for app ", str2));
    }

    public void y(boolean z2, boolean z8) {
        synchronized (this) {
            boolean z10 = false;
            if (z2) {
                if (((PowerManager.WakeLock) this.f13492c) == null) {
                    Context context = (Context) this.f13491b;
                    if (context.checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                        yv0.A("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                        return;
                    }
                    PowerManager powerManager = (PowerManager) context.getSystemService("power");
                    if (powerManager == null) {
                        yv0.A("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                        return;
                    } else {
                        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                        this.f13492c = wakeLockNewWakeLock;
                        wakeLockNewWakeLock.setReferenceCounted(false);
                    }
                }
            }
            PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) this.f13492c;
            if (wakeLock == null) {
                return;
            }
            if (z2 && z8) {
                z10 = true;
            }
            if (z10) {
                wakeLock.acquire();
            } else {
                wakeLock.release();
            }
        }
    }

    public fl1 z() throws GeneralSecurityException {
        ECPoint eCPoint;
        gl1 gl1Var = (gl1) this.f13491b;
        if (gl1Var == null) {
            throw new GeneralSecurityException("Cannot build without a ecdsa public key");
        }
        tk0 tk0Var = (tk0) this.f13492c;
        if (tk0Var == null) {
            throw new GeneralSecurityException("Cannot build without a private value");
        }
        BigInteger bigInteger = (BigInteger) tk0Var.f13270b;
        ECPoint eCPoint2 = gl1Var.O;
        dl1 dl1Var = gl1Var.N.f7667b;
        BigInteger order = dl1Var.f7319b.getOrder();
        if (bigInteger.signum() <= 0 || bigInteger.compareTo(order) >= 0) {
            throw new GeneralSecurityException("Invalid private value");
        }
        ECParameterSpec eCParameterSpec = dl1Var.f7319b;
        if (!te1.b(eCParameterSpec, te1.f13214a) && !te1.b(eCParameterSpec, te1.f13215b) && !te1.b(eCParameterSpec, te1.f13216c)) {
            throw new GeneralSecurityException("spec must be NIST P256, P384 or P521");
        }
        if (bigInteger.signum() != 1) {
            throw new GeneralSecurityException("k must be positive");
        }
        if (bigInteger.compareTo(eCParameterSpec.getOrder()) >= 0) {
            throw new GeneralSecurityException("k must be smaller than the order of the generator");
        }
        EllipticCurve curve = eCParameterSpec.getCurve();
        ECPoint generator = eCParameterSpec.getGenerator();
        te1.a(generator, curve);
        BigInteger a10 = eCParameterSpec.getCurve().getA();
        BigInteger bigIntegerC = te1.c(curve);
        se1 se1VarD = te1.d(ECPoint.POINT_INFINITY, bigIntegerC);
        se1 se1VarD2 = te1.d(generator, bigIntegerC);
        for (int iBitLength = bigInteger.bitLength(); iBitLength >= 0; iBitLength--) {
            if (bigInteger.testBit(iBitLength)) {
                se1VarD = te1.f(se1VarD, se1VarD2, a10, bigIntegerC);
                se1VarD2 = te1.e(se1VarD2, a10, bigIntegerC);
            } else {
                se1VarD2 = te1.f(se1VarD, se1VarD2, a10, bigIntegerC);
                se1VarD = te1.e(se1VarD, a10, bigIntegerC);
            }
        }
        if (se1VarD.f12814c.equals(BigInteger.ZERO)) {
            eCPoint = ECPoint.POINT_INFINITY;
        } else {
            BigInteger bigIntegerModInverse = se1VarD.f12814c.modInverse(bigIntegerC);
            BigInteger bigIntegerMod = bigIntegerModInverse.multiply(bigIntegerModInverse).mod(bigIntegerC);
            eCPoint = new ECPoint(se1VarD.f12812a.multiply(bigIntegerMod).mod(bigIntegerC), se1VarD.f12813b.multiply(bigIntegerMod).mod(bigIntegerC).multiply(bigIntegerModInverse).mod(bigIntegerC));
        }
        te1.a(eCPoint, curve);
        if (eCPoint.equals(eCPoint2)) {
            return new fl1((gl1) this.f13491b, (tk0) this.f13492c);
        }
        throw new GeneralSecurityException("Invalid private value");
    }

    @Override // com.google.android.gms.internal.ads.vr0
    public Object zza(Object obj) {
        ji0 ji0Var = (ji0) this.f13491b;
        sb sbVar = (sb) this.f13492c;
        ji0Var.getClass();
        ContentValues contentValues = new ContentValues();
        contentValues.put("timestamp", Long.valueOf(sbVar.f12756a));
        contentValues.put("gws_query_id", (String) sbVar.f12758c);
        contentValues.put("url", (String) sbVar.f12759d);
        contentValues.put("event_state", Integer.valueOf(sbVar.f12757b - 1));
        ((SQLiteDatabase) obj).insert("offline_buffered_pings", null, contentValues);
        z7.d0 d0Var = u7.k.C.f33309c;
        Context context = ji0Var.f9401a;
        z7.t tVarB = z7.d0.b(context);
        if (tVarB != null) {
            try {
                tVarB.zzf(new e9.b(context));
            } catch (RemoteException e10) {
                z7.z.l("Failed to schedule offline ping sender.", e10);
            }
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.ja1
    /* JADX INFO: renamed from: zzb */
    public void mo41zzb(Object obj) {
        Bundle bundle;
        switch (this.f13490a) {
            case 0:
                x50 x50Var = (x50) this.f13492c;
                x50Var.getClass();
                ky.f9968f.execute(new g40(x50Var, 3));
                ((n8) this.f13491b).mo41zzb((q50) obj);
                return;
            case 1:
                ((db0) this.f13492c).m((View) this.f13491b, (ti0) obj);
                return;
            case 2:
            case 4:
            case 5:
            default:
                u uVar = (u) this.f13492c;
                synchronized (uVar) {
                    try {
                        uVar.f13386e = null;
                        ((ArrayDeque) uVar.f13385d).addFirst((ip0) this.f13491b);
                        if (uVar.f13382a == 1) {
                            uVar.g();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            case 3:
                ((u00) obj).C0((String) this.f13491b, (tp) this.f13492c);
                return;
            case 6:
                nv nvVar = (nv) this.f13492c;
                qv qvVar = (qv) this.f13491b;
                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) obj;
                try {
                    ul ulVar = yl.V2;
                    v7.r rVar = v7.r.f34166e;
                    if (!((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                        nvVar.O2(parcelFileDescriptor);
                        return;
                    }
                    if (((Boolean) rVar.f34169c.a(yl.W2)).booleanValue() && (bundle = qvVar.I) != null) {
                        u7.k.C.f33316k.getClass();
                        bundle.putLong("binder-call-start", System.currentTimeMillis());
                    }
                    nvVar.o1(parcelFileDescriptor, qvVar);
                    return;
                } catch (RemoteException e10) {
                    z7.z.l("Service can't call client", e10);
                    return;
                }
        }
    }

    @Override // com.google.android.gms.internal.ads.rp0
    public Object zzd() {
        c70 c70Var;
        synchronized (this) {
            c70Var = (c70) this.f13492c;
        }
        return c70Var;
    }

    @Override // com.google.android.gms.internal.ads.ry1
    public int zze() {
        return ((MediaCodec) this.f13491b).dequeueInputBuffer(0L);
    }

    @Override // com.google.android.gms.internal.ads.ry1
    public MediaFormat zzg() {
        return ((MediaCodec) this.f13491b).getOutputFormat();
    }

    @Override // com.google.android.gms.internal.ads.ry1
    public ByteBuffer zzh(int i4) {
        return ((MediaCodec) this.f13491b).getInputBuffer(i4);
    }

    @Override // com.google.android.gms.internal.ads.ry1
    public void zzk() {
        ((MediaCodec) this.f13491b).flush();
    }

    @Override // com.google.android.gms.internal.ads.ry1
    public void zzl() {
        u50 u50Var = (u50) this.f13492c;
        MediaCodec mediaCodec = (MediaCodec) this.f13491b;
        try {
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 30 && i4 < 33) {
                mediaCodec.stop();
            }
            if (i4 >= 35 && u50Var != null) {
            }
        } finally {
            if (Build.VERSION.SDK_INT >= 35 && u50Var != null) {
                u50Var.B(mediaCodec);
            }
            mediaCodec.release();
        }
    }

    @Override // com.google.android.gms.internal.ads.ry1
    public void zzo() {
        ((MediaCodec) this.f13491b).detachOutputSurface();
    }

    public /* synthetic */ u50(int i4, Object obj, Object obj2) {
        this.f13490a = i4;
        this.f13491b = obj2;
        this.f13492c = obj;
    }

    public /* synthetic */ u50(int i4, Object obj, Object obj2, Object obj3) {
        this.f13490a = i4;
        this.f13491b = obj2;
        this.f13492c = obj3;
    }

    public /* synthetic */ u50(int i4, Object obj, Object obj2, boolean z2) {
        this.f13490a = i4;
        this.f13491b = obj;
        this.f13492c = obj2;
    }

    public /* synthetic */ u50(Object obj, int i4) {
        this.f13490a = i4;
        this.f13491b = obj;
    }

    public u50(Context context, int i4) {
        this.f13490a = i4;
        switch (i4) {
            case 26:
                this.f13491b = context == null ? null : context.getApplicationContext();
                break;
            default:
                this.f13491b = context.getPackageName();
                this.f13492c = context.getSharedPreferences("paid_storage_sp", 0);
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.as0, com.google.android.gms.internal.p000firebaseauthapi.q
    /* JADX INFO: renamed from: zza */
    public void mo32zza() {
        rj0 rj0Var = (rj0) this.f13491b;
        em emVar = (em) this.f13492c;
        fm fmVar = (fm) rj0Var.f12429d;
        Parcel parcelG1 = fmVar.g1();
        vh.e(parcelG1, emVar);
        fmVar.G1(parcelG1, 1);
    }

    public /* synthetic */ u50(MediaCodec.CryptoInfo cryptoInfo) {
        this.f13490a = 22;
        this.f13491b = cryptoInfo;
        this.f13492c = new MediaCodec.CryptoInfo.Pattern(0, 0);
    }

    public u50(MediaCodec mediaCodec, u50 u50Var) {
        this.f13490a = 28;
        this.f13491b = mediaCodec;
        this.f13492c = u50Var;
        if (Build.VERSION.SDK_INT < 35 || u50Var == null) {
            return;
        }
        LoudnessCodecController loudnessCodecController = (LoudnessCodecController) u50Var.f13492c;
        if (loudnessCodecController == null || loudnessCodecController.addMediaCodec(mediaCodec)) {
            iz.N(((HashSet) u50Var.f13491b).add(mediaCodec));
        }
    }

    @Override // com.google.android.gms.internal.ads.f90
    /* JADX INFO: renamed from: zza */
    public void mo38zza(Object obj) {
        switch (this.f13490a) {
            case 11:
                bs0 bs0Var = (bs0) this.f13491b;
                ((fs0) obj).p((cs0) bs0Var.f6666a, bs0Var.f6667b, (Throwable) this.f13492c);
                break;
            default:
                ((gw1) obj).l((fw1) this.f13491b, (sz1) this.f13492c);
                break;
        }
    }

    public u50(x50 x50Var, n8 n8Var) {
        this.f13490a = 0;
        this.f13491b = n8Var;
        Objects.requireNonNull(x50Var);
        this.f13492c = x50Var;
    }

    public u50(r71 r71Var, int[] iArr) {
        this.f13490a = 15;
        this.f13491b = v61.n(r71Var);
        this.f13492c = iArr;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public u50(bc0 bc0Var) {
        this(17);
        this.f13490a = 17;
        w(this, bc0Var);
    }

    private final void t(Throwable th2) {
    }
}
