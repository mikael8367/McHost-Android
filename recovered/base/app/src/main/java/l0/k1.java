package l0;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k1 extends kotlin.jvm.internal.n implements kg.c {
    public final /* synthetic */ List C;
    public final /* synthetic */ Set D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m1 f26315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n0.b f26316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n0.b f26317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f26318d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f26319e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Set f26320f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(m1 m1Var, n0.b bVar, n0.b bVar2, List list, List list2, Set set, List list3, Set set2) {
        super(1);
        this.f26315a = m1Var;
        this.f26316b = bVar;
        this.f26317c = bVar2;
        this.f26318d = list;
        this.f26319e = list2;
        this.f26320f = set;
        this.C = list3;
        this.D = set2;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x015a A[Catch: all -> 0x00d0, TryCatch #10 {all -> 0x00d0, blocks: (B:30:0x0064, B:31:0x0069, B:38:0x0087, B:39:0x0088, B:40:0x008e, B:42:0x0095, B:45:0x009d, B:58:0x00cc, B:67:0x00e5, B:78:0x0112, B:84:0x0124, B:95:0x0148, B:101:0x015a, B:102:0x015c, B:104:0x0160, B:105:0x0161, B:107:0x0173, B:108:0x0174, B:99:0x0156, B:100:0x0159, B:98:0x0152, B:82:0x0120, B:83:0x0123, B:81:0x011c, B:65:0x00e1, B:66:0x00e4, B:63:0x00d9, B:120:0x0197, B:122:0x01a0, B:123:0x01a2, B:135:0x01c9, B:137:0x01cb, B:138:0x01cc, B:139:0x01cd, B:141:0x01d3, B:142:0x01d6, B:144:0x01dc, B:147:0x01eb, B:154:0x0201, B:155:0x0204, B:150:0x01f9, B:156:0x0205, B:157:0x0206, B:124:0x01a3, B:126:0x01ae, B:128:0x01ba, B:130:0x01c0, B:86:0x012d, B:87:0x0134, B:89:0x013a, B:97:0x014c, B:47:0x00a3, B:49:0x00aa, B:54:0x00ba, B:56:0x00c0, B:69:0x00ee, B:70:0x00fe, B:72:0x0104, B:80:0x0116, B:109:0x0175, B:111:0x017c, B:113:0x018b, B:149:0x01f3, B:103:0x015d, B:62:0x00d3, B:32:0x006a, B:34:0x0073, B:37:0x0082), top: B:179:0x0064, inners: #1, #2, #3, #4, #8, #9, #11, #12, #15 }] */
    /* JADX WARN: Code duplicated, block: B:163:0x00ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x003a  */
    /* JADX WARN: Code duplicated, block: B:180:0x015d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x012d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0104 A[Catch: all -> 0x010e, Exception -> 0x0110, TRY_LEAVE, TryCatch #0 {Exception -> 0x0110, blocks: (B:69:0x00ee, B:70:0x00fe, B:72:0x0104), top: B:163:0x00ee, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0124 A[Catch: all -> 0x00d0, TRY_LEAVE, TryCatch #10 {all -> 0x00d0, blocks: (B:30:0x0064, B:31:0x0069, B:38:0x0087, B:39:0x0088, B:40:0x008e, B:42:0x0095, B:45:0x009d, B:58:0x00cc, B:67:0x00e5, B:78:0x0112, B:84:0x0124, B:95:0x0148, B:101:0x015a, B:102:0x015c, B:104:0x0160, B:105:0x0161, B:107:0x0173, B:108:0x0174, B:99:0x0156, B:100:0x0159, B:98:0x0152, B:82:0x0120, B:83:0x0123, B:81:0x011c, B:65:0x00e1, B:66:0x00e4, B:63:0x00d9, B:120:0x0197, B:122:0x01a0, B:123:0x01a2, B:135:0x01c9, B:137:0x01cb, B:138:0x01cc, B:139:0x01cd, B:141:0x01d3, B:142:0x01d6, B:144:0x01dc, B:147:0x01eb, B:154:0x0201, B:155:0x0204, B:150:0x01f9, B:156:0x0205, B:157:0x0206, B:124:0x01a3, B:126:0x01ae, B:128:0x01ba, B:130:0x01c0, B:86:0x012d, B:87:0x0134, B:89:0x013a, B:97:0x014c, B:47:0x00a3, B:49:0x00aa, B:54:0x00ba, B:56:0x00c0, B:69:0x00ee, B:70:0x00fe, B:72:0x0104, B:80:0x0116, B:109:0x0175, B:111:0x017c, B:113:0x018b, B:149:0x01f3, B:103:0x015d, B:62:0x00d3, B:32:0x006a, B:34:0x0073, B:37:0x0082), top: B:179:0x0064, inners: #1, #2, #3, #4, #8, #9, #11, #12, #15 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x013a A[Catch: all -> 0x0144, Exception -> 0x0146, TRY_LEAVE, TryCatch #13 {Exception -> 0x0146, blocks: (B:86:0x012d, B:87:0x0134, B:89:0x013a), top: B:183:0x012d, outer: #2 }] */
    @Override // kg.c
    public final Object invoke(Object obj) {
        boolean zT;
        Iterator it;
        Iterator it2;
        boolean z2;
        long jLongValue = ((Number) obj).longValue();
        m1 m1Var = this.f26315a;
        synchronized (m1Var.f26342b) {
            zT = m1Var.t();
        }
        if (zT) {
            m1 m1Var2 = this.f26315a;
            Trace.beginSection("Recomposer:animation");
            try {
                m1Var2.f26341a.a(jLongValue);
                synchronized (v0.m.f33947b) {
                    n0.b bVar = ((v0.b) v0.m.f33954i.get()).f33904h;
                    if (bVar != null) {
                        z2 = bVar.e();
                    }
                }
                if (z2) {
                    v0.m.a();
                }
                Trace.endSection();
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        }
        m1 m1Var3 = this.f26315a;
        n0.b bVar2 = this.f26316b;
        n0.b bVar3 = this.f26317c;
        List list = this.f26318d;
        List list2 = this.f26319e;
        Set set = this.f26320f;
        List list3 = this.C;
        Set set2 = this.D;
        Trace.beginSection("Recomposer:recompose");
        try {
            m1.p(m1Var3);
            synchronized (m1Var3.f26342b) {
                try {
                    ArrayList arrayList = m1Var3.f26348h;
                    int size = arrayList.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        list.add((t) arrayList.get(i4));
                    }
                    m1Var3.f26348h.clear();
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            bVar2.clear();
            bVar3.clear();
            while (true) {
                if (list.isEmpty() && list2.isEmpty()) {
                    break;
                }
                try {
                    try {
                        int size2 = list.size();
                        for (int i10 = 0; i10 < size2; i10++) {
                            t tVar = (t) list.get(i10);
                            bVar3.add(tVar);
                            t tVarO = m1.o(m1Var3, tVar, bVar2);
                            if (tVarO != null) {
                                list3.add(tVarO);
                            }
                        }
                        list.clear();
                        if (bVar2.e()) {
                            synchronized (m1Var3.f26342b) {
                                List listV = m1Var3.v();
                                int size3 = listV.size();
                                for (int i11 = 0; i11 < size3; i11++) {
                                    t tVar2 = (t) listV.get(i11);
                                    if (!bVar3.contains(tVar2) && tVar2.s(bVar2)) {
                                        list.add(tVar2);
                                    }
                                }
                            }
                        }
                        if (list.isEmpty()) {
                            try {
                                l1.k(list2, m1Var3);
                                while (!list2.isEmpty()) {
                                    wf.r.Y(m1Var3.x(list2, bVar2), set);
                                    l1.k(list2, m1Var3);
                                }
                            } catch (Exception e10) {
                                m1Var3.y(e10, null);
                                l1.j(list, list2, list3, set, set2, bVar2, bVar3);
                            }
                        }
                    } catch (Exception e11) {
                        m1Var3.y(e11, null);
                        l1.j(list, list2, list3, set, set2, bVar2, bVar3);
                        list.clear();
                    }
                } catch (Throwable th4) {
                    list.clear();
                    throw th4;
                }
                Trace.endSection();
                return vf.r.f34459a;
            }
            if (!list3.isEmpty()) {
                try {
                    try {
                        int size4 = list3.size();
                        for (int i12 = 0; i12 < size4; i12++) {
                            set2.add((t) list3.get(i12));
                        }
                        int size5 = list3.size();
                        for (int i13 = 0; i13 < size5; i13++) {
                            ((t) list3.get(i13)).d();
                        }
                        list3.clear();
                        if (!set.isEmpty()) {
                            try {
                                try {
                                    wf.r.Y(set, set2);
                                    it = set.iterator();
                                    while (it.hasNext()) {
                                        ((t) it.next()).f();
                                    }
                                    set.clear();
                                    try {
                                        if (set2.isEmpty()) {
                                            synchronized (m1Var3.f26342b) {
                                                m1Var3.s();
                                                v0.m.j().m();
                                                bVar3.clear();
                                                bVar2.clear();
                                                m1Var3.f26353n = null;
                                            }
                                        } else {
                                            try {
                                                it2 = set2.iterator();
                                                while (it2.hasNext()) {
                                                    ((t) it2.next()).g();
                                                }
                                                set2.clear();
                                                synchronized (m1Var3.f26342b) {
                                                    m1Var3.s();
                                                }
                                                v0.m.j().m();
                                                bVar3.clear();
                                                bVar2.clear();
                                                m1Var3.f26353n = null;
                                            } catch (Exception e12) {
                                                m1Var3.y(e12, null);
                                                l1.j(list, list2, list3, set, set2, bVar2, bVar3);
                                                set2.clear();
                                            }
                                        }
                                    } catch (Throwable th5) {
                                        set2.clear();
                                        throw th5;
                                    }
                                } catch (Exception e13) {
                                    m1Var3.y(e13, null);
                                    l1.j(list, list2, list3, set, set2, bVar2, bVar3);
                                    set.clear();
                                }
                            } catch (Throwable th6) {
                                set.clear();
                                throw th6;
                            }
                        } else if (set2.isEmpty()) {
                            it2 = set2.iterator();
                            while (it2.hasNext()) {
                                ((t) it2.next()).g();
                            }
                            set2.clear();
                            synchronized (m1Var3.f26342b) {
                                m1Var3.s();
                                v0.m.j().m();
                                bVar3.clear();
                                bVar2.clear();
                                m1Var3.f26353n = null;
                            }
                        } else {
                            synchronized (m1Var3.f26342b) {
                                m1Var3.s();
                                v0.m.j().m();
                                bVar3.clear();
                                bVar2.clear();
                                m1Var3.f26353n = null;
                            }
                        }
                    } catch (Exception e14) {
                        m1Var3.y(e14, null);
                        l1.j(list, list2, list3, set, set2, bVar2, bVar3);
                        list3.clear();
                    }
                } catch (Throwable th7) {
                    list3.clear();
                    throw th7;
                }
            } else if (!set.isEmpty()) {
                wf.r.Y(set, set2);
                it = set.iterator();
                while (it.hasNext()) {
                    ((t) it.next()).f();
                }
                set.clear();
                if (set2.isEmpty()) {
                    it2 = set2.iterator();
                    while (it2.hasNext()) {
                        ((t) it2.next()).g();
                    }
                    set2.clear();
                    synchronized (m1Var3.f26342b) {
                        m1Var3.s();
                        v0.m.j().m();
                        bVar3.clear();
                        bVar2.clear();
                        m1Var3.f26353n = null;
                    }
                } else {
                    synchronized (m1Var3.f26342b) {
                        m1Var3.s();
                        v0.m.j().m();
                        bVar3.clear();
                        bVar2.clear();
                        m1Var3.f26353n = null;
                    }
                }
            } else if (set2.isEmpty()) {
                it2 = set2.iterator();
                while (it2.hasNext()) {
                    ((t) it2.next()).g();
                }
                set2.clear();
                synchronized (m1Var3.f26342b) {
                    m1Var3.s();
                    v0.m.j().m();
                    bVar3.clear();
                    bVar2.clear();
                    m1Var3.f26353n = null;
                }
            } else {
                synchronized (m1Var3.f26342b) {
                    m1Var3.s();
                    v0.m.j().m();
                    bVar3.clear();
                    bVar2.clear();
                    m1Var3.f26353n = null;
                }
            }
            Trace.endSection();
            return vf.r.f34459a;
        } catch (Throwable th8) {
            Trace.endSection();
            throw th8;
        }
    }
}
