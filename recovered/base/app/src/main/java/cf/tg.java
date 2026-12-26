package cf;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class tg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final tg f4942a = new tg();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f4943b = hj.r("ryoamiclights");

    public static boolean a(jb jbVar) {
        return sg.r.Y(jbVar.f4056a, "mods/", false) && sg.r.P(jbVar.f4056a, ".jar", true) && jbVar.f4057b == 212286 && kotlin.jvm.internal.m.a(jbVar.f4058c, "07f3890ac55345eb4c7091af03ca7523ee5eb6a7db0a651479096d1a85ebbdfccc6c5e81de6546fcb2e5a9953c89cdacdc98e2ffd6aa020da3d72d8f295f8fa3") && kotlin.jvm.internal.m.a(jbVar.f4059d, "aaa69c42410847ac5d13034fba9d519e0afd0abf");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(kotlin.jvm.internal.a0 a0Var, kotlin.jvm.internal.b0 b0Var, kg.e eVar, jb jbVar, cg.c cVar) {
        sg sgVar;
        if (cVar instanceof sg) {
            sgVar = (sg) cVar;
            int i4 = sgVar.f4859c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                sgVar.f4859c = i4 - Integer.MIN_VALUE;
            } else {
                sgVar = new sg(cVar);
            }
        } else {
            sgVar = new sg(cVar);
        }
        Object objInvoke = sgVar.f4858b;
        Object obj = bg.a.f2840a;
        int i10 = sgVar.f4859c;
        if (i10 == 0) {
            n5.y(objInvoke);
            int i11 = a0Var.f26120a;
            if (i11 >= 4) {
                return null;
            }
            long j = jbVar.f4057b;
            if (1 > j || j >= 16777217) {
                return null;
            }
            long j10 = b0Var.f26124a + j;
            if (j10 > 16777216) {
                return null;
            }
            a0Var.f26120a = i11 + 1;
            b0Var.f26124a = j10;
            sgVar.f4857a = jbVar;
            sgVar.f4859c = 1;
            objInvoke = eVar.invoke(jbVar, sgVar);
            if (objInvoke == obj) {
                return obj;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jbVar = sgVar.f4857a;
            n5.y(objInvoke);
        }
        hk hkVar = (hk) objInvoke;
        if (hkVar != null && kotlin.jvm.internal.m.a(hkVar.f3938w, jbVar.f4058c) && kotlin.jvm.internal.m.a(hkVar.f3939x, jbVar.f4059d) && hkVar.f3917a == jbVar.f4057b) {
            return hkVar;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:142:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:146:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:149:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:151:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:153:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:161:0x02d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:? A[LOOP:0: B:140:0x02c3->B:162:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x0301 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x0306 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x0306 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:127:0x029d -> B:129:0x02a0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:91:0x01e5 -> B:93:0x01e9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(java.util.List r21, java.util.List r22, java.lang.String r23, cf.q7 r24, java.lang.String r25, cf.vb r26, cg.c r27) {
        /*
            Method dump skipped, instruction units count: 779
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.tg.b(java.util.List, java.util.List, java.lang.String, cf.q7, java.lang.String, cf.vb, cg.c):java.lang.Object");
    }
}
