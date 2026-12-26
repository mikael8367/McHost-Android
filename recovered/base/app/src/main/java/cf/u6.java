package cf;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class u6 extends cg.i implements kg.e {
    public final /* synthetic */ File C;
    public final /* synthetic */ jb D;
    public final /* synthetic */ z6 E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public File f4983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public File f4984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public sc f4985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f4987e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q7 f4988f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u6(long j, q7 q7Var, File file, jb jbVar, z6 z6Var, ag.c cVar) {
        super(2, cVar);
        this.f4987e = j;
        this.f4988f = q7Var;
        this.C = file;
        this.D = jbVar;
        this.E = z6Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public static final Object j(z6 z6Var, File file, jb jbVar, long j, q7 q7Var, String str, cg.c cVar) {
        t6 t6Var;
        long jMin;
        q7 q7Var2;
        File file2;
        jb jbVar2 = jbVar;
        long j10 = j;
        if (cVar instanceof t6) {
            t6Var = (t6) cVar;
            int i4 = t6Var.f4906f;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                t6Var.f4906f = i4 - Integer.MIN_VALUE;
            } else {
                t6Var = new t6(cVar);
            }
        } else {
            t6Var = new t6(cVar);
        }
        t6 t6Var2 = t6Var;
        Object obj = t6Var2.f4905e;
        bg.a aVar = bg.a.f2840a;
        int i10 = t6Var2.f4906f;
        if (i10 == 0) {
            n5.y(obj);
            dj djVar = z6Var.f5414a;
            androidx.room.h hVar = new androidx.room.h(1, w8.f5168a, w8.class, "validate", "validate(Ljava/lang/String;)Ljava/lang/String;", 0, 6);
            long j11 = jbVar2.f4057b;
            if (j11 <= 0) {
                jMin = j10;
            } else {
                if (1 > j11 || j11 > j10) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                jMin = Math.min(j10, j11 + 65536);
            }
            t6Var2.f4901a = file;
            t6Var2.f4902b = jbVar2;
            q7Var2 = q7Var;
            t6Var2.f4903c = q7Var2;
            t6Var2.f4904d = j10;
            t6Var2.f4906f = 1;
            if (djVar.b(str, -1L, file, hVar, jMin, new h2(3, null, 6), t6Var2) == aVar) {
                return aVar;
            }
            file2 = file;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j12 = t6Var2.f4904d;
            q7 q7Var3 = t6Var2.f4903c;
            jb jbVar3 = t6Var2.f4902b;
            file2 = t6Var2.f4901a;
            n5.y(obj);
            q7Var2 = q7Var3;
            j10 = j12;
            jbVar2 = jbVar3;
        }
        ug.e0.o(t6Var2.getContext());
        return d9.a.k(file2, jbVar2, j10, q7Var2);
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new u6(this.f4987e, this.f4988f, this.C, this.D, this.E, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((u6) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00fe A[Catch: all -> 0x0113, TryCatch #2 {all -> 0x0113, blocks: (B:62:0x00f9, B:64:0x00fe, B:66:0x0104, B:69:0x010b, B:70:0x0112, B:73:0x0118, B:81:0x013e), top: B:88:0x00f9 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0104 A[Catch: all -> 0x0113, TryCatch #2 {all -> 0x0113, blocks: (B:62:0x00f9, B:64:0x00fe, B:66:0x0104, B:69:0x010b, B:70:0x0112, B:73:0x0118, B:81:0x013e), top: B:88:0x00f9 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0131  */
    /* JADX WARN: Code duplicated, block: B:81:0x013e A[Catch: all -> 0x0113, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0113, blocks: (B:62:0x00f9, B:64:0x00fe, B:66:0x0104, B:69:0x010b, B:70:0x0112, B:73:0x0118, B:81:0x013e), top: B:88:0x00f9 }] */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0081, code lost:
    
        if (r13.f4988f == cf.q7.f4674c) goto L37;
     */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.u6.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
