package com.google.android.gms.internal.ads;

import com.google.protobuf.CodedOutputStream;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ne extends fp1 {
    private static final ne zzbs;
    private long zzA;
    private long zzB;
    private long zzC;
    private long zzD;
    private long zzH;
    private long zzI;
    private long zzJ;
    private long zzL;
    private oe zzO;
    private int zza;
    private int zzaA;
    private String zzaB;
    private mp1 zzaC;
    private int zzaD;
    private mp1 zzaE;
    private ie zzaF;
    private he zzaG;
    private String zzaH;
    private long zzaI;
    private long zzaJ;
    private long zzaK;
    private long zzaL;
    private long zzaM;
    private long zzaN;
    private long zzaO;
    private String zzaP;
    private long zzaQ;
    private de zzaR;
    private ee zzaS;
    private long zzaT;
    private long zzaU;
    private int zzaV;
    private String zzaW;
    private String zzaX;
    private long zzaY;
    private long zzaZ;
    private ke zzag;
    private mp1 zzah;
    private me zzai;
    private long zzaj;
    private long zzak;
    private long zzal;
    private long zzam;
    private long zzan;
    private long zzao;
    private long zzap;
    private long zzaq;
    private String zzar;
    private long zzas;
    private int zzat;
    private int zzau;
    private int zzav;
    private int zzaw;
    private ye zzax;
    private long zzay;
    private int zzaz;
    private int zzb;
    private int zzba;
    private be zzbb;
    private boolean zzbc;
    private long zzbd;
    private String zzbe;
    private int zzbf;
    private boolean zzbg;
    private String zzbh;
    private long zzbi;
    private xe zzbj;
    private long zzbk;
    private String zzbl;
    private jp1 zzbm;
    private long zzbn;
    private int zzbo;
    private int zzbp;
    private int zzbq;
    private String zzbr;
    private int zzc;
    private int zzd;
    private long zzg;
    private long zzh;
    private long zzi;
    private long zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    private long zzv;
    private long zzw;
    private long zzx;
    private long zzy;
    private long zzz;
    private String zze = "";
    private String zzf = "";
    private String zzu = "";
    private String zzE = "";
    private String zzF = "D";
    private String zzG = "";
    private String zzK = "";
    private long zzM = -1;
    private long zzN = -1;
    private long zzP = -1;
    private long zzQ = -1;
    private long zzR = -1;
    private long zzS = -1;
    private long zzT = -1;
    private long zzU = -1;
    private String zzV = "D";
    private String zzW = "D";
    private long zzX = -1;
    private int zzY = 1000;
    private int zzZ = 1000;
    private long zzaa = -1;
    private long zzab = -1;
    private long zzac = -1;
    private long zzad = -1;
    private long zzae = -1;
    private int zzaf = 1000;

    static {
        ne neVar = new ne();
        zzbs = neVar;
        fp1.t(ne.class, neVar);
    }

    public ne() {
        eq1 eq1Var = eq1.f7700e;
        this.zzah = eq1Var;
        this.zzaj = -1L;
        this.zzak = -1L;
        this.zzal = -1L;
        this.zzam = -1L;
        this.zzan = -1L;
        this.zzao = -1L;
        this.zzap = -1L;
        this.zzaq = -1L;
        this.zzar = "D";
        this.zzas = -1L;
        this.zzay = -1L;
        this.zzaz = 1000;
        this.zzaA = 1000;
        this.zzaB = "D";
        this.zzaC = eq1Var;
        this.zzaD = 1000;
        this.zzaE = eq1Var;
        this.zzaH = "";
        this.zzaI = -1L;
        this.zzaJ = -1L;
        this.zzaK = -1L;
        this.zzaL = -1L;
        this.zzaO = -1L;
        this.zzaP = "";
        this.zzaT = -1L;
        this.zzaU = -1L;
        this.zzaW = "";
        this.zzaX = "";
        this.zzaY = -1L;
        this.zzaZ = -1L;
        this.zzbe = "";
        this.zzbf = 2;
        this.zzbh = "";
        this.zzbk = -1L;
        this.zzbl = "";
        this.zzbm = gp1.f8340e;
        this.zzbn = -1L;
        this.zzbo = 1000;
        this.zzbp = 1000;
        this.zzbr = "";
    }

    public static ne G0(byte[] bArr, yo1 yo1Var) {
        return (ne) fp1.n(zzbs, bArr, yo1Var);
    }

    public static zd H0() {
        return (zd) zzbs.p();
    }

    public static ne I0() {
        return zzbs;
    }

    public final /* synthetic */ void A(String str) {
        Objects.requireNonNull(str);
        this.zza |= 4194304;
        this.zzE = str;
    }

    public final String A0() {
        return this.zzE;
    }

    public final /* synthetic */ void B(String str) {
        Objects.requireNonNull(str);
        this.zza |= 16777216;
        this.zzG = str;
    }

    public final boolean B0() {
        return (this.zzb & 1048576) != 0;
    }

    public final /* synthetic */ void C(long j) {
        this.zza |= 33554432;
        this.zzH = j;
    }

    public final long C0() {
        return this.zzaj;
    }

    public final /* synthetic */ void D(long j) {
        this.zza |= 67108864;
        this.zzI = j;
    }

    public final long D0() {
        return this.zzan;
    }

    public final /* synthetic */ void E(long j) {
        this.zza |= 134217728;
        this.zzJ = j;
    }

    public final boolean E0() {
        return (this.zzd & 64) != 0;
    }

    public final /* synthetic */ void F(String str) {
        Objects.requireNonNull(str);
        this.zza |= 268435456;
        this.zzK = str;
    }

    public final xe F0() {
        xe xeVar = this.zzbj;
        return xeVar == null ? xe.F() : xeVar;
    }

    public final /* synthetic */ void G(long j) {
        this.zza |= 536870912;
        this.zzL = j;
    }

    public final /* synthetic */ void H(long j) {
        this.zza |= 1073741824;
        this.zzM = j;
    }

    public final /* synthetic */ void I(long j) {
        this.zza |= Integer.MIN_VALUE;
        this.zzN = j;
    }

    public final /* synthetic */ void J(long j) {
        this.zzb |= 2;
        this.zzP = j;
    }

    public final /* synthetic */ void J0(String str) {
        Objects.requireNonNull(str);
        this.zza |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void K(long j) {
        this.zzb |= 4;
        this.zzQ = j;
    }

    public final /* synthetic */ void K0(String str) {
        Objects.requireNonNull(str);
        this.zza |= 2;
        this.zzf = str;
    }

    public final /* synthetic */ void L(long j) {
        this.zzb |= 8;
        this.zzR = j;
    }

    public final /* synthetic */ void L0(long j) {
        this.zza |= 4;
        this.zzg = j;
    }

    public final /* synthetic */ void M(long j) {
        this.zzb |= 16;
        this.zzS = j;
    }

    public final /* synthetic */ void M0(long j) {
        this.zza |= 16;
        this.zzi = j;
    }

    public final /* synthetic */ void N(long j) {
        this.zzb |= 32;
        this.zzT = j;
    }

    public final /* synthetic */ void N0(long j) {
        this.zza |= 32;
        this.zzj = j;
    }

    public final /* synthetic */ void O(long j) {
        this.zzb |= 64;
        this.zzU = j;
    }

    public final /* synthetic */ void O0(long j) {
        this.zza |= 1024;
        this.zzo = j;
    }

    public final /* synthetic */ void P(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 128;
        this.zzV = str;
    }

    public final /* synthetic */ void P0(long j) {
        this.zza |= 2048;
        this.zzp = j;
    }

    public final /* synthetic */ void Q(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 256;
        this.zzW = str;
    }

    public final /* synthetic */ void Q0(long j) {
        this.zza |= 8192;
        this.zzv = j;
    }

    public final void R(int i4) {
        this.zzY = hc.l(i4);
        this.zzb |= 1024;
    }

    public final /* synthetic */ void R0(long j) {
        this.zza |= 16384;
        this.zzw = j;
    }

    public final void S(int i4) {
        this.zzZ = hc.l(i4);
        this.zzb |= 2048;
    }

    public final /* synthetic */ void S0(long j) {
        this.zza |= 32768;
        this.zzx = j;
    }

    public final /* synthetic */ void T(long j) {
        this.zzb |= CodedOutputStream.DEFAULT_BUFFER_SIZE;
        this.zzaa = j;
    }

    public final /* synthetic */ void T0(long j) {
        this.zza |= 65536;
        this.zzy = j;
    }

    public final /* synthetic */ void U(long j) {
        this.zzb |= 8192;
        this.zzab = j;
    }

    public final /* synthetic */ void U0(long j) {
        this.zza |= 524288;
        this.zzB = j;
    }

    public final /* synthetic */ void V(long j) {
        this.zzb |= 16384;
        this.zzac = j;
    }

    public final /* synthetic */ void V0(long j) {
        this.zza |= 1048576;
        this.zzC = j;
    }

    public final void W(int i4) {
        this.zzaf = hc.l(i4);
        this.zzb |= 131072;
    }

    public final /* synthetic */ void X(ke keVar) {
        this.zzag = keVar;
        this.zzb |= 262144;
    }

    public final void Y(ke keVar) {
        mp1 mp1Var = this.zzah;
        if (!((io1) mp1Var).f9117a) {
            int size = mp1Var.size();
            this.zzah = mp1Var.zzh(size + size);
        }
        this.zzah.add(keVar);
    }

    public final boolean Z() {
        return (this.zza & 524288) != 0;
    }

    public final void a0() {
        this.zzah = eq1.f7700e;
    }

    public final /* synthetic */ void b0(me meVar) {
        this.zzai = meVar;
        this.zzb |= 524288;
    }

    public final /* synthetic */ void c0(long j) {
        this.zzb |= 1048576;
        this.zzaj = j;
    }

    public final /* synthetic */ void d0(long j) {
        this.zzb |= 2097152;
        this.zzak = j;
    }

    public final /* synthetic */ void e0(long j) {
        this.zzb |= 4194304;
        this.zzal = j;
    }

    public final /* synthetic */ void f0(long j) {
        this.zzb |= 8388608;
        this.zzam = j;
    }

    public final /* synthetic */ void g0(long j) {
        this.zzb |= 16777216;
        this.zzan = j;
    }

    public final /* synthetic */ void h0(long j) {
        this.zzb |= 67108864;
        this.zzap = j;
    }

    public final /* synthetic */ void i0(long j) {
        this.zzb |= 134217728;
        this.zzaq = j;
    }

    public final /* synthetic */ void j0(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 268435456;
        this.zzar = str;
    }

    public final void k0(int i4) {
        this.zzaz = hc.l(i4);
        this.zzc |= 16;
    }

    public final void l0(int i4) {
        this.zzaA = hc.l(i4);
        this.zzc |= 32;
    }

    public final /* synthetic */ void m0(String str) {
        Objects.requireNonNull(str);
        this.zzc |= 1024;
        this.zzaH = str;
    }

    public final /* synthetic */ void n0(long j) {
        this.zzc |= 2048;
        this.zzaI = j;
    }

    public final /* synthetic */ void o0(long j) {
        this.zzc |= CodedOutputStream.DEFAULT_BUFFER_SIZE;
        this.zzaJ = j;
    }

    public final /* synthetic */ void p0(long j) {
        this.zzc |= 8192;
        this.zzaK = j;
    }

    public final /* synthetic */ void q0(long j) {
        this.zzc |= 16384;
        this.zzaL = j;
    }

    public final /* synthetic */ void r0(String str) {
        Objects.requireNonNull(str);
        this.zzc |= 262144;
        this.zzaP = str;
    }

    public final /* synthetic */ void s0(de deVar) {
        this.zzaR = deVar;
        this.zzc |= 1048576;
    }

    public final /* synthetic */ void t0(long j) {
        this.zzc |= 8388608;
        this.zzaU = j;
    }

    public final void u0(int i4) {
        this.zzaV = t.f.d(i4);
        this.zzc |= 16777216;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            qd qdVar = qd.f11998g;
            qd qdVar2 = qd.f12004n;
            return new fq1(zzbs, "\u0001r\u0000\u0004\u0001Įr\u0000\u0004\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bဂ\u0007\tဂ\b\nဂ\t\u000bဂ\n\fဂ\u000b\rဈ\f\u000eဂ\r\u000fဂ\u000e\u0010ဂ\u000f\u0011ဂ\u0010\u0012ဂ\u0011\u0013ဂ\u0012\u0014ဂ\u0013\u0015ဂ`\u0016ဂ\u0014\u0017ဂ\u0015\u0018ဈa\u0019ဂe\u001a᠌b\u001bဈ\u0016\u001cဇc\u001dဈ\u0018\u001eဈd\u001fဂ\u0019 ဂ\u001a!ဂ\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဂ\u001f&ဉ 'ဂ!(ဂ\")ဂ#*ဂ$+\u001b,ဂ%-ဂ&.ဈ'/ဈ(0᠌*1᠌+2ဉ23ဂ,4ဂ-5ဂ.6ဂ/7ဂ08᠌19ဉ3:ဂ4;ဂ5<ဂ6=ဂ7>ဂ:?ဂ;@ဂ=A᠌>B᠌?Cဈ<D᠌AEဉBFဂCGဂ8Hဂ9I᠌DJဂ)Kဈ\u0017L᠌EMဈFN\u001bO᠌GP\u001bQဉHRဈJSဂKTဂLUဂMVဂNWဂOXဂQYဈRZဉT[ဉU\\ဂV]ဂW^᠌X_᠌@`ဉIaဂPbဈYcဈZdဂ[eဂ\\f᠌]gဂShဉ^iဇ_j'kဂil᠌jm᠌kn᠌loဈmÉဉfĭဂgĮဈh", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzbd", "zzC", "zzD", "zzbe", "zzbi", "zzbf", qdVar, "zzE", "zzbg", "zzG", "zzbh", "zzH", "zzI", "zzJ", "zzK", "zzL", "zzM", "zzN", "zzO", "zzP", "zzQ", "zzR", "zzS", "zzah", ke.class, "zzT", "zzU", "zzV", "zzW", "zzY", qdVar2, "zzZ", qdVar2, "zzag", "zzaa", "zzab", "zzac", "zzad", "zzae", "zzaf", qdVar2, "zzai", "zzaj", "zzak", "zzal", "zzam", "zzap", "zzaq", "zzas", "zzat", qd.f12003m, "zzau", qd.f12005o, "zzar", "zzaw", qd.f11997f, "zzax", "zzay", "zzan", "zzao", "zzaz", qdVar2, "zzX", "zzF", "zzaA", qdVar2, "zzaB", "zzaC", ge.class, "zzaD", qdVar2, "zzaE", ae.class, "zzaF", "zzaH", "zzaI", "zzaJ", "zzaK", "zzaL", "zzaM", "zzaO", "zzaP", "zzaR", "zzaS", "zzaT", "zzaU", "zzaV", qd.f12001k, "zzav", qd.f11999h, "zzaG", "zzaN", "zzaW", "zzaX", "zzaY", "zzaZ", "zzba", qd.f12002l, "zzaQ", "zzbb", "zzbc", "zzbm", "zzbn", "zzbo", qdVar2, "zzbp", qdVar2, "zzbq", qd.j, "zzbr", "zzbj", "zzbk", "zzbl"});
        }
        if (iD == 3) {
            return new ne();
        }
        if (iD != 4) {
            return null;
        }
        return new zd(zzbs);
    }

    public final /* synthetic */ void v0(long j) {
        this.zzd |= 32;
        this.zzbi = j;
    }

    public final /* synthetic */ void w0(xe xeVar) {
        Objects.requireNonNull(xeVar);
        this.zzbj = xeVar;
        this.zzd |= 64;
    }

    public final void x0(int i4) {
        this.zzbo = hc.l(i4);
        this.zzd |= 1024;
    }

    public final long y0() {
        return this.zzB;
    }

    public final /* synthetic */ void z(long j) {
        this.zza |= 2097152;
        this.zzD = j;
    }

    public final boolean z0() {
        return (this.zza & 4194304) != 0;
    }
}
