package a2;

import af.x2;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.h1;
import androidx.lifecycle.t0;
import androidx.room.z0;
import androidx.work.impl.WorkDatabase;
import cf.e1;
import com.google.android.gms.internal.ads.j1;
import com.google.android.gms.internal.measurement.cc;
import com.unity3d.services.UnityAdsConstants;
import d0.w1;
import j0.f5;
import j0.g6;
import j0.r5;
import j0.v5;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import l0.a1;
import l0.d1;
import l0.j0;
import l0.m1;
import l0.x0;
import ph.k0;
import q1.y0;
import v.r0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f49b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(Object obj, int i4) {
        super(0);
        this.f48a = i4;
        this.f49b = obj;
    }

    private final Object b() throws IOException {
        int iV0;
        ph.b0 b0Var;
        ArrayList arrayList;
        int i4;
        int i10;
        vf.g gVar;
        vf.g gVar2;
        qh.e eVar = (qh.e) this.f49b;
        ClassLoader classLoader = eVar.f31194b;
        ph.n nVar = eVar.f31195c;
        Enumeration<URL> resources = classLoader.getResources("");
        kotlin.jvm.internal.m.e(resources, "getResources(...)");
        ArrayList list = Collections.list(resources);
        kotlin.jvm.internal.m.e(list, "list(...)");
        ArrayList arrayList2 = new ArrayList();
        int size = list.size();
        boolean z2 = false;
        int i11 = 0;
        while (i11 < size) {
            Object obj = list.get(i11);
            i11++;
            URL url = (URL) obj;
            kotlin.jvm.internal.m.c(url);
            if (kotlin.jvm.internal.m.a(url.getProtocol(), "file")) {
                String str = ph.y.f30042b;
                gVar2 = new vf.g(nVar, kj.e.n(new File(url.toURI())));
            } else {
                gVar2 = null;
            }
            if (gVar2 != null) {
                arrayList2.add(gVar2);
            }
        }
        Enumeration<URL> resources2 = classLoader.getResources("META-INF/MANIFEST.MF");
        kotlin.jvm.internal.m.e(resources2, "getResources(...)");
        ArrayList list2 = Collections.list(resources2);
        kotlin.jvm.internal.m.e(list2, "list(...)");
        ArrayList arrayList3 = new ArrayList();
        int size2 = list2.size();
        int i12 = 0;
        while (i12 < size2) {
            Object obj2 = list2.get(i12);
            int i13 = i12 + 1;
            URL url2 = (URL) obj2;
            kotlin.jvm.internal.m.c(url2);
            String string = url2.toString();
            kotlin.jvm.internal.m.e(string, "toString(...)");
            if (sg.r.Y(string, "jar:file:", z2) && (iV0 = sg.k.v0(string, 6, "!")) != -1) {
                String str2 = ph.y.f30042b;
                String strSubstring = string.substring(4, iV0);
                kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
                ph.y yVarN = kj.e.n(new File(URI.create(strSubstring)));
                ph.t tVarJ = nVar.j(yVarN);
                try {
                    long size3 = tVarJ.size() - ((long) 22);
                    long j = 0;
                    if (size3 < 0) {
                        throw new IOException("not a zip: size=" + tVarJ.size());
                    }
                    long jMax = Math.max(size3 - 65536, 0L);
                    while (true) {
                        ph.b0 b0VarC = ph.b.c(tVarJ.k(size3));
                        long j10 = j;
                        try {
                            if (b0VarC.Q() == 101010256) {
                                int iL0 = b0VarC.l0() & 65535;
                                int iL1 = b0VarC.l0() & 65535;
                                long jL0 = b0VarC.l0() & 65535;
                                try {
                                    arrayList = list2;
                                    if (jL0 != (b0VarC.l0() & 65535) || iL0 != 0 || iL1 != 0) {
                                        b0Var = b0VarC;
                                        throw new IOException("unsupported zip: spanned");
                                    }
                                    b0Var = b0VarC;
                                    try {
                                        b0Var.skip(4L);
                                        long jQ = ((long) b0Var.Q()) & 4294967295L;
                                        int iL2 = b0Var.l0() & 65535;
                                        j1 j1Var = new j1(iL2, jL0, jQ);
                                        b0Var.m0(iL2);
                                        b0Var.close();
                                        long j11 = size3 - ((long) 20);
                                        if (j11 > j10) {
                                            ph.b0 b0VarC2 = ph.b.c(tVarJ.k(j11));
                                            try {
                                                if (b0VarC2.Q() == 117853008) {
                                                    int iQ = b0VarC2.Q();
                                                    long jX = b0VarC2.X();
                                                    if (b0VarC2.Q() != 1 || iQ != 0) {
                                                        throw new IOException("unsupported zip: spanned");
                                                    }
                                                    ph.b0 b0VarC3 = ph.b.c(tVarJ.k(jX));
                                                    try {
                                                        int iQ2 = b0VarC3.Q();
                                                        if (iQ2 != 101075792) {
                                                            throw new IOException("bad zip: expected " + qh.b.c(101075792) + " but was " + qh.b.c(iQ2));
                                                        }
                                                        b0VarC3.skip(12L);
                                                        int iQ3 = b0VarC3.Q();
                                                        int iQ4 = b0VarC3.Q();
                                                        long jX2 = b0VarC3.X();
                                                        if (jX2 != b0VarC3.X() || iQ3 != 0 || iQ4 != 0) {
                                                            throw new IOException("unsupported zip: spanned");
                                                        }
                                                        b0VarC3.skip(8L);
                                                        j1 j1Var2 = new j1(iL2, jX2, b0VarC3.X());
                                                        b0VarC3.close();
                                                        j1Var = j1Var2;
                                                    } catch (Throwable th2) {
                                                        try {
                                                            throw th2;
                                                        } catch (Throwable th3) {
                                                            v6.a.e(b0VarC3, th2);
                                                            throw th3;
                                                        }
                                                    }
                                                    try {
                                                        throw th;
                                                    } catch (Throwable th4) {
                                                        v6.a.e(tVarJ, th);
                                                        throw th4;
                                                    }
                                                }
                                                b0VarC2.close();
                                            } catch (Throwable th5) {
                                                try {
                                                    throw th5;
                                                } catch (Throwable th6) {
                                                    v6.a.e(b0VarC2, th5);
                                                    throw th6;
                                                }
                                            }
                                        }
                                        j1 j1Var3 = j1Var;
                                        long j12 = j1Var3.f9241b;
                                        ArrayList arrayList4 = new ArrayList();
                                        ph.b0 b0VarC4 = ph.b.c(tVarJ.k(j12));
                                        try {
                                            long j13 = j1Var3.f9240a;
                                            long j14 = j10;
                                            while (j14 < j13) {
                                                qh.f fVarD = qh.b.d(b0VarC4);
                                                int i14 = size2;
                                                int i15 = i13;
                                                if (fVarD.f31203g >= j12) {
                                                    throw new IOException("bad zip: local file header offset >= central directory offset");
                                                }
                                                ph.y yVar = qh.e.f31193e;
                                                if (kj.e.h(fVarD.f31197a)) {
                                                    arrayList4.add(fVarD);
                                                }
                                                j14++;
                                                size2 = i14;
                                                i13 = i15;
                                                throw th;
                                            }
                                            i4 = size2;
                                            i10 = i13;
                                            b0VarC4.close();
                                            k0 k0Var = new k0(yVarN, nVar, qh.b.b(arrayList4));
                                            tVarJ.close();
                                            gVar = new vf.g(k0Var, qh.e.f31193e);
                                            break;
                                        } catch (Throwable th7) {
                                            try {
                                                throw th7;
                                            } catch (Throwable th8) {
                                                v6.a.e(b0VarC4, th7);
                                                throw th8;
                                            }
                                        }
                                    } catch (Throwable th9) {
                                        th = th9;
                                    }
                                    th = th9;
                                } catch (Throwable th10) {
                                    th = th10;
                                    b0Var = b0VarC;
                                }
                            } else {
                                ArrayList arrayList5 = list2;
                                int i16 = size2;
                                int i17 = i13;
                                b0VarC.close();
                                size3--;
                                if (size3 < jMax) {
                                    throw new IOException("not a zip: end of central directory signature not found");
                                }
                                size2 = i16;
                                j = j10;
                                i13 = i17;
                                list2 = arrayList5;
                            }
                        } catch (Throwable th11) {
                            th = th11;
                            b0Var = b0VarC;
                        }
                        b0Var.close();
                        throw th;
                    }
                } catch (Throwable th12) {
                    throw th12;
                }
            }
            arrayList = list2;
            i4 = size2;
            i10 = i13;
            gVar = null;
            if (gVar != null) {
                arrayList3.add(gVar);
            }
            size2 = i4;
            i12 = i10;
            list2 = arrayList;
            z2 = false;
        }
        return wf.m.A0(arrayList3, arrayList2);
    }

    /* JADX WARN: Code duplicated, block: B:147:0x02d4  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v175 */
    /* JADX WARN: Type inference failed for: r0v52 */
    /* JADX WARN: Type inference failed for: r0v53, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r11v2, types: [b1.c] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v15 */
    /* JADX WARN: Type inference failed for: r16v16 */
    /* JADX WARN: Type inference failed for: r16v17 */
    /* JADX WARN: Type inference failed for: r16v18 */
    /* JADX WARN: Type inference failed for: r16v19, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r16v20 */
    /* JADX WARN: Type inference failed for: r16v21 */
    /* JADX WARN: Type inference failed for: r16v22 */
    /* JADX WARN: Type inference failed for: r16v23 */
    /* JADX WARN: Type inference failed for: r16v24 */
    @Override // kg.a
    public final Object invoke() throws Exception {
        b1.n nVar;
        LinkedHashSet linkedHashSet;
        char c10;
        n0.f fVar;
        x0.n nVar2;
        ?? r16;
        LinkedHashSet linkedHashSet2;
        x0.n nVar3;
        g6.h hVar;
        boolean z2;
        int i4;
        int iMin;
        double dMax;
        Bitmap bitmapCreateBitmap;
        int iE;
        int iE2;
        int i10;
        ug.l lVarS;
        int i11 = 2;
        b1.o oVar = null;
        int i12 = 0;
        switch (this.f48a) {
            case 0:
                b bVar = (b) this.f49b;
                return new c2.a(bVar.f53a.C.getTextLocale(), bVar.f56d.f1898c.getText());
            case 1:
                File file = (File) ((a0.g) this.f49b).invoke();
                if (hg.l.v(file).equals("preferences_pb")) {
                    File absoluteFile = file.getAbsoluteFile();
                    kotlin.jvm.internal.m.e(absoluteFile, "file.absoluteFile");
                    return absoluteFile;
                }
                throw new IllegalStateException(("File extension for file: " + file + " does not match required extension for Preferences file: preferences_pb").toString());
            case 2:
                return t0.i((h1) this.f49b);
            case 3:
                boolean z8 = false;
                b1.n nVar4 = b1.n.f1844c;
                we.d dVar = (we.d) this.f49b;
                LinkedHashSet linkedHashSet3 = (LinkedHashSet) dVar.f34993e;
                LinkedHashSet<??> linkedHashSet4 = (LinkedHashSet) dVar.f34992d;
                LinkedHashSet<b1.o> linkedHashSet5 = (LinkedHashSet) dVar.f34991c;
                Iterator it = linkedHashSet3.iterator();
                while (true) {
                    char c11 = 16;
                    if (!it.hasNext()) {
                        linkedHashSet3.clear();
                        LinkedHashSet linkedHashSet6 = new LinkedHashSet();
                        for (?? r11 : linkedHashSet4) {
                            x0.n nVar5 = (x0.n) r11;
                            x0.n nVar6 = nVar5.f35301a;
                            if (nVar6.I) {
                                boolean z10 = z8;
                                b1.o oVar2 = oVar;
                                ?? r17 = oVar2;
                                x0.n nVarF = nVar6;
                                boolean z11 = true;
                                while (nVarF != null) {
                                    if (nVarF instanceof b1.o) {
                                        b1.o oVar3 = (b1.o) nVarF;
                                        if (oVar2 != null) {
                                            z10 = true;
                                        }
                                        if (linkedHashSet5.contains(oVar3)) {
                                            linkedHashSet6.add(oVar3);
                                            z11 = false;
                                        }
                                        oVar2 = oVar3;
                                    } else {
                                        if ((nVarF.f35303c & 1024) != 0 && (nVarF instanceof s1.n)) {
                                            x0.n nVar7 = ((s1.n) nVarF).K;
                                            x0.n nVar8 = nVarF;
                                            int i13 = 0;
                                            r16 = r17;
                                            while (nVar7 != null) {
                                                b1.n nVar9 = nVar4;
                                                if ((nVar7.f35303c & 1024) != 0) {
                                                    i13++;
                                                    if (i13 == 1) {
                                                        linkedHashSet3 = linkedHashSet3;
                                                        nVar8 = nVar7;
                                                    } else {
                                                        ?? fVar2 = r16 == 0 ? new n0.f(new x0.n[16]) : r16;
                                                        if (nVar8 != null) {
                                                            fVar2.b(nVar8);
                                                            nVar3 = null;
                                                        } else {
                                                            nVar3 = nVar8;
                                                        }
                                                        fVar2.b(nVar7);
                                                        r16 = fVar2;
                                                        nVar8 = nVar3;
                                                        i13 = i13;
                                                    }
                                                } else {
                                                    linkedHashSet3 = linkedHashSet3;
                                                }
                                                nVar7 = nVar7.f35306f;
                                                nVar4 = nVar9;
                                                linkedHashSet3 = linkedHashSet3;
                                                r16 = r16;
                                            }
                                            nVar4 = nVar4;
                                            linkedHashSet2 = linkedHashSet3;
                                            r16 = r16;
                                            nVarF = i13 == 1 ? nVar8 : s1.f.f(r16);
                                        }
                                        nVar4 = nVar4;
                                        linkedHashSet3 = linkedHashSet2;
                                        r17 = r16;
                                    }
                                    linkedHashSet2 = linkedHashSet3;
                                    r16 = r17;
                                    nVar4 = nVar4;
                                    linkedHashSet3 = linkedHashSet2;
                                    r17 = r16;
                                }
                                nVar = nVar4;
                                linkedHashSet = linkedHashSet3;
                                x0.n nVar10 = nVar5.f35301a;
                                if (!nVar10.I) {
                                    throw new IllegalStateException("visitChildren called on an unattached node");
                                }
                                n0.f fVar3 = new n0.f(new x0.n[16]);
                                x0.n nVar11 = nVar10.f35306f;
                                if (nVar11 == null) {
                                    s1.f.b(fVar3, nVar10);
                                } else {
                                    fVar3.b(nVar11);
                                }
                                while (fVar3.k()) {
                                    x0.n nVarF2 = (x0.n) fVar3.m(fVar3.f28283c - 1);
                                    if ((nVarF2.f35304d & 1024) == 0) {
                                        s1.f.b(fVar3, nVarF2);
                                    } else {
                                        while (true) {
                                            if (nVarF2 != null) {
                                                if ((nVarF2.f35303c & 1024) != 0) {
                                                    n0.f fVar4 = null;
                                                    while (nVarF2 != null) {
                                                        if (nVarF2 instanceof b1.o) {
                                                            b1.o oVar4 = (b1.o) nVarF2;
                                                            if (oVar2 != null) {
                                                                z10 = true;
                                                            }
                                                            if (linkedHashSet5.contains(oVar4)) {
                                                                linkedHashSet6.add(oVar4);
                                                                z11 = false;
                                                            }
                                                            oVar2 = oVar4;
                                                        } else {
                                                            if ((nVarF2.f35303c & 1024) != 0 && (nVarF2 instanceof s1.n)) {
                                                                x0.n nVar12 = ((s1.n) nVarF2).K;
                                                                n0.f fVar5 = fVar4;
                                                                int i14 = 0;
                                                                while (nVar12 != null) {
                                                                    if ((nVar12.f35303c & 1024) != 0) {
                                                                        i14++;
                                                                        if (i14 == 1) {
                                                                            nVarF2 = nVar12;
                                                                        } else {
                                                                            if (fVar5 == null) {
                                                                                fVar5 = new n0.f(new x0.n[16]);
                                                                            }
                                                                            if (nVarF2 != null) {
                                                                                fVar5.b(nVarF2);
                                                                                nVar2 = null;
                                                                            } else {
                                                                                nVar2 = nVarF2;
                                                                            }
                                                                            fVar5.b(nVar12);
                                                                            nVarF2 = nVar2;
                                                                        }
                                                                        nVar12 = nVar12.f35306f;
                                                                        fVar3 = fVar3;
                                                                    }
                                                                    nVar12 = nVar12.f35306f;
                                                                    fVar3 = fVar3;
                                                                }
                                                                fVar = fVar3;
                                                                if (i14 == 1) {
                                                                    fVar4 = fVar5;
                                                                } else {
                                                                    fVar4 = fVar5;
                                                                }
                                                                fVar3 = fVar;
                                                            }
                                                            nVarF2 = s1.f.f(fVar4);
                                                            fVar3 = fVar;
                                                        }
                                                        fVar = fVar3;
                                                        nVarF2 = s1.f.f(fVar4);
                                                        fVar3 = fVar;
                                                    }
                                                } else {
                                                    nVarF2 = nVarF2.f35306f;
                                                    fVar3 = fVar3;
                                                }
                                            }
                                        }
                                    }
                                    fVar3 = fVar3;
                                }
                                c10 = 16;
                                if (z11) {
                                    r11.y(z10 ? e1.u(r11) : oVar2 != null ? oVar2.A0() : nVar);
                                }
                            } else {
                                r11.y(nVar4);
                                nVar = nVar4;
                                linkedHashSet = linkedHashSet3;
                                c10 = c11;
                            }
                            c11 = c10;
                            nVar4 = nVar;
                            linkedHashSet3 = linkedHashSet;
                            z8 = false;
                            oVar = null;
                        }
                        LinkedHashSet linkedHashSet7 = linkedHashSet3;
                        linkedHashSet4.clear();
                        for (b1.o oVar5 : linkedHashSet5) {
                            if (oVar5.I) {
                                b1.n nVarA0 = oVar5.A0();
                                oVar5.B0();
                                if (nVarA0 != oVar5.A0() || linkedHashSet6.contains(oVar5)) {
                                    e1.F(oVar5);
                                }
                            }
                        }
                        linkedHashSet5.clear();
                        linkedHashSet6.clear();
                        if (!linkedHashSet7.isEmpty()) {
                            throw new IllegalStateException("Unprocessed FocusProperties nodes");
                        }
                        if (!linkedHashSet4.isEmpty()) {
                            throw new IllegalStateException("Unprocessed FocusEvent nodes");
                        }
                        if (linkedHashSet5.isEmpty()) {
                            return vf.r.f34459a;
                        }
                        throw new IllegalStateException("Unprocessed FocusTarget nodes");
                    }
                    x0.n nVar13 = (x0.n) ((b1.j) it.next());
                    x0.n nVar14 = nVar13.f35301a;
                    if (nVar14.I) {
                        x0.n nVarF3 = nVar14;
                        n0.f fVar6 = null;
                        while (nVarF3 != null) {
                            if (nVarF3 instanceof b1.o) {
                                linkedHashSet5.add((b1.o) nVarF3);
                            } else if ((nVarF3.f35303c & 1024) != 0 && (nVarF3 instanceof s1.n)) {
                                x0.n nVar15 = nVarF3;
                                n0.f fVar7 = fVar6;
                                int i15 = 0;
                                for (x0.n nVar16 = ((s1.n) nVarF3).K; nVar16 != null; nVar16 = nVar16.f35306f) {
                                    if ((nVar16.f35303c & 1024) != 0) {
                                        i15++;
                                        if (i15 == 1) {
                                            nVar15 = nVar16;
                                        } else {
                                            if (fVar7 == null) {
                                                fVar7 = new n0.f(new x0.n[16]);
                                            }
                                            if (nVar15 != null) {
                                                fVar7.b(nVar15);
                                                nVar15 = null;
                                            }
                                            fVar7.b(nVar16);
                                        }
                                    }
                                }
                                if (i15 == 1) {
                                    fVar6 = fVar7;
                                    nVarF3 = nVar15;
                                } else {
                                    fVar6 = fVar7;
                                }
                            }
                            nVarF3 = s1.f.f(fVar6);
                        }
                        x0.n nVar17 = nVar13.f35301a;
                        if (!nVar17.I) {
                            throw new IllegalStateException("visitChildren called on an unattached node");
                        }
                        n0.f fVar8 = new n0.f(new x0.n[16]);
                        x0.n nVar18 = nVar17.f35306f;
                        if (nVar18 == null) {
                            s1.f.b(fVar8, nVar17);
                        } else {
                            fVar8.b(nVar18);
                        }
                        while (fVar8.k()) {
                            x0.n nVar19 = (x0.n) fVar8.m(fVar8.f28283c - 1);
                            if ((nVar19.f35304d & 1024) == 0) {
                                s1.f.b(fVar8, nVar19);
                            } else {
                                while (nVar19 != null) {
                                    if ((nVar19.f35303c & 1024) != 0) {
                                        x0.n nVarF4 = nVar19;
                                        n0.f fVar9 = null;
                                        while (nVarF4 != null) {
                                            if (nVarF4 instanceof b1.o) {
                                                linkedHashSet5.add((b1.o) nVarF4);
                                            } else if ((nVarF4.f35303c & 1024) != 0 && (nVarF4 instanceof s1.n)) {
                                                x0.n nVar20 = nVarF4;
                                                n0.f fVar10 = fVar9;
                                                int i16 = 0;
                                                for (x0.n nVar21 = ((s1.n) nVarF4).K; nVar21 != null; nVar21 = nVar21.f35306f) {
                                                    if ((nVar21.f35303c & 1024) != 0) {
                                                        i16++;
                                                        if (i16 == 1) {
                                                            nVar20 = nVar21;
                                                        } else {
                                                            if (fVar10 == null) {
                                                                fVar10 = new n0.f(new x0.n[16]);
                                                            }
                                                            if (nVar20 != null) {
                                                                fVar10.b(nVar20);
                                                                nVar20 = null;
                                                            }
                                                            fVar10.b(nVar21);
                                                        }
                                                    }
                                                }
                                                if (i16 == 1) {
                                                    fVar9 = fVar10;
                                                    nVarF4 = nVar20;
                                                } else {
                                                    fVar9 = fVar10;
                                                }
                                            }
                                            nVarF4 = s1.f.f(fVar9);
                                        }
                                    }
                                    nVar19 = nVar19.f35306f;
                                }
                            }
                            break;
                        }
                    }
                }
                break;
            case 4:
                ((b1.o) this.f49b).z0();
                return vf.r.f34459a;
            case 5:
                return new b2.h(((b2.x) this.f49b).f1898c);
            case 6:
                s5.p pVar = (s5.p) this.f49b;
                WorkDatabase workDatabase = pVar.f32026c;
                kotlin.jvm.internal.m.e(workDatabase, "workManagerImpl.workDatabase");
                workDatabase.runInTransaction(new z0(i11, workDatabase, pVar));
                s5.g.b(pVar.f32025b, workDatabase, pVar.f32028e);
                return vf.r.f34459a;
            case 7:
                return new w1((r0) this.f49b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            case 8:
                e0.m mVar = (e0.m) this.f49b;
                mVar.X.setValue(null);
                s1.f.v(mVar);
                s1.f.u(mVar);
                s1.f.t(mVar);
                return Boolean.TRUE;
            case 9:
                e0.p pVar2 = (e0.p) this.f49b;
                pVar2.T.setValue(null);
                s1.f.v(pVar2);
                s1.f.u(pVar2);
                s1.f.t(pVar2);
                return Boolean.TRUE;
            case 10:
                return Boolean.valueOf(d9.a.o(((f0.p) this.f49b).a()));
            case 11:
                return (p6.i) ((f6.l) this.f49b).N.getValue();
            case 12:
                Object systemService = ((View) ((k9.e) this.f49b).f25506b).getContext().getSystemService("input_method");
                kotlin.jvm.internal.m.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                return (InputMethodManager) systemService;
            case 13:
                return new BaseInputConnection(((g2.x) this.f49b).f21882a, false);
            case 14:
                g6.e eVar = (g6.e) this.f49b;
                BitmapFactory.Options options = new BitmapFactory.Options();
                p6.m mVar2 = eVar.f22067b;
                g6.n nVar22 = eVar.f22066a;
                g6.b bVar2 = new g6.b(nVar22.I());
                ph.b0 b0VarC = ph.b.c(bVar2);
                options.inJustDecodeBounds = true;
                int i17 = 4;
                BitmapFactory.decodeStream(new cc(ph.b.c(new ph.z(b0VarC)), i17), null, options);
                Exception exc = bVar2.f22058b;
                if (exc != null) {
                    throw exc;
                }
                options.inJustDecodeBounds = false;
                Paint paint = g6.k.f22084a;
                String str = options.outMimeType;
                g6.j jVar = eVar.f22069d;
                Set set = g6.l.f22085a;
                int iOrdinal = jVar.ordinal();
                if (iOrdinal == 0) {
                    hVar = g6.h.f22077c;
                } else {
                    if (iOrdinal != 1) {
                        if (iOrdinal != 2) {
                            throw new bb.m(false);
                        }
                    } else if (str == null || !g6.l.f22085a.contains(str)) {
                        hVar = g6.h.f22077c;
                    }
                    e4.g gVar = new e4.g(new g6.i(new cc(ph.b.c(new ph.z(b0VarC)), i17)));
                    e4.c cVarC = gVar.c("Orientation");
                    if (cVarC == null) {
                        iE = 1;
                    } else {
                        try {
                            iE = cVarC.e(gVar.f20657e);
                        } catch (NumberFormatException unused) {
                            iE = 1;
                        }
                    }
                    boolean z12 = iE == 2 || iE == 7 || iE == 4 || iE == 5;
                    e4.c cVarC2 = gVar.c("Orientation");
                    if (cVarC2 == null) {
                        iE2 = 1;
                    } else {
                        try {
                            iE2 = cVarC2.e(gVar.f20657e);
                        } catch (NumberFormatException unused2) {
                            iE2 = 1;
                        }
                    }
                    switch (iE2) {
                        case 3:
                        case 4:
                            i10 = 180;
                            break;
                        case 5:
                        case 8:
                            i10 = 270;
                            break;
                        case 6:
                        case 7:
                            i10 = 90;
                            break;
                        default:
                            i10 = 0;
                            break;
                    }
                    hVar = new g6.h(i10, z12);
                }
                int i18 = hVar.f22079b;
                boolean z13 = hVar.f22078a;
                Exception exc2 = bVar2.f22058b;
                if (exc2 != null) {
                    throw exc2;
                }
                options.inMutable = false;
                ColorSpace colorSpace = mVar2.f29705c;
                Context context = mVar2.f29703a;
                q6.g gVar2 = mVar2.f29706d;
                if (colorSpace != null) {
                    options.inPreferredColorSpace = colorSpace;
                }
                options.inPremultiplied = mVar2.f29710h;
                Bitmap.Config config = mVar2.f29704b;
                if ((z13 || i18 > 0) && (config == null || config == Bitmap.Config.HARDWARE)) {
                    config = Bitmap.Config.ARGB_8888;
                }
                if (mVar2.f29709g && config == Bitmap.Config.ARGB_8888 && kotlin.jvm.internal.m.a(options.outMimeType, "image/jpeg")) {
                    config = Bitmap.Config.RGB_565;
                }
                Bitmap.Config config2 = options.outConfig;
                Bitmap.Config config3 = Bitmap.Config.RGBA_F16;
                if (config2 == config3 && config != Bitmap.Config.HARDWARE) {
                    config = config3;
                }
                options.inPreferredConfig = config;
                ea.z zVarK = nVar22.k();
                if ((zVarK instanceof g6.o) && kotlin.jvm.internal.m.a(gVar2, q6.g.f30362c)) {
                    options.inSampleSize = 1;
                    options.inScaled = true;
                    options.inDensity = ((g6.o) zVarK).f22092f;
                    options.inTargetDensity = context.getResources().getDisplayMetrics().densityDpi;
                    z2 = z13;
                } else {
                    int i19 = options.outWidth;
                    if (i19 <= 0 || (i4 = options.outHeight) <= 0) {
                        z2 = z13;
                        options.inSampleSize = 1;
                        options.inScaled = false;
                    } else {
                        int i20 = (i18 == 90 || i18 == 270) ? i4 : i19;
                        if (i18 != 90 && i18 != 270) {
                            i19 = i4;
                        }
                        q6.f fVar11 = mVar2.f29707e;
                        q6.g gVar3 = q6.g.f30362c;
                        int iD = kotlin.jvm.internal.m.a(gVar2, gVar3) ? i20 : t6.e.d(gVar2.f30363a, fVar11);
                        int iD2 = kotlin.jvm.internal.m.a(gVar2, gVar3) ? i19 : t6.e.d(gVar2.f30364b, fVar11);
                        int iHighestOneBit = Integer.highestOneBit(i20 / iD);
                        int iHighestOneBit2 = Integer.highestOneBit(i19 / iD2);
                        z2 = z13;
                        int iOrdinal2 = fVar11.ordinal();
                        if (iOrdinal2 == 0) {
                            iMin = Math.min(iHighestOneBit, iHighestOneBit2);
                        } else {
                            if (iOrdinal2 != 1) {
                                throw new bb.m(false);
                            }
                            iMin = Math.max(iHighestOneBit, iHighestOneBit2);
                        }
                        if (iMin < 1) {
                            iMin = 1;
                        }
                        options.inSampleSize = iMin;
                        double d10 = iMin;
                        double d11 = ((double) i19) / d10;
                        double d12 = ((double) iD) / (((double) i20) / d10);
                        double d13 = ((double) iD2) / d11;
                        int iOrdinal3 = fVar11.ordinal();
                        if (iOrdinal3 == 0) {
                            dMax = Math.max(d12, d13);
                        } else {
                            if (iOrdinal3 != 1) {
                                throw new bb.m(false);
                            }
                            dMax = Math.min(d12, d13);
                        }
                        if (mVar2.f29708f && dMax > 1.0d) {
                            dMax = 1.0d;
                        }
                        boolean z14 = dMax == 1.0d;
                        options.inScaled = !z14;
                        if (!z14) {
                            if (dMax > 1.0d) {
                                options.inDensity = x2.p(((double) Integer.MAX_VALUE) / dMax);
                                options.inTargetDensity = Integer.MAX_VALUE;
                            } else {
                                options.inDensity = Integer.MAX_VALUE;
                                options.inTargetDensity = x2.p(((double) Integer.MAX_VALUE) * dMax);
                            }
                        }
                    }
                }
                try {
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(new cc(b0VarC, 4), null, options);
                    b0VarC.close();
                    Exception exc3 = bVar2.f22058b;
                    if (exc3 != null) {
                        throw exc3;
                    }
                    if (bitmapDecodeStream == null) {
                        throw new IllegalStateException("BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the input source (e.g. network, disk, or memory) as it's not encoded as a valid image format.");
                    }
                    bitmapDecodeStream.setDensity(context.getResources().getDisplayMetrics().densityDpi);
                    if (z2 || i18 > 0) {
                        Matrix matrix = new Matrix();
                        float width = bitmapDecodeStream.getWidth() / 2.0f;
                        float height = bitmapDecodeStream.getHeight() / 2.0f;
                        if (z2) {
                            matrix.postScale(-1.0f, 1.0f, width, height);
                        }
                        if (i18 > 0) {
                            matrix.postRotate(i18, width, height);
                        }
                        RectF rectF = new RectF(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight());
                        matrix.mapRect(rectF);
                        float f10 = rectF.left;
                        if (f10 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || rectF.top != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                            matrix.postTranslate(-f10, -rectF.top);
                        }
                        if (i18 == 90 || i18 == 270) {
                            int height2 = bitmapDecodeStream.getHeight();
                            int width2 = bitmapDecodeStream.getWidth();
                            Bitmap.Config config4 = bitmapDecodeStream.getConfig();
                            if (config4 == null) {
                                config4 = Bitmap.Config.ARGB_8888;
                            }
                            bitmapCreateBitmap = Bitmap.createBitmap(height2, width2, config4);
                        } else {
                            int width3 = bitmapDecodeStream.getWidth();
                            int height3 = bitmapDecodeStream.getHeight();
                            Bitmap.Config config5 = bitmapDecodeStream.getConfig();
                            if (config5 == null) {
                                config5 = Bitmap.Config.ARGB_8888;
                            }
                            bitmapCreateBitmap = Bitmap.createBitmap(width3, height3, config5);
                        }
                        new Canvas(bitmapCreateBitmap).drawBitmap(bitmapDecodeStream, matrix, g6.k.f22084a);
                        bitmapDecodeStream.recycle();
                        bitmapDecodeStream = bitmapCreateBitmap;
                    }
                    return new g6.g(new BitmapDrawable(context.getResources(), bitmapDecodeStream), options.inSampleSize > 1 || options.inScaled);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        v6.a.e(b0VarC, th2);
                        throw th3;
                    }
                }
                break;
            case 15:
                h1.k0 k0Var = (h1.k0) this.f49b;
                int i21 = k0Var.H;
                x0 x0Var = k0Var.E;
                if (i21 == x0Var.h()) {
                    x0Var.i(x0Var.h() + 1);
                }
                return vf.r.f34459a;
            case 16:
                a1 a1Var = ((i0.a) this.f49b).E;
                a1Var.setValue(Boolean.valueOf(!((Boolean) a1Var.getValue()).booleanValue()));
                return vf.r.f34459a;
            case 17:
                m2.b bVar3 = ((f5) this.f49b).f24124c;
                if (bVar3 != null) {
                    return Float.valueOf(bVar3.W(125));
                }
                throw new IllegalArgumentException("SheetState did not have a density attached. Are you using SheetState with BottomSheetScaffold or ModalBottomSheet component?");
            case 18:
                r5 r5Var = (r5) this.f49b;
                if (!((Boolean) r5Var.E.getValue()).booleanValue()) {
                    r5Var.f24526a.invoke();
                }
                return vf.r.f34459a;
            case 19:
                ug.m mVar3 = ((v5) this.f49b).f24656b;
                if (mVar3.isActive()) {
                    mVar3.resumeWith(g6.f24163a);
                }
                return Boolean.TRUE;
            case 20:
                k2.b bVar4 = (k2.b) this.f49b;
                a1 a1Var2 = bVar4.f25421c;
                if (((c1.f) a1Var2.getValue()).f2957a == c1.f.f2955c || c1.f.e(((c1.f) a1Var2.getValue()).f2957a)) {
                    return null;
                }
                return bVar4.f25419a.b(((c1.f) a1Var2.getValue()).f2957a);
            case 21:
                HashMap map = new HashMap();
                ArrayList arrayList = ((d1) this.f49b).f26246a;
                int size = arrayList.size();
                while (i12 < size) {
                    l0.k0 k0Var2 = (l0.k0) arrayList.get(i12);
                    Object obj = k0Var2.f26312b;
                    int i22 = k0Var2.f26311a;
                    Object j0Var = obj != null ? new j0(Integer.valueOf(i22), k0Var2.f26312b) : Integer.valueOf(i22);
                    Object linkedHashSet8 = map.get(j0Var);
                    if (linkedHashSet8 == null) {
                        linkedHashSet8 = new LinkedHashSet();
                        map.put(j0Var, linkedHashSet8);
                    }
                    ((LinkedHashSet) linkedHashSet8).add(k0Var2);
                    i12++;
                }
                return map;
            case 22:
                m1 m1Var = (m1) this.f49b;
                synchronized (m1Var.f26342b) {
                    lVarS = m1Var.s();
                    if (((l0.j1) m1Var.f26357r.getValue()).compareTo(l0.j1.f26304b) <= 0) {
                        Throwable th4 = m1Var.f26344d;
                        CancellationException cancellationException = new CancellationException("Recomposer shutdown; frame clock awaiter will never resume");
                        cancellationException.initCause(th4);
                        throw cancellationException;
                    }
                }
                if (lVarS != null) {
                    ((ug.m) lVarS).resumeWith(vf.r.f34459a);
                }
                return vf.r.f34459a;
            case 23:
                return ((m1.d) this.f49b).f28078c;
            case 24:
                return ((m1.g) this.f49b).z0();
            case 25:
                return ((p2.m) this.f49b).invoke();
            case 26:
                q1.d0 d0VarA = ((y0) this.f49b).a();
                androidx.compose.ui.node.a aVar = d0VarA.f30171a;
                if (d0VarA.J != ((n0.c) aVar.o()).f28275a.f28283c) {
                    Iterator it2 = d0VarA.f30176f.entrySet().iterator();
                    while (it2.hasNext()) {
                        ((q1.v) ((Map.Entry) it2.next()).getValue()).f30224d = true;
                    }
                    if (!aVar.T.f31862d) {
                        androidx.compose.ui.node.a.P(aVar, false, 3);
                    }
                }
                return vf.r.f34459a;
            case 27:
                q2.u uVar = (q2.u) this.f49b;
                return Boolean.valueOf((uVar.getParentLayoutCoordinates() == null || uVar.m345getPopupContentSizebOM6tXw() == null) ? false : true);
            case 28:
                return b();
            default:
                r1.d dVar2 = (r1.d) this.f49b;
                n0.f fVar12 = dVar2.f31229c;
                n0.f fVar13 = dVar2.f31228b;
                n0.f fVar14 = dVar2.f31231e;
                dVar2.f31232f = false;
                HashSet hashSet = new HashSet();
                n0.f fVar15 = dVar2.f31230d;
                int i23 = fVar15.f28283c;
                if (i23 > 0) {
                    Object[] objArr = fVar15.f28281a;
                    int i24 = 0;
                    do {
                        androidx.compose.ui.node.a aVar2 = (androidx.compose.ui.node.a) objArr[i24];
                        r1.h hVar2 = (r1.h) fVar14.f28281a[i24];
                        x0.n nVar23 = (x0.n) aVar2.S.f6750f;
                        if (nVar23.I) {
                            r1.d.b(nVar23, hVar2, hashSet);
                        }
                        i24++;
                    } while (i24 < i23);
                }
                fVar15.f();
                fVar14.f();
                int i25 = fVar13.f28283c;
                if (i25 > 0) {
                    Object[] objArr2 = fVar13.f28281a;
                    do {
                        s1.c cVar = (s1.c) objArr2[i12];
                        r1.h hVar3 = (r1.h) fVar12.f28281a[i12];
                        if (cVar.I) {
                            r1.d.b(cVar, hVar3, hashSet);
                        }
                        i12++;
                    } while (i12 < i25);
                }
                fVar13.f();
                fVar12.f();
                Iterator it3 = hashSet.iterator();
                while (it3.hasNext()) {
                    ((s1.c) it3.next()).B0();
                }
                return vf.r.f34459a;
        }
    }
}
