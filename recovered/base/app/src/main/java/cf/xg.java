package cf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class xg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final xg f5297a = new xg();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ug f5298b = new ug(221813, "14709f3ed537dc4dcf377cc0404f54e421f1dfc7d0159169d7acac3acb42b160180d9e51d33e6582a9a591e46bcfaf564c910c39ce5bf9e5b998a9d67df70f88", "d45b7aa1be6d65a6c8c1d0b8fb7da07f1ea56c2f");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ug f5299c = new ug(510506, "09459c86409189ce79b9bf57a7949994a662e2a975f6a25c38e12fc98de5533e7a7947599ead7d691635db9448257233f808d761362c579fb0303ea2c6e5689c", "4e3e63cbde94a95184a881f9ff5ddee7ac891a0d");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ug f5300d = new ug(642506, "c38eb664bf5a0a9552e01e790b43a60551e2286309042ec2f71c5abd7881975623f0409c49b12db1d74db497e678cd74061d9e8d6b6d4d363cd3747eca8da25d", "b6b7267f3669c10c167d5d375d0274d40e3eb756");

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(kotlin.jvm.internal.a0 a0Var, kotlin.jvm.internal.b0 b0Var, kg.e eVar, jb jbVar, cg.c cVar) {
        wg wgVar;
        w4 w4Var;
        if (cVar instanceof wg) {
            wgVar = (wg) cVar;
            int i4 = wgVar.f5215c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                wgVar.f5215c = i4 - Integer.MIN_VALUE;
            } else {
                wgVar = new wg(cVar);
            }
        } else {
            wgVar = new wg(cVar);
        }
        Object objInvoke = wgVar.f5214b;
        Object obj = bg.a.f2840a;
        int i10 = wgVar.f5215c;
        if (i10 == 0) {
            n5.y(objInvoke);
            int i11 = a0Var.f26120a;
            if (i11 >= 5) {
                return null;
            }
            long j = jbVar.f4057b;
            if (1 > j || j >= 2097153) {
                return null;
            }
            long j10 = b0Var.f26124a + j;
            if (j10 > 4194304) {
                return null;
            }
            a0Var.f26120a = i11 + 1;
            b0Var.f26124a = j10;
            wgVar.f5213a = jbVar;
            wgVar.f5215c = 1;
            objInvoke = eVar.invoke(jbVar, wgVar);
            if (objInvoke == obj) {
                return obj;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jbVar = wgVar.f5213a;
            n5.y(objInvoke);
        }
        hk hkVar = (hk) objInvoke;
        if (hkVar == null || hkVar.f3917a != jbVar.f4057b || !kotlin.jvm.internal.m.a(hkVar.f3938w, jbVar.f4058c) || !kotlin.jvm.internal.m.a(hkVar.f3939x, jbVar.f4059d) || !kotlin.jvm.internal.m.a(hkVar.f3937v, jbVar.f4056a) || !hkVar.f3926k.isEmpty() || (w4Var = hkVar.j) == null) {
            return null;
        }
        List list = w4Var.f5158d;
        if (!list.isEmpty()) {
            return null;
        }
        s4 s4Var = w4Var.f5157c;
        if (s4Var == null || (s4Var.f4809a.equals(w4Var.f5155a) && s4Var.f4810b.equals(w4Var.f5156b) && s4Var.f4813e.equals(list) && s4Var.f4811c.isEmpty() && s4Var.f4812d.isEmpty())) {
            return w4Var;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x030c  */
    /* JADX WARN: Code duplicated, block: B:136:0x036b  */
    /* JADX WARN: Code duplicated, block: B:75:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x032e, code lost:
    
        if (r2 == r5) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01d8, code lost:
    
        if (r2 == r5) goto L121;
     */
    /* JADX WARN: Path cross not found for [B:32:0x00c4, B:37:0x00db], limit reached: 152 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:120:0x032e -> B:122:0x0331). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.util.ArrayList r19, java.util.ArrayList r20, java.lang.String r21, cf.q7 r22, java.lang.String r23, cf.eb r24, cg.c r25) {
        /*
            Method dump skipped, instruction units count: 883
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.xg.a(java.util.ArrayList, java.util.ArrayList, java.lang.String, cf.q7, java.lang.String, cf.eb, cg.c):java.lang.Object");
    }
}
