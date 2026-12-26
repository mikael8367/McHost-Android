package androidx.room;

import android.os.RemoteException;
import android.util.Log;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import cf.ag;
import cf.bg;
import cf.df;
import cf.eh;
import cf.fh;
import cf.hg;
import cf.hh;
import cf.hj;
import cf.ig;
import cf.kg;
import cf.l3;
import cf.mh;
import cf.of;
import cf.p4;
import cf.th;
import cf.v5;
import cf.w8;
import cf.xh;
import cf.yc;
import cf.za;
import com.google.android.gms.internal.ads.zu;
import com.mcdroid.service.ServerProcess;
import com.mcdroid.util.NativeProcess;
import d0.c2;
import d0.o1;
import f0.n1;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import java.util.zip.ZipEntry;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h extends kotlin.jvm.internal.k implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1623a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(int i4, Object obj, Class cls, String str, String str2, int i10, int i11) {
        super(i4, i10, cls, obj, str, str2);
        this.f1623a = i11;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0071  */
    /* JADX WARN: Code duplicated, block: B:24:0x0081  */
    private final Object b(Object obj) {
        g2.a aVar;
        int iA;
        Integer numValueOf;
        KeyEvent keyEvent = ((l1.b) obj).f26498a;
        o1 o1Var = (o1) this.receiver;
        n1 n1Var = o1Var.f19159f;
        boolean z2 = o1Var.f19157d;
        boolean z8 = true;
        if (keyEvent.getAction() != 0 || Character.isISOControl(keyEvent.getUnicodeChar())) {
            aVar = null;
        } else {
            d0.p0 p0Var = o1Var.f19162i;
            p0Var.getClass();
            int unicodeChar = keyEvent.getUnicodeChar();
            if ((Integer.MIN_VALUE & unicodeChar) != 0) {
                p0Var.f19171a = Integer.valueOf(unicodeChar & Integer.MAX_VALUE);
                numValueOf = null;
            } else {
                Integer num = p0Var.f19171a;
                if (num != null) {
                    p0Var.f19171a = null;
                    int deadChar = KeyCharacterMap.getDeadChar(num.intValue(), unicodeChar);
                    numValueOf = Integer.valueOf(deadChar);
                    if (deadChar == 0) {
                        numValueOf = null;
                    }
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(unicodeChar);
                    }
                } else {
                    numValueOf = Integer.valueOf(unicodeChar);
                }
            }
            if (numValueOf != null) {
                aVar = new g2.a(new StringBuilder().appendCodePoint(numValueOf.intValue()).toString(), 1);
            } else {
                aVar = null;
            }
        }
        if (aVar != null) {
            if (z2) {
                o1Var.a(th.E(aVar));
                n1Var.f21407a = null;
            } else {
                z8 = false;
            }
        } else if (androidx.datastore.preferences.protobuf.l1.m(keyEvent) != 2 || (iA = o1Var.j.a(keyEvent)) == 0) {
            z8 = false;
        } else {
            boolean z10 = true;
            switch (iA) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                case 17:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE:
                case 36:
                case 37:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                case 39:
                case 40:
                case 41:
                case 42:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_OPERATIVE_EVENT_FAILURE_VALUE:
                    z10 = false;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 44:
                case 45:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_EXTRAS_EXCEEDED_SIZE_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_STARTED_VALUE:
                    if (z10 && !z2) {
                        z8 = false;
                    } else {
                        kotlin.jvm.internal.x xVar = new kotlin.jvm.internal.x();
                        xVar.f26132a = true;
                        d0.n1 n1Var2 = new d0.n1(iA, o1Var, xVar);
                        g2.u uVar = o1Var.f19156c;
                        f0.i1 i1Var = new f0.i1(uVar, o1Var.f19160g, o1Var.f19154a.d(), n1Var);
                        n1Var2.invoke(i1Var);
                        if (!a2.a0.a(i1Var.f21344f, uVar.f21873b) || !kotlin.jvm.internal.m.a(i1Var.f21345g, uVar.f21872a)) {
                            o1Var.f19163k.invoke(g2.u.a(uVar, i1Var.f21345g, i1Var.f21344f, 4));
                        }
                        c2 c2Var = o1Var.f19161h;
                        if (c2Var != null) {
                            c2Var.f18997e = true;
                        }
                        z8 = xVar.f26132a;
                    }
                    break;
                default:
                    throw null;
            }
        }
        return Boolean.valueOf(z8);
    }

    @Override // kg.c
    public final Object invoke(Object obj) throws IOException {
        int i4;
        String str = "SHA-256";
        String str2 = "digest(...)";
        int i10 = 2;
        int i11 = 1;
        switch (this.f1623a) {
            case 0:
                Set p10 = (Set) obj;
                kotlin.jvm.internal.m.f(p10, "p0");
                j jVar = (j) this.receiver;
                ReentrantLock reentrantLock = jVar.f1643e;
                reentrantLock.lock();
                try {
                    List<w> listN0 = wf.m.N0(jVar.f1642d.values());
                    reentrantLock.unlock();
                    for (w wVar : listN0) {
                        wVar.getClass();
                        int[] iArr = wVar.f1759b;
                        int length = iArr.length;
                        Collection tables = wf.v.f35062a;
                        if (length != 0) {
                            if (length != 1) {
                                xf.g gVar = new xf.g();
                                int length2 = iArr.length;
                                int i12 = 0;
                                int i13 = 0;
                                while (i12 < length2) {
                                    int i14 = i13 + 1;
                                    if (p10.contains(Integer.valueOf(iArr[i12]))) {
                                        gVar.add(wVar.f1760c[i13]);
                                    }
                                    i12++;
                                    i13 = i14;
                                }
                                tables = hj.c(gVar);
                            } else if (p10.contains(Integer.valueOf(iArr[0]))) {
                                tables = wVar.f1761d;
                            }
                        }
                        if (!tables.isEmpty()) {
                            zu zuVar = wVar.f1758a;
                            zuVar.getClass();
                            kotlin.jvm.internal.m.f(tables, "tables");
                            p pVar = (p) zuVar.f15779b;
                            if (!pVar.f1716e.get()) {
                                try {
                                    f fVar = pVar.f1718g;
                                    if (fVar != null) {
                                        try {
                                            fVar.M3(pVar.f1717f, (String[]) tables.toArray(new String[0]));
                                        } catch (RemoteException e10) {
                                            e = e10;
                                            Log.w("ROOM", "Cannot broadcast invalidation", e);
                                        }
                                    }
                                } catch (RemoteException e11) {
                                    e = e11;
                                }
                            }
                        }
                    }
                    return vf.r.f34459a;
                } catch (Throwable th2) {
                    reentrantLock.unlock();
                    throw th2;
                }
            case 1:
                ZipEntry p11 = (ZipEntry) obj;
                kotlin.jvm.internal.m.f(p11, "p0");
                return ((v5) this.receiver).Q(p11);
            case 2:
                File p12 = (File) obj;
                kotlin.jvm.internal.m.f(p12, "p0");
                ((p4) this.receiver).getClass();
                return p4.d(p12);
            case 3:
                File p13 = (File) obj;
                kotlin.jvm.internal.m.f(p13, "p0");
                ((p4) this.receiver).getClass();
                return p4.d(p13);
            case 4:
                String p14 = (String) obj;
                kotlin.jvm.internal.m.f(p14, "p0");
                ((w8) this.receiver).getClass();
                return w8.a(p14);
            case 5:
                String p15 = (String) obj;
                kotlin.jvm.internal.m.f(p15, "p0");
                ((w8) this.receiver).getClass();
                return w8.a(p15);
            case 6:
                String p16 = (String) obj;
                kotlin.jvm.internal.m.f(p16, "p0");
                ((w8) this.receiver).getClass();
                return w8.a(p16);
            case 7:
                String p17 = (String) obj;
                kotlin.jvm.internal.m.f(p17, "p0");
                ((df) this.receiver).getClass();
                return df.d(p17);
            case 8:
                String p18 = (String) obj;
                kotlin.jvm.internal.m.f(p18, "p0");
                ((yc) this.receiver).getClass();
                return yc.g(p18);
            case 9:
                String p19 = (String) obj;
                kotlin.jvm.internal.m.f(p19, "p0");
                ((yc) this.receiver).getClass();
                return yc.g(p19);
            case 10:
                String str3 = "";
                byte[] p20 = (byte[]) obj;
                kotlin.jvm.internal.m.f(p20, "p0");
                ((ag) this.receiver).getClass();
                int length3 = p20.length;
                if (10 > length3 || length3 >= 65536 || !kotlin.jvm.internal.m.a(wf.l.N(a4.a.C("SHA-256", "digest(...)", p20), str3, new of(i10), 30), "dbfe41ba005143357de693fe2f53cbe081945e55261cdacfdd6062e5000468f5")) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                if (Arrays.equals(wf.l.C(p20, 0, 4), new byte[]{-54, -2, -70, -66})) {
                    int i15 = 6;
                    if (ag.b(6, p20) == 61) {
                        kotlin.jvm.internal.a0 a0Var = new kotlin.jvm.internal.a0();
                        a0Var.f26120a = ag.b(8, p20);
                        kotlin.jvm.internal.a0 a0Var2 = new kotlin.jvm.internal.a0();
                        a0Var2.f26120a = 10;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        int i16 = 1;
                        while (i16 < a0Var.f26120a) {
                            int i17 = a0Var2.f26120a;
                            if (i17 >= p20.length) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            int i18 = i17 + 1;
                            a0Var2.f26120a = i18;
                            switch (p20[i17] & 255) {
                                case 1:
                                    int iB = ag.b(i18, p20);
                                    int i19 = a0Var2.f26120a + 2;
                                    a0Var2.f26120a = i19;
                                    if (i19 + iB > p20.length) {
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    Integer numValueOf = Integer.valueOf(i16);
                                    int i20 = a0Var2.f26120a;
                                    linkedHashMap.put(numValueOf, wf.l.C(p20, i20, i20 + iB));
                                    a0Var2.f26120a += iB;
                                    break;
                                    break;
                                case 2:
                                case 13:
                                case 14:
                                default:
                                    throw new IllegalStateException("Unreviewed constant pool tag");
                                case 3:
                                case 4:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 17:
                                case 18:
                                    a0Var2.f26120a = i17 + 5;
                                    break;
                                case 5:
                                case 6:
                                    a0Var2.f26120a = i17 + 9;
                                    i16++;
                                    break;
                                case 7:
                                case 8:
                                case 16:
                                case 19:
                                case 20:
                                    a0Var2.f26120a = i17 + 3;
                                    break;
                                case 15:
                                    a0Var2.f26120a = i17 + 4;
                                    break;
                            }
                            if (a0Var2.f26120a > p20.length) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            i16++;
                        }
                        int i21 = a0Var2.f26120a;
                        int i22 = i21 + 6;
                        a0Var2.f26120a = i22;
                        int iB2 = (ag.b(i22, p20) * 2) + 2 + a0Var2.f26120a;
                        a0Var2.f26120a = iB2;
                        if (iB2 > p20.length) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        int iB3 = ag.b(iB2, p20);
                        a0Var2.f26120a += 2;
                        if (iB3 > 2048) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        int i23 = 0;
                        while (i23 < iB3) {
                            int iB4 = ag.b(a0Var2.f26120a + i15, p20);
                            a0Var2.f26120a += 8;
                            ag.a(a0Var2, p20, iB4);
                            i23++;
                            i15 = i15;
                        }
                        int i24 = i15;
                        int iB5 = ag.b(a0Var2.f26120a, p20);
                        a0Var2.f26120a += 2;
                        if (iB5 > 2048) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        for (int i25 = 0; i25 < iB5; i25++) {
                            int iB6 = ag.b(a0Var2.f26120a + 6, p20);
                            a0Var2.f26120a += 8;
                            ag.a(a0Var2, p20, iB6);
                        }
                        int iB7 = ag.b(a0Var2.f26120a, p20);
                        a0Var2.f26120a += 2;
                        if (iB7 > 64) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        int i26 = -1;
                        int i27 = -1;
                        int i28 = 0;
                        int i29 = 0;
                        while (i28 < iB7) {
                            int i30 = iB7;
                            int i31 = a0Var2.f26120a;
                            int iC = ag.c(i31 + 2, p20);
                            int i32 = i28;
                            byte[] bArr = (byte[]) wf.z.m0(Integer.valueOf(ag.b(a0Var2.f26120a, p20)), linkedHashMap);
                            int i33 = iC + 6 + a0Var2.f26120a;
                            a0Var2.f26120a = i33;
                            String str4 = str3;
                            if (i33 > p20.length) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            Charset charset = sg.a.f32173b;
                            byte[] bytes = "RuntimeVisibleAnnotations".getBytes(charset);
                            kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
                            if (Arrays.equals(bArr, bytes)) {
                                i4 = i24;
                                if (iC != i4 || ag.b(i31 + 6, p20) != 1 || ag.b(i31 + 10, p20) != 0) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                int iB8 = ag.b(i31 + 8, p20);
                                byte[] bArr2 = (byte[]) wf.z.m0(Integer.valueOf(iB8), linkedHashMap);
                                byte[] bytes2 = "Lnet/minecraftforge/fml/common/Mod$EventBusSubscriber;".getBytes(charset);
                                kotlin.jvm.internal.m.e(bytes2, "getBytes(...)");
                                if (!Arrays.equals(bArr2, bytes2)) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                i29++;
                                i27 = iB8;
                                i26 = i31;
                            } else {
                                i4 = i24;
                            }
                            i28 = i32 + 1;
                            i24 = i4;
                            iB7 = i30;
                            str3 = str4;
                        }
                        String str5 = str3;
                        if (a0Var2.f26120a != p20.length || i29 != 1 || i26 < i21) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                        int iD = ag.d(linkedHashMap, a0Var, dataOutputStream, "value");
                        int iD2 = ag.d(linkedHashMap, a0Var, dataOutputStream, "Lnet/minecraftforge/api/distmarker/Dist;");
                        int iD3 = ag.d(linkedHashMap, a0Var, dataOutputStream, "CLIENT");
                        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                        DataOutputStream dataOutputStream2 = new DataOutputStream(byteArrayOutputStream2);
                        try {
                            dataOutputStream2.writeShort(1);
                            dataOutputStream2.writeShort(i27);
                            dataOutputStream2.writeShort(1);
                            dataOutputStream2.writeShort(iD);
                            dataOutputStream2.writeByte(91);
                            dataOutputStream2.writeShort(1);
                            dataOutputStream2.writeByte(101);
                            dataOutputStream2.writeShort(iD2);
                            dataOutputStream2.writeShort(iD3);
                            dataOutputStream2.close();
                            if (byteArrayOutputStream2.size() != 16) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                            DataOutputStream dataOutputStream3 = new DataOutputStream(byteArrayOutputStream3);
                            try {
                                dataOutputStream3.write(p20, 0, 8);
                                dataOutputStream3.writeShort(a0Var.f26120a);
                                dataOutputStream3.write(p20, 10, i21 - 10);
                                dataOutputStream3.write(byteArrayOutputStream.toByteArray());
                                dataOutputStream3.write(p20, i21, i26 - i21);
                                dataOutputStream3.writeShort(ag.b(i26, p20));
                                dataOutputStream3.writeInt(byteArrayOutputStream2.size());
                                dataOutputStream3.write(byteArrayOutputStream2.toByteArray());
                                int i34 = i26 + 12;
                                dataOutputStream3.write(p20, i34, p20.length - i34);
                                dataOutputStream3.close();
                                byte[] byteArray = byteArrayOutputStream3.toByteArray();
                                kotlin.jvm.internal.m.c(byteArray);
                                if (kotlin.jvm.internal.m.a(wf.l.N(a4.a.C("SHA-256", "digest(...)", byteArray), str5, new of(2), 30), "dd6bc1c1e508f60cfb7cdf895d39b4be2182d4d21bbc38753331529146a169a1")) {
                                    return byteArray;
                                }
                                throw new IllegalArgumentException("Failed requirement.");
                            } catch (Throwable th3) {
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    v6.a.e(dataOutputStream3, th3);
                                    throw th4;
                                }
                            }
                        } catch (Throwable th5) {
                            try {
                                throw th5;
                            } catch (Throwable th6) {
                                v6.a.e(dataOutputStream2, th5);
                                throw th6;
                            }
                        }
                    }
                }
                throw new IllegalArgumentException("Failed requirement.");
            case 11:
                byte[] p21 = (byte[]) obj;
                kotlin.jvm.internal.m.f(p21, "p0");
                ((bg) this.receiver).getClass();
                int length4 = p21.length;
                if (10 > length4 || length4 >= 65536 || !kotlin.jvm.internal.m.a(wf.l.N(a4.a.C("SHA-256", "digest(...)", p21), "", new of(3), 30), "c79e0598faaaa741a14e59ba2b9657fd442b63557d267676048b154e897be106")) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                if (!Arrays.equals(wf.l.C(p21, 0, 4), new byte[]{-54, -2, -70, -66}) || bg.a(6, p21) != 61) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                kotlin.jvm.internal.a0 a0Var3 = new kotlin.jvm.internal.a0();
                a0Var3.f26120a = bg.a(8, p21);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                int i35 = 10;
                int i36 = 1;
                while (i36 < a0Var3.f26120a) {
                    if (i35 >= p21.length) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    int i37 = i35 + 1;
                    switch (p21[i35] & 255) {
                        case 1:
                            int i38 = i35 + 3;
                            int iA = bg.a(i37, p21) + i38;
                            if (iA > p21.length) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            linkedHashMap2.put(Integer.valueOf(i36), wf.l.C(p21, i38, iA));
                            i35 = iA;
                            break;
                            break;
                        case 2:
                        case 13:
                        case 14:
                        default:
                            throw new IllegalStateException("Unreviewed constant pool tag");
                        case 3:
                        case 4:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 17:
                        case 18:
                            i35 += 5;
                            break;
                        case 5:
                        case 6:
                            i35 += 9;
                            i36++;
                            break;
                        case 7:
                        case 8:
                        case 16:
                        case 19:
                        case 20:
                            i35 += 3;
                            break;
                        case 15:
                            i35 += 4;
                            break;
                    }
                    if (i35 > p21.length) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    i36++;
                }
                int i39 = i35 + 6;
                int iA2 = (bg.a(i39, p21) * 2) + 2 + i39;
                if (iA2 > p21.length) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int iA3 = bg.a(iA2, p21);
                int iB9 = iA2 + 2;
                if (iA3 > 2048) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                for (int i40 = 0; i40 < iA3; i40++) {
                    int iA4 = bg.a(iB9 + 6, p21);
                    iB9 += 8;
                    if (iA4 > 64) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    for (int i41 = 0; i41 < iA4; i41++) {
                        iB9 += bg.b(iB9 + 2, p21) + 6;
                        if (iB9 > p21.length) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                }
                int iA5 = bg.a(iB9, p21);
                int i42 = iB9 + 2;
                if (iA5 > 2048) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i43 = -1;
                int iB10 = i42;
                int i44 = 0;
                int i45 = 0;
                int i46 = 0;
                int i47 = -1;
                while (i46 < iA5) {
                    int i48 = iA5;
                    int iA6 = bg.a(iB10, p21);
                    int i49 = iB10;
                    byte[] bArr3 = (byte[]) wf.z.m0(Integer.valueOf(bg.a(i49 + 2, p21)), linkedHashMap2);
                    int i50 = i46;
                    byte[] bArr4 = (byte[]) wf.z.m0(Integer.valueOf(bg.a(i49 + 4, p21)), linkedHashMap2);
                    String str6 = str;
                    int i51 = i49 + 6;
                    String str7 = str2;
                    int iA7 = bg.a(i51, p21);
                    int i52 = i49 + 8;
                    Charset charset2 = sg.a.f32173b;
                    kotlin.jvm.internal.a0 a0Var4 = a0Var3;
                    byte[] bytes3 = "spbrevamped$LightingUpSkyDuringLightningTick".getBytes(charset2);
                    kotlin.jvm.internal.m.e(bytes3, "getBytes(...)");
                    boolean zEquals = Arrays.equals(bArr3, bytes3);
                    if (zEquals) {
                        if (iA6 == i11) {
                            byte[] bytes4 = "(Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation;)V".getBytes(charset2);
                            kotlin.jvm.internal.m.e(bytes4, "getBytes(...)");
                            if (Arrays.equals(bArr4, bytes4)) {
                                i45++;
                                i44 = iA7;
                                i43 = i51;
                            }
                        }
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    if (iA7 > 64) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    iB10 = i52;
                    for (int i53 = 0; i53 < iA7; i53++) {
                        if (zEquals) {
                            byte[] bArr5 = (byte[]) wf.z.m0(Integer.valueOf(bg.a(iB10, p21)), linkedHashMap2);
                            byte[] bytes5 = "RuntimeInvisibleAnnotations".getBytes(sg.a.f32173b);
                            kotlin.jvm.internal.m.e(bytes5, "getBytes(...)");
                            if (Arrays.equals(bArr5, bytes5)) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                        }
                        iB10 += bg.b(iB10 + 2, p21) + 6;
                        if (iB10 > p21.length) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                    if (zEquals) {
                        i47 = iB10;
                    }
                    i46 = i50 + 1;
                    iA5 = i48;
                    str = str6;
                    str2 = str7;
                    a0Var3 = a0Var4;
                    i11 = 1;
                }
                kotlin.jvm.internal.a0 a0Var5 = a0Var3;
                String str8 = str;
                String str9 = str2;
                if (i45 != i11 || i43 < i35 || i47 > p21.length || i44 >= 65535) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream4 = new DataOutputStream(byteArrayOutputStream4);
                int iC2 = bg.c(linkedHashMap2, a0Var5, dataOutputStream4, "RuntimeInvisibleAnnotations");
                int iC3 = bg.c(linkedHashMap2, a0Var5, dataOutputStream4, "Lnet/fabricmc/api/Environment;");
                int iC4 = bg.c(linkedHashMap2, a0Var5, dataOutputStream4, "value");
                int iC5 = bg.c(linkedHashMap2, a0Var5, dataOutputStream4, "Lnet/fabricmc/api/EnvType;");
                int iC6 = bg.c(linkedHashMap2, a0Var5, dataOutputStream4, "CLIENT");
                ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream5 = new DataOutputStream(byteArrayOutputStream5);
                try {
                    dataOutputStream5.writeShort(iC2);
                    dataOutputStream5.writeInt(13);
                    dataOutputStream5.writeShort(1);
                    dataOutputStream5.writeShort(iC3);
                    dataOutputStream5.writeShort(1);
                    dataOutputStream5.writeShort(iC4);
                    dataOutputStream5.writeByte(101);
                    dataOutputStream5.writeShort(iC5);
                    dataOutputStream5.writeShort(iC6);
                    dataOutputStream5.close();
                    byte[] bArrC = wf.l.C(p21, i35, p21.length);
                    int i54 = i43 - i35;
                    int i55 = i44 + 1;
                    bArrC[i54] = (byte) (i55 >>> 8);
                    bArrC[i54 + 1] = (byte) i55;
                    ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                    DataOutputStream dataOutputStream6 = new DataOutputStream(byteArrayOutputStream6);
                    try {
                        dataOutputStream6.write(p21, 0, 8);
                        dataOutputStream6.writeShort(a0Var5.f26120a);
                        dataOutputStream6.write(p21, 10, i35 - 10);
                        dataOutputStream6.write(byteArrayOutputStream4.toByteArray());
                        int i56 = i47 - i35;
                        dataOutputStream6.write(bArrC, 0, i56);
                        dataOutputStream6.write(byteArrayOutputStream5.toByteArray());
                        dataOutputStream6.write(bArrC, i56, bArrC.length - i56);
                        dataOutputStream6.close();
                        byte[] byteArray2 = byteArrayOutputStream6.toByteArray();
                        kotlin.jvm.internal.m.c(byteArray2);
                        if (kotlin.jvm.internal.m.a(wf.l.N(a4.a.C(str8, str9, byteArray2), "", new of(3), 30), "0b171f02c8b22e175877a70d356116e22a8cf74bd6b2330a6c82769c99a9d0fe")) {
                            return byteArray2;
                        }
                        throw new IllegalArgumentException("Failed requirement.");
                    } catch (Throwable th7) {
                        try {
                            throw th7;
                        } catch (Throwable th8) {
                            v6.a.e(dataOutputStream6, th7);
                            throw th8;
                        }
                    }
                } catch (Throwable th9) {
                    try {
                        throw th9;
                    } catch (Throwable th10) {
                        v6.a.e(dataOutputStream5, th9);
                        throw th10;
                    }
                }
            case 12:
                byte[] p22 = (byte[]) obj;
                kotlin.jvm.internal.m.f(p22, "p0");
                ((hg) this.receiver).getClass();
                if (p22.length != 607 || !kotlin.jvm.internal.m.a(hg.b(p22), "39723babcc65965604cdc8661dac076c14b840923b2f158b8016426384531295")) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                Charset charset3 = sg.a.f32172a;
                byte[] bytes6 = sg.r.W(sg.r.W(new String(p22, charset3), "        \"GameRendererMixin\",\r\n", ""), "        \"AbstractContainerScreenMixin\"\r\n", "        \"AbstractContainerScreenMixin\",\r\n        \"GameRendererMixin\"\r\n").getBytes(charset3);
                kotlin.jvm.internal.m.e(bytes6, "getBytes(...)");
                if (bytes6.length == 607 && kotlin.jvm.internal.m.a(hg.b(bytes6), "3a46ba4cfacc54bc7f042541a6dda1a4f99642ce951d4c9929a6b50befed73f3")) {
                    return bytes6;
                }
                throw new IllegalArgumentException("Failed requirement.");
            case 13:
                byte[] p23 = (byte[]) obj;
                kotlin.jvm.internal.m.f(p23, "p0");
                ((ig) this.receiver).getClass();
                if (p23.length == 3762 && kotlin.jvm.internal.m.a(ig.b(p23), "881ba3abba49bbfc68c4f15b300d8109d88bdb852312b67cc33515b979d20a9c")) {
                    return ig.c("reviewed-datapack-provider-12111.class.patch", 3869, "595628f5f3d4de70dd5eaa9b5ecbaa476d130c3b8dc6593747cfe8381f0c447d");
                }
                throw new IllegalArgumentException("Failed requirement.");
            case 14:
                byte[] p24 = (byte[]) obj;
                kotlin.jvm.internal.m.f(p24, "p0");
                ((kg) this.receiver).getClass();
                if (p24.length != 4896 || !kotlin.jvm.internal.m.a(kg.b(p24), "007b237eea4884daa6de248e882317c4ce7eeb590045e7c2c60774365ab90f16")) {
                    throw new IllegalStateException("Check failed.");
                }
                Charset charset4 = sg.a.f32172a;
                byte[] bytes7 = sg.r.W(new String(p24, charset4), "modLoader = \"javafml\"", "modLoader = \"lowcodefml\"").getBytes(charset4);
                kotlin.jvm.internal.m.e(bytes7, "getBytes(...)");
                if (bytes7.length == 4899) {
                    kg kgVar = kg.f4166a;
                    if (kotlin.jvm.internal.m.a(kg.b(bytes7), "a65051bd6b2fd3171aa07a5583a24a07dccb0712e5be348ab9c2787cfb34f39f")) {
                        return bytes7;
                    }
                }
                throw new IllegalStateException("Check failed.");
            case 15:
                byte[] p25 = (byte[]) obj;
                kotlin.jvm.internal.m.f(p25, "p0");
                ((kg) this.receiver).getClass();
                if (p25.length != 404 || !kotlin.jvm.internal.m.a(kg.b(p25), "a2857aeefc3917a8dc8e9fd42b00c25e458928992581fdd1cfca3d9c72c8f555")) {
                    throw new IllegalStateException("Check failed.");
                }
                Charset charset5 = sg.a.f32172a;
                byte[] bytes8 = sg.r.W(sg.r.W(new String(p25, charset5), "\"client\": [\r\n  ],", "\"mixins\": [\r\n  ],"), "\"mixins\": [\r\n    \"HeldItemsMixin\"", "\"client\": [\r\n    \"HeldItemsMixin\"").getBytes(charset5);
                kotlin.jvm.internal.m.e(bytes8, "getBytes(...)");
                if (bytes8.length == 404) {
                    kg kgVar2 = kg.f4166a;
                    if (kotlin.jvm.internal.m.a(kg.b(bytes8), "bd4ca71d2b4fa7cbbb00ed478deb75c2155693a3c8c428a08f452da3cc96465c")) {
                        return bytes8;
                    }
                }
                throw new IllegalStateException("Check failed.");
            case 16:
                byte[] p26 = (byte[]) obj;
                kotlin.jvm.internal.m.f(p26, "p0");
                ((eh) this.receiver).getClass();
                return eh.b(p26);
            case 17:
                byte[] p27 = (byte[]) obj;
                kotlin.jvm.internal.m.f(p27, "p0");
                ((fh) this.receiver).getClass();
                if (!kotlin.jvm.internal.m.a(fh.b(p27), "37b43e0248eb498c900193b837326fb6929b6424efd48c4098e0e131d8e944a7")) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                Charset charset6 = sg.a.f32172a;
                byte[] bytes9 = sg.r.W(new String(p27, charset6), "\"mixins\": [\n        \"MixinItem\",\n        \"MixinItemRenderer\",\n        \"MixinModelBakery\"\n    ]", "\"mixins\": []").getBytes(charset6);
                kotlin.jvm.internal.m.e(bytes9, "getBytes(...)");
                if (kotlin.jvm.internal.m.a(fh.b(bytes9), "f6f29bb436afc8a27ac1f4ca21ef9112262d317d951d1596f545bebe9b9626bb")) {
                    return bytes9;
                }
                throw new IllegalArgumentException("Failed requirement.");
            case 18:
                byte[] p28 = (byte[]) obj;
                kotlin.jvm.internal.m.f(p28, "p0");
                ((eh) this.receiver).getClass();
                return eh.b(p28);
            case 19:
                byte[] p29 = (byte[]) obj;
                kotlin.jvm.internal.m.f(p29, "p0");
                ((eh) this.receiver).getClass();
                return eh.b(p29);
            case 20:
                byte[] p30 = (byte[]) obj;
                kotlin.jvm.internal.m.f(p30, "p0");
                ((hh) this.receiver).getClass();
                if (p30.length != 831 || !kotlin.jvm.internal.m.a(hh.b(p30), "08b179ea0d3936b9da65424ad400f86d0c9206dbd04525df12a5d89e74505bac")) {
                    throw new IllegalStateException("Check failed.");
                }
                Charset charset7 = sg.a.f32172a;
                String str10 = new String(p30, charset7);
                if (!sg.r.Y(str10, "modLoader=\"javafml\"", false)) {
                    throw new IllegalStateException("Check failed.");
                }
                byte[] bytes10 = sg.r.W(str10, "modLoader=\"javafml\"", "modLoader=\"lowcodefml\"").getBytes(charset7);
                kotlin.jvm.internal.m.e(bytes10, "getBytes(...)");
                if (bytes10.length == 834 && kotlin.jvm.internal.m.a(hh.b(bytes10), "83ef433fc5032569083131c04a771e42625f974b24f6537e2375f5307177fffc")) {
                    return bytes10;
                }
                throw new IllegalStateException("Check failed.");
            case 21:
                byte[] p31 = (byte[]) obj;
                kotlin.jvm.internal.m.f(p31, "p0");
                ((hh) this.receiver).getClass();
                if (p31.length != 831 || !kotlin.jvm.internal.m.a(hh.b(p31), "a56d995747f107d58fbb9d0468796d275d3b581d49767d34f829ba2853cb1b51")) {
                    throw new IllegalStateException("Check failed.");
                }
                Charset charset8 = sg.a.f32172a;
                byte[] bytes11 = sg.r.W(new String(p31, charset8), "modLoader=\"javafml\"", "modLoader=\"lowcodefml\"").getBytes(charset8);
                kotlin.jvm.internal.m.e(bytes11, "getBytes(...)");
                if (bytes11.length == 834) {
                    hh hhVar = hh.f3909a;
                    if (kotlin.jvm.internal.m.a(hh.b(bytes11), "90c6e357fcbfa7c750a06d4aa4313ef335534c86546bcdc22d32fef930e68a7a")) {
                        return bytes11;
                    }
                }
                throw new IllegalStateException("Check failed.");
            case 22:
                byte[] p32 = (byte[]) obj;
                kotlin.jvm.internal.m.f(p32, "p0");
                ((mh) this.receiver).getClass();
                if (p32.length == 4346) {
                    int i57 = 14;
                    if (kotlin.jvm.internal.m.a(wf.l.N(a4.a.C("SHA-256", "digest(...)", p32), "", new of(i57), 30), "fe3654de51fe63ad953f8ff0e164b82b9315d70a0ca75a0a04a1ba310f173b12")) {
                        if ((p32[4071] & 255) != 184) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        if ((((p32[4072] & 255) << 8) | (p32[4073] & 255)) != 119) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        ArrayList arrayListD0 = sg.k.d0("010037636f6d2f6d63686f73742f636f6d7061742f73636f7265626f6172642f547261636b656453636f7265626f6172645363686564756c65720700af0100066372656174650c00b100750a00b000b2", 2);
                        ArrayList arrayList = new ArrayList(wf.n.T(arrayListD0, 10));
                        int size = arrayListD0.size();
                        int i58 = 0;
                        while (i58 < size) {
                            Object obj2 = arrayListD0.get(i58);
                            i58++;
                            l3.i(16);
                            arrayList.add(Byte.valueOf((byte) Integer.parseInt((String) obj2, 16)));
                        }
                        byte[] bArrK0 = wf.m.K0(arrayList);
                        ByteArrayOutputStream byteArrayOutputStream7 = new ByteArrayOutputStream(p32.length + bArrK0.length);
                        byteArrayOutputStream7.write(p32, 0, 8);
                        byteArrayOutputStream7.write(0);
                        byteArrayOutputStream7.write(180);
                        byteArrayOutputStream7.write(p32, 10, 3525);
                        byteArrayOutputStream7.write(bArrK0);
                        byte[] bArrC2 = wf.l.C(p32, 3535, p32.length);
                        bArrC2[537] = 0;
                        bArrC2[538] = -77;
                        byteArrayOutputStream7.write(bArrC2);
                        byte[] byteArray3 = byteArrayOutputStream7.toByteArray();
                        kotlin.jvm.internal.m.c(byteArray3);
                        if (kotlin.jvm.internal.m.a(wf.l.N(a4.a.C("SHA-256", "digest(...)", byteArray3), "", new of(i57), 30), "2f7f09bd43fcaecd0dafbe77fb87a84749630b65231cf9523be19fb25857f396")) {
                            return byteArray3;
                        }
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                }
                throw new IllegalArgumentException("Failed requirement.");
            case 23:
                byte[] p33 = (byte[]) obj;
                kotlin.jvm.internal.m.f(p33, "p0");
                ((xh) this.receiver).getClass();
                if (p33.length != 1333 || !kotlin.jvm.internal.m.a(xh.b(p33), "51bb410129a8a12ce94a1518d75fd2a6b11804586127815fa228e85b4b02be93")) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                Charset charset9 = sg.a.f32172a;
                byte[] bytes12 = sg.r.V(new String(p33, charset9), "\"initializer\": \"net.levelz.waila.LevelWailaPlugin\"", "\"environment\": \"client\", \"initializer\": \"net.levelz.waila.LevelWailaPlugin\"").getBytes(charset9);
                kotlin.jvm.internal.m.e(bytes12, "getBytes(...)");
                if (bytes12.length == 1358 && kotlin.jvm.internal.m.a(xh.b(bytes12), "19b5afc012e576af14be1aa9b58d2e488940a7e048fd08d4e10f026b8568f0db")) {
                    return bytes12;
                }
                throw new IllegalStateException("Check failed.");
            case 24:
                String p34 = (String) obj;
                kotlin.jvm.internal.m.f(p34, "p0");
                ((za) this.receiver).getClass();
                return za.l(p34);
            case 25:
                return b(obj);
            case 26:
                int iIntValue = ((Number) obj).intValue();
                ((ServerProcess) this.receiver).getClass();
                return Boolean.valueOf(ServerProcess.n0(iIntValue));
            case 27:
                return Boolean.valueOf(ServerProcess.y((ServerProcess) this.receiver, ((Number) obj).intValue()));
            case 28:
                int iIntValue2 = ((Number) obj).intValue();
                ((ServerProcess) this.receiver).getClass();
                return Integer.valueOf(NativeProcess.f18789a.nativeWaitpid(iIntValue2));
            default:
                int iIntValue3 = ((Number) obj).intValue();
                ((ServerProcess) this.receiver).getClass();
                return Boolean.valueOf(ServerProcess.n0(iIntValue3));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Object obj, int i4) {
        super(1, 0, ServerProcess.class, obj, "isPidAlive", "isPidAlive(I)Z");
        this.f1623a = i4;
        switch (i4) {
            case 27:
                super(1, 0, ServerProcess.class, obj, "minecraftServerThreadAlive", "minecraftServerThreadAlive(I)Z");
                break;
            default:
                break;
        }
    }
}
