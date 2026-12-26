package com.google.android.gms.common.api.internal;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m implements rh.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6019b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f6021d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f6018a = new ArrayList(100);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6020c = -1;

    public m(ni.a aVar) {
        this.f6021d = aVar;
    }

    public static m d() {
        m mVar = new m();
        mVar.f6019b = true;
        mVar.f6020c = 0;
        return mVar;
    }

    @Override // rh.g
    public int a(int i4) {
        return b(i4).f31637a;
    }

    public rh.c b(int i4) {
        ArrayList arrayList = (ArrayList) this.f6018a;
        if (this.f6020c == -1) {
            h(0);
            this.f6020c = f(0);
        }
        if (i4 == 0) {
            return null;
        }
        if (i4 >= 0) {
            int iF = this.f6020c;
            for (int i10 = 1; i10 < i4; i10++) {
                int i11 = iF + 1;
                if (h(i11)) {
                    iF = f(i11);
                }
            }
            return (rh.c) arrayList.get(iF);
        }
        int i12 = -i4;
        if (i12 == 0) {
            return null;
        }
        int size = this.f6020c;
        if (size - i12 < 0) {
            return null;
        }
        for (int i13 = 1; i13 <= i12 && size > 0; i13++) {
            size--;
            h(size);
            if (size >= arrayList.size()) {
                size = arrayList.size() - 1;
            } else {
                while (size >= 0) {
                    rh.c cVar = (rh.c) arrayList.get(size);
                    if (cVar.f31637a == -1 || cVar.f31640d == 0) {
                        break;
                    }
                    size--;
                }
            }
        }
        if (size < 0) {
            return null;
        }
        return (rh.c) arrayList.get(size);
    }

    public m c() {
        w8.z.a("execute parameter required", ((k) this.f6021d) != null);
        v8.d[] dVarArr = (v8.d[]) this.f6018a;
        boolean z2 = this.f6019b;
        int i4 = this.f6020c;
        m mVar = new m();
        mVar.f6021d = this;
        mVar.f6018a = dVarArr;
        boolean z8 = false;
        if (dVarArr != null && z2) {
            z8 = true;
        }
        mVar.f6019b = z8;
        mVar.f6020c = i4;
        return mVar;
    }

    public void e() {
        ArrayList arrayList = (ArrayList) this.f6018a;
        int i4 = this.f6020c;
        if ((i4 < 0 || (!this.f6019b ? i4 < arrayList.size() : i4 < arrayList.size() - 1)) && a(1) == -1) {
            throw new IllegalStateException("cannot consume EOF");
        }
        if (h(this.f6020c + 1)) {
            this.f6020c = f(this.f6020c + 1);
        }
    }

    public int f(int i4) {
        ArrayList arrayList = (ArrayList) this.f6018a;
        h(i4);
        if (i4 >= arrayList.size()) {
            return arrayList.size() - 1;
        }
        Object obj = arrayList.get(i4);
        while (true) {
            rh.c cVar = (rh.c) obj;
            if (cVar.f31640d == 0 || cVar.f31637a == -1) {
                break;
            }
            i4++;
            h(i4);
            obj = arrayList.get(i4);
        }
        return i4;
    }

    public void g(int i4) {
        if (this.f6020c == -1) {
            h(0);
            this.f6020c = f(0);
        }
        this.f6020c = f(i4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public boolean h(int i4) {
        int i10;
        rh.c cVarA;
        int i11;
        int i12;
        ?? r7;
        int iG;
        ArrayList arrayList = (ArrayList) this.f6018a;
        boolean z2 = true;
        int size = (i4 - arrayList.size()) + 1;
        if (size <= 0) {
            return true;
        }
        int i13 = 0;
        if (this.f6019b) {
            i10 = 0;
        } else {
            int i14 = 0;
            while (i14 < size) {
                ni.a aVar = (ni.a) this.f6021d;
                rh.d dVar = aVar.f31647f;
                rh.b bVar = aVar.f31645d;
                if (bVar == 0) {
                    throw new IllegalStateException("nextToken requires a non-null input stream.");
                }
                while (true) {
                    int i15 = -1;
                    if (aVar.f31651k) {
                        sh.g gVar = aVar.f31674b;
                        int i16 = ((sh.u) gVar).f32294g;
                        int i17 = ((sh.u) gVar).f32293f;
                        uh.f fVar = aVar.f31646e;
                        int i18 = bVar.f31634b;
                        cVarA = dVar.a(fVar, -1, null, 0, i18, i18 - 1, i17, i16);
                        aVar.f31648g = cVarA;
                        i11 = -1;
                        break;
                    }
                    rh.d dVar2 = dVar;
                    aVar.f31648g = null;
                    aVar.f31652l = i13;
                    aVar.f31649h = bVar.f31634b;
                    sh.u uVar = (sh.u) aVar.f31674b;
                    aVar.j = uVar.f32294g;
                    aVar.f31650i = uVar.f32293f;
                    aVar.f31656p = null;
                    while (true) {
                        aVar.f31653m = i13;
                        try {
                            iG = ((sh.u) aVar.f31674b).g(bVar, aVar.f31655o);
                            i11 = i15;
                            r7 = z2;
                            i12 = -3;
                        } catch (rh.i e10) {
                            String strB = bVar.b(uh.c.a(aVar.f31649h, bVar.f31634b));
                            StringBuilder sb2 = new StringBuilder("token recognition error at: '");
                            StringBuilder sb3 = new StringBuilder();
                            char[] charArray = strB.toCharArray();
                            int length = charArray.length;
                            while (i13 < length) {
                                char c10 = charArray[i13];
                                String strValueOf = String.valueOf(c10);
                                if (c10 == i15) {
                                    strValueOf = "<EOF>";
                                } else if (c10 == '\r') {
                                    strValueOf = "\\r";
                                } else if (c10 == '\t') {
                                    strValueOf = "\\t";
                                } else if (c10 == '\n') {
                                    strValueOf = "\\n";
                                }
                                sb3.append(strValueOf);
                                i13++;
                                i15 = -1;
                            }
                            sb2.append(sb3.toString());
                            sb2.append("'");
                            String string = sb2.toString();
                            rh.o oVar = aVar.f31673a;
                            if (oVar == null) {
                                throw new NullPointerException("delegates");
                            }
                            int i19 = aVar.f31650i;
                            int i20 = aVar.j;
                            Iterator it = oVar.iterator();
                            while (it.hasNext()) {
                                ((rh.a) it.next()).d(aVar, null, i19, i20, string, e10);
                            }
                            i12 = -3;
                            i11 = -1;
                            r7 = 1;
                            if (bVar.a(1) != -1) {
                                ((sh.u) aVar.f31674b).e(bVar);
                            }
                            iG = -3;
                        }
                        if (bVar.a(r7) == i11) {
                            aVar.f31651k = r7;
                        }
                        if (aVar.f31653m == 0) {
                            aVar.f31653m = iG;
                        }
                        int i21 = aVar.f31653m;
                        if (i21 == i12) {
                            break;
                        }
                        if (i21 != -2) {
                            if (aVar.f31648g == null) {
                                aVar.f31648g = dVar2.a(aVar.f31646e, i21, aVar.f31656p, aVar.f31652l, aVar.f31649h, bVar.f31634b - 1, aVar.f31650i, aVar.j);
                            }
                            cVarA = aVar.f31648g;
                            break;
                        }
                        i15 = i11;
                        z2 = true;
                        i13 = 0;
                    }
                    dVar = dVar2;
                    z2 = true;
                    i13 = 0;
                }
                if (cVarA != null) {
                    cVarA.C = arrayList.size();
                }
                arrayList.add(cVarA);
                if (cVarA.f31637a == i11) {
                    this.f6019b = true;
                    i10 = i14 + 1;
                } else {
                    i14++;
                    z2 = true;
                    i13 = 0;
                }
            }
            i10 = size;
        }
        return i10 >= size;
    }
}
