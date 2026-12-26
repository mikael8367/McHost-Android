package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h02 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f8476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final tk0 f8477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ju0 f8478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m02 f8479d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dc0 f8480e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f8482g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f8484i;
    public cm1 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public l3 f8485k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f8486l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ m02 f8487m;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final cf.e4 f8481f = new cf.e4();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f8483h = true;

    public h02(m02 m02Var, Uri uri, yj1 yj1Var, ju0 ju0Var, m02 m02Var2, dc0 dc0Var) {
        this.f8487m = m02Var;
        this.f8476a = uri;
        this.f8477b = new tk0(yj1Var);
        this.f8478c = ju0Var;
        this.f8479d = m02Var2;
        this.f8480e = dc0Var;
        nz1.f11065a.getAndIncrement();
        this.j = b(0L, null);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0241 */
    /* JADX WARN: Code duplicated, block: B:105:0x021d A[Catch: all -> 0x024f, TryCatch #7 {all -> 0x024f, blocks: (B:92:0x0203, B:94:0x0207, B:95:0x0209, B:102:0x0214, B:103:0x0215, B:105:0x021d, B:107:0x0223, B:127:0x024e, B:131:0x0252, B:132:0x0253, B:133:0x0258), top: B:172:0x0203, inners: #9 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x0223 A[Catch: all -> 0x024f, TRY_LEAVE, TryCatch #7 {all -> 0x024f, blocks: (B:92:0x0203, B:94:0x0207, B:95:0x0209, B:102:0x0214, B:103:0x0215, B:105:0x021d, B:107:0x0223, B:127:0x024e, B:131:0x0252, B:132:0x0253, B:133:0x0258), top: B:172:0x0203, inners: #9 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x0234 A[Catch: all -> 0x0241, TRY_LEAVE, TryCatch #0 {, blocks: (B:110:0x022d, B:112:0x0234, B:114:0x0237, B:115:0x0238, B:121:0x0245, B:113:0x0235), top: B:158:0x022d, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x0261  */
    /* JADX WARN: Code duplicated, block: B:139:0x0263  */
    /* JADX WARN: Code duplicated, block: B:141:0x026b  */
    /* JADX WARN: Code duplicated, block: B:146:0x027c  */
    /* JADX WARN: Code duplicated, block: B:148:0x0286  */
    /* JADX WARN: Code duplicated, block: B:162:0x0235 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x0203 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x020a A[EXC_TOP_SPLITTER, LOOP:2: B:173:0x020a->B:198:?, LOOP_START, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x0207 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x0151 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:0x024e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x024e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x0259 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x0246 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x00e3 A[Catch: all -> 0x00c7, TryCatch #4 {all -> 0x00c7, blocks: (B:29:0x0095, B:30:0x009b, B:40:0x00d9, B:42:0x00e3, B:44:0x00ef, B:46:0x00f9, B:48:0x0105, B:50:0x010f, B:52:0x011b, B:54:0x0125, B:56:0x0137, B:58:0x0141, B:59:0x0147, B:67:0x0180, B:69:0x018a, B:71:0x0194, B:73:0x0199, B:77:0x01a4, B:79:0x01c7, B:81:0x01de, B:84:0x01e5, B:86:0x01e9, B:87:0x01ee, B:89:0x01f2, B:62:0x0151, B:65:0x0171, B:34:0x00a7, B:39:0x00cb), top: B:166:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f9 A[Catch: all -> 0x00c7, TryCatch #4 {all -> 0x00c7, blocks: (B:29:0x0095, B:30:0x009b, B:40:0x00d9, B:42:0x00e3, B:44:0x00ef, B:46:0x00f9, B:48:0x0105, B:50:0x010f, B:52:0x011b, B:54:0x0125, B:56:0x0137, B:58:0x0141, B:59:0x0147, B:67:0x0180, B:69:0x018a, B:71:0x0194, B:73:0x0199, B:77:0x01a4, B:79:0x01c7, B:81:0x01de, B:84:0x01e5, B:86:0x01e9, B:87:0x01ee, B:89:0x01f2, B:62:0x0151, B:65:0x0171, B:34:0x00a7, B:39:0x00cb), top: B:166:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0103  */
    /* JADX WARN: Code duplicated, block: B:50:0x010f A[Catch: all -> 0x00c7, TryCatch #4 {all -> 0x00c7, blocks: (B:29:0x0095, B:30:0x009b, B:40:0x00d9, B:42:0x00e3, B:44:0x00ef, B:46:0x00f9, B:48:0x0105, B:50:0x010f, B:52:0x011b, B:54:0x0125, B:56:0x0137, B:58:0x0141, B:59:0x0147, B:67:0x0180, B:69:0x018a, B:71:0x0194, B:73:0x0199, B:77:0x01a4, B:79:0x01c7, B:81:0x01de, B:84:0x01e5, B:86:0x01e9, B:87:0x01ee, B:89:0x01f2, B:62:0x0151, B:65:0x0171, B:34:0x00a7, B:39:0x00cb), top: B:166:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0119  */
    /* JADX WARN: Code duplicated, block: B:54:0x0125 A[Catch: all -> 0x00c7, TryCatch #4 {all -> 0x00c7, blocks: (B:29:0x0095, B:30:0x009b, B:40:0x00d9, B:42:0x00e3, B:44:0x00ef, B:46:0x00f9, B:48:0x0105, B:50:0x010f, B:52:0x011b, B:54:0x0125, B:56:0x0137, B:58:0x0141, B:59:0x0147, B:67:0x0180, B:69:0x018a, B:71:0x0194, B:73:0x0199, B:77:0x01a4, B:79:0x01c7, B:81:0x01de, B:84:0x01e5, B:86:0x01e9, B:87:0x01ee, B:89:0x01f2, B:62:0x0151, B:65:0x0171, B:34:0x00a7, B:39:0x00cb), top: B:166:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0135  */
    /* JADX WARN: Code duplicated, block: B:58:0x0141 A[Catch: all -> 0x00c7, TRY_LEAVE, TryCatch #4 {all -> 0x00c7, blocks: (B:29:0x0095, B:30:0x009b, B:40:0x00d9, B:42:0x00e3, B:44:0x00ef, B:46:0x00f9, B:48:0x0105, B:50:0x010f, B:52:0x011b, B:54:0x0125, B:56:0x0137, B:58:0x0141, B:59:0x0147, B:67:0x0180, B:69:0x018a, B:71:0x0194, B:73:0x0199, B:77:0x01a4, B:79:0x01c7, B:81:0x01de, B:84:0x01e5, B:86:0x01e9, B:87:0x01ee, B:89:0x01f2, B:62:0x0151, B:65:0x0171, B:34:0x00a7, B:39:0x00cb), top: B:166:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x014d  */
    /* JADX WARN: Code duplicated, block: B:63:0x016d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0180 A[Catch: all -> 0x00c7, TryCatch #4 {all -> 0x00c7, blocks: (B:29:0x0095, B:30:0x009b, B:40:0x00d9, B:42:0x00e3, B:44:0x00ef, B:46:0x00f9, B:48:0x0105, B:50:0x010f, B:52:0x011b, B:54:0x0125, B:56:0x0137, B:58:0x0141, B:59:0x0147, B:67:0x0180, B:69:0x018a, B:71:0x0194, B:73:0x0199, B:77:0x01a4, B:79:0x01c7, B:81:0x01de, B:84:0x01e5, B:86:0x01e9, B:87:0x01ee, B:89:0x01f2, B:62:0x0151, B:65:0x0171, B:34:0x00a7, B:39:0x00cb), top: B:166:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0188  */
    /* JADX WARN: Code duplicated, block: B:78:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:89:0x01f2 A[Catch: all -> 0x00c7, TRY_LEAVE, TryCatch #4 {all -> 0x00c7, blocks: (B:29:0x0095, B:30:0x009b, B:40:0x00d9, B:42:0x00e3, B:44:0x00ef, B:46:0x00f9, B:48:0x0105, B:50:0x010f, B:52:0x011b, B:54:0x0125, B:56:0x0137, B:58:0x0141, B:59:0x0147, B:67:0x0180, B:69:0x018a, B:71:0x0194, B:73:0x0199, B:77:0x01a4, B:79:0x01c7, B:81:0x01de, B:84:0x01e5, B:86:0x01e9, B:87:0x01ee, B:89:0x01f2, B:62:0x0151, B:65:0x0171, B:34:0x00a7, B:39:0x00cb), top: B:166:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x020e A[Catch: all -> 0x0212, TRY_LEAVE, TryCatch #8 {all -> 0x0212, blocks: (B:96:0x020a, B:98:0x020e), top: B:173:0x020a }] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 661
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.h02.a():void");
    }

    public final cm1 b(long j, String str) {
        Map mapP = m02.f10413e0;
        if (str != null && !str.startsWith("W/")) {
            ob obVar = new ob(4);
            obVar.k(mapP.entrySet());
            obVar.f("If-Range", str);
            mapP = obVar.p(false);
        }
        Map map = Collections.EMPTY_MAP;
        Uri uri = this.f8476a;
        iz.Q(uri, "The uri must be set.");
        return new cm1(uri, mapP, j, -1L, 6);
    }
}
