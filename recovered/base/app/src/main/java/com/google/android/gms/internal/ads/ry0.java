package com.google.android.gms.internal.ads;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.SortedSet;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ry0 implements sa, r10, ny, e8.b, ja1, f90, wn, qh0, p50, u7.d, xl0, qp0, rp0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static ry0 f12565c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f12567b;

    public /* synthetic */ ry0(int i4, Object obj, Object obj2) {
        this.f12566a = i4;
        this.f12567b = obj2;
    }

    public static final ry0 h(Context context) {
        ry0 ry0Var;
        synchronized (ry0.class) {
            try {
                if (f12565c == null) {
                    f12565c = new ry0(context);
                }
                ry0Var = f12565c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return ry0Var;
    }

    @Override // com.google.android.gms.internal.ads.qh0
    public ListenableFuture b(qv qvVar) {
        jh0 jh0Var = (jh0) ((zq0) this.f12567b).f15753c;
        String str = qvVar.D;
        synchronized (jh0Var.f8657b) {
            try {
                int i4 = jh0Var.D;
                if (i4 != 1 && i4 != 3) {
                    return r41.z(new oh0(2));
                }
                if (jh0Var.f8658c) {
                    return jh0Var.f8656a;
                }
                jh0Var.D = 3;
                jh0Var.f8658c = true;
                jh0Var.C = str;
                jh0Var.f8661f.c();
                my myVar = jh0Var.f8656a;
                myVar.f10714a.a(new ih0(jh0Var, 0), ky.f9970h);
                return myVar;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.sa
    public void c(MessageDigest[] messageDigestArr, long j, int i4) {
        ByteBuffer byteBufferSlice;
        ByteBuffer byteBuffer = (ByteBuffer) this.f12567b;
        synchronized (byteBuffer) {
            int i10 = (int) j;
            byteBuffer.position(i10);
            byteBuffer.limit(i10 + i4);
            byteBufferSlice = byteBuffer.slice();
        }
        for (MessageDigest messageDigest : messageDigestArr) {
            byteBufferSlice.position(0);
            messageDigest.update(byteBufferSlice);
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0212 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:? A[LOOP:1: B:4:0x000c->B:111:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x01b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x01a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0167  */
    /* JADX WARN: Code duplicated, block: B:65:0x016b  */
    /* JADX WARN: Code duplicated, block: B:67:0x0171  */
    /* JADX WARN: Code duplicated, block: B:70:0x0178  */
    /* JADX WARN: Code duplicated, block: B:73:0x0186  */
    /* JADX WARN: Code duplicated, block: B:74:0x0188  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:92:0x01dc  */
    public d8 d(q2 q2Var, bc1 bc1Var, int i4) {
        int i10;
        va0 va0Var;
        int i11;
        int i12;
        boolean z2;
        int iS;
        boolean z8;
        a5 a5VarL;
        bn0 bn0Var = (bn0) this.f12567b;
        int i13 = 0;
        d8 d8Var = null;
        while (true) {
            int i14 = 0;
            while (true) {
                int i15 = i14 % 10;
                if (i15 == 0) {
                    if (i14 != 0) {
                        byte[] bArr = bn0Var.f6617a;
                        System.arraycopy(bArr, 10, bArr, 0, 9);
                    }
                    i10 = 0;
                } else {
                    i10 = i15;
                }
                int i16 = i14 == 0 ? 10 : 1;
                try {
                    int i17 = i15 + 10;
                    q2Var.i(bn0Var.f6617a, i17 - i16, i16);
                    bn0Var.E(i10);
                    bn0Var.C(i17);
                    if (bn0Var.B() < 3) {
                        int i18 = bn0Var.f6618b;
                        int i19 = bn0Var.f6619c;
                        throw new IndexOutOfBoundsException(x8.b.b(new StringBuilder(String.valueOf(i18).length() + 17 + String.valueOf(i19).length()), "position=", i18, ", limit=", i19));
                    }
                    int iO = bn0Var.O();
                    bn0Var.f6618b -= 3;
                    if (iO == 4801587) {
                        bn0Var.G(3);
                        int iK = bn0Var.K();
                        if (iK < 2 || iK > 4) {
                            if (i14 == 0) {
                                bn0Var.A(20);
                            }
                            i14++;
                            if (i14 > i4) {
                            }
                        }
                    } else if (r41.a(bn0Var.J()) == -1) {
                        if (i14 == 0) {
                            bn0Var.A(20);
                        }
                        i14++;
                        if (i14 > i4) {
                        }
                    }
                    q2Var.zzl();
                    q2Var.c(i13);
                    return d8Var;
                } catch (EOFException unused) {
                }
            }
            bn0Var.E(i10);
            int i20 = bn0Var.f6618b;
            bn0Var.G(6);
            int iG = bn0Var.g();
            int i21 = iG + 10;
            if (q2Var.zzo() != -1 && q2Var.zzm() + ((long) iG) > q2Var.zzo()) {
                long jZzo = q2Var.zzo();
                StringBuilder sb2 = new StringBuilder(String.valueOf(i21).length() + 59 + String.valueOf(jZzo).length());
                sb2.append("Skipping ID3 tag with tagLength=");
                sb2.append(i21);
                sb2.append(" greater than input length=");
                sb2.append(jZzo);
                yv0.A("Id3Peeker", sb2.toString());
                q2Var.zzl();
                q2Var.c(i13);
                return d8Var;
            }
            if (d8Var == null) {
                byte[] bArr2 = new byte[i21];
                System.arraycopy(bn0Var.f6617a, i20, bArr2, 0, 10);
                q2Var.i(bArr2, 10, iG);
                ArrayList arrayList = new ArrayList();
                bn0 bn0Var2 = new bn0(bArr2, i21);
                if (bn0Var2.B() < 10) {
                    yv0.A("Id3Decoder", "Data too short to be an ID3 tag");
                } else {
                    int iO2 = bn0Var2.O();
                    if (iO2 != 4801587) {
                        yv0.A("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x".concat(String.format("%06X", Integer.valueOf(iO2))));
                    } else {
                        int iK2 = bn0Var2.K();
                        if (iK2 < 2 || iK2 > 4) {
                            a4.a.s(new StringBuilder(String.valueOf(iK2).length() + 46), "Skipped ID3 tag with unsupported majorVersion=", iK2, "Id3Decoder");
                        } else {
                            bn0Var2.G(1);
                            int iK3 = bn0Var2.K();
                            int iG2 = bn0Var2.g();
                            if (iK2 == 2) {
                                if ((iK3 & 64) != 0) {
                                    yv0.A("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                                }
                                if (va0Var == null) {
                                    d8Var = null;
                                } else {
                                    i11 = va0Var.f13834a;
                                    int i22 = bn0Var2.f6618b;
                                    i12 = i11 == 2 ? 6 : 10;
                                    z2 = va0Var.f13835b;
                                    iS = va0Var.f13836c;
                                    if (z2) {
                                        iS = bp1.S(iS, bn0Var2);
                                    }
                                    bn0Var2.C(i22 + iS);
                                    if (bp1.J(bn0Var2, i11, i12, false)) {
                                        z8 = false;
                                    } else if (i11 == 4 || !bp1.J(bn0Var2, 4, i12, true)) {
                                        a4.a.s(new StringBuilder(String.valueOf(i11).length() + 45), "Failed to validate ID3 tag with majorVersion=", i11, "Id3Decoder");
                                        d8Var = null;
                                    } else {
                                        z8 = true;
                                    }
                                    while (bn0Var2.B() >= i12) {
                                        a5VarL = bp1.L(i11, bn0Var2, z8, bc1Var);
                                        if (a5VarL != null) {
                                            arrayList.add(a5VarL);
                                        }
                                    }
                                    d8Var = new d8(arrayList);
                                }
                            } else if (iK2 == 3) {
                                if ((iK3 & 64) != 0) {
                                    int iB = bn0Var2.b();
                                    bn0Var2.G(iB);
                                    iG2 -= iB + 4;
                                }
                            } else if (iK2 == 4) {
                                if ((iK3 & 64) != 0) {
                                    int iG3 = bn0Var2.g();
                                    bn0Var2.G(iG3 - 4);
                                    iG2 -= iG3;
                                }
                                if ((iK3 & 16) != 0) {
                                    iG2 -= 10;
                                }
                                iK2 = 4;
                            }
                            va0Var = new va0(iK2, iK2 < 4 && (iK3 & 128) != 0, iG2);
                            if (va0Var == null) {
                                d8Var = null;
                            } else {
                                i11 = va0Var.f13834a;
                                int i23 = bn0Var2.f6618b;
                                if (i11 == 2) {
                                }
                                z2 = va0Var.f13835b;
                                iS = va0Var.f13836c;
                                if (z2) {
                                    iS = bp1.S(iS, bn0Var2);
                                }
                                bn0Var2.C(i23 + iS);
                                if (bp1.J(bn0Var2, i11, i12, false)) {
                                    if (i11 == 4) {
                                    }
                                    a4.a.s(new StringBuilder(String.valueOf(i11).length() + 45), "Failed to validate ID3 tag with majorVersion=", i11, "Id3Decoder");
                                    d8Var = null;
                                } else {
                                    z8 = false;
                                }
                                while (bn0Var2.B() >= i12) {
                                    a5VarL = bp1.L(i11, bn0Var2, z8, bc1Var);
                                    if (a5VarL != null) {
                                        arrayList.add(a5VarL);
                                    }
                                }
                                d8Var = new d8(arrayList);
                            }
                        }
                    }
                }
                va0Var = null;
                if (va0Var == null) {
                    d8Var = null;
                } else {
                    i11 = va0Var.f13834a;
                    int i24 = bn0Var2.f6618b;
                    if (i11 == 2) {
                    }
                    z2 = va0Var.f13835b;
                    iS = va0Var.f13836c;
                    if (z2) {
                        iS = bp1.S(iS, bn0Var2);
                    }
                    bn0Var2.C(i24 + iS);
                    if (bp1.J(bn0Var2, i11, i12, false)) {
                        if (i11 == 4) {
                        }
                        a4.a.s(new StringBuilder(String.valueOf(i11).length() + 45), "Failed to validate ID3 tag with majorVersion=", i11, "Id3Decoder");
                        d8Var = null;
                    } else {
                        z8 = false;
                    }
                    while (bn0Var2.B() >= i12) {
                        a5VarL = bp1.L(i11, bn0Var2, z8, bc1Var);
                        if (a5VarL != null) {
                            arrayList.add(a5VarL);
                        }
                    }
                    d8Var = new d8(arrayList);
                }
            } else {
                q2Var.c(iG);
            }
            i13 += i21;
        }
    }

    @Override // com.google.android.gms.internal.ads.rp0
    public /* bridge */ /* synthetic */ ListenableFuture e(bc0 bc0Var, qp0 qp0Var) {
        return k(bc0Var, qp0Var, null);
    }

    @Override // com.google.android.gms.internal.ads.qp0
    public /* synthetic */ s20 f(pp0 pp0Var) {
        return ((cp0) this.f12567b).b(pp0Var);
    }

    @Override // com.google.android.gms.internal.ads.ja1
    public void g(Throwable th2) {
        switch (this.f12566a) {
            case 11:
                ((AtomicInteger) ((qi) this.f12567b).f12058c).set(-1);
                break;
            case 15:
                break;
            case 19:
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.F6)).booleanValue()) {
                    u7.k.C.f33314h.e("omid native display exp", th2);
                }
                break;
            case 21:
                break;
            default:
                String strValueOf = String.valueOf(th2.getMessage());
                int i4 = z7.z.f37050b;
                a8.m.c("Failed to get offline signal database: ".concat(strValueOf));
                break;
        }
    }

    public synchronized ListenableFuture k(bc0 bc0Var, qp0 qp0Var, c70 c70Var) {
        c60 c60VarZza;
        try {
            if (c70Var != null) {
                this.f12567b = c70Var;
            } else {
                this.f12567b = (c70) qp0Var.f((pp0) bc0Var.f6536c).c();
            }
            c60VarZza = ((c70) this.f12567b).zza();
        } catch (Throwable th2) {
            throw th2;
        }
        return c60VarZza.c(c60VarZza.b());
    }

    @Override // u7.d
    public synchronized void l(View view) {
        u7.d dVar = (u7.d) this.f12567b;
        if (dVar != null) {
            dVar.l(view);
        }
    }

    public void m(boolean z2) {
        synchronized (ry0.class) {
            try {
                u50 u50Var = (u50) this.f12567b;
                u50Var.x(Boolean.valueOf(z2), "paidv2_publisher_option");
                if (!z2) {
                    u50Var.C("paidv2_creation_time");
                    u50Var.C("paidv2_id");
                    u50Var.C("vendor_scoped_gpid_v2_id");
                    u50Var.C("vendor_scoped_gpid_v2_creation_time");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void n(final int i4, final long j, final long j10) {
        for (final y yVar : (CopyOnWriteArrayList) this.f12567b) {
            if (!yVar.f14684c) {
                yVar.f14682a.post(new Runnable() { // from class: com.google.android.gms.internal.ads.x
                    @Override // java.lang.Runnable
                    public final void run() {
                        Object next;
                        Object objLast;
                        vz1 vz1Var;
                        jw1 jw1Var = yVar.f14683b;
                        fj fjVar = jw1Var.f9520d;
                        if (((v61) fjVar.f8022b).isEmpty()) {
                            vz1Var = null;
                        } else {
                            List list = (v61) fjVar.f8022b;
                            if (list != null) {
                                if (list.isEmpty()) {
                                    throw new NoSuchElementException();
                                }
                                objLast = list.get(list.size() - 1);
                            } else if (list instanceof SortedSet) {
                                objLast = ((SortedSet) list).last();
                            } else {
                                s61 s61VarListIterator = list.listIterator(0);
                                do {
                                    next = s61VarListIterator.next();
                                } while (s61VarListIterator.hasNext());
                                objLast = next;
                            }
                            vz1Var = (vz1) objLast;
                        }
                        fw1 fw1VarK = jw1Var.k(vz1Var);
                        jw1Var.h(fw1VarK, 1006, new b7.c(fw1VarK, i4, j, j10));
                    }
                });
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.xl0
    public void p(q50 q50Var) {
        u60 u60Var;
        ql0 ql0Var = (ql0) this.f12567b;
        w40 w40Var = (w40) q50Var;
        synchronized (ql0Var) {
            try {
                w40 w40Var2 = ql0Var.E;
                if (w40Var2 != null) {
                    u60 u60Var2 = w40Var.j;
                    if (u60Var2 != null && (u60Var = w40Var2.j) != null) {
                        u60Var2.a(u60Var.f13495a.get());
                    }
                    w70 w70Var = ql0Var.E.f11928c;
                    w70Var.getClass();
                    w70Var.v1(new cv(null));
                }
                ql0Var.E = w40Var;
                w40Var.a();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.sa
    public long zza() {
        return ((ByteBuffer) this.f12567b).capacity();
    }

    @Override // u7.d
    public synchronized void zzb() {
        u7.d dVar = (u7.d) this.f12567b;
        if (dVar != null) {
            dVar.zzb();
        }
    }

    @Override // com.google.android.gms.internal.ads.wn
    public JSONObject zzc() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.rp0
    public Object zzd() {
        c70 c70Var;
        synchronized (this) {
            c70Var = (c70) this.f12567b;
        }
        return c70Var;
    }

    public /* synthetic */ ry0(int i4, boolean z2) {
        this.f12566a = i4;
    }

    @Override // com.google.android.gms.internal.ads.p50
    /* JADX INFO: renamed from: zza, reason: collision with other method in class */
    public v7.a2 mo44zza() throws uq0 {
        try {
            return ((qt) ((yi0) this.f12567b).f14877b).zzh();
        } catch (RemoteException e10) {
            throw new uq0(e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.ja1
    /* JADX INFO: renamed from: zzb */
    public void mo41zzb(Object obj) {
        my myVar;
        switch (this.f12566a) {
            case 11:
                ((AtomicInteger) ((qi) this.f12567b).f12058c).set(1);
                return;
            case 15:
                ((s60) this.f12567b).f12691a.c();
                return;
            case 19:
                db0 db0Var = (db0) this.f12567b;
                ib0 ib0Var = db0Var.f7235m;
                u00 u00Var = (u00) obj;
                synchronized (ib0Var) {
                    ib0Var.f8991k = u00Var;
                }
                ib0 ib0Var2 = db0Var.f7235m;
                synchronized (ib0Var2) {
                    myVar = ib0Var2.f8994n;
                }
                ti0 ti0VarE = db0Var.e("Google", true);
                if (ti0VarE != null && myVar != null) {
                    myVar.b(ti0VarE);
                    return;
                } else {
                    if (myVar != null) {
                        myVar.cancel(false);
                        return;
                    }
                    return;
                }
            case 21:
                ((yf0) obj).J = true;
                ((og0) this.f12567b).f11318d.b();
                return;
            default:
                try {
                    ((vr0) this.f12567b).zza((SQLiteDatabase) obj);
                    return;
                } catch (Exception e10) {
                    String strValueOf = String.valueOf(e10.getMessage());
                    int i4 = z7.z.f37050b;
                    a8.m.c("Error executing function on offline signal database: ".concat(strValueOf));
                    return;
                }
        }
    }

    @Override // u7.d
    /* JADX INFO: renamed from: zzc, reason: collision with other method in class */
    public synchronized void mo45zzc() {
        u7.d dVar = (u7.d) this.f12567b;
        if (dVar != null) {
            dVar.mo45zzc();
        }
    }

    @Override // com.google.android.gms.internal.ads.wn
    /* JADX INFO: renamed from: zzd, reason: collision with other method in class */
    public JSONObject mo46zzd() {
        return null;
    }

    public /* synthetic */ ry0(Object obj, int i4) {
        this.f12566a = i4;
        this.f12567b = obj;
    }

    public ry0(int i4) {
        this.f12566a = i4;
        switch (i4) {
            case 2:
                this.f12567b = new bn0(10);
                break;
            case 10:
                this.f12567b = new WeakHashMap();
                break;
            default:
                this.f12567b = new CopyOnWriteArrayList();
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.r10
    /* JADX INFO: renamed from: zza */
    public void mo37zza() {
        switch (this.f12566a) {
            case 7:
                nr nrVar = (nr) this.f12567b;
                u7.k.C.f33316k.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = nrVar.f10973a;
                ArrayList arrayList = (ArrayList) nrVar.f10975c;
                arrayList.add(Long.valueOf(jCurrentTimeMillis - j));
                String strValueOf = String.valueOf(arrayList.get(0));
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 52);
                sb2.append("LoadNewJavascriptEngine(onEngLoaded) latency is ");
                sb2.append(strValueOf);
                sb2.append(" ms.");
                z7.z.k(sb2.toString());
                z7.d0.f36977l.postDelayed(new kr((qr) nrVar.f10974b, (pr) nrVar.f10976d, (fr) nrVar.f10977e, arrayList, j, 1), ((Integer) v7.r.f34166e.f34169c.a(yl.f14942d)).intValue());
                return;
            case 8:
                ((or) this.f12567b).f11386e.t();
                return;
            case 20:
                db0 db0Var = ((dd0) this.f12567b).f7255d;
                if (db0Var != null) {
                    synchronized (db0Var) {
                        db0Var.f7236n.zzd("_videoMediaView");
                    }
                    return;
                }
                return;
            default:
                ql0 ql0Var = (ql0) this.f12567b;
                synchronized (ql0Var) {
                    ql0Var.E = null;
                    break;
                }
                return;
        }
    }

    public ry0(Context context) {
        this.f12566a = 0;
        if (u50.f13489d == null) {
            u50.f13489d = new u50(context, 14);
        }
        this.f12567b = u50.f13489d;
    }

    public ry0(ro roVar) {
        Context context;
        this.f12566a = 6;
        this.f12567b = roVar;
        try {
            context = (Context) e9.b.G1(roVar.zzm());
        } catch (RemoteException | NullPointerException e10) {
            a8.m.d("", e10);
            context = null;
        }
        if (context != null) {
            try {
                ((ro) this.f12567b).d3(new e9.b(new s7.b(context)));
            } catch (RemoteException e11) {
                a8.m.d("", e11);
            }
        }
    }

    public ry0(or orVar) {
        this.f12566a = 8;
        Objects.requireNonNull(orVar);
        this.f12567b = orVar;
    }

    public ry0(ByteBuffer byteBuffer) {
        this.f12566a = 4;
        this.f12567b = byteBuffer.slice();
    }

    @Override // com.google.android.gms.internal.ads.f90
    /* JADX INFO: renamed from: zza */
    public void mo38zza(Object obj) {
        switch (this.f12566a) {
            case 16:
                ((o70) obj).i((ia0) this.f12567b);
                break;
            case 17:
                ((c90) obj).p((tk) this.f12567b);
                break;
            case 18:
                ((ei) obj).s((di) this.f12567b);
                break;
            default:
                bs0 bs0Var = (bs0) this.f12567b;
                ((fs0) obj).f((cs0) bs0Var.f6666a, bs0Var.f6667b);
                break;
        }
    }

    private final void i(Throwable th2) {
    }

    private final void j(Throwable th2) {
    }

    @Override // com.google.android.gms.internal.ads.wn
    public void a(MotionEvent motionEvent) {
    }
}
