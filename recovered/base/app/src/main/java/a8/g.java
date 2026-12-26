package a8;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.util.Base64OutputStream;
import android.util.JsonWriter;
import android.util.Xml;
import com.google.android.gms.internal.ads.bn0;
import com.google.android.gms.internal.ads.bp1;
import com.google.android.gms.internal.ads.g3;
import com.google.android.gms.internal.ads.hc;
import com.google.android.gms.internal.ads.hq0;
import com.google.android.gms.internal.ads.hx;
import com.google.android.gms.internal.ads.ja1;
import com.google.android.gms.internal.ads.ji0;
import com.google.android.gms.internal.ads.k2;
import com.google.android.gms.internal.ads.lx0;
import com.google.android.gms.internal.ads.q3;
import com.google.android.gms.internal.ads.qe0;
import com.google.android.gms.internal.ads.rd;
import com.google.android.gms.internal.ads.ri;
import com.google.android.gms.internal.ads.s81;
import com.google.android.gms.internal.ads.sb;
import com.google.android.gms.internal.ads.si;
import com.google.android.gms.internal.ads.tt;
import com.google.android.gms.internal.ads.u50;
import com.google.android.gms.internal.ads.ud;
import com.google.android.gms.internal.ads.ut0;
import com.google.android.gms.internal.ads.vq0;
import com.google.android.gms.internal.ads.zr0;
import com.google.android.gms.internal.p000firebaseauthapi.a4;
import com.google.android.gms.internal.p000firebaseauthapi.i7;
import com.google.android.gms.internal.p000firebaseauthapi.n9;
import com.google.android.gms.internal.p000firebaseauthapi.pf;
import com.google.android.gms.internal.p000firebaseauthapi.r5;
import com.google.android.gms.internal.p000firebaseauthapi.s6;
import com.google.android.gms.internal.p000firebaseauthapi.t5;
import com.google.android.gms.internal.p000firebaseauthapi.v6;
import com.google.android.gms.internal.p000firebaseauthapi.vf;
import com.google.android.gms.internal.p000firebaseauthapi.y8;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.protobuf.CodedOutputStream;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.PriorityQueue;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.xmlpull.v1.XmlPullParserException;
import pa.y;
import q.s;
import t.e0;
import t.v;
import t1.w0;
import z7.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements i, g3, ja1, Continuation, s6, y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f296c;

    public /* synthetic */ g(char c10, int i4) {
        this.f294a = i4;
    }

    public static g c(Resources resources, int i4, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        float f10;
        float f11;
        Shader.TileMode tileMode;
        Shader radialGradient;
        Shader.TileMode tileMode2;
        XmlResourceParser xml = resources.getXml(i4);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        if (!name.equals("gradient")) {
            if (name.equals("selector")) {
                ColorStateList colorStateListB = w2.c.b(resources, xml, attributeSetAsAttributeSet, theme);
                return new g((Shader) null, colorStateListB, colorStateListB.getDefaultColor());
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        String name2 = xml.getName();
        if (!name2.equals("gradient")) {
            throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
        }
        TypedArray typedArrayE = w2.b.e(resources, theme, attributeSetAsAttributeSet, s2.a.f31935d);
        float f12 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startX") != null ? typedArrayE.getFloat(8, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) : 0.0f;
        float f13 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startY") != null ? typedArrayE.getFloat(9, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) : 0.0f;
        float f14 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endX") != null ? typedArrayE.getFloat(10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) : 0.0f;
        float f15 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endY") != null ? typedArrayE.getFloat(11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) : 0.0f;
        float f16 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerX") != null ? typedArrayE.getFloat(3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) : 0.0f;
        float f17 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerY") != null ? typedArrayE.getFloat(4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) : 0.0f;
        int i10 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", HandleInvocationsFromAdViewer.KEY_AD_TYPE) != null ? typedArrayE.getInt(2, 0) : 0;
        int color = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startColor") != null ? typedArrayE.getColor(0, 0) : 0;
        boolean z2 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null;
        int color2 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null ? typedArrayE.getColor(7, 0) : 0;
        int color3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endColor") != null ? typedArrayE.getColor(1, 0) : 0;
        int i11 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "tileMode") != null ? typedArrayE.getInt(6, 0) : 0;
        float f18 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "gradientRadius") != null ? typedArrayE.getFloat(5, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        typedArrayE.recycle();
        int depth = xml.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        float f19 = f18;
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next2 = xml.next();
            f10 = f14;
            if (next2 == 1) {
                f11 = f15;
                break;
            }
            int depth2 = xml.getDepth();
            f11 = f15;
            if (depth2 < depth && next2 == 3) {
                break;
            }
            if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                TypedArray typedArrayE2 = w2.b.e(resources, theme, attributeSetAsAttributeSet, s2.a.f31936e);
                boolean zHasValue = typedArrayE2.hasValue(0);
                boolean zHasValue2 = typedArrayE2.hasValue(1);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color4 = typedArrayE2.getColor(0, 0);
                float f20 = typedArrayE2.getFloat(1, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                typedArrayE2.recycle();
                arrayList2.add(Integer.valueOf(color4));
                arrayList.add(Float.valueOf(f20));
            }
            f14 = f10;
            f15 = f11;
        }
        w0 w0Var = arrayList2.size() > 0 ? new w0(arrayList2, arrayList) : null;
        if (w0Var == null) {
            w0Var = z2 ? new w0(color, color2, color3) : new w0(color, color3);
        }
        if (i10 != 1) {
            if (i10 != 2) {
                int[] iArr = w0Var.f32730a;
                float[] fArr = w0Var.f32731b;
                if (i11 != 1) {
                    tileMode2 = i11 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
                } else {
                    tileMode2 = Shader.TileMode.REPEAT;
                }
                radialGradient = new LinearGradient(f12, f13, f10, f11, iArr, fArr, tileMode2);
            } else {
                radialGradient = new SweepGradient(f16, f17, w0Var.f32730a, w0Var.f32731b);
            }
        } else {
            if (f19 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
            }
            int[] iArr2 = w0Var.f32730a;
            float[] fArr2 = w0Var.f32731b;
            if (i11 != 1) {
                tileMode = i11 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
            } else {
                tileMode = Shader.TileMode.REPEAT;
            }
            radialGradient = new RadialGradient(f16, f17, f19, iArr2, fArr2, tileMode);
        }
        return new g(radialGradient, (ColorStateList) null, 0);
    }

    public void a(Float f10, int i4) {
        e0 e0Var;
        long j;
        long j10;
        long j11;
        int iA;
        long[] jArr;
        int i10 = i4;
        e0 e0Var2 = new e0(f10, v.f32464d);
        q.m mVar = (q.m) this.f296c;
        mVar.getClass();
        int i11 = -862048943;
        int iHashCode = Integer.hashCode(i10) * (-862048943);
        int i12 = iHashCode ^ (iHashCode << 16);
        int i13 = i12 >>> 7;
        int i14 = i12 & 127;
        int i15 = mVar.f30089d;
        int i16 = i13 & i15;
        int i17 = 0;
        loop0: while (true) {
            long[] jArr2 = mVar.f30086a;
            int i18 = i16 >> 3;
            int i19 = (i16 & 7) << 3;
            int i20 = i17;
            long j12 = (((-i19) >> 63) & (jArr2[i18 + 1] << (64 - i19))) | (jArr2[i18] >>> i19);
            long j13 = i14;
            long j14 = j12 ^ (j13 * 72340172838076673L);
            long j15 = (j14 - 72340172838076673L) & (~j14) & (-9187201950435737472L);
            while (j15 != 0) {
                iA = ((Long.numberOfTrailingZeros(j15) >> 3) + i16) & i15;
                int i21 = i11;
                if (mVar.f30087b[iA] == i10) {
                    e0Var = e0Var2;
                    break loop0;
                } else {
                    j15 &= j15 - 1;
                    i11 = i21;
                }
            }
            int i22 = i11;
            if ((j12 & ((~j12) << 6) & (-9187201950435737472L)) != 0) {
                int iA2 = mVar.a(i13);
                long j16 = 255;
                if (mVar.f30091f != 0 || ((mVar.f30086a[iA2 >> 3] >> ((iA2 & 7) << 3)) & 255) == 254) {
                    e0Var = e0Var2;
                    j = j13;
                    j10 = 255;
                    j11 = 128;
                    iA = iA2;
                } else {
                    int i23 = mVar.f30089d;
                    if (i23 > 8) {
                        j11 = 128;
                        if (Long.compareUnsigned(((long) mVar.f30090e) * 32, ((long) i23) * 25) <= 0) {
                            long[] jArr3 = mVar.f30086a;
                            int i24 = mVar.f30089d;
                            int[] iArr = mVar.f30087b;
                            Object[] objArr = mVar.f30088c;
                            int i25 = (i24 + 7) >> 3;
                            int i26 = 0;
                            while (i26 < i25) {
                                long j17 = jArr3[i26] & (-9187201950435737472L);
                                jArr3[i26] = (-72340172838076674L) & ((~j17) + (j17 >>> 7));
                                i26++;
                                j16 = j16;
                                j13 = j13;
                            }
                            j = j13;
                            j10 = j16;
                            char c10 = 7;
                            int iK = wf.l.K(jArr3);
                            int i27 = iK - 1;
                            jArr3[i27] = (jArr3[i27] & 72057594037927935L) | (-72057594037927936L);
                            jArr3[iK] = jArr3[0];
                            int i28 = 0;
                            while (i28 != i24) {
                                int i29 = i28 >> 3;
                                int i30 = (i28 & 7) << 3;
                                long j18 = (jArr3[i29] >> i30) & j10;
                                if (j18 != 128 && j18 == 254) {
                                    int iHashCode2 = Integer.hashCode(iArr[i28]) * i22;
                                    int i31 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i32 = i31 >>> 7;
                                    int iA3 = mVar.a(i32);
                                    int i33 = i32 & i24;
                                    char c11 = c10;
                                    if (((iA3 - i33) & i24) / 8 == ((i28 - i33) & i24) / 8) {
                                        jArr3[i29] = ((~(j10 << i30)) & jArr3[i29]) | (((long) (i31 & 127)) << i30);
                                        jArr3[jArr3.length - 1] = (jArr3[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    } else {
                                        int i34 = iA3 >> 3;
                                        long j19 = jArr3[i34];
                                        int i35 = (iA3 & 7) << 3;
                                        if (((j19 >> i35) & j10) == 128) {
                                            jArr3[i34] = (j19 & (~(j10 << i35))) | (((long) (i31 & 127)) << i35);
                                            jArr3[i29] = (jArr3[i29] & (~(j10 << i30))) | (128 << i30);
                                            iArr[iA3] = iArr[i28];
                                            iArr[i28] = 0;
                                            objArr[iA3] = objArr[i28];
                                            objArr[i28] = null;
                                        } else {
                                            jArr3[i34] = (((long) (i31 & 127)) << i35) | (j19 & (~(j10 << i35)));
                                            int i36 = iArr[iA3];
                                            iArr[iA3] = iArr[i28];
                                            iArr[i28] = i36;
                                            Object obj = objArr[iA3];
                                            objArr[iA3] = objArr[i28];
                                            objArr[i28] = obj;
                                            i28--;
                                        }
                                        jArr3[jArr3.length - 1] = (jArr3[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    }
                                    i28++;
                                    e0Var2 = e0Var2;
                                    c10 = c11;
                                } else {
                                    i28++;
                                }
                            }
                            e0Var = e0Var2;
                            mVar.f30091f = s.a(mVar.f30089d) - mVar.f30090e;
                        }
                        iA = mVar.a(i13);
                    } else {
                        j11 = 128;
                    }
                    e0Var = e0Var2;
                    j = j13;
                    j10 = 255;
                    int iB = s.b(mVar.f30089d);
                    long[] jArr4 = mVar.f30086a;
                    int[] iArr2 = mVar.f30087b;
                    Object[] objArr2 = mVar.f30088c;
                    int i37 = mVar.f30089d;
                    mVar.c(iB);
                    long[] jArr5 = mVar.f30086a;
                    int[] iArr3 = mVar.f30087b;
                    Object[] objArr3 = mVar.f30088c;
                    int i38 = mVar.f30089d;
                    int i39 = 0;
                    while (i39 < i37) {
                        if (((jArr4[i39 >> 3] >> ((i39 & 7) << 3)) & 255) < j11) {
                            int i40 = iArr2[i39];
                            int iHashCode3 = Integer.hashCode(i40) * i22;
                            int i41 = iHashCode3 ^ (iHashCode3 << 16);
                            int iA4 = mVar.a(i41 >>> 7);
                            jArr = jArr5;
                            long j20 = i41 & 127;
                            int i42 = iA4 >> 3;
                            int i43 = (iA4 & 7) << 3;
                            long j21 = (jArr[i42] & (~(255 << i43))) | (j20 << i43);
                            jArr[i42] = j21;
                            jArr[(((iA4 - 7) & i38) + (i38 & 7)) >> 3] = j21;
                            iArr3[iA4] = i40;
                            objArr3[iA4] = objArr2[i39];
                        } else {
                            jArr = jArr5;
                        }
                        i39++;
                        jArr4 = jArr4;
                        jArr5 = jArr;
                    }
                    iA = mVar.a(i13);
                }
                mVar.f30090e++;
                int i44 = mVar.f30091f;
                long[] jArr6 = mVar.f30086a;
                int i45 = iA >> 3;
                long j22 = jArr6[i45];
                int i46 = (iA & 7) << 3;
                mVar.f30091f = i44 - (((j22 >> i46) & j10) == j11 ? 1 : 0);
                int i47 = mVar.f30089d;
                long j23 = (j22 & (~(j10 << i46))) | (j << i46);
                jArr6[i45] = j23;
                jArr6[(((iA - 7) & i47) + (i47 & 7)) >> 3] = j23;
                break;
            }
            i17 = i20 + 8;
            i16 = (i16 + i17) & i15;
            i10 = i4;
            i11 = i22;
        }
        mVar.f30087b[iA] = i4;
        mVar.f30088c[iA] = e0Var;
    }

    public void b() {
        WeakReference weakReference;
        this.f295b = 0;
        Iterator it = ((LinkedHashMap) this.f296c).values().iterator();
        while (it.hasNext()) {
            ArrayList arrayList = (ArrayList) it.next();
            if (arrayList.size() <= 1) {
                n6.g gVar = (n6.g) wf.m.m0(arrayList);
                if (((gVar == null || (weakReference = gVar.f28407b) == null) ? null : (Bitmap) weakReference.get()) == null) {
                    it.remove();
                }
            } else {
                int size = arrayList.size();
                int i4 = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    int i11 = i10 - i4;
                    if (((n6.g) arrayList.get(i11)).f28407b.get() == null) {
                        arrayList.remove(i11);
                        i4++;
                    }
                }
                if (arrayList.isEmpty()) {
                    it.remove();
                }
            }
        }
    }

    @Override // pa.y
    public /* synthetic */ ListenableFuture call() {
        return ((v7.n) this.f296c).F(this.f295b);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.s6
    public byte[] d(int i4, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArrM;
        byte[] bArrA;
        switch (this.f294a) {
            case 10:
                if (bArr2.length < i4) {
                    throw new GeneralSecurityException("ciphertext too short");
                }
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, i4, bArr2.length);
                a4 a4Var = (a4) this.f296c;
                byte[] bArrCopyOf = Arrays.copyOf(bArr, a4Var.f16194a);
                int i10 = a4Var.f16194a;
                byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, i10, a4Var.f16195b + i10);
                we.m mVar = new we.m();
                mVar.f35032b = null;
                mVar.f35033c = null;
                mVar.f35034d = null;
                mVar.f35031a = a4Var;
                mVar.f35032b = new i7(com.google.android.gms.internal.p000firebaseauthapi.d.a(bArrCopyOf), 3);
                mVar.f35033c = new i7(com.google.android.gms.internal.p000firebaseauthapi.d.a(bArrCopyOfRange2), 3);
                return vf.c(mVar.u()).a(bArrCopyOfRange, com.google.android.gms.internal.p000firebaseauthapi.g3.S);
            default:
                if (bArr2.length < i4) {
                    throw new GeneralSecurityException("ciphertext too short");
                }
                byte[] bArrCopyOfRange3 = Arrays.copyOfRange(bArr2, i4, bArr2.length);
                v6 v6Var = new v6(11);
                v6Var.f16904c = null;
                v6Var.f16905d = null;
                v6Var.f16903b = (t5) this.f296c;
                v6Var.f16904c = new i7(com.google.android.gms.internal.p000firebaseauthapi.d.a(bArr), 3);
                r5 r5VarD = v6Var.d();
                pf pfVar = new pf(((com.google.android.gms.internal.p000firebaseauthapi.d) r5VarD.Z.f16515b).b(), r5VarD.f16770a0);
                byte[][] bArr3 = {com.google.android.gms.internal.p000firebaseauthapi.g3.S};
                int length = bArrCopyOfRange3.length;
                byte[] bArr4 = pfVar.f16737c;
                if (length < bArr4.length + 16) {
                    throw new GeneralSecurityException("Ciphertext too short.");
                }
                if (!y8.b(bArr4, bArrCopyOfRange3)) {
                    throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
                }
                Cipher cipher = (Cipher) pf.f16734f.get();
                byte[] bArrCopyOfRange4 = Arrays.copyOfRange(bArrCopyOfRange3, bArr4.length, bArr4.length + 16);
                byte[] bArr5 = (byte[]) bArrCopyOfRange4.clone();
                bArr5[8] = (byte) (bArr5[8] & 127);
                bArr5[12] = (byte) (bArr5[12] & 127);
                cipher.init(2, new SecretKeySpec(pfVar.f16736b, "AES"), new IvParameterSpec(bArr5));
                int length2 = bArr4.length + 16;
                int length3 = bArrCopyOfRange3.length - length2;
                byte[] bArrDoFinal = cipher.doFinal(bArrCopyOfRange3, length2, length3);
                if (length3 == 0 && bArrDoFinal == null && "The Android Project".equals(System.getProperty("java.vendor"))) {
                    bArrDoFinal = new byte[0];
                }
                byte[][] bArr6 = (byte[][]) Arrays.copyOf(bArr3, 2);
                bArr6[1] = bArrDoFinal;
                int length4 = bArr6.length;
                n9 n9Var = pfVar.f16735a;
                if (length4 == 0) {
                    bArrA = n9Var.a(16, pf.f16733e);
                } else {
                    byte[] bArrA2 = n9Var.a(16, pf.f16732d);
                    for (int i11 = 0; i11 < bArr6.length - 1; i11++) {
                        byte[] bArr7 = bArr6[i11];
                        if (bArr7 == null) {
                            bArr7 = new byte[0];
                        }
                        bArrA2 = com.google.android.gms.internal.p000firebaseauthapi.g3.M(com.google.android.gms.internal.p000firebaseauthapi.g3.b0(bArrA2), n9Var.a(16, bArr7));
                    }
                    byte[] bArr8 = bArr6[bArr6.length - 1];
                    if (bArr8.length >= 16) {
                        if (bArr8.length < bArrA2.length) {
                            throw new IllegalArgumentException("xorEnd requires a.length >= b.length");
                        }
                        int length5 = bArr8.length - bArrA2.length;
                        bArrM = Arrays.copyOf(bArr8, bArr8.length);
                        for (int i12 = 0; i12 < bArrA2.length; i12++) {
                            int i13 = length5 + i12;
                            bArrM[i13] = (byte) (bArrM[i13] ^ bArrA2[i12]);
                        }
                    } else {
                        if (bArr8.length >= 16) {
                            throw new IllegalArgumentException("x must be smaller than a block.");
                        }
                        byte[] bArrCopyOf2 = Arrays.copyOf(bArr8, 16);
                        bArrCopyOf2[bArr8.length] = -128;
                        bArrM = com.google.android.gms.internal.p000firebaseauthapi.g3.M(bArrCopyOf2, com.google.android.gms.internal.p000firebaseauthapi.g3.b0(bArrA2));
                    }
                    bArrA = n9Var.a(16, bArrM);
                }
                if (MessageDigest.isEqual(bArrCopyOfRange4, bArrA)) {
                    return bArrDoFinal;
                }
                throw new AEADBadTagException("Integrity check failed.");
        }
    }

    @Override // a8.i
    public /* synthetic */ void e(JsonWriter jsonWriter) throws IOException {
        int i4 = this.f295b;
        Map map = (Map) this.f296c;
        jsonWriter.name("params").beginObject();
        jsonWriter.name("firstline").beginObject();
        jsonWriter.name("code").value(i4);
        jsonWriter.endObject();
        j.d(jsonWriter, map);
        jsonWriter.endObject();
    }

    public void f(int i4, int i10) {
        int i11 = i10 + i4;
        char[] cArr = (char[]) this.f296c;
        if (cArr.length <= i11) {
            int i12 = i4 * 2;
            if (i11 < i12) {
                i11 = i12;
            }
            char[] cArrCopyOf = Arrays.copyOf(cArr, i11);
            kotlin.jvm.internal.m.e(cArrCopyOf, "copyOf(...)");
            this.f296c = cArrCopyOf;
        }
    }

    @Override // com.google.android.gms.internal.ads.ja1
    public void g(Throwable th2) {
        switch (this.f294a) {
            case 6:
                break;
            default:
                u7.k.C.f33314h.d("BufferingUrlPinger.attributionReportingManager", th2);
                break;
        }
    }

    public void h() {
        lh.b bVar = lh.b.f27834c;
        char[] array = (char[]) this.f296c;
        bVar.getClass();
        kotlin.jvm.internal.m.f(array, "array");
        synchronized (bVar) {
            int i4 = bVar.f1317a;
            if (array.length + i4 < lh.a.f27833a) {
                bVar.f1317a = i4 + array.length;
                ((wf.k) bVar.f1318b).addLast(array);
            }
        }
    }

    public synchronized void i(n6.b bVar, Bitmap bitmap, Map map, int i4) {
        try {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.f296c;
            Object arrayList = linkedHashMap.get(bVar);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(bVar, arrayList);
            }
            ArrayList arrayList2 = (ArrayList) arrayList;
            int iIdentityHashCode = System.identityHashCode(bitmap);
            n6.g gVar = new n6.g(iIdentityHashCode, new WeakReference(bitmap), map, i4);
            int size = arrayList2.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    arrayList2.add(gVar);
                    break;
                }
                n6.g gVar2 = (n6.g) arrayList2.get(i10);
                if (i4 >= gVar2.f28409d) {
                    if (gVar2.f28406a != iIdentityHashCode || gVar2.f28407b.get() != bitmap) {
                        arrayList2.add(i10, gVar);
                        break;
                    } else {
                        arrayList2.set(i10, gVar);
                        break;
                    }
                }
                i10++;
            }
            int i11 = this.f295b;
            this.f295b = i11 + 1;
            if (i11 >= 10) {
                b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void j(String text) {
        kotlin.jvm.internal.m.f(text, "text");
        int length = text.length();
        if (length == 0) {
            return;
        }
        f(this.f295b, length);
        text.getChars(0, text.length(), (char[]) this.f296c, this.f295b);
        this.f295b += length;
    }

    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v6 */
    public String k(ArrayList arrayList) {
        StringBuilder sb2 = new StringBuilder();
        int size = arrayList.size();
        ?? r7 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            sb2.append(((String) arrayList.get(i4)).toLowerCase(Locale.US));
            sb2.append('\n');
        }
        String[] strArrSplit = sb2.toString().split("\n");
        if (strArrSplit.length == 0) {
            return "";
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(CodedOutputStream.DEFAULT_BUFFER_SIZE);
        Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 10);
        int i10 = this.f295b;
        PriorityQueue priorityQueue = new PriorityQueue(i10, new com.google.android.gms.internal.ads.d(17));
        int i11 = 0;
        while (i11 < strArrSplit.length) {
            String[] strArrD = bp1.D(strArrSplit[i11], r7);
            if (strArrD.length != 0) {
                int length = strArrD.length;
                if (length < 6) {
                    tt.s(i10, tt.C(length, strArrD), tt.u(strArrD, r7, length), length, priorityQueue);
                } else {
                    long jC = tt.C(6, strArrD);
                    tt.s(i10, jC, tt.u(strArrD, r7, 6), 6, priorityQueue);
                    int i12 = 1;
                    while (true) {
                        int length2 = strArrD.length;
                        if (i12 < length2 - 5) {
                            int iH = bp1.h(strArrD[i12 - 1]);
                            int iH2 = bp1.h(strArrD[i12 + 5]);
                            int i13 = i12;
                            ByteArrayOutputStream byteArrayOutputStream2 = byteArrayOutputStream;
                            String strU = tt.u(strArrD, i13, 6);
                            jC = (((((long) iH2) + 2147483647L) % 1073807359) + (((((jC + 1073807359) - ((((((long) iH) + 2147483647L) % 1073807359) * tt.x(5, 16785407L)) % 1073807359)) % 1073807359) * 16785407) % 1073807359)) % 1073807359;
                            tt.s(i10, jC, strU, length2, priorityQueue);
                            i12 = i13 + 1;
                            strArrSplit = strArrSplit;
                            byteArrayOutputStream = byteArrayOutputStream2;
                        }
                    }
                }
            }
            i11++;
            strArrSplit = strArrSplit;
            byteArrayOutputStream = byteArrayOutputStream;
            r7 = 0;
        }
        ByteArrayOutputStream byteArrayOutputStream3 = byteArrayOutputStream;
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            try {
                base64OutputStream.write(((ri) this.f296c).s(((si) it.next()).f12850b));
            } catch (IOException e10) {
                int i14 = z.f37050b;
                m.d("Error while writing hash to byteStream", e10);
            }
        }
        try {
            base64OutputStream.close();
        } catch (IOException e11) {
            int i15 = z.f37050b;
            m.d("HashManager: Unable to convert to Base64.", e11);
        }
        try {
            byteArrayOutputStream3.close();
            return byteArrayOutputStream3.toString();
        } catch (IOException e12) {
            int i16 = z.f37050b;
            m.d("HashManager: Unable to convert to Base64.", e12);
            return "";
        }
    }

    public long m(k2 k2Var) {
        int i4;
        bn0 bn0Var = (bn0) this.f296c;
        int i10 = 0;
        k2Var.l(bn0Var.f6617a, 0, 1, false);
        int i11 = bn0Var.f6617a[0] & 255;
        if (i11 == 0) {
            return Long.MIN_VALUE;
        }
        int i12 = 128;
        int i13 = 0;
        while (true) {
            i4 = i13 + 1;
            if ((i11 & i12) != 0) {
                break;
            }
            i12 >>= 1;
            i13 = i4;
        }
        int i14 = i11 & (~i12);
        k2Var.l(bn0Var.f6617a, 1, i13, false);
        while (i10 < i13) {
            i10++;
            i14 = (bn0Var.f6617a[i10] & 255) + (i14 << 8);
        }
        this.f295b += i4;
        return i14;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        if (!task.isSuccessful()) {
            return Boolean.FALSE;
        }
        int i4 = this.f295b;
        rd rdVar = (rd) this.f296c;
        lx0 lx0Var = (lx0) task.getResult();
        byte[] bArrB = ((ud) rdVar.e()).b();
        lx0Var.getClass();
        bi.b bVar = new bi.b(lx0Var, bArrB);
        bVar.f2893c = i4;
        bVar.l();
        return Boolean.TRUE;
    }

    public String toString() {
        switch (this.f294a) {
            case 4:
                s81 s81Var = (s81) this.f296c;
                ArrayList arrayList = new ArrayList(s81Var.f12727b);
                for (int i4 = 0; i4 < s81Var.f12727b; i4++) {
                    arrayList.add(zr0.a(s81Var.a(i4)));
                }
                String strA = zr0.a(this.f295b);
                String string = arrayList.toString();
                StringBuilder sb2 = new StringBuilder(a4.a.c(strA.length() + 37, 1, string));
                sb2.append("UnsupportedBrands{major=");
                sb2.append(strA);
                sb2.append(", compatible=");
                sb2.append(string);
                sb2.append("}");
                return sb2.toString();
            case 15:
                return new String((char[]) this.f296c, 0, this.f295b);
            case 19:
                StringBuilder sb3 = new StringBuilder("AnimationResult(endReason=");
                int i10 = this.f295b;
                sb3.append(i10 != 1 ? i10 != 2 ? "null" : "Finished" : "BoundReached");
                sb3.append(", endState=");
                sb3.append((t.i) this.f296c);
                sb3.append(')');
                return sb3.toString();
            default:
                return super.toString();
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.s6
    public int zza() {
        switch (this.f294a) {
            case 10:
                break;
        }
        return this.f295b;
    }

    @Override // com.google.android.gms.internal.ads.ja1
    /* JADX INFO: renamed from: zzb */
    public void mo41zzb(Object obj) {
        switch (this.f294a) {
            case 6:
                String strJ = hc.j(this.f295b);
                u7.k.C.f33316k.getClass();
                ((qe0) ((hx) this.f296c).f8824e).c(System.currentTimeMillis(), strJ);
                break;
            default:
                vq0 vq0Var = (vq0) this.f296c;
                String str = (String) obj;
                int i4 = this.f295b;
                hq0 hq0Var = vq0Var.f13970a;
                if (!hq0Var.f8744i0) {
                    vq0Var.f13972c.b(str, hq0Var.f8773x0, vq0Var.f13974e, null);
                } else {
                    ut0 ut0Var = vq0Var.f13973d;
                    String str2 = vq0Var.f13971b.f9467b;
                    ut0Var.getClass();
                    u7.k.C.f33316k.getClass();
                    sb sbVar = new sb(i4, System.currentTimeMillis(), str2, str);
                    ji0 ji0Var = ut0Var.f13676a;
                    ji0Var.getClass();
                    ji0Var.k(new u50(7, (Object) ji0Var, (Object) sbVar, false));
                }
                break;
        }
    }

    public /* synthetic */ g(int i4, Object obj, int i10) {
        this.f294a = i10;
        this.f295b = i4;
        this.f296c = obj;
    }

    public /* synthetic */ g(Object obj, int i4, int i10) {
        this.f294a = i10;
        this.f295b = i4;
        this.f296c = obj;
    }

    public g(int i4) {
        this.f294a = 5;
        this.f296c = new ri(0);
        this.f295b = i4;
    }

    public g(v8.b bVar, int i4) {
        this.f294a = 2;
        w8.z.h(bVar);
        this.f296c = bVar;
        this.f295b = i4;
    }

    public g(int[] iArr, int i4) {
        s81 s81Var;
        this.f294a = 4;
        this.f295b = i4;
        if (iArr != null) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            s81Var = new s81(iArrCopyOf, iArrCopyOf.length);
        } else {
            s81Var = s81.f12725c;
        }
        this.f296c = s81Var;
    }

    public g(t5 t5Var) {
        this.f294a = 11;
        this.f296c = t5Var;
        this.f295b = t5Var.f16829a;
    }

    public g(a4 a4Var) {
        this.f294a = 10;
        this.f296c = a4Var;
        this.f295b = a4Var.f16194a + a4Var.f16195b;
    }

    public g(Shader shader, ColorStateList colorStateList, int i4) {
        this.f294a = 21;
        this.f296c = shader;
        this.f295b = i4;
    }

    public g(int i4, q3 q3Var) {
        this.f294a = 18;
        this.f295b = i4;
        this.f296c = new q3[]{q3Var};
    }

    public g(q3 q3Var, q3 q3Var2) {
        this.f294a = 18;
        this.f295b = 62;
        this.f296c = new q3[]{q3Var, q3Var2};
    }

    public g(int i4, byte b10) {
        this.f294a = i4;
        switch (i4) {
            case 3:
                this.f296c = new bn0(8);
                break;
            case 16:
                this.f296c = new LinkedHashMap();
                break;
            case 20:
                this.f295b = 300;
                int i10 = q.g.f30071a;
                this.f296c = new q.m(6);
                break;
            default:
                this.f295b = 1;
                this.f296c = Collections.singletonList(null);
                break;
        }
    }

    private final void l(Throwable th2) {
    }

    public g(ArrayList arrayList) {
        this.f294a = 1;
        this.f295b = 0;
        this.f296c = arrayList;
    }
}
