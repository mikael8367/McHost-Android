package wf;

import cf.n5;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e0 extends cg.h implements kg.e {
    public /* synthetic */ Object C;
    public final /* synthetic */ int D;
    public final /* synthetic */ int E;
    public final /* synthetic */ Iterator F;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f35048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f35049c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35050d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35051e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f35052f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(int i4, int i10, Iterator it, ag.c cVar) {
        super(2, cVar);
        this.D = i4;
        this.E = i10;
        this.F = it;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        e0 e0Var = new e0(this.D, this.E, this.F, cVar);
        e0Var.C = obj;
        return e0Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((e0) create((rg.k) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008a  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00de  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:46:0x0100  */
    /* JADX WARN: Code duplicated, block: B:48:0x0107  */
    /* JADX WARN: Code duplicated, block: B:51:0x010c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0116  */
    /* JADX WARN: Code duplicated, block: B:62:0x014d  */
    /* JADX WARN: Code duplicated, block: B:64:0x0164  */
    /* JADX WARN: Code duplicated, block: B:66:0x016a  */
    /* JADX WARN: Code duplicated, block: B:70:0x0147 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x013f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0128 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0124 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x0084 A[SYNTHETIC] */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        int i4;
        int i10;
        int i11;
        Iterator it;
        c0 c0Var;
        ArrayList arrayList;
        int i12;
        Iterator it2;
        int i13;
        Object next;
        int i14;
        Object[] objArr;
        int i15;
        c0 c0Var2;
        Object next2;
        boolean z2;
        int i16;
        Object[] array;
        rg.k kVar = (rg.k) this.C;
        bg.a aVar = bg.a.f2840a;
        int i17 = this.f35052f;
        int i18 = this.E;
        boolean z8 = true;
        int i19 = this.D;
        if (i17 == 0) {
            n5.y(obj);
            int i20 = i19 <= 1024 ? i19 : 1024;
            i4 = i18 - i19;
            Iterator it3 = this.F;
            if (i4 >= 0) {
                arrayList = new ArrayList(i20);
                i12 = i20;
                it2 = it3;
                i13 = 0;
                while (it2.hasNext()) {
                    next = it2.next();
                    if (i13 > 0) {
                        i13--;
                    } else {
                        arrayList.add(next);
                        if (arrayList.size() == i19) {
                            this.C = kVar;
                            this.f35048b = arrayList;
                            this.f35049c = it2;
                            this.f35050d = i12;
                            this.f35051e = i4;
                            this.f35052f = 1;
                            kVar.e(arrayList, this);
                            bg.a aVar2 = bg.a.f2840a;
                            return aVar;
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.C = null;
                    this.f35048b = null;
                    this.f35049c = null;
                    this.f35050d = i12;
                    this.f35051e = i4;
                    this.f35052f = 2;
                    kVar.e(arrayList, this);
                    bg.a aVar3 = bg.a.f2840a;
                    return aVar;
                }
            } else {
                c0 c0Var3 = new c0(new Object[i20], 0);
                i10 = i20;
                i11 = i4;
                it = it3;
                c0Var = c0Var3;
                while (true) {
                    i14 = c0Var.f35042b;
                    objArr = c0Var.f35041a;
                    if (it.hasNext()) {
                        i15 = i10;
                        c0Var2 = c0Var;
                        break;
                    }
                    next2 = it.next();
                    z2 = z8;
                    if (c0Var.a() != i14) {
                        throw new IllegalStateException("ring buffer is full");
                    }
                    int i21 = c0Var.f35043c;
                    int i22 = c0Var.f35044d;
                    objArr[(i21 + i22) % i14] = next2;
                    c0Var.f35044d = i22 + 1;
                    if (c0Var.a() != i14) {
                        if (c0Var.f35044d < i19) {
                            ArrayList arrayList2 = new ArrayList(c0Var);
                            this.C = kVar;
                            this.f35048b = c0Var;
                            this.f35049c = it;
                            this.f35050d = i10;
                            this.f35051e = i11;
                            this.f35052f = 3;
                            kVar.e(arrayList2, this);
                            bg.a aVar4 = bg.a.f2840a;
                            return aVar;
                        }
                        i16 = i14 + (i14 >> 1) + 1;
                        if (i16 > i19) {
                            i16 = i19;
                        }
                        if (c0Var.f35043c == 0) {
                            array = Arrays.copyOf(objArr, i16);
                            kotlin.jvm.internal.m.e(array, "copyOf(...)");
                        } else {
                            array = c0Var.toArray(new Object[i16]);
                        }
                        c0Var = new c0(array, c0Var.f35044d);
                    }
                    z8 = z2;
                }
                if (c0Var2.f35044d > i18) {
                    ArrayList arrayList3 = new ArrayList(c0Var2);
                    this.C = kVar;
                    this.f35048b = c0Var2;
                    this.f35049c = null;
                    this.f35050d = i15;
                    this.f35051e = i11;
                    this.f35052f = 4;
                    kVar.e(arrayList3, this);
                    bg.a aVar5 = bg.a.f2840a;
                    return aVar;
                }
                if (!c0Var2.isEmpty()) {
                    this.C = null;
                    this.f35048b = null;
                    this.f35049c = null;
                    this.f35050d = i15;
                    this.f35051e = i11;
                    this.f35052f = 5;
                    kVar.e(c0Var2, this);
                    bg.a aVar6 = bg.a.f2840a;
                    return aVar;
                }
            }
        } else if (i17 != 1) {
            if (i17 != 2) {
                if (i17 == 3) {
                    i11 = this.f35051e;
                    i10 = this.f35050d;
                    it = this.f35049c;
                    c0Var = (c0) this.f35048b;
                    n5.y(obj);
                    c0Var.d(i18);
                    while (true) {
                        i14 = c0Var.f35042b;
                        objArr = c0Var.f35041a;
                        if (it.hasNext()) {
                            i15 = i10;
                            c0Var2 = c0Var;
                            break;
                        }
                        next2 = it.next();
                        z2 = z8;
                        if (c0Var.a() != i14) {
                            throw new IllegalStateException("ring buffer is full");
                        }
                        int i23 = c0Var.f35043c;
                        int i24 = c0Var.f35044d;
                        objArr[(i23 + i24) % i14] = next2;
                        c0Var.f35044d = i24 + 1;
                        if (c0Var.a() != i14) {
                            if (c0Var.f35044d < i19) {
                                ArrayList arrayList4 = new ArrayList(c0Var);
                                this.C = kVar;
                                this.f35048b = c0Var;
                                this.f35049c = it;
                                this.f35050d = i10;
                                this.f35051e = i11;
                                this.f35052f = 3;
                                kVar.e(arrayList4, this);
                                bg.a aVar7 = bg.a.f2840a;
                                return aVar;
                            }
                            i16 = i14 + (i14 >> 1) + 1;
                            if (i16 > i19) {
                                i16 = i19;
                            }
                            if (c0Var.f35043c == 0) {
                                array = Arrays.copyOf(objArr, i16);
                                kotlin.jvm.internal.m.e(array, "copyOf(...)");
                            } else {
                                array = c0Var.toArray(new Object[i16]);
                            }
                            c0Var = new c0(array, c0Var.f35044d);
                        }
                        z8 = z2;
                    }
                } else if (i17 == 4) {
                    i11 = this.f35051e;
                    i15 = this.f35050d;
                    c0Var2 = (c0) this.f35048b;
                    n5.y(obj);
                    c0Var2.d(i18);
                } else {
                    if (i17 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                if (c0Var2.f35044d > i18) {
                    ArrayList arrayList5 = new ArrayList(c0Var2);
                    this.C = kVar;
                    this.f35048b = c0Var2;
                    this.f35049c = null;
                    this.f35050d = i15;
                    this.f35051e = i11;
                    this.f35052f = 4;
                    kVar.e(arrayList5, this);
                    bg.a aVar8 = bg.a.f2840a;
                    return aVar;
                }
                if (!c0Var2.isEmpty()) {
                    this.C = null;
                    this.f35048b = null;
                    this.f35049c = null;
                    this.f35050d = i15;
                    this.f35051e = i11;
                    this.f35052f = 5;
                    kVar.e(c0Var2, this);
                    bg.a aVar9 = bg.a.f2840a;
                    return aVar;
                }
            }
            n5.y(obj);
        } else {
            i13 = this.f35051e;
            i12 = this.f35050d;
            it2 = this.f35049c;
            n5.y(obj);
            arrayList = new ArrayList(i19);
            i4 = i13;
            while (it2.hasNext()) {
                next = it2.next();
                if (i13 > 0) {
                    i13--;
                } else {
                    arrayList.add(next);
                    if (arrayList.size() == i19) {
                        this.C = kVar;
                        this.f35048b = arrayList;
                        this.f35049c = it2;
                        this.f35050d = i12;
                        this.f35051e = i4;
                        this.f35052f = 1;
                        kVar.e(arrayList, this);
                        bg.a aVar10 = bg.a.f2840a;
                        return aVar;
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                this.C = null;
                this.f35048b = null;
                this.f35049c = null;
                this.f35050d = i12;
                this.f35051e = i4;
                this.f35052f = 2;
                kVar.e(arrayList, this);
                bg.a aVar11 = bg.a.f2840a;
                return aVar;
            }
        }
        return vf.r.f34459a;
    }
}
