package cf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class lh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final lh f4268a = new lh();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ih f4269b = new ih(41393, "1530f594e74c6659e71b167a7bbed5656b47162abc46ac027c05df43ece495f57f2a9be660411a4059530eed751ad2ebba306f681a199e3740f57bd2a961ee1e", "cc5c6189428b820c7bca229119d45f078d92ca5d");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ih f4270c = new ih(33464, "f82c34d46a35ba8f8497a7d54db4999f3cf3abbc1d77e23d99d6a6fb09ddbb100afb0b4d80d43df30f9e977dd8a4f6346dbf2ab3dd8c5294c1b1c142cdc385db", "c3fc37ef202b79f7e669dc0aac99850c7cd18819");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ih f4271d = new ih(288916, "533ed2eb624b503721c99e804e1f1f0cf6adad417c13eab6a0d3330aa84238766ee6fd59b4ade8fadce920ee048ecce13d96461d5de64b10596ee9767bda40e1", "7593a8409f115ade3662c5827b3f76378896ae6a");

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(kotlin.jvm.internal.a0 a0Var, kotlin.jvm.internal.b0 b0Var, kg.e eVar, jb jbVar, cg.c cVar) {
        kh khVar;
        w4 w4Var;
        if (cVar instanceof kh) {
            khVar = (kh) cVar;
            int i4 = khVar.f4170c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                khVar.f4170c = i4 - Integer.MIN_VALUE;
            } else {
                khVar = new kh(cVar);
            }
        } else {
            khVar = new kh(cVar);
        }
        Object objInvoke = khVar.f4169b;
        Object obj = bg.a.f2840a;
        int i10 = khVar.f4170c;
        if (i10 == 0) {
            n5.y(objInvoke);
            int i11 = a0Var.f26120a;
            if (i11 >= 5) {
                return null;
            }
            long j = jbVar.f4057b;
            if (1 > j || j >= 524289) {
                return null;
            }
            long j10 = b0Var.f26124a + j;
            if (j10 > 1048576) {
                return null;
            }
            a0Var.f26120a = i11 + 1;
            b0Var.f26124a = j10;
            khVar.f4168a = jbVar;
            khVar.f4170c = 1;
            objInvoke = eVar.invoke(jbVar, khVar);
            if (objInvoke == obj) {
                return obj;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jbVar = khVar.f4168a;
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

    /* JADX WARN: Code duplicated, block: B:122:0x033a  */
    /* JADX WARN: Code duplicated, block: B:139:0x0399  */
    /* JADX WARN: Code duplicated, block: B:75:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x035c, code lost:
    
        if (r2 == r5) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01d8, code lost:
    
        if (r2 == r5) goto L124;
     */
    /* JADX WARN: Path cross not found for [B:32:0x00c4, B:37:0x00db], limit reached: 156 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:123:0x035c -> B:125:0x035f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.util.ArrayList r19, java.util.ArrayList r20, java.lang.String r21, cf.q7 r22, java.lang.String r23, cf.eb r24, cg.c r25) {
        /*
            Method dump skipped, instruction units count: 929
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.lh.a(java.util.ArrayList, java.util.ArrayList, java.lang.String, cf.q7, java.lang.String, cf.eb, cg.c):java.lang.Object");
    }
}
