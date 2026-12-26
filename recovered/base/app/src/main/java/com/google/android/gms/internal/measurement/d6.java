package com.google.android.gms.internal.measurement;

import android.net.Uri;
import android.os.Parcel;
import android.os.Process;
import com.google.android.gms.internal.ads.sr0;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d6 implements Continuation, com.google.android.gms.common.api.internal.k, ka.j, me, pa.y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f17113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f17114c;

    public /* synthetic */ d6(int i4, Object obj, Object obj2) {
        this.f17112a = i4;
        this.f17113b = obj;
        this.f17114c = obj2;
    }

    @Override // com.google.android.gms.internal.measurement.me
    public Object a(le leVar) throws IOException {
        Uri uri = leVar.f17429d;
        AtomicLong atomicLong = bf.f17070a;
        int iMyPid = Process.myPid();
        long id2 = Thread.currentThread().getId();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long andIncrement = bf.f17070a.getAndIncrement();
        int length = String.valueOf(iMyPid).length();
        StringBuilder sb2 = new StringBuilder(a4.a.b(length + 15 + String.valueOf(id2).length(), 1, String.valueOf(jCurrentTimeMillis).length(), 1, String.valueOf(andIncrement).length()));
        sb2.append(".mobstore_tmp-");
        sb2.append(iMyPid);
        sb2.append("-");
        sb2.append(id2);
        s.f0.x(sb2, "-", jCurrentTimeMillis, "-");
        sb2.append(andIncrement);
        Uri uriBuild = uri.buildUpon().path(String.valueOf(uri.getPath()).concat(sb2.toString())).build();
        cf cfVar = leVar.f17426a;
        ArrayList arrayListA = leVar.a(cfVar.d(uriBuild));
        d6[] d6VarArr = (d6[]) this.f17114c;
        if (d6VarArr != null) {
            d6VarArr[0].d(arrayListA);
        }
        try {
            OutputStream outputStream = (OutputStream) arrayListA.get(0);
            try {
                ((l0) this.f17113b).b(outputStream);
                d6[] d6VarArr2 = (d6[]) this.f17114c;
                if (d6VarArr2 != null) {
                    d6 d6Var = d6VarArr2[0];
                    if (((we) d6Var.f17114c) == null) {
                        throw new androidx.datastore.preferences.protobuf.l("Cannot sync underlying stream");
                    }
                    ((OutputStream) d6Var.f17113b).flush();
                    ((we) d6Var.f17114c).f17761a.getFD().sync();
                }
                outputStream.close();
                cfVar.f(uriBuild, uri);
                return null;
            } catch (Throwable th2) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } catch (Exception e10) {
            try {
                cfVar.e(uriBuild);
            } catch (FileNotFoundException unused) {
            }
            if (e10 instanceof IOException) {
                throw ((IOException) e10);
            }
            throw new IOException(e10);
        }
    }

    @Override // com.google.android.gms.common.api.internal.k
    public void accept(Object obj, Object obj2) {
        int i4 = va.H;
        ta taVar = new ta((TaskCompletionSource) obj2);
        wa waVar = (wa) ((xa) obj).m();
        String[] strArr = (String[]) this.f17114c;
        String str = (String) this.f17113b;
        Parcel parcelU0 = waVar.u0();
        i6.c(parcelU0, taVar);
        parcelU0.writeString(str);
        parcelU0.writeInt(0);
        parcelU0.writeStringArray(strArr);
        parcelU0.writeByteArray(null);
        waVar.E0(parcelU0, 1);
    }

    public ad b(String str, boolean z2, int i4) {
        AtomicReferenceArray atomicReferenceArray = (AtomicReferenceArray) this.f17113b;
        ad adVar = (ad) atomicReferenceArray.get(i4);
        if (adVar != null) {
            return adVar;
        }
        wc wcVarA = ((m6) this.f17114c).a(str, z2);
        while (!atomicReferenceArray.compareAndSet(i4, null, wcVarA)) {
            if (atomicReferenceArray.get(i4) != null) {
                ad adVar2 = (ad) atomicReferenceArray.get(i4);
                adVar2.getClass();
                return adVar2;
            }
        }
        return wcVarA;
    }

    public void c(c6 c6Var) {
        ArrayList arrayList = c6Var.f17093a;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            ((HashMap) this.f17113b).put(Integer.valueOf(((g6) obj).f17247a).toString(), c6Var);
        }
    }

    @Override // pa.y
    public ListenableFuture call() {
        switch (this.f17112a) {
            case 9:
                ff ffVar = (ff) this.f17114c;
                String strValueOf = String.valueOf(ffVar.f17191a);
                c1 c1Var = ffVar.f17198h;
                String strConcat = "Initialize ".concat(strValueOf);
                c1Var.getClass();
                dg dgVarB = c1.b(strConcat);
                try {
                    synchronized (ffVar.f17197g) {
                        try {
                            if (((List) this.f17113b) == null) {
                                this.f17113b = ffVar.f17199i;
                                ffVar.f17199i = Collections.EMPTY_LIST;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                    ArrayList arrayList = new ArrayList(((List) this.f17113b).size());
                    lf lfVar = new lf((ff) this.f17114c);
                    Iterator it = ((List) this.f17113b).iterator();
                    while (it.hasNext()) {
                        try {
                            arrayList.add(((pa.z) it.next()).apply(lfVar));
                        } catch (Exception e10) {
                            arrayList.add(pa.m0.c(e10));
                        }
                    }
                    la.g gVarJ = la.g.j(arrayList);
                    a aVar = new a(this, 2);
                    pa.c0 c0Var = new pa.c0(gVarJ, true);
                    c0Var.J = new pa.b0(c0Var, aVar);
                    c0Var.t();
                    dgVarB.k(c0Var);
                    dgVarB.close();
                    return c0Var;
                } catch (Throwable th3) {
                    try {
                        dgVarB.close();
                        break;
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            default:
                kg kgVar = (kg) this.f17113b;
                jg jgVarC = wf.c();
                kg kgVarB = wf.b(jgVarC, kgVar);
                try {
                    ListenableFuture listenableFutureCall = ((pa.y) this.f17114c).call();
                    wf.b(jgVarC, kgVarB);
                    kotlin.jvm.internal.m.e(listenableFutureCall, "wrapInTrace(...)");
                    return listenableFutureCall;
                } catch (Throwable th5) {
                    try {
                        vf.a(th5);
                        throw th5;
                    } catch (Throwable th6) {
                        wf.b(jgVarC, kgVarB);
                        throw th6;
                    }
                }
        }
    }

    public void d(ArrayList arrayList) {
        OutputStream outputStream = (OutputStream) androidx.datastore.preferences.protobuf.l1.h(arrayList);
        if (outputStream instanceof we) {
            this.f17114c = (we) outputStream;
            this.f17113b = (OutputStream) arrayList.get(0);
        }
    }

    public x5 e(w7 w7Var, x5 x5Var) {
        qg.o(w7Var);
        if (!(x5Var instanceof y5)) {
            return x5Var;
        }
        y5 y5Var = (y5) x5Var;
        ArrayList arrayList = y5Var.f17821b;
        String str = y5Var.f17820a;
        HashMap map = (HashMap) this.f17113b;
        return (map.containsKey(str) ? (c6) map.get(str) : (c6) this.f17114c).a(str, w7Var, arrayList);
    }

    public ad f(String str, long j, int i4) {
        AtomicReferenceArray atomicReferenceArray = (AtomicReferenceArray) this.f17113b;
        ad adVar = (ad) atomicReferenceArray.get(i4);
        if (adVar != null) {
            return adVar;
        }
        yc ycVar = new yc(str, (v8.j) ((m6) this.f17114c).f17458b, j);
        while (!atomicReferenceArray.compareAndSet(i4, null, ycVar)) {
            if (atomicReferenceArray.get(i4) != null) {
                ad adVar2 = (ad) atomicReferenceArray.get(i4);
                adVar2.getClass();
                return adVar2;
            }
        }
        return ycVar;
    }

    public void g(w7 w7Var, ze.f fVar) {
        bb bbVar = new bb(fVar);
        TreeMap treeMap = (TreeMap) this.f17113b;
        for (Integer num : treeMap.keySet()) {
            b bVarA = ((b) fVar.f37297c).clone();
            x5 x5VarC = ((w5) treeMap.get(num)).c(w7Var, Collections.singletonList(bbVar));
            int iK = x5VarC instanceof k3 ? qg.k(((k3) x5VarC).f17378a.doubleValue()) : -1;
            if (iK == 2 || iK == -1) {
                fVar.f37297c = bVarA;
            }
        }
        TreeMap treeMap2 = (TreeMap) this.f17114c;
        Iterator it = treeMap2.keySet().iterator();
        while (it.hasNext()) {
            x5 x5VarC2 = ((w5) treeMap2.get((Integer) it.next())).c(w7Var, Collections.singletonList(bbVar));
            if (x5VarC2 instanceof k3) {
                qg.k(((k3) x5VarC2).f17378a.doubleValue());
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // ka.j
    public Object get() {
        long j;
        long j10;
        long j11;
        long j12;
        long j13;
        long j14;
        long j15;
        switch (this.f17112a) {
            case 3:
                ze.f fVar = (ze.f) this.f17113b;
                String str = (String) this.f17114c;
                int i4 = ma.c.f28137a;
                int i10 = ma.d.f28138f;
                sr0 sr0VarC = new sr0(1).c(str.getBytes());
                ByteBuffer byteBuffer = (ByteBuffer) sr0VarC.f12919f;
                byteBuffer.put((byte) 0);
                char c10 = '\b';
                if (byteBuffer.remaining() < 8) {
                    sr0VarC.a();
                }
                sr0 sr0VarC2 = sr0VarC.c("".getBytes());
                sr0VarC2.a();
                ByteBuffer byteBuffer2 = (ByteBuffer) sr0VarC2.f12919f;
                byteBuffer2.flip();
                if (byteBuffer2.remaining() > 0) {
                    sr0VarC2.f12918e = byteBuffer2.remaining() + sr0VarC2.f12918e;
                    char c11 = 24;
                    long j16 = 0;
                    switch (byteBuffer2.remaining()) {
                        case 1:
                            j = 0;
                            j15 = ((long) (byteBuffer2.get(0) & 255)) ^ j;
                            sr0VarC2.f12916c = (Long.rotateLeft(j15 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ sr0VarC2.f12916c;
                            sr0VarC2.f12917d ^= Long.rotateLeft(j16 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case 2:
                            c10 = '\b';
                            j10 = 0;
                            j = j10 ^ (((long) (byteBuffer2.get(1) & 255)) << c10);
                            j15 = ((long) (byteBuffer2.get(0) & 255)) ^ j;
                            sr0VarC2.f12916c = (Long.rotateLeft(j15 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ sr0VarC2.f12916c;
                            sr0VarC2.f12917d ^= Long.rotateLeft(j16 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case 3:
                            c10 = '\b';
                            j11 = 0;
                            j10 = j11 ^ (((long) (byteBuffer2.get(2) & 255)) << 16);
                            j = j10 ^ (((long) (byteBuffer2.get(1) & 255)) << c10);
                            j15 = ((long) (byteBuffer2.get(0) & 255)) ^ j;
                            sr0VarC2.f12916c = (Long.rotateLeft(j15 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ sr0VarC2.f12916c;
                            sr0VarC2.f12917d ^= Long.rotateLeft(j16 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case 4:
                            c10 = '\b';
                            c11 = 24;
                            j12 = 0;
                            j11 = j12 ^ (((long) (byteBuffer2.get(3) & 255)) << c11);
                            j10 = j11 ^ (((long) (byteBuffer2.get(2) & 255)) << 16);
                            j = j10 ^ (((long) (byteBuffer2.get(1) & 255)) << c10);
                            j15 = ((long) (byteBuffer2.get(0) & 255)) ^ j;
                            sr0VarC2.f12916c = (Long.rotateLeft(j15 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ sr0VarC2.f12916c;
                            sr0VarC2.f12917d ^= Long.rotateLeft(j16 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case 5:
                            c10 = '\b';
                            j13 = 0;
                            j12 = j13 ^ (((long) (byteBuffer2.get(4) & 255)) << 32);
                            j11 = j12 ^ (((long) (byteBuffer2.get(3) & 255)) << c11);
                            j10 = j11 ^ (((long) (byteBuffer2.get(2) & 255)) << 16);
                            j = j10 ^ (((long) (byteBuffer2.get(1) & 255)) << c10);
                            j15 = ((long) (byteBuffer2.get(0) & 255)) ^ j;
                            sr0VarC2.f12916c = (Long.rotateLeft(j15 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ sr0VarC2.f12916c;
                            sr0VarC2.f12917d ^= Long.rotateLeft(j16 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case 6:
                            j14 = 0;
                            j13 = j14 ^ (((long) (byteBuffer2.get(5) & 255)) << 40);
                            j12 = j13 ^ (((long) (byteBuffer2.get(4) & 255)) << 32);
                            j11 = j12 ^ (((long) (byteBuffer2.get(3) & 255)) << c11);
                            j10 = j11 ^ (((long) (byteBuffer2.get(2) & 255)) << 16);
                            j = j10 ^ (((long) (byteBuffer2.get(1) & 255)) << c10);
                            j15 = ((long) (byteBuffer2.get(0) & 255)) ^ j;
                            sr0VarC2.f12916c = (Long.rotateLeft(j15 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ sr0VarC2.f12916c;
                            sr0VarC2.f12917d ^= Long.rotateLeft(j16 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case 7:
                            j14 = ((long) (byteBuffer2.get(6) & 255)) << 48;
                            j13 = j14 ^ (((long) (byteBuffer2.get(5) & 255)) << 40);
                            j12 = j13 ^ (((long) (byteBuffer2.get(4) & 255)) << 32);
                            j11 = j12 ^ (((long) (byteBuffer2.get(3) & 255)) << c11);
                            j10 = j11 ^ (((long) (byteBuffer2.get(2) & 255)) << 16);
                            j = j10 ^ (((long) (byteBuffer2.get(1) & 255)) << c10);
                            j15 = ((long) (byteBuffer2.get(0) & 255)) ^ j;
                            sr0VarC2.f12916c = (Long.rotateLeft(j15 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ sr0VarC2.f12916c;
                            sr0VarC2.f12917d ^= Long.rotateLeft(j16 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case 8:
                            j15 = byteBuffer2.getLong();
                            sr0VarC2.f12916c = (Long.rotateLeft(j15 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ sr0VarC2.f12916c;
                            sr0VarC2.f12917d ^= Long.rotateLeft(j16 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case 9:
                            j16 ^= (long) (byteBuffer2.get(8) & 255);
                            j15 = byteBuffer2.getLong();
                            sr0VarC2.f12916c = (Long.rotateLeft(j15 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ sr0VarC2.f12916c;
                            sr0VarC2.f12917d ^= Long.rotateLeft(j16 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case 10:
                            j16 ^= ((long) (byteBuffer2.get(9) & 255)) << 8;
                            j16 ^= (long) (byteBuffer2.get(8) & 255);
                            j15 = byteBuffer2.getLong();
                            sr0VarC2.f12916c = (Long.rotateLeft(j15 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ sr0VarC2.f12916c;
                            sr0VarC2.f12917d ^= Long.rotateLeft(j16 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case 11:
                            j16 ^= ((long) (byteBuffer2.get(10) & 255)) << 16;
                            j16 ^= ((long) (byteBuffer2.get(9) & 255)) << 8;
                            j16 ^= (long) (byteBuffer2.get(8) & 255);
                            j15 = byteBuffer2.getLong();
                            sr0VarC2.f12916c = (Long.rotateLeft(j15 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ sr0VarC2.f12916c;
                            sr0VarC2.f12917d ^= Long.rotateLeft(j16 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case 12:
                            j16 ^= ((long) (byteBuffer2.get(11) & 255)) << 24;
                            j16 ^= ((long) (byteBuffer2.get(10) & 255)) << 16;
                            j16 ^= ((long) (byteBuffer2.get(9) & 255)) << 8;
                            j16 ^= (long) (byteBuffer2.get(8) & 255);
                            j15 = byteBuffer2.getLong();
                            sr0VarC2.f12916c = (Long.rotateLeft(j15 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ sr0VarC2.f12916c;
                            sr0VarC2.f12917d ^= Long.rotateLeft(j16 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case 13:
                            j16 ^= ((long) (byteBuffer2.get(12) & 255)) << 32;
                            j16 ^= ((long) (byteBuffer2.get(11) & 255)) << 24;
                            j16 ^= ((long) (byteBuffer2.get(10) & 255)) << 16;
                            j16 ^= ((long) (byteBuffer2.get(9) & 255)) << 8;
                            j16 ^= (long) (byteBuffer2.get(8) & 255);
                            j15 = byteBuffer2.getLong();
                            sr0VarC2.f12916c = (Long.rotateLeft(j15 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ sr0VarC2.f12916c;
                            sr0VarC2.f12917d ^= Long.rotateLeft(j16 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case 14:
                            j16 ^= ((long) (byteBuffer2.get(13) & 255)) << 40;
                            j16 ^= ((long) (byteBuffer2.get(12) & 255)) << 32;
                            j16 ^= ((long) (byteBuffer2.get(11) & 255)) << 24;
                            j16 ^= ((long) (byteBuffer2.get(10) & 255)) << 16;
                            j16 ^= ((long) (byteBuffer2.get(9) & 255)) << 8;
                            j16 ^= (long) (byteBuffer2.get(8) & 255);
                            j15 = byteBuffer2.getLong();
                            sr0VarC2.f12916c = (Long.rotateLeft(j15 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ sr0VarC2.f12916c;
                            sr0VarC2.f12917d ^= Long.rotateLeft(j16 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case 15:
                            j16 = ((long) (byteBuffer2.get(14) & 255)) << 48;
                            j16 ^= ((long) (byteBuffer2.get(13) & 255)) << 40;
                            j16 ^= ((long) (byteBuffer2.get(12) & 255)) << 32;
                            j16 ^= ((long) (byteBuffer2.get(11) & 255)) << 24;
                            j16 ^= ((long) (byteBuffer2.get(10) & 255)) << 16;
                            j16 ^= ((long) (byteBuffer2.get(9) & 255)) << 8;
                            j16 ^= (long) (byteBuffer2.get(8) & 255);
                            j15 = byteBuffer2.getLong();
                            sr0VarC2.f12916c = (Long.rotateLeft(j15 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ sr0VarC2.f12916c;
                            sr0VarC2.f12917d ^= Long.rotateLeft(j16 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        default:
                            throw new AssertionError("Should never get here.");
                    }
                }
                long j17 = sr0VarC2.f12916c;
                long j18 = sr0VarC2.f12918e;
                long j19 = j17 ^ j18;
                long j20 = j18 ^ sr0VarC2.f12917d;
                long j21 = j19 + j20;
                long j22 = j20 + j21;
                long j23 = (j21 ^ (j21 >>> 33)) * (-49064778989728563L);
                long j24 = (j23 ^ (j23 >>> 33)) * (-4265267296055464877L);
                long j25 = (j22 ^ (j22 >>> 33)) * (-49064778989728563L);
                long j26 = (j25 ^ (j25 >>> 33)) * (-4265267296055464877L);
                long j27 = j26 ^ (j26 >>> 33);
                long j28 = (j24 ^ (j24 >>> 33)) + j27;
                sr0VarC2.f12916c = j28;
                sr0VarC2.f12917d = j27 + j28;
                byte[] bArrArray = ByteBuffer.wrap(new byte[16]).order(ByteOrder.LITTLE_ENDIAN).putLong(sr0VarC2.f12916c).putLong(sr0VarC2.f12917d).array();
                char[] cArr = ma.b.f28136a;
                new ma.a(bArrArray);
                return ((na.c) fVar.f37296b).a((byte[]) bArrArray.clone());
            default:
                return ((na.c) ((ze.f) this.f17113b).f37296b).a(((r0) this.f17114c).k());
        }
    }

    public ad h(String str, int i4, String str2) {
        AtomicReferenceArray atomicReferenceArray = (AtomicReferenceArray) this.f17113b;
        ad adVar = (ad) atomicReferenceArray.get(i4);
        if (adVar != null) {
            return adVar;
        }
        zc zcVar = new zc(str, (v8.j) ((m6) this.f17114c).f17458b, str2);
        while (!atomicReferenceArray.compareAndSet(i4, null, zcVar)) {
            if (atomicReferenceArray.get(i4) != null) {
                ad adVar2 = (ad) atomicReferenceArray.get(i4);
                adVar2.getClass();
                return adVar2;
            }
        }
        return zcVar;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        boolean z2 = task.getException() instanceof com.google.android.gms.common.api.o;
        sb sbVar = (sb) this.f17114c;
        va vaVar = (va) this.f17113b;
        if (z2) {
            return vaVar.d(sbVar.t());
        }
        if (!(task.getException() instanceof com.google.android.gms.common.api.e)) {
            return task;
        }
        com.google.android.gms.common.api.e eVar = (com.google.android.gms.common.api.e) task.getException();
        eVar.getClass();
        return eVar.getStatusCode() == 29514 ? vaVar.d(sbVar.t()) : task;
    }

    public String toString() {
        switch (this.f17112a) {
            case 10:
                pa.y yVar = (pa.y) this.f17114c;
                StringBuilder sb2 = new StringBuilder(yVar.toString().length() + 14);
                sb2.append("propagating=[");
                sb2.append(yVar);
                sb2.append("]");
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public d6(l0 l0Var) {
        this.f17112a = 8;
        this.f17113b = l0Var;
    }

    public d6(int i4) {
        this.f17112a = i4;
        switch (i4) {
            case 7:
                break;
            case 11:
                this.f17113b = new TreeMap();
                this.f17114c = new TreeMap();
                break;
            default:
                this.f17113b = new HashMap();
                this.f17114c = new c6(6);
                c6 c6Var = new c6(0);
                g6 g6Var = g6.BITWISE_AND;
                ArrayList arrayList = c6Var.f17093a;
                arrayList.add(g6Var);
                arrayList.add(g6.BITWISE_LEFT_SHIFT);
                arrayList.add(g6.BITWISE_NOT);
                arrayList.add(g6.BITWISE_OR);
                arrayList.add(g6.BITWISE_RIGHT_SHIFT);
                arrayList.add(g6.BITWISE_UNSIGNED_RIGHT_SHIFT);
                arrayList.add(g6.BITWISE_XOR);
                c(c6Var);
                c6 c6Var2 = new c6(1);
                g6 g6Var2 = g6.EQUALS;
                ArrayList arrayList2 = c6Var2.f17093a;
                arrayList2.add(g6Var2);
                arrayList2.add(g6.GREATER_THAN);
                arrayList2.add(g6.GREATER_THAN_EQUALS);
                arrayList2.add(g6.IDENTITY_EQUALS);
                arrayList2.add(g6.IDENTITY_NOT_EQUALS);
                arrayList2.add(g6.LESS_THAN);
                arrayList2.add(g6.LESS_THAN_EQUALS);
                arrayList2.add(g6.NOT_EQUALS);
                c(c6Var2);
                c6 c6Var3 = new c6(2);
                g6 g6Var3 = g6.APPLY;
                ArrayList arrayList3 = c6Var3.f17093a;
                arrayList3.add(g6Var3);
                arrayList3.add(g6.BLOCK);
                arrayList3.add(g6.BREAK);
                arrayList3.add(g6.CASE);
                arrayList3.add(g6.DEFAULT);
                arrayList3.add(g6.CONTINUE);
                arrayList3.add(g6.DEFINE_FUNCTION);
                arrayList3.add(g6.FN);
                arrayList3.add(g6.IF);
                arrayList3.add(g6.QUOTE);
                arrayList3.add(g6.RETURN);
                arrayList3.add(g6.SWITCH);
                arrayList3.add(g6.TERNARY);
                c(c6Var3);
                c6 c6Var4 = new c6(3);
                g6 g6Var4 = g6.AND;
                ArrayList arrayList4 = c6Var4.f17093a;
                arrayList4.add(g6Var4);
                arrayList4.add(g6.NOT);
                arrayList4.add(g6.OR);
                c(c6Var4);
                c6 c6Var5 = new c6(4);
                g6 g6Var5 = g6.FOR_IN;
                ArrayList arrayList5 = c6Var5.f17093a;
                arrayList5.add(g6Var5);
                arrayList5.add(g6.FOR_IN_CONST);
                arrayList5.add(g6.FOR_IN_LET);
                arrayList5.add(g6.FOR_LET);
                arrayList5.add(g6.FOR_OF);
                arrayList5.add(g6.FOR_OF_CONST);
                arrayList5.add(g6.FOR_OF_LET);
                arrayList5.add(g6.WHILE);
                c(c6Var5);
                c6 c6Var6 = new c6(5);
                g6 g6Var6 = g6.ADD;
                ArrayList arrayList6 = c6Var6.f17093a;
                arrayList6.add(g6Var6);
                arrayList6.add(g6.DIVIDE);
                arrayList6.add(g6.MODULUS);
                arrayList6.add(g6.MULTIPLY);
                arrayList6.add(g6.NEGATE);
                arrayList6.add(g6.POST_DECREMENT);
                arrayList6.add(g6.POST_INCREMENT);
                arrayList6.add(g6.PRE_DECREMENT);
                arrayList6.add(g6.PRE_INCREMENT);
                arrayList6.add(g6.SUBTRACT);
                c(c6Var6);
                c6 c6Var7 = new c6(7);
                g6 g6Var7 = g6.ASSIGN;
                ArrayList arrayList7 = c6Var7.f17093a;
                arrayList7.add(g6Var7);
                arrayList7.add(g6.CONST);
                arrayList7.add(g6.CREATE_ARRAY);
                arrayList7.add(g6.CREATE_OBJECT);
                arrayList7.add(g6.EXPRESSION_LIST);
                arrayList7.add(g6.GET);
                arrayList7.add(g6.GET_INDEX);
                arrayList7.add(g6.GET_PROPERTY);
                arrayList7.add(g6.NULL);
                arrayList7.add(g6.SET_PROPERTY);
                arrayList7.add(g6.TYPEOF);
                arrayList7.add(g6.UNDEFINED);
                arrayList7.add(g6.VAR);
                c(c6Var7);
                break;
        }
    }

    public d6(m6 m6Var, int i4) {
        this.f17112a = 5;
        this.f17114c = m6Var;
        this.f17113b = new AtomicReferenceArray(i4);
    }

    public d6(vd vdVar, yd ydVar) {
        this.f17112a = 6;
        Objects.requireNonNull(vdVar);
        this.f17114c = vdVar;
        this.f17113b = ydVar;
    }

    public /* synthetic */ d6(ff ffVar) {
        this.f17112a = 9;
        this.f17114c = ffVar;
    }
}
