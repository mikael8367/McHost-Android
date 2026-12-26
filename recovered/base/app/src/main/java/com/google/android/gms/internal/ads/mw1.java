package com.google.android.gms.internal.ads;

import android.util.Base64;
import java.util.HashMap;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class mw1 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Random f10703h = new Random();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public pw1 f10707d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f10709f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zg f10704a = new zg();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final og f10705b = new og();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f10706c = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public oh f10708e = oh.f11325a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f10710g = -1;

    public final synchronized String a(oh ohVar, vz1 vz1Var) {
        return e(ohVar.o(vz1Var.f14018a, this.f10705b).f11311c, vz1Var).f10366a;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0034 A[Catch: all -> 0x0056, TryCatch #0 {all -> 0x0056, blocks: (B:4:0x0007, B:6:0x000b, B:9:0x0015, B:11:0x0019, B:13:0x0021, B:15:0x002d, B:18:0x0034, B:21:0x003d, B:23:0x0049, B:25:0x004f, B:30:0x0059, B:32:0x0063, B:35:0x006a, B:37:0x0070, B:39:0x0083, B:40:0x0097, B:42:0x009b, B:43:0x009d, B:45:0x00a7, B:47:0x00ab, B:49:0x00b8, B:52:0x00bf, B:58:0x00dc), top: B:61:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x003d A[Catch: all -> 0x0056, TryCatch #0 {all -> 0x0056, blocks: (B:4:0x0007, B:6:0x000b, B:9:0x0015, B:11:0x0019, B:13:0x0021, B:15:0x002d, B:18:0x0034, B:21:0x003d, B:23:0x0049, B:25:0x004f, B:30:0x0059, B:32:0x0063, B:35:0x006a, B:37:0x0070, B:39:0x0083, B:40:0x0097, B:42:0x009b, B:43:0x009d, B:45:0x00a7, B:47:0x00ab, B:49:0x00b8, B:52:0x00bf, B:58:0x00dc), top: B:61:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0059 A[Catch: all -> 0x0056, TryCatch #0 {all -> 0x0056, blocks: (B:4:0x0007, B:6:0x000b, B:9:0x0015, B:11:0x0019, B:13:0x0021, B:15:0x002d, B:18:0x0034, B:21:0x003d, B:23:0x0049, B:25:0x004f, B:30:0x0059, B:32:0x0063, B:35:0x006a, B:37:0x0070, B:39:0x0083, B:40:0x0097, B:42:0x009b, B:43:0x009d, B:45:0x00a7, B:47:0x00ab, B:49:0x00b8, B:52:0x00bf, B:58:0x00dc), top: B:61:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0063 A[Catch: all -> 0x0056, TryCatch #0 {all -> 0x0056, blocks: (B:4:0x0007, B:6:0x000b, B:9:0x0015, B:11:0x0019, B:13:0x0021, B:15:0x002d, B:18:0x0034, B:21:0x003d, B:23:0x0049, B:25:0x004f, B:30:0x0059, B:32:0x0063, B:35:0x006a, B:37:0x0070, B:39:0x0083, B:40:0x0097, B:42:0x009b, B:43:0x009d, B:45:0x00a7, B:47:0x00ab, B:49:0x00b8, B:52:0x00bf, B:58:0x00dc), top: B:61:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x006a A[Catch: all -> 0x0056, TryCatch #0 {all -> 0x0056, blocks: (B:4:0x0007, B:6:0x000b, B:9:0x0015, B:11:0x0019, B:13:0x0021, B:15:0x002d, B:18:0x0034, B:21:0x003d, B:23:0x0049, B:25:0x004f, B:30:0x0059, B:32:0x0063, B:35:0x006a, B:37:0x0070, B:39:0x0083, B:40:0x0097, B:42:0x009b, B:43:0x009d, B:45:0x00a7, B:47:0x00ab, B:49:0x00b8, B:52:0x00bf, B:58:0x00dc), top: B:61:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0083 A[Catch: all -> 0x0056, TryCatch #0 {all -> 0x0056, blocks: (B:4:0x0007, B:6:0x000b, B:9:0x0015, B:11:0x0019, B:13:0x0021, B:15:0x002d, B:18:0x0034, B:21:0x003d, B:23:0x0049, B:25:0x004f, B:30:0x0059, B:32:0x0063, B:35:0x006a, B:37:0x0070, B:39:0x0083, B:40:0x0097, B:42:0x009b, B:43:0x009d, B:45:0x00a7, B:47:0x00ab, B:49:0x00b8, B:52:0x00bf, B:58:0x00dc), top: B:61:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x009b A[Catch: all -> 0x0056, TryCatch #0 {all -> 0x0056, blocks: (B:4:0x0007, B:6:0x000b, B:9:0x0015, B:11:0x0019, B:13:0x0021, B:15:0x002d, B:18:0x0034, B:21:0x003d, B:23:0x0049, B:25:0x004f, B:30:0x0059, B:32:0x0063, B:35:0x006a, B:37:0x0070, B:39:0x0083, B:40:0x0097, B:42:0x009b, B:43:0x009d, B:45:0x00a7, B:47:0x00ab, B:49:0x00b8, B:52:0x00bf, B:58:0x00dc), top: B:61:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00a7 A[Catch: all -> 0x0056, TryCatch #0 {all -> 0x0056, blocks: (B:4:0x0007, B:6:0x000b, B:9:0x0015, B:11:0x0019, B:13:0x0021, B:15:0x002d, B:18:0x0034, B:21:0x003d, B:23:0x0049, B:25:0x004f, B:30:0x0059, B:32:0x0063, B:35:0x006a, B:37:0x0070, B:39:0x0083, B:40:0x0097, B:42:0x009b, B:43:0x009d, B:45:0x00a7, B:47:0x00ab, B:49:0x00b8, B:52:0x00bf, B:58:0x00dc), top: B:61:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00b8 A[Catch: all -> 0x0056, TryCatch #0 {all -> 0x0056, blocks: (B:4:0x0007, B:6:0x000b, B:9:0x0015, B:11:0x0019, B:13:0x0021, B:15:0x002d, B:18:0x0034, B:21:0x003d, B:23:0x0049, B:25:0x004f, B:30:0x0059, B:32:0x0063, B:35:0x006a, B:37:0x0070, B:39:0x0083, B:40:0x0097, B:42:0x009b, B:43:0x009d, B:45:0x00a7, B:47:0x00ab, B:49:0x00b8, B:52:0x00bf, B:58:0x00dc), top: B:61:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00bf A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #0 {all -> 0x0056, blocks: (B:4:0x0007, B:6:0x000b, B:9:0x0015, B:11:0x0019, B:13:0x0021, B:15:0x002d, B:18:0x0034, B:21:0x003d, B:23:0x0049, B:25:0x004f, B:30:0x0059, B:32:0x0063, B:35:0x006a, B:37:0x0070, B:39:0x0083, B:40:0x0097, B:42:0x009b, B:43:0x009d, B:45:0x00a7, B:47:0x00ab, B:49:0x00b8, B:52:0x00bf, B:58:0x00dc), top: B:61:0x0007 }] */
    public final synchronized void b(fw1 fw1Var) {
        int i4;
        lw1 lw1VarE;
        pw1 pw1Var;
        String str;
        vz1 vz1Var;
        Object obj;
        int i10;
        lw1 lw1VarE2;
        lw1 lw1Var;
        long j;
        long jT = zr0.t(0L);
        synchronized (this) {
            try {
                if (this.f10707d == null) {
                    throw null;
                }
                oh ohVar = fw1Var.f8106b;
                if (!ohVar.g()) {
                    vz1 vz1Var2 = fw1Var.f8108d;
                    if (vz1Var2 != null) {
                        long j10 = vz1Var2.f14021d;
                        if (j10 == -1) {
                            lw1Var = (lw1) this.f10706c.get(this.f10709f);
                            if (lw1Var != null || lw1Var.f10368c != -1 || lw1Var.f10367b == fw1Var.f8107c) {
                                i4 = fw1Var.f8107c;
                                lw1VarE = e(i4, vz1Var2);
                                if (this.f10709f == null) {
                                    this.f10709f = lw1VarE.f10366a;
                                }
                                if (vz1Var2 != null && vz1Var2.b()) {
                                    obj = vz1Var2.f14018a;
                                    long j11 = vz1Var2.f14021d;
                                    i10 = vz1Var2.f14019b;
                                    lw1VarE2 = e(i4, new vz1(obj, i10, j11));
                                    if (!lw1VarE2.f10370e) {
                                        lw1VarE2.f10370e = true;
                                        og ogVar = this.f10705b;
                                        ohVar.o(obj, ogVar);
                                        ogVar.f11314f.a(i10).getClass();
                                        Math.max(0L, jT + jT);
                                    }
                                }
                                if (!lw1VarE.f10370e) {
                                    lw1VarE.f10370e = true;
                                }
                                if (lw1VarE.f10366a.equals(this.f10709f) && !lw1VarE.f10371f) {
                                    lw1VarE.f10371f = true;
                                    pw1Var = this.f10707d;
                                    str = lw1VarE.f10366a;
                                    pw1Var.getClass();
                                    vz1Var = fw1Var.f8108d;
                                    if (vz1Var != null || !vz1Var.b()) {
                                        pw1Var.i();
                                        pw1Var.F = str;
                                        pw1Var.G = ow1.o().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.0");
                                        pw1Var.g(fw1Var.f8106b, vz1Var);
                                    }
                                }
                            }
                        } else {
                            lw1 lw1Var2 = (lw1) this.f10706c.get(this.f10709f);
                            if (lw1Var2 != null) {
                                j = lw1Var2.f10368c;
                                if (j == -1) {
                                    j = this.f10710g + 1;
                                }
                            } else {
                                j = this.f10710g + 1;
                            }
                            if (j10 >= j) {
                                lw1Var = (lw1) this.f10706c.get(this.f10709f);
                                if (lw1Var != null) {
                                    i4 = fw1Var.f8107c;
                                    lw1VarE = e(i4, vz1Var2);
                                    if (this.f10709f == null) {
                                        this.f10709f = lw1VarE.f10366a;
                                    }
                                    if (vz1Var2 != null) {
                                        obj = vz1Var2.f14018a;
                                        long j12 = vz1Var2.f14021d;
                                        i10 = vz1Var2.f14019b;
                                        lw1VarE2 = e(i4, new vz1(obj, i10, j12));
                                        if (!lw1VarE2.f10370e) {
                                            lw1VarE2.f10370e = true;
                                            og ogVar2 = this.f10705b;
                                            ohVar.o(obj, ogVar2);
                                            ogVar2.f11314f.a(i10).getClass();
                                            Math.max(0L, jT + jT);
                                        }
                                    }
                                    if (!lw1VarE.f10370e) {
                                        lw1VarE.f10370e = true;
                                    }
                                    if (lw1VarE.f10366a.equals(this.f10709f)) {
                                        lw1VarE.f10371f = true;
                                        pw1Var = this.f10707d;
                                        str = lw1VarE.f10366a;
                                        pw1Var.getClass();
                                        vz1Var = fw1Var.f8108d;
                                        if (vz1Var != null) {
                                            pw1Var.i();
                                            pw1Var.F = str;
                                            pw1Var.G = ow1.o().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.0");
                                            pw1Var.g(fw1Var.f8106b, vz1Var);
                                        } else {
                                            pw1Var.i();
                                            pw1Var.F = str;
                                            pw1Var.G = ow1.o().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.0");
                                            pw1Var.g(fw1Var.f8106b, vz1Var);
                                        }
                                    }
                                } else {
                                    i4 = fw1Var.f8107c;
                                    lw1VarE = e(i4, vz1Var2);
                                    if (this.f10709f == null) {
                                        this.f10709f = lw1VarE.f10366a;
                                    }
                                    if (vz1Var2 != null) {
                                        obj = vz1Var2.f14018a;
                                        long j13 = vz1Var2.f14021d;
                                        i10 = vz1Var2.f14019b;
                                        lw1VarE2 = e(i4, new vz1(obj, i10, j13));
                                        if (!lw1VarE2.f10370e) {
                                            lw1VarE2.f10370e = true;
                                            og ogVar3 = this.f10705b;
                                            ohVar.o(obj, ogVar3);
                                            ogVar3.f11314f.a(i10).getClass();
                                            Math.max(0L, jT + jT);
                                        }
                                    }
                                    if (!lw1VarE.f10370e) {
                                        lw1VarE.f10370e = true;
                                    }
                                    if (lw1VarE.f10366a.equals(this.f10709f)) {
                                        lw1VarE.f10371f = true;
                                        pw1Var = this.f10707d;
                                        str = lw1VarE.f10366a;
                                        pw1Var.getClass();
                                        vz1Var = fw1Var.f8108d;
                                        if (vz1Var != null) {
                                            pw1Var.i();
                                            pw1Var.F = str;
                                            pw1Var.G = ow1.o().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.0");
                                            pw1Var.g(fw1Var.f8106b, vz1Var);
                                        } else {
                                            pw1Var.i();
                                            pw1Var.F = str;
                                            pw1Var.G = ow1.o().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.0");
                                            pw1Var.g(fw1Var.f8106b, vz1Var);
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        i4 = fw1Var.f8107c;
                        lw1VarE = e(i4, vz1Var2);
                        if (this.f10709f == null) {
                            this.f10709f = lw1VarE.f10366a;
                        }
                        if (vz1Var2 != null) {
                            obj = vz1Var2.f14018a;
                            long j14 = vz1Var2.f14021d;
                            i10 = vz1Var2.f14019b;
                            lw1VarE2 = e(i4, new vz1(obj, i10, j14));
                            if (!lw1VarE2.f10370e) {
                                lw1VarE2.f10370e = true;
                                og ogVar4 = this.f10705b;
                                ohVar.o(obj, ogVar4);
                                ogVar4.f11314f.a(i10).getClass();
                                Math.max(0L, jT + jT);
                            }
                        }
                        if (!lw1VarE.f10370e) {
                            lw1VarE.f10370e = true;
                        }
                        if (lw1VarE.f10366a.equals(this.f10709f)) {
                            lw1VarE.f10371f = true;
                            pw1Var = this.f10707d;
                            str = lw1VarE.f10366a;
                            pw1Var.getClass();
                            vz1Var = fw1Var.f8108d;
                            if (vz1Var != null) {
                                pw1Var.i();
                                pw1Var.F = str;
                                pw1Var.G = ow1.o().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.0");
                                pw1Var.g(fw1Var.f8106b, vz1Var);
                            } else {
                                pw1Var.i();
                                pw1Var.F = str;
                                pw1Var.G = ow1.o().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.0");
                                pw1Var.g(fw1Var.f8106b, vz1Var);
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c(fw1 fw1Var) {
        vz1 vz1Var;
        boolean zG = fw1Var.f8106b.g();
        HashMap map = this.f10706c;
        if (zG) {
            String str = this.f10709f;
            if (str != null) {
                lw1 lw1Var = (lw1) map.get(str);
                lw1Var.getClass();
                d(lw1Var);
                return;
            }
            return;
        }
        lw1 lw1Var2 = (lw1) map.get(this.f10709f);
        int i4 = fw1Var.f8107c;
        vz1 vz1Var2 = fw1Var.f8108d;
        this.f10709f = e(i4, vz1Var2).f10366a;
        b(fw1Var);
        if (vz1Var2 != null) {
            long j = vz1Var2.f14021d;
            if (vz1Var2.b()) {
                if (lw1Var2 != null && lw1Var2.f10368c == j && (vz1Var = lw1Var2.f10369d) != null) {
                    if (vz1Var.f14019b == vz1Var2.f14019b) {
                        if (vz1Var.f14020c == vz1Var2.f14020c) {
                            return;
                        }
                    }
                }
                e(i4, new vz1(vz1Var2.f14018a, j));
            }
        }
    }

    public final void d(lw1 lw1Var) {
        long j = lw1Var.f10368c;
        if (j != -1 && lw1Var.f10370e) {
            this.f10710g = j;
        }
        this.f10709f = null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:41:0x008e  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a0 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public final lw1 e(int i4, vz1 vz1Var) {
        long j;
        long j10;
        long j11;
        HashMap map = this.f10706c;
        long j12 = Long.MAX_VALUE;
        lw1 lw1Var = null;
        for (lw1 lw1Var2 : map.values()) {
            long j13 = lw1Var2.f10368c;
            vz1 vz1Var2 = lw1Var2.f10369d;
            if (j13 == -1 && i4 == lw1Var2.f10367b && vz1Var != null) {
                mw1 mw1Var = lw1Var2.f10372g;
                long j14 = vz1Var.f14021d;
                j = -1;
                lw1 lw1Var3 = (lw1) mw1Var.f10706c.get(mw1Var.f10709f);
                if (lw1Var3 != null) {
                    j11 = lw1Var3.f10368c;
                    if (j11 == -1) {
                        j11 = 1 + mw1Var.f10710g;
                    }
                } else {
                    j11 = 1 + mw1Var.f10710g;
                }
                if (j14 >= j11) {
                    lw1Var2.f10368c = j14;
                }
            } else {
                j = -1;
            }
            if (vz1Var != null) {
                long j15 = vz1Var.f14021d;
                if (j15 != j) {
                    if (vz1Var2 == null) {
                        if (!vz1Var.b() && j15 == lw1Var2.f10368c) {
                            j10 = lw1Var2.f10368c;
                            if (j10 != j || j10 < j12) {
                                lw1Var = lw1Var2;
                                j12 = j10;
                            } else if (j10 == j12) {
                                String str = zr0.f15760a;
                                if (lw1Var.f10369d != null && vz1Var2 != null) {
                                    lw1Var = lw1Var2;
                                }
                            }
                        }
                    } else if (j15 == vz1Var2.f14021d && vz1Var.f14019b == vz1Var2.f14019b && vz1Var.f14020c == vz1Var2.f14020c) {
                        j10 = lw1Var2.f10368c;
                        if (j10 != j) {
                        }
                        lw1Var = lw1Var2;
                        j12 = j10;
                    }
                }
            }
            if (i4 == lw1Var2.f10367b) {
                j10 = lw1Var2.f10368c;
                if (j10 != j) {
                }
                lw1Var = lw1Var2;
                j12 = j10;
            }
        }
        if (lw1Var != null) {
            return lw1Var;
        }
        byte[] bArr = new byte[12];
        f10703h.nextBytes(bArr);
        String strEncodeToString = Base64.encodeToString(bArr, 10);
        lw1 lw1Var4 = new lw1(this, strEncodeToString, i4, vz1Var);
        map.put(strEncodeToString, lw1Var4);
        return lw1Var4;
    }
}
