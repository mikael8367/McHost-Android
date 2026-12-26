package lf;

import android.content.Context;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class q2 extends cg.i implements kg.e {
    public final /* synthetic */ String C;
    public final /* synthetic */ boolean D;
    public final /* synthetic */ gf.z E;
    public final /* synthetic */ l0.x0 F;
    public final /* synthetic */ l0.t0 G;
    public final /* synthetic */ l0.t0 H;
    public final /* synthetic */ l0.t0 I;
    public final /* synthetic */ l0.t0 J;
    public final /* synthetic */ l0.t0 K;
    public final /* synthetic */ l0.t0 L;
    public final /* synthetic */ l0.t0 M;
    public final /* synthetic */ l0.t0 N;
    public final /* synthetic */ l0.t0 O;
    public final /* synthetic */ l0.t0 P;
    public final /* synthetic */ l0.t0 Q;
    public final /* synthetic */ l0.t0 R;
    public final /* synthetic */ l0.h2 S;
    public final /* synthetic */ l0.t0 T;
    public final /* synthetic */ l0.t0 U;
    public final /* synthetic */ l0.t0 V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f27441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f27443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f27444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Uri f27445e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f27446f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(boolean z2, Context context, Uri uri, int i4, String str, boolean z8, gf.z zVar, l0.x0 x0Var, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4, l0.t0 t0Var5, l0.t0 t0Var6, l0.t0 t0Var7, l0.t0 t0Var8, l0.t0 t0Var9, l0.t0 t0Var10, l0.t0 t0Var11, l0.t0 t0Var12, l0.h2 h2Var, l0.t0 t0Var13, l0.t0 t0Var14, l0.t0 t0Var15, ag.c cVar) {
        super(2, cVar);
        this.f27443c = z2;
        this.f27444d = context;
        this.f27445e = uri;
        this.f27446f = i4;
        this.C = str;
        this.D = z8;
        this.E = zVar;
        this.F = x0Var;
        this.G = t0Var;
        this.H = t0Var2;
        this.I = t0Var3;
        this.J = t0Var4;
        this.K = t0Var5;
        this.L = t0Var6;
        this.M = t0Var7;
        this.N = t0Var8;
        this.O = t0Var9;
        this.P = t0Var10;
        this.Q = t0Var11;
        this.R = t0Var12;
        this.S = h2Var;
        this.T = t0Var13;
        this.U = t0Var14;
        this.V = t0Var15;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new q2(this.f27443c, this.f27444d, this.f27445e, this.f27446f, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, this.P, this.Q, this.R, this.S, this.T, this.U, this.V, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((q2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0348 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:31:0x0074  */
    /* JADX WARN: Code duplicated, block: B:35:0x0084 A[Catch: all -> 0x0026, Exception -> 0x0029, Merged into TryCatch #0 {all -> 0x0026, Exception -> 0x0029, all -> 0x031f, blocks: (B:9:0x0021, B:90:0x023b, B:92:0x0274, B:95:0x0279, B:97:0x0294, B:99:0x02b3, B:98:0x02a4, B:103:0x02c2, B:105:0x02ce, B:107:0x0311, B:114:0x0324, B:118:0x032a, B:113:0x0320, B:122:0x0330, B:17:0x0034, B:71:0x01a1, B:76:0x01bb, B:78:0x01c1, B:81:0x01c8, B:83:0x01ec, B:85:0x0202, B:84:0x01fe, B:86:0x0212, B:20:0x003d, B:45:0x00c1, B:48:0x00fc, B:21:0x0042, B:29:0x0066, B:35:0x0084, B:37:0x0088, B:39:0x008c, B:41:0x0090, B:49:0x0125, B:51:0x0130, B:53:0x0134, B:57:0x013b, B:59:0x0148, B:67:0x0158, B:66:0x0156, B:24:0x0049, B:26:0x004d, B:68:0x0188, B:110:0x031a), top: B:131:0x0013 }, TRY_ENTER] */
    /* JADX WARN: Code duplicated, block: B:51:0x0130 A[Catch: all -> 0x0026, Exception -> 0x0029, Merged into TryCatch #0 {all -> 0x0026, Exception -> 0x0029, all -> 0x031f, blocks: (B:9:0x0021, B:90:0x023b, B:92:0x0274, B:95:0x0279, B:97:0x0294, B:99:0x02b3, B:98:0x02a4, B:103:0x02c2, B:105:0x02ce, B:107:0x0311, B:114:0x0324, B:118:0x032a, B:113:0x0320, B:122:0x0330, B:17:0x0034, B:71:0x01a1, B:76:0x01bb, B:78:0x01c1, B:81:0x01c8, B:83:0x01ec, B:85:0x0202, B:84:0x01fe, B:86:0x0212, B:20:0x003d, B:45:0x00c1, B:48:0x00fc, B:21:0x0042, B:29:0x0066, B:35:0x0084, B:37:0x0088, B:39:0x008c, B:41:0x0090, B:49:0x0125, B:51:0x0130, B:53:0x0134, B:57:0x013b, B:59:0x0148, B:67:0x0158, B:66:0x0156, B:24:0x0049, B:26:0x004d, B:68:0x0188, B:110:0x031a), top: B:131:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0133  */
    /* JADX WARN: Code duplicated, block: B:55:0x0138  */
    /* JADX WARN: Code duplicated, block: B:56:0x013a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0148 A[Catch: all -> 0x0026, Exception -> 0x0029, Merged into TryCatch #0 {all -> 0x0026, Exception -> 0x0029, all -> 0x031f, blocks: (B:9:0x0021, B:90:0x023b, B:92:0x0274, B:95:0x0279, B:97:0x0294, B:99:0x02b3, B:98:0x02a4, B:103:0x02c2, B:105:0x02ce, B:107:0x0311, B:114:0x0324, B:118:0x032a, B:113:0x0320, B:122:0x0330, B:17:0x0034, B:71:0x01a1, B:76:0x01bb, B:78:0x01c1, B:81:0x01c8, B:83:0x01ec, B:85:0x0202, B:84:0x01fe, B:86:0x0212, B:20:0x003d, B:45:0x00c1, B:48:0x00fc, B:21:0x0042, B:29:0x0066, B:35:0x0084, B:37:0x0088, B:39:0x008c, B:41:0x0090, B:49:0x0125, B:51:0x0130, B:53:0x0134, B:57:0x013b, B:59:0x0148, B:67:0x0158, B:66:0x0156, B:24:0x0049, B:26:0x004d, B:68:0x0188, B:110:0x031a), top: B:131:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x014b  */
    /* JADX WARN: Code duplicated, block: B:62:0x014e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0150  */
    /* JADX WARN: Code duplicated, block: B:65:0x0153  */
    /* JADX WARN: Code duplicated, block: B:66:0x0156 A[Catch: all -> 0x0026, Exception -> 0x0029, Merged into TryCatch #0 {all -> 0x0026, Exception -> 0x0029, all -> 0x031f, blocks: (B:9:0x0021, B:90:0x023b, B:92:0x0274, B:95:0x0279, B:97:0x0294, B:99:0x02b3, B:98:0x02a4, B:103:0x02c2, B:105:0x02ce, B:107:0x0311, B:114:0x0324, B:118:0x032a, B:113:0x0320, B:122:0x0330, B:17:0x0034, B:71:0x01a1, B:76:0x01bb, B:78:0x01c1, B:81:0x01c8, B:83:0x01ec, B:85:0x0202, B:84:0x01fe, B:86:0x0212, B:20:0x003d, B:45:0x00c1, B:48:0x00fc, B:21:0x0042, B:29:0x0066, B:35:0x0084, B:37:0x0088, B:39:0x008c, B:41:0x0090, B:49:0x0125, B:51:0x0130, B:53:0x0134, B:57:0x013b, B:59:0x0148, B:67:0x0158, B:66:0x0156, B:24:0x0049, B:26:0x004d, B:68:0x0188, B:110:0x031a), top: B:131:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01af  */
    /* JADX WARN: Code duplicated, block: B:76:0x01bb A[Catch: all -> 0x0026, Exception -> 0x0029, Merged into TryCatch #0 {all -> 0x0026, Exception -> 0x0029, all -> 0x031f, blocks: (B:9:0x0021, B:90:0x023b, B:92:0x0274, B:95:0x0279, B:97:0x0294, B:99:0x02b3, B:98:0x02a4, B:103:0x02c2, B:105:0x02ce, B:107:0x0311, B:114:0x0324, B:118:0x032a, B:113:0x0320, B:122:0x0330, B:17:0x0034, B:71:0x01a1, B:76:0x01bb, B:78:0x01c1, B:81:0x01c8, B:83:0x01ec, B:85:0x0202, B:84:0x01fe, B:86:0x0212, B:20:0x003d, B:45:0x00c1, B:48:0x00fc, B:21:0x0042, B:29:0x0066, B:35:0x0084, B:37:0x0088, B:39:0x008c, B:41:0x0090, B:49:0x0125, B:51:0x0130, B:53:0x0134, B:57:0x013b, B:59:0x0148, B:67:0x0158, B:66:0x0156, B:24:0x0049, B:26:0x004d, B:68:0x0188, B:110:0x031a), top: B:131:0x0013 }, TRY_ENTER] */
    /* JADX WARN: Code duplicated, block: B:89:0x0239  */
    /* JADX WARN: Code duplicated, block: B:97:0x0294 A[Catch: all -> 0x0026, Exception -> 0x0029, Merged into TryCatch #0 {all -> 0x0026, Exception -> 0x0029, all -> 0x031f, blocks: (B:9:0x0021, B:90:0x023b, B:92:0x0274, B:95:0x0279, B:97:0x0294, B:99:0x02b3, B:98:0x02a4, B:103:0x02c2, B:105:0x02ce, B:107:0x0311, B:114:0x0324, B:118:0x032a, B:113:0x0320, B:122:0x0330, B:17:0x0034, B:71:0x01a1, B:76:0x01bb, B:78:0x01c1, B:81:0x01c8, B:83:0x01ec, B:85:0x0202, B:84:0x01fe, B:86:0x0212, B:20:0x003d, B:45:0x00c1, B:48:0x00fc, B:21:0x0042, B:29:0x0066, B:35:0x0084, B:37:0x0088, B:39:0x008c, B:41:0x0090, B:49:0x0125, B:51:0x0130, B:53:0x0134, B:57:0x013b, B:59:0x0148, B:67:0x0158, B:66:0x0156, B:24:0x0049, B:26:0x004d, B:68:0x0188, B:110:0x031a), top: B:131:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x02a4 A[Catch: all -> 0x0026, Exception -> 0x0029, Merged into TryCatch #0 {all -> 0x0026, Exception -> 0x0029, all -> 0x031f, blocks: (B:9:0x0021, B:90:0x023b, B:92:0x0274, B:95:0x0279, B:97:0x0294, B:99:0x02b3, B:98:0x02a4, B:103:0x02c2, B:105:0x02ce, B:107:0x0311, B:114:0x0324, B:118:0x032a, B:113:0x0320, B:122:0x0330, B:17:0x0034, B:71:0x01a1, B:76:0x01bb, B:78:0x01c1, B:81:0x01c8, B:83:0x01ec, B:85:0x0202, B:84:0x01fe, B:86:0x0212, B:20:0x003d, B:45:0x00c1, B:48:0x00fc, B:21:0x0042, B:29:0x0066, B:35:0x0084, B:37:0x0088, B:39:0x008c, B:41:0x0090, B:49:0x0125, B:51:0x0130, B:53:0x0134, B:57:0x013b, B:59:0x0148, B:67:0x0158, B:66:0x0156, B:24:0x0049, B:26:0x004d, B:68:0x0188, B:110:0x031a), top: B:131:0x0013 }] */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x02be, code lost:
    
        if (r13.F.h() == r13.f27446f) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r13.F.h() == r13.f27446f) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007e, code lost:
    
        lf.u2.u(r13.V, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0083, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01b7, code lost:
    
        if (r13.F.h() == r13.f27446f) goto L33;
     */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 864
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lf.q2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
