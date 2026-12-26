package af;

import android.graphics.Typeface;
import android.view.InputDevice;
import android.view.KeyEvent;
import cf.a5;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import j0.z3;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x1 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f930c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x1(int i4, Object obj, Object obj2) {
        super(1);
        this.f928a = i4;
        this.f929b = obj;
        this.f930c = obj2;
    }

    private final Object b(Object obj) {
        com.google.android.gms.common.api.internal.z zVar = (com.google.android.gms.common.api.internal.z) this.f929b;
        Object obj2 = zVar.f6057b;
        ug.m mVar = (ug.m) this.f930c;
        synchronized (obj2) {
            ((ArrayList) zVar.f6058c).remove(mVar);
        }
        return vf.r.f34459a;
    }

    private final Object c(Object obj) {
        Throwable th2 = (Throwable) obj;
        l0.m1 m1Var = (l0.m1) this.f929b;
        Object obj2 = m1Var.f26342b;
        Throwable th3 = (Throwable) this.f930c;
        synchronized (obj2) {
            if (th3 == null) {
                th3 = null;
            } else if (th2 != null) {
                try {
                    if (th2 instanceof CancellationException) {
                        th2 = null;
                    }
                    if (th2 != null) {
                        a5.f(th3, th2);
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            m1Var.f26344d = th3;
            xg.h1 h1Var = m1Var.f26357r;
            l0.j1 j1Var = l0.j1.f26303a;
            h1Var.getClass();
            h1Var.k(null, j1Var);
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x020d  */
    /* JADX WARN: Code duplicated, block: B:104:0x021c  */
    /* JADX WARN: Code duplicated, block: B:126:0x0268  */
    /* JADX WARN: Code duplicated, block: B:129:0x0279  */
    /* JADX WARN: Code duplicated, block: B:131:0x0288  */
    /* JADX WARN: Code duplicated, block: B:153:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:156:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:158:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:162:0x0304  */
    /* JADX WARN: Code duplicated, block: B:164:0x030f  */
    /* JADX WARN: Code duplicated, block: B:168:0x0323  */
    /* JADX WARN: Code duplicated, block: B:170:0x032b  */
    /* JADX WARN: Code duplicated, block: B:171:0x032d  */
    /* JADX WARN: Code duplicated, block: B:173:0x0335  */
    /* JADX WARN: Code duplicated, block: B:174:0x0337  */
    /* JADX WARN: Code duplicated, block: B:176:0x033d  */
    /* JADX WARN: Code duplicated, block: B:177:0x033f  */
    /* JADX WARN: Code duplicated, block: B:179:0x0347  */
    /* JADX WARN: Code duplicated, block: B:184:0x0350  */
    /* JADX WARN: Code duplicated, block: B:187:0x0361  */
    /* JADX WARN: Code duplicated, block: B:189:0x0370  */
    /* JADX WARN: Code duplicated, block: B:191:0x0376  */
    /* JADX WARN: Code duplicated, block: B:232:0x046d  */
    /* JADX WARN: Code duplicated, block: B:234:0x0483  */
    /* JADX WARN: Code duplicated, block: B:235:0x0485  */
    /* JADX WARN: Code duplicated, block: B:237:0x0489  */
    /* JADX WARN: Code duplicated, block: B:238:0x048e  */
    /* JADX WARN: Code duplicated, block: B:240:0x0492  */
    /* JADX WARN: Code duplicated, block: B:242:0x049f  */
    /* JADX WARN: Code duplicated, block: B:244:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:245:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:247:0x04ac A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:306:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:351:0x021f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:360:0x028b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:370:0x02fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:372:0x034b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:380:0x0373 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x01fc  */
    @Override // kg.c
    public final Object invoke(Object obj) {
        boolean z2;
        vf.g gVar;
        ag.c cVar;
        Object c0Var;
        Object objC;
        ArrayList arrayList;
        int size;
        int i4;
        f2.s sVar;
        int size2;
        f2.s sVar2;
        f2.s sVar3;
        int i10;
        int size3;
        int i11;
        Object obj2;
        f2.s sVar4;
        int i12;
        Object obj3;
        int size4;
        int i13;
        Object obj4;
        int size5;
        int i14;
        Object obj5;
        f2.w wVar;
        f2.i iVar;
        int i15;
        f2.s sVar5;
        boolean z8;
        Object d0Var;
        Typeface typefaceG;
        switch (this.f928a) {
            case 0:
                return ((l) this.f929b).invoke(((ArrayList) this.f930c).get(((Number) obj).intValue()));
            case 1:
                return ((l) this.f929b).invoke(((List) this.f930c).get(((Number) obj).intValue()));
            case 2:
                return ((l) this.f929b).invoke(((List) this.f930c).get(((Number) obj).intValue()));
            case 3:
                return ((l) this.f929b).invoke(((List) this.f930c).get(((Number) obj).intValue()));
            case 4:
                return ((l) this.f929b).invoke(((List) this.f930c).get(((Number) obj).intValue()));
            case 5:
                return ((l) this.f929b).invoke(((List) this.f930c).get(((Number) obj).intValue()));
            case 6:
                return ((l) this.f929b).invoke(((ArrayList) this.f930c).get(((Number) obj).intValue()));
            case 7:
                long j = ((c1.c) obj).f2940a;
                a2.y yVar = (a2.y) ((l0.t0) this.f929b).getValue();
                if (yVar != null) {
                    ((kg.c) this.f930c).invoke(Integer.valueOf(yVar.m(j)));
                }
                return vf.r.f34459a;
            case 8:
                KeyEvent keyEvent = ((l1.b) obj).f26498a;
                if (((d0.z1) this.f929b).a() == d0.s0.f19199b && keyEvent.getKeyCode() == 4) {
                    z2 = true;
                    if (androidx.datastore.preferences.protobuf.l1.m(keyEvent) == 1) {
                        ((f0.k1) this.f930c).e(null);
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
                return Boolean.valueOf(z2);
            case 9:
                KeyEvent keyEvent2 = ((l1.b) obj).f26498a;
                b1.d dVar = (b1.d) this.f929b;
                InputDevice device = keyEvent2.getDevice();
                boolean zB = false;
                if (device != null && device.supportsSource(513) && !device.isVirtual() && androidx.datastore.preferences.protobuf.l1.m(keyEvent2) == 2) {
                    if (d0.z0.k(19, keyEvent2)) {
                        zB = ((b1.f) dVar).b(5);
                    } else if (d0.z0.k(20, keyEvent2)) {
                        zB = ((b1.f) dVar).b(6);
                    } else if (d0.z0.k(21, keyEvent2)) {
                        zB = ((b1.f) dVar).b(3);
                    } else if (d0.z0.k(22, keyEvent2)) {
                        zB = ((b1.f) dVar).b(4);
                    } else if (d0.z0.k(23, keyEvent2)) {
                        t1.a2 a2Var = ((d0.z1) this.f930c).f19270c;
                        if (a2Var != null) {
                            g2.v vVar = ((t1.d1) a2Var).f32551a;
                            if (((g2.a0) vVar.f21876b.get()) != null) {
                                vVar.f21875a.a(g2.w.f21879c);
                            }
                        }
                        zB = true;
                    }
                }
                return Boolean.valueOf(zB);
            case 10:
                return new d0.q1(0, (l0.t0) this.f929b, (w.k) this.f930c);
            case 11:
                q1.p0.j((q1.p0) obj, (q1.q0) this.f929b, 0, 0, ((d1.p) this.f930c).J, 4);
                return vf.r.f34459a;
            case 12:
                q1.p0.j((q1.p0) obj, (q1.q0) this.f929b, 0, 0, ((d1.n0) this.f930c).T, 4);
                return vf.r.f34459a;
            case 13:
                f0.q qVar = (f0.q) obj;
                f0.n.n((xf.e) this.f929b, (f0.s) this.f930c, qVar, 0, qVar.f21429f.f155a.f146a.f79a.length());
                return vf.r.f34459a;
            case 14:
                n1.q qVar2 = (n1.q) obj;
                if (((f0.m) this.f929b).i(qVar2.f28319c, (f0.t) this.f930c)) {
                    qVar2.a();
                }
                return vf.r.f34459a;
            case 15:
                f0.s sVar6 = (f0.s) obj;
                f0.w0 w0Var = (f0.w0) this.f929b;
                w0Var.f21468b.setValue(sVar6);
                if (sVar6 != null) {
                    w0Var.l();
                }
                ((kg.c) this.f930c).invoke(sVar6);
                return vf.r.f34459a;
            case 16:
                kg.c cVar2 = (kg.c) obj;
                f2.j jVar = (f2.j) this.f929b;
                f2.n nVar = jVar.f21547d;
                f2.b0 b0Var = (f2.b0) this.f930c;
                d7.j jVar2 = jVar.f21544a;
                b0.d dVar2 = jVar.f21549f;
                nVar.getClass();
                f2.i iVar2 = b0Var.f21526a;
                if (iVar2 instanceof f2.l) {
                    ArrayList arrayList2 = ((f2.l) iVar2).f21553e;
                    f2.s sVar7 = b0Var.f21527b;
                    int i16 = b0Var.f21528c;
                    ArrayList arrayList3 = new ArrayList(arrayList2.size());
                    int size6 = arrayList2.size();
                    for (int i17 = 0; i17 < size6; i17++) {
                        Object obj6 = arrayList2.get(i17);
                        if (kotlin.jvm.internal.m.a(((f2.x) obj6).f21571b, sVar7) && i16 == 0) {
                            arrayList3.add(obj6);
                        }
                    }
                    if (arrayList3.isEmpty()) {
                        ArrayList arrayList4 = new ArrayList(arrayList2.size());
                        int size7 = arrayList2.size();
                        for (int i18 = 0; i18 < size7; i18++) {
                            Object obj7 = arrayList2.get(i18);
                            ((f2.x) obj7).getClass();
                            if (i16 == 0) {
                                arrayList4.add(obj7);
                            }
                        }
                        if (!arrayList4.isEmpty()) {
                            arrayList2 = arrayList4;
                        }
                        int iCompareTo = sVar7.compareTo(f2.s.f21561b);
                        int i19 = sVar7.f21566a;
                        if (iCompareTo < 0) {
                            int size8 = arrayList2.size();
                            f2.s sVar8 = null;
                            f2.s sVar9 = null;
                            for (int i20 = 0; i20 < size8; i20++) {
                                f2.s sVar10 = ((f2.x) arrayList2.get(i20)).f21571b;
                                int i21 = sVar10.f21566a;
                                if (kotlin.jvm.internal.m.g(i21, i19) < 0) {
                                    if (sVar8 == null || kotlin.jvm.internal.m.g(i21, sVar8.f21566a) > 0) {
                                        sVar8 = sVar10;
                                    }
                                } else if (kotlin.jvm.internal.m.g(i21, i19) <= 0) {
                                    sVar8 = sVar10;
                                    sVar9 = sVar8;
                                    if (sVar8 == null) {
                                        sVar8 = sVar9;
                                    }
                                    arrayList3 = new ArrayList(arrayList2.size());
                                    size5 = arrayList2.size();
                                    for (i14 = 0; i14 < size5; i14++) {
                                        obj5 = arrayList2.get(i14);
                                        if (kotlin.jvm.internal.m.a(((f2.x) obj5).f21571b, sVar8)) {
                                            arrayList3.add(obj5);
                                        }
                                    }
                                } else if (sVar9 == null || kotlin.jvm.internal.m.g(i21, sVar9.f21566a) < 0) {
                                    sVar9 = sVar10;
                                }
                            }
                            if (sVar8 == null) {
                                sVar8 = sVar9;
                            }
                            arrayList3 = new ArrayList(arrayList2.size());
                            size5 = arrayList2.size();
                            while (i14 < size5) {
                                obj5 = arrayList2.get(i14);
                                if (kotlin.jvm.internal.m.a(((f2.x) obj5).f21571b, sVar8)) {
                                    arrayList3.add(obj5);
                                }
                            }
                        } else {
                            f2.s sVar11 = f2.s.f21562c;
                            if (sVar7.compareTo(sVar11) > 0) {
                                int size9 = arrayList2.size();
                                f2.s sVar12 = null;
                                f2.s sVar13 = null;
                                for (int i22 = 0; i22 < size9; i22++) {
                                    f2.s sVar14 = ((f2.x) arrayList2.get(i22)).f21571b;
                                    int i23 = sVar14.f21566a;
                                    if (kotlin.jvm.internal.m.g(i23, i19) < 0) {
                                        if (sVar12 == null || kotlin.jvm.internal.m.g(i23, sVar12.f21566a) > 0) {
                                            sVar12 = sVar14;
                                        }
                                    } else if (kotlin.jvm.internal.m.g(i23, i19) <= 0) {
                                        sVar12 = sVar14;
                                        sVar13 = sVar12;
                                        if (sVar13 != null) {
                                            sVar12 = sVar13;
                                        }
                                        arrayList3 = new ArrayList(arrayList2.size());
                                        size4 = arrayList2.size();
                                        for (i13 = 0; i13 < size4; i13++) {
                                            obj4 = arrayList2.get(i13);
                                            if (kotlin.jvm.internal.m.a(((f2.x) obj4).f21571b, sVar12)) {
                                                arrayList3.add(obj4);
                                            }
                                        }
                                    } else if (sVar13 == null || kotlin.jvm.internal.m.g(i23, sVar13.f21566a) < 0) {
                                        sVar13 = sVar14;
                                    }
                                }
                                if (sVar13 != null) {
                                    sVar12 = sVar13;
                                }
                                arrayList3 = new ArrayList(arrayList2.size());
                                size4 = arrayList2.size();
                                while (i13 < size4) {
                                    obj4 = arrayList2.get(i13);
                                    if (kotlin.jvm.internal.m.a(((f2.x) obj4).f21571b, sVar12)) {
                                        arrayList3.add(obj4);
                                    }
                                }
                            } else {
                                int size10 = arrayList2.size();
                                f2.s sVar15 = null;
                                f2.s sVar16 = null;
                                for (int i24 = 0; i24 < size10; i24++) {
                                    f2.s sVar17 = ((f2.x) arrayList2.get(i24)).f21571b;
                                    if (kotlin.jvm.internal.m.g(sVar17.f21566a, sVar11.f21566a) <= 0) {
                                        int i25 = sVar17.f21566a;
                                        if (kotlin.jvm.internal.m.g(i25, i19) < 0) {
                                            if (sVar15 == null || kotlin.jvm.internal.m.g(i25, sVar15.f21566a) > 0) {
                                                sVar15 = sVar17;
                                            }
                                        } else if (kotlin.jvm.internal.m.g(i25, i19) <= 0) {
                                            sVar15 = sVar17;
                                            sVar16 = sVar15;
                                            if (sVar16 != null) {
                                                sVar15 = sVar16;
                                            }
                                            arrayList = new ArrayList(arrayList2.size());
                                            size = arrayList2.size();
                                            for (i4 = 0; i4 < size; i4++) {
                                                obj3 = arrayList2.get(i4);
                                                if (kotlin.jvm.internal.m.a(((f2.x) obj3).f21571b, sVar15)) {
                                                    arrayList.add(obj3);
                                                }
                                            }
                                            if (arrayList.isEmpty()) {
                                                sVar = f2.s.f21562c;
                                                size2 = arrayList2.size();
                                                sVar2 = null;
                                                sVar3 = null;
                                                for (i10 = 0; i10 < size2; i10++) {
                                                    sVar4 = ((f2.x) arrayList2.get(i10)).f21571b;
                                                    if (sVar != null || kotlin.jvm.internal.m.g(sVar4.f21566a, sVar.f21566a) >= 0) {
                                                        i12 = sVar4.f21566a;
                                                        if (kotlin.jvm.internal.m.g(i12, i19) < 0) {
                                                            if (sVar2 != null || kotlin.jvm.internal.m.g(i12, sVar2.f21566a) > 0) {
                                                                sVar2 = sVar4;
                                                            }
                                                        } else if (kotlin.jvm.internal.m.g(i12, i19) <= 0) {
                                                            sVar2 = sVar4;
                                                            sVar3 = sVar2;
                                                            if (sVar3 != null) {
                                                                sVar2 = sVar3;
                                                            }
                                                            arrayList3 = new ArrayList(arrayList2.size());
                                                            size3 = arrayList2.size();
                                                            for (i11 = 0; i11 < size3; i11++) {
                                                                obj2 = arrayList2.get(i11);
                                                                if (kotlin.jvm.internal.m.a(((f2.x) obj2).f21571b, sVar2)) {
                                                                    arrayList3.add(obj2);
                                                                }
                                                            }
                                                        } else if (sVar3 != null || kotlin.jvm.internal.m.g(i12, sVar3.f21566a) < 0) {
                                                            sVar3 = sVar4;
                                                        }
                                                    }
                                                }
                                                if (sVar3 != null) {
                                                    sVar2 = sVar3;
                                                }
                                                arrayList3 = new ArrayList(arrayList2.size());
                                                size3 = arrayList2.size();
                                                while (i11 < size3) {
                                                    obj2 = arrayList2.get(i11);
                                                    if (kotlin.jvm.internal.m.a(((f2.x) obj2).f21571b, sVar2)) {
                                                        arrayList3.add(obj2);
                                                    }
                                                }
                                            } else {
                                                arrayList3 = arrayList;
                                            }
                                        } else if (sVar16 == null || kotlin.jvm.internal.m.g(i25, sVar16.f21566a) < 0) {
                                            sVar16 = sVar17;
                                        }
                                    }
                                }
                                if (sVar16 != null) {
                                    sVar15 = sVar16;
                                }
                                arrayList = new ArrayList(arrayList2.size());
                                size = arrayList2.size();
                                while (i4 < size) {
                                    obj3 = arrayList2.get(i4);
                                    if (kotlin.jvm.internal.m.a(((f2.x) obj3).f21571b, sVar15)) {
                                        arrayList.add(obj3);
                                    }
                                }
                                if (arrayList.isEmpty()) {
                                    sVar = f2.s.f21562c;
                                    size2 = arrayList2.size();
                                    sVar2 = null;
                                    sVar3 = null;
                                    while (i10 < size2) {
                                        sVar4 = ((f2.x) arrayList2.get(i10)).f21571b;
                                        if (sVar != null) {
                                            i12 = sVar4.f21566a;
                                            if (kotlin.jvm.internal.m.g(i12, i19) < 0) {
                                                if (sVar2 != null) {
                                                    sVar2 = sVar4;
                                                } else {
                                                    sVar2 = sVar4;
                                                }
                                            } else if (kotlin.jvm.internal.m.g(i12, i19) <= 0) {
                                                sVar2 = sVar4;
                                                sVar3 = sVar2;
                                                if (sVar3 != null) {
                                                    sVar2 = sVar3;
                                                }
                                                arrayList3 = new ArrayList(arrayList2.size());
                                                size3 = arrayList2.size();
                                                while (i11 < size3) {
                                                    obj2 = arrayList2.get(i11);
                                                    if (kotlin.jvm.internal.m.a(((f2.x) obj2).f21571b, sVar2)) {
                                                        arrayList3.add(obj2);
                                                    }
                                                }
                                            } else if (sVar3 != null) {
                                                sVar3 = sVar4;
                                            } else {
                                                sVar3 = sVar4;
                                            }
                                        } else {
                                            i12 = sVar4.f21566a;
                                            if (kotlin.jvm.internal.m.g(i12, i19) < 0) {
                                                if (sVar2 != null) {
                                                    sVar2 = sVar4;
                                                } else {
                                                    sVar2 = sVar4;
                                                }
                                            } else if (kotlin.jvm.internal.m.g(i12, i19) <= 0) {
                                                sVar2 = sVar4;
                                                sVar3 = sVar2;
                                                if (sVar3 != null) {
                                                    sVar2 = sVar3;
                                                }
                                                arrayList3 = new ArrayList(arrayList2.size());
                                                size3 = arrayList2.size();
                                                while (i11 < size3) {
                                                    obj2 = arrayList2.get(i11);
                                                    if (kotlin.jvm.internal.m.a(((f2.x) obj2).f21571b, sVar2)) {
                                                        arrayList3.add(obj2);
                                                    }
                                                }
                                            } else if (sVar3 != null) {
                                                sVar3 = sVar4;
                                            } else {
                                                sVar3 = sVar4;
                                            }
                                        }
                                    }
                                    if (sVar3 != null) {
                                        sVar2 = sVar3;
                                    }
                                    arrayList3 = new ArrayList(arrayList2.size());
                                    size3 = arrayList2.size();
                                    while (i11 < size3) {
                                        obj2 = arrayList2.get(i11);
                                        if (kotlin.jvm.internal.m.a(((f2.x) obj2).f21571b, sVar2)) {
                                            arrayList3.add(obj2);
                                        }
                                    }
                                } else {
                                    arrayList3 = arrayList;
                                }
                            }
                        }
                    }
                    ze.f fVar = nVar.f21556a;
                    if (arrayList3.size() > 0) {
                        f2.x xVar = (f2.x) arrayList3.get(0);
                        xVar.getClass();
                        synchronized (((oc.b) fVar.f37298d)) {
                            try {
                                jVar2.getClass();
                                f2.e eVar = new f2.e(xVar);
                                f2.d dVar3 = (f2.d) ((e2.b) fVar.f37296b).a(eVar);
                                if (dVar3 == null) {
                                    dVar3 = (f2.d) ((e2.c) fVar.f37297c).a(eVar);
                                }
                                if (dVar3 != null) {
                                    objC = dVar3.f21537a;
                                } else {
                                    try {
                                        objC = jVar2.c(xVar);
                                        fVar.getClass();
                                        jVar2.getClass();
                                        f2.e eVar2 = new f2.e(xVar);
                                        synchronized (((oc.b) fVar.f37298d)) {
                                            try {
                                                if (objC == null) {
                                                }
                                            } catch (Throwable th2) {
                                                throw th2;
                                            }
                                        }
                                    } catch (Exception e10) {
                                        throw new IllegalStateException("Unable to load font " + xVar, e10);
                                    }
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                            break;
                        }
                        if (objC == null) {
                            throw new IllegalStateException("Unable to load font " + xVar);
                        }
                        gVar = new vf.g(null, cf.c1.r(b0Var.f21529d, objC, xVar, b0Var.f21527b, b0Var.f21528c));
                    } else {
                        gVar = new vf.g(null, dVar2.invoke(b0Var));
                    }
                    List list = (List) gVar.f34445a;
                    Object obj8 = gVar.f34446b;
                    if (list == null) {
                        c0Var = new f2.d0(obj8, true);
                    } else {
                        f2.c cVar3 = new f2.c(list, obj8, b0Var, nVar.f21556a, cVar2, jVar2);
                        cVar = null;
                        ug.e0.D(nVar.f21557b, null, ug.d0.f33525d, new t3(cVar3, cVar, 10), 1);
                        c0Var = new f2.c0(cVar3);
                    }
                    if (c0Var == null) {
                        return c0Var;
                    }
                    q5.j jVar3 = ((f2.j) this.f929b).f21548e;
                    f2.b0 b0Var2 = (f2.b0) this.f930c;
                    wVar = (f2.w) jVar3.f30337b;
                    iVar = b0Var2.f21526a;
                    i15 = b0Var2.f21528c;
                    sVar5 = b0Var2.f21527b;
                    if (iVar == null) {
                        z8 = true;
                    } else {
                        z8 = iVar instanceof f2.f;
                    }
                    if (z8) {
                        if (iVar instanceof f2.t) {
                            typefaceG = wVar.g((f2.t) iVar, sVar5, i15);
                        } else {
                            d0Var = cVar;
                        }
                        if (d0Var != null) {
                            return d0Var;
                        }
                        throw new IllegalStateException("Could not load font");
                    }
                    typefaceG = wVar.b(i15, sVar5);
                    d0Var = new f2.d0(typefaceG, true);
                    if (d0Var != null) {
                        return d0Var;
                    }
                    throw new IllegalStateException("Could not load font");
                }
                c0Var = null;
                cVar = null;
                if (c0Var == null) {
                    return c0Var;
                }
                q5.j jVar4 = ((f2.j) this.f929b).f21548e;
                f2.b0 b0Var3 = (f2.b0) this.f930c;
                wVar = (f2.w) jVar4.f30337b;
                iVar = b0Var3.f21526a;
                i15 = b0Var3.f21528c;
                sVar5 = b0Var3.f21527b;
                if (iVar == null) {
                    z8 = true;
                } else {
                    z8 = iVar instanceof f2.f;
                }
                if (z8) {
                    if (iVar instanceof f2.t) {
                        typefaceG = wVar.g((f2.t) iVar, sVar5, i15);
                    } else {
                        d0Var = cVar;
                    }
                    if (d0Var != null) {
                        return d0Var;
                    }
                    throw new IllegalStateException("Could not load font");
                }
                typefaceG = wVar.b(i15, sVar5);
                d0Var = new f2.d0(typefaceG, true);
                if (d0Var != null) {
                    return d0Var;
                }
                throw new IllegalStateException("Could not load font");
            case 17:
                f2.e0 e0Var = (f2.e0) obj;
                j7 j7Var = (j7) this.f929b;
                oc.b bVar = (oc.b) j7Var.f16542b;
                f2.b0 b0Var4 = (f2.b0) this.f930c;
                synchronized (bVar) {
                    try {
                        if (e0Var.b()) {
                            ((e2.b) j7Var.f16543c).b(b0Var4, e0Var);
                        } else {
                            ((e2.b) j7Var.f16543c).c(b0Var4);
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                return vf.r.f34459a;
            case 18:
                j0.k3 k3Var = (j0.k3) this.f929b;
                k3Var.I.addView(k3Var, k3Var.J);
                k3Var.h((m2.l) this.f930c);
                return new bf.a3(k3Var, 5);
            case 19:
                ((z3) this.f929b).f24796a.setValue(new x.y((x.h1) this.f930c, (x.h1) obj));
                return vf.r.f34459a;
            case 20:
                l0.f fVar2 = (l0.f) this.f929b;
                Object obj9 = fVar2.f26263b;
                kotlin.jvm.internal.c0 c0Var2 = (kotlin.jvm.internal.c0) this.f930c;
                synchronized (obj9) {
                    ArrayList arrayList5 = fVar2.f26265d;
                    Object obj10 = c0Var2.f26126a;
                    if (obj10 == null) {
                        kotlin.jvm.internal.m.l("awaiter");
                        throw null;
                    }
                    arrayList5.remove((l0.e) obj10);
                }
                return vf.r.f34459a;
            case 21:
                return b(obj);
            case 22:
                return c(obj);
            case 23:
                ((l0.t) this.f929b).x(obj);
                n0.b bVar2 = (n0.b) this.f930c;
                if (bVar2 != null) {
                    bVar2.add(obj);
                }
                return vf.r.f34459a;
            case 24:
                return ((kf.e0) this.f929b).invoke(((List) this.f930c).get(((Number) obj).intValue()));
            case 25:
                return ((kf.e0) this.f929b).invoke(((List) this.f930c).get(((Number) obj).intValue()));
            case 26:
                return ((kf.e0) this.f929b).invoke(((List) this.f930c).get(((Number) obj).intValue()));
            case 27:
                return ((kf.e0) this.f929b).invoke(((List) this.f930c).get(((Number) obj).intValue()));
            case 28:
                return ((kf.e0) this.f929b).invoke(((List) this.f930c).get(((Number) obj).intValue()));
            default:
                return ((kf.e0) this.f929b).invoke(((List) this.f930c).get(((Number) obj).intValue()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(f0.n nVar, xf.e eVar, f0.s sVar) {
        super(1);
        this.f928a = 13;
        this.f929b = eVar;
        this.f930c = sVar;
    }
}
