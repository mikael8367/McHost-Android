package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.RemoteException;
import android.util.Base64;
import android.util.Log;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.metadata.MediationMetaData;
import java.io.ByteArrayOutputStream;
import java.nio.CharBuffer;
import java.nio.IntBuffer;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class vf0 implements yj1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f13884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f13885d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f13886e;

    public vf0(Context context, int i4) {
        switch (i4) {
            case 2:
                this.f13883b = 0;
                this.f13884c = context;
                break;
            default:
                this.f13886e = "";
                this.f13884c = context;
                this.f13885d = context.getApplicationInfo();
                ul ulVar = yl.Pa;
                v7.r rVar = v7.r.f34166e;
                this.f13882a = ((Integer) rVar.f34169c.a(ulVar)).intValue();
                this.f13883b = ((Integer) rVar.f34169c.a(yl.Qa)).intValue();
                break;
        }
    }

    public static String p(ra.e eVar) {
        eVar.a();
        ra.h hVar = eVar.f31528c;
        String str = hVar.f31544e;
        if (str != null) {
            return str;
        }
        eVar.a();
        String str2 = hVar.f31541b;
        if (!str2.startsWith("1:")) {
            return str2;
        }
        String[] strArrSplit = str2.split(":");
        if (strArrSplit.length < 2) {
            return null;
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            return null;
        }
        return str3;
    }

    public static int u(int i4) {
        return (int) Math.pow(2.0d, 32 - Integer.numberOfLeadingZeros(i4 - 1));
    }

    @Override // com.google.android.gms.internal.ads.yj1
    public long a(cm1 cm1Var) {
        throw new UnsupportedOperationException();
    }

    public int b(int i4) {
        int i10 = this.f13882a + 1;
        int[] iArr = (int[]) this.f13884c;
        int length = iArr.length;
        if (i10 > length) {
            int i11 = length * 2;
            int[] iArr2 = new int[i11];
            int[] iArr3 = new int[i11];
            wf.l.B(0, 14, iArr, iArr2);
            wf.l.B(0, 14, (int[]) this.f13885d, iArr3);
            this.f13884c = iArr2;
            this.f13885d = iArr3;
        }
        int i12 = this.f13882a;
        this.f13882a = i12 + 1;
        int length2 = ((int[]) this.f13886e).length;
        if (this.f13883b >= length2) {
            int i13 = length2 * 2;
            int[] iArr4 = new int[i13];
            int i14 = 0;
            while (i14 < i13) {
                int i15 = i14 + 1;
                iArr4[i14] = i15;
                i14 = i15;
            }
            wf.l.B(0, 14, (int[]) this.f13886e, iArr4);
            this.f13886e = iArr4;
        }
        int i16 = this.f13883b;
        int[] iArr5 = (int[]) this.f13886e;
        this.f13883b = iArr5[i16];
        int[] iArr6 = (int[]) this.f13884c;
        iArr6[i12] = i4;
        ((int[]) this.f13885d)[i12] = i16;
        iArr5[i16] = i12;
        int i17 = iArr6[i12];
        while (i12 > 0) {
            int i18 = ((i12 + 1) >> 1) - 1;
            if (iArr6[i18] <= i17) {
                break;
            }
            v(i18, i12);
            i12 = i18;
        }
        return i16;
    }

    @Override // com.google.android.gms.internal.ads.zt1
    public int f(byte[] bArr, int i4, int i10) {
        yj1 yj1Var = (yj1) this.f13884c;
        int i11 = this.f13883b;
        if (i11 == 0) {
            byte[] bArr2 = (byte[]) this.f13886e;
            int i12 = 0;
            if (yj1Var.f(bArr2, 0, 1) != -1) {
                int i13 = (bArr2[0] & 255) << 4;
                if (i13 != 0) {
                    byte[] bArr3 = new byte[i13];
                    int i14 = i13;
                    while (i14 > 0) {
                        int iF = yj1Var.f(bArr3, i12, i14);
                        if (iF != -1) {
                            i12 += iF;
                            i14 -= iF;
                        }
                    }
                    while (i13 > 0) {
                        int i15 = i13 - 1;
                        if (bArr3[i15] != 0) {
                            break;
                        }
                        i13 = i15;
                    }
                    if (i13 > 0) {
                        h02 h02Var = (h02) this.f13885d;
                        bn0 bn0Var = new bn0(bArr3, i13);
                        long jMax = !h02Var.f8486l ? h02Var.f8484i : Math.max(h02Var.f8487m.q(true), h02Var.f8484i);
                        int iB = bn0Var.B();
                        l3 l3Var = h02Var.f8485k;
                        l3Var.getClass();
                        l3Var.a(iB, bn0Var);
                        l3Var.e(jMax, 1, iB, 0, null);
                        h02Var.f8486l = true;
                    }
                }
                i11 = this.f13882a;
                this.f13883b = i11;
            }
            return -1;
        }
        int iF2 = yj1Var.f(bArr, i4, Math.min(i11, i10));
        if (iF2 != -1) {
            this.f13883b -= iF2;
        }
        return iF2;
    }

    public void g(CharBuffer charBuffer) {
        char[] cArrArray = charBuffer.array();
        int iPosition = charBuffer.position() + charBuffer.arrayOffset();
        int iLimit = charBuffer.limit() + charBuffer.arrayOffset();
        char[] cArrArray2 = ((CharBuffer) this.f13885d).array();
        int iPosition2 = ((CharBuffer) this.f13885d).position() + ((CharBuffer) this.f13885d).arrayOffset();
        while (iPosition < iLimit) {
            char c10 = cArrArray[iPosition];
            if (Character.isHighSurrogate(c10)) {
                charBuffer.position(iPosition - charBuffer.arrayOffset());
                CharBuffer charBuffer2 = (CharBuffer) this.f13885d;
                charBuffer2.position(iPosition2 - charBuffer2.arrayOffset());
                int iRemaining = charBuffer.remaining();
                ((CharBuffer) this.f13885d).flip();
                IntBuffer intBufferAllocate = IntBuffer.allocate(Math.max(((CharBuffer) this.f13885d).remaining() + iRemaining, ((CharBuffer) this.f13885d).capacity() / 2));
                while (((CharBuffer) this.f13885d).hasRemaining()) {
                    intBufferAllocate.put(((CharBuffer) this.f13885d).get() & 65535);
                }
                this.f13882a = 3;
                this.f13885d = null;
                this.f13886e = intBufferAllocate;
                n(charBuffer);
                return;
            }
            cArrArray2[iPosition2] = c10;
            iPosition++;
            iPosition2++;
        }
        charBuffer.position(iPosition - charBuffer.arrayOffset());
        CharBuffer charBuffer3 = (CharBuffer) this.f13885d;
        charBuffer3.position(iPosition2 - charBuffer3.arrayOffset());
    }

    @Override // com.google.android.gms.internal.ads.yj1
    public void m(wt1 wt1Var) {
        wt1Var.getClass();
        ((yj1) this.f13884c).m(wt1Var);
    }

    public void n(CharBuffer charBuffer) {
        char[] cArrArray = charBuffer.array();
        int iPosition = charBuffer.position() + charBuffer.arrayOffset();
        int iLimit = charBuffer.limit() + charBuffer.arrayOffset();
        int[] iArrArray = ((IntBuffer) this.f13886e).array();
        int iPosition2 = ((IntBuffer) this.f13886e).position() + ((IntBuffer) this.f13886e).arrayOffset();
        while (iPosition < iLimit) {
            char c10 = cArrArray[iPosition];
            iPosition++;
            if (this.f13883b != -1) {
                if (Character.isLowSurrogate(c10)) {
                    iArrArray[iPosition2] = Character.toCodePoint((char) this.f13883b, c10);
                    iPosition2++;
                    this.f13883b = -1;
                } else {
                    iArrArray[iPosition2] = this.f13883b;
                    int i4 = iPosition2 + 1;
                    if (Character.isHighSurrogate(c10)) {
                        this.f13883b = c10 & 65535;
                        iPosition2 = i4;
                    } else {
                        iArrArray[i4] = 65535 & c10;
                        iPosition2 += 2;
                        this.f13883b = -1;
                    }
                }
            } else if (Character.isHighSurrogate(c10)) {
                this.f13883b = c10 & 65535;
            } else {
                iArrArray[iPosition2] = c10 & 65535;
                iPosition2++;
            }
        }
        int i10 = this.f13883b;
        if (i10 != -1) {
            iArrArray[iPosition2] = i10 & 65535;
            iPosition2++;
        }
        charBuffer.position(iPosition - charBuffer.arrayOffset());
        IntBuffer intBuffer = (IntBuffer) this.f13886e;
        intBuffer.position(iPosition2 - intBuffer.arrayOffset());
    }

    public synchronized String o() {
        try {
            if (((String) this.f13886e) == null) {
                t();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (String) this.f13886e;
    }

    public synchronized int q() {
        PackageInfo packageInfoR;
        try {
            if (this.f13882a == 0 && (packageInfoR = r("com.google.android.gms")) != null) {
                this.f13882a = packageInfoR.versionCode;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f13882a;
    }

    public PackageInfo r(String str) {
        try {
            return ((Context) this.f13884c).getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e10) {
            Log.w("FirebaseMessaging", "Failed to find package " + e10);
            return null;
        }
    }

    public boolean s() {
        int i4;
        synchronized (this) {
            i4 = this.f13883b;
            if (i4 == 0) {
                PackageManager packageManager = ((Context) this.f13884c).getPackageManager();
                if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
                    Log.e("FirebaseMessaging", "Google Play services missing or without correct permission.");
                    i4 = 0;
                } else {
                    Intent intent = new Intent("com.google.iid.TOKEN_REQUEST");
                    intent.setPackage("com.google.android.gms");
                    List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
                    if (listQueryBroadcastReceivers == null || listQueryBroadcastReceivers.size() <= 0) {
                        Log.w("FirebaseMessaging", "Failed to resolve IID implementation package, falling back");
                        this.f13883b = 2;
                    } else {
                        this.f13883b = 2;
                    }
                    i4 = 2;
                }
            }
        }
        return i4 != 0;
    }

    public synchronized void t() {
        PackageInfo packageInfoR = r(((Context) this.f13884c).getPackageName());
        if (packageInfoR != null) {
            this.f13886e = Integer.toString(packageInfoR.versionCode);
            this.f13885d = packageInfoR.versionName;
        }
    }

    public void v(int i4, int i10) {
        int[] iArr = (int[]) this.f13884c;
        int[] iArr2 = (int[]) this.f13885d;
        int[] iArr3 = (int[]) this.f13886e;
        int i11 = iArr[i4];
        iArr[i4] = iArr[i10];
        iArr[i10] = i11;
        int i12 = iArr2[i4];
        iArr2[i4] = iArr2[i10];
        iArr2[i10] = i12;
        iArr3[iArr2[i4]] = i4;
        iArr3[iArr2[i10]] = i10;
    }

    public JSONObject w() throws JSONException {
        String strM;
        String strEncodeToString;
        int i4 = this.f13883b;
        int i10 = this.f13882a;
        ApplicationInfo applicationInfo = (ApplicationInfo) this.f13885d;
        Context context = (Context) this.f13884c;
        JSONObject jSONObject = new JSONObject();
        try {
            String str = applicationInfo.packageName;
            z7.a0 a0Var = z7.d0.f36977l;
            Context context2 = d9.b.a(context).f1976a;
            jSONObject.put(MediationMetaData.KEY_NAME, context2.getPackageManager().getApplicationLabel(context2.getPackageManager().getApplicationInfo(str, 0)));
        } catch (PackageManager.NameNotFoundException unused) {
        }
        jSONObject.put(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, applicationInfo.packageName);
        z7.d0 d0Var = u7.k.C.f33309c;
        Drawable applicationIcon = null;
        try {
            strM = z7.d0.M(context);
        } catch (RemoteException unused2) {
            strM = null;
        }
        jSONObject.put("adMobAppId", strM);
        if (((String) this.f13886e).isEmpty()) {
            try {
                b4.n nVarA = d9.b.a(context);
                String str2 = applicationInfo.packageName;
                Context context3 = nVarA.f1976a;
                ApplicationInfo applicationInfo2 = context3.getPackageManager().getApplicationInfo(str2, 0);
                context3.getPackageManager().getApplicationLabel(applicationInfo2);
                applicationIcon = context3.getPackageManager().getApplicationIcon(applicationInfo2);
            } catch (PackageManager.NameNotFoundException unused3) {
            }
            if (applicationIcon == null) {
                strEncodeToString = "";
            } else {
                applicationIcon.setBounds(0, 0, i10, i4);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i4, Bitmap.Config.ARGB_8888);
                applicationIcon.draw(new Canvas(bitmapCreateBitmap));
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
            }
            this.f13886e = strEncodeToString;
        }
        if (!((String) this.f13886e).isEmpty()) {
            jSONObject.put("icon", (String) this.f13886e);
            jSONObject.put("iconWidthPx", i10);
            jSONObject.put("iconHeightPx", i4);
        }
        return jSONObject;
    }

    @Override // com.google.android.gms.internal.ads.yj1
    public Uri zzc() {
        return ((yj1) this.f13884c).zzc();
    }

    @Override // com.google.android.gms.internal.ads.yj1
    public void zzd() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.ads.yj1, com.google.android.gms.internal.ads.kt1
    public Map zzj() {
        return ((yj1) this.f13884c).zzj();
    }
}
